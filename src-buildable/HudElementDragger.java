import com.moon.events.subscription.Subscribe;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.Tuple;
import org.lwjgl.input.e;
import org.lwjgl.opengl.g;

public class HudElementDragger {
   private final List<DraggableComponent> zZ;
   private final HUD Aa;
   private EffectsManager nP;
   private DraggableComponent Ab = null;
   private float Ac;
   private float Ad;

   @Subscribe
   public void b(OverlayRenderEvent overlayRenderEvent) {
      this.eo();
      if (overlayRenderEvent.dE() == OverlayRenderEvent.Phase.PRE) {
         boolean flag = Minecraft.getMinecraft().currentScreen instanceof GuiChat;
         if (e.kU(0) && this.Ab == null && flag) {
            Tuple tuple = this.iP();
            int value = (Integer)tuple.getFirst();
            int value2 = (Integer)tuple.getSecond();

            for (DraggableComponent draggableComponent : this.zZ) {
               if (this.a(value, value2, draggableComponent.x(), draggableComponent.y(), draggableComponent.qN(), draggableComponent.qO())) {
                  this.Ac = draggableComponent.x() - value;
                  this.Ad = draggableComponent.y() - value2;
                  this.Ab = draggableComponent;
                  break;
               }
            }
         } else if (!e.kU(0)) {
            this.Ab = null;
            this.Ac = this.Ad = 0.0F;
         }

         if (this.Ab != null) {
            if (flag) {
               Tuple tuple2 = this.iP();
               int value3 = (Integer)tuple2.getFirst();
               int value4 = (Integer)tuple2.getSecond();
               this.Ab.D(value3 + this.Ac);
               this.Ab.E(value4 + this.Ad);
            }

            this.Aa.x(true);
            this.nP.pv().y(true);
            this.nP.pw().pJ();
         }
      }
   }

   private void eo() {
      if (this.nP == null) {
         this.nP = MoonClient.getInstance().getEffectsManager();
      }
   }

   private Tuple<Integer, Integer> iP() {
      int value = e.aoW();
      int value2 = g.Ee() - e.aoX();
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaleFactor();
      floatValue *= this.Aa.kg().getValue();
      value = (int)(value / floatValue);
      value2 = (int)(value2 / floatValue);
      return new Tuple<>(value, value2);
   }

   private boolean a(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   @Generated
   public List<DraggableComponent> ou() {
      return this.zZ;
   }

   @Generated
   public HUD rt() {
      return this.Aa;
   }

   @Generated
   public EffectsManager ru() {
      return this.nP;
   }

   @Generated
   public DraggableComponent rv() {
      return this.Ab;
   }

   @Generated
   public float rw() {
      return this.Ac;
   }

   @Generated
   public float rx() {
      return this.Ad;
   }

   @Generated
   public HudElementDragger(List<DraggableComponent> list, HUD hUD) {
      this.zZ = list;
      this.Aa = hUD;
   }
}
