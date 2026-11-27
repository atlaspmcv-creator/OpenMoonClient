import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.o;
import org.lwjgl.opengl.p;

public class EntityCulling {
   private static final Minecraft aaw = Minecraft.getMinecraft();
   private static final RenderManager renderManager = aaw.getRenderManager();
   private static final ConcurrentHashMap<UUID, EntityOcclusionData> aax = new ConcurrentHashMap<>();
   private static final boolean aay = p.aTf().OpenGL33;
   public static boolean aaz = false;
   private int tickCounter;
   private static Camera camera;

   public EntityCulling() {
      camera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
   }

   public static void drawOcclusionBox(AxisAlignedBB box) {
      GlStateManager.Rz();
      GlStateManager.disableCull();
      GlStateManager.depthMask(false);
      GlStateManager.colorMask(false, false, false, false);
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(8, DefaultVertexFormats.aqD);
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.minZ).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.minZ).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.minZ).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).endVertex();
      tessellator.draw();
      GlStateManager.depthMask(true);
      GlStateManager.colorMask(true, true, true, true);
      GlStateManager.LH();
   }

   public static boolean shouldCull(Entity entity) {
      return aaz && camera.entityCulling.getValue() && entity.worldObj == aaw.thePlayer.worldObj && isEntityOccluded(entity);
   }

   private static boolean isEntityOccluded(Entity entity) {
      EntityOcclusionData entityOcclusionData = aax.computeIfAbsent(entity.getUniqueID(), EntityOcclusionData::new);
      if (entityOcclusionData.isQueryReady()) {
         entityOcclusionData.setQueryId(o.glGenQueries());
         entityOcclusionData.setQueryReady(false);
         int value = aay ? 35887 : 35092;
         o.glBeginQuery(value, entityOcclusionData.getQueryId());
         drawOcclusionBox(entity.getEntityBoundingBox().expand(0.2, 0.2, 0.2).offset(-renderManager.Vu(), -renderManager.Vv(), -renderManager.Vw()));
         o.glEndQuery(value);
      }

      return entityOcclusionData.isOccluded();
   }

   @Subscribe
   public void onLivingEntityRender(LivingEntityRenderEvent livingEntityRenderEvent) {
      if (camera.entityCulling.getValue() && aaz) {
         EntityLivingBase entity = (EntityLivingBase)livingEntityRenderEvent.getEntity();
         if (isEntityOccluded(entity)) {
            livingEntityRenderEvent.setCancelled(true);
         }
      }
   }

   private void updateQueries() {
      long longValue = 50L;
      long longValue2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());

      for (EntityOcclusionData entityOcclusionData : aax.values()) {
         if (entityOcclusionData.getQueryId() != 0) {
            long longValue3 = o.glGetQueryObjecti(entityOcclusionData.getQueryId(), 34919);
            if (longValue3 != 0L) {
               entityOcclusionData.setOccluded(o.glGetQueryObjecti(entityOcclusionData.getQueryId(), 34918) == 0);
               o.glDeleteQueries(entityOcclusionData.getQueryId());
               entityOcclusionData.setQueryId(0);
            }
         }

         if (entityOcclusionData.getQueryId() == 0 && longValue2 - entityOcclusionData.getLastQueryTime() > longValue) {
            entityOcclusionData.x(longValue2);
            entityOcclusionData.setQueryReady(true);
         }
      }
   }

   @Subscribe
   public void onRenderTick(RenderTickEvent renderTickEvent) {
      if (renderTickEvent.getPhase() == RenderTickEvent.Phase.POST && camera.entityCulling.getValue()) {
         Minecraft.getMinecraft().addScheduledTask(this::updateQueries);
      }
   }

   @Subscribe
   public void onTick(TickEvent tickEvent) {
      if (tickEvent.getPhase() == TickEvent.a.POST && camera.entityCulling.getValue() && this.tickCounter++ >= 120) {
         this.tickCounter = 0;
         WorldClient worldClient = aaw.theWorld;
         if (worldClient != null) {
            ArrayList list = new ArrayList();
            HashSet set = new HashSet();

            for (Entity entity : worldClient.loadedEntityList) {
               set.add(entity.getUniqueID());
            }

            for (EntityOcclusionData entityOcclusionData : aax.values()) {
               if (!set.contains(entityOcclusionData.getUuid())) {
                  list.add(entityOcclusionData.getUuid());
                  if (entityOcclusionData.getQueryId() != 0) {
                     o.glDeleteQueries(entityOcclusionData.getQueryId());
                  }
               }
            }

            for (UUID uUID : (Iterable<UUID>)list) {
               aax.remove(uUID);
            }
         }
      }
   }
}
