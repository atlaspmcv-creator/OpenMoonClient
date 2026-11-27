import com.moon.events.subscription.Subscribe;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.Tuple;
import org.lwjgl.input.e;
import org.lwjgl.opengl.g;

public class HudElementDragger {
   private final List<DraggableComponent> components;
   private final HUD hud;
   private EffectsManager effectsManager;
   private DraggableComponent draggedComponent = null;
   private float dragOffsetX;
   private float dragOffsetY;

   @Subscribe
   public void onOverlayRender(OverlayRenderEvent overlayRenderEvent) {
      this.ensureEffectsManager();
      if (overlayRenderEvent.getPhase() == OverlayRenderEvent.Phase.PRE) {
         boolean flag = Minecraft.getMinecraft().currentScreen instanceof GuiChat;
         if (e.kU(0) && this.draggedComponent == null && flag) {
            Tuple tuple = this.getScaledMouse();
            int value = (Integer)tuple.getFirst();
            int value2 = (Integer)tuple.getSecond();

            for (DraggableComponent draggableComponent : this.components) {
               if (this.isInside(value, value2, draggableComponent.x(), draggableComponent.y(), draggableComponent.getWidth(), draggableComponent.getHeight())) {
                  this.dragOffsetX = draggableComponent.x() - value;
                  this.dragOffsetY = draggableComponent.y() - value2;
                  this.draggedComponent = draggableComponent;
                  break;
               }
            }
         } else if (!e.kU(0)) {
            this.draggedComponent = null;
            this.dragOffsetX = this.dragOffsetY = 0.0F;
         }

         if (this.draggedComponent != null) {
            if (flag) {
               Tuple tuple2 = this.getScaledMouse();
               int value3 = (Integer)tuple2.getFirst();
               int value4 = (Integer)tuple2.getSecond();
               this.draggedComponent.D(value3 + this.dragOffsetX);
               this.draggedComponent.E(value4 + this.dragOffsetY);
            }

            this.hud.x(true);
            this.effectsManager.getBlurRenderer().y(true);
            this.effectsManager.getShadowRenderer().invalidate();
         }
      }
   }

   private void ensureEffectsManager() {
      if (this.effectsManager == null) {
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }
   }

   private Tuple<Integer, Integer> getScaledMouse() {
      int value = e.aoW();
      int value2 = g.Ee() - e.aoX();
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaleFactor();
      floatValue *= this.hud.getScale().getValue();
      value = (int)(value / floatValue);
      value2 = (int)(value2 / floatValue);
      return new Tuple<>(value, value2);
   }

   private boolean isInside(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   @Generated
   public List<DraggableComponent> getComponents() {
      return this.components;
   }

   @Generated
   public HUD getHud() {
      return this.hud;
   }

   @Generated
   public EffectsManager getEffectsManager() {
      return this.effectsManager;
   }

   @Generated
   public DraggableComponent getDraggedComponent() {
      return this.draggedComponent;
   }

   @Generated
   public float getDragOffsetX() {
      return this.dragOffsetX;
   }

   @Generated
   public float getDragOffsetY() {
      return this.dragOffsetY;
   }

   @Generated
   public HudElementDragger(List<DraggableComponent> list, HUD hUD) {
      this.components = list;
      this.hud = hUD;
   }
}
