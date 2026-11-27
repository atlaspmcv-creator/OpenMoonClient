import java.util.Arrays;
import lombok.Generated;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class BezierOverlayContent extends ModernOverlayContent {
   private final BezierPoint[] points = new BezierPoint[4];
   private final BezierSetting setting;
   private BezierPoint draggedPoint;

   @Override
   public void init() {
      this.points[0] = new BezierPoint(vector2f -> this.setting.setBegin(vector2f.y()), false);
      this.points[1] = new BezierPoint(vector2f2 -> this.setting.setPoints(new float[]{vector2f2.x(), vector2f2.y()}, this.setting.getPoints()[1]), true);
      this.points[2] = new BezierPoint(vector2f3 -> this.setting.setPoints(this.setting.getPoints()[0], new float[]{vector2f3.x(), vector2f3.y()}), true);
      this.points[3] = new BezierPoint(vector2f4 -> this.setting.setEnd(vector2f4.y()), false);
      super.init();
   }

   @Override
   public void render(int value, int value2) {
      this.yH = 150.0F;
      this.yG = 150.0F;
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(this.x, this.y, this.yG, this.yH, 6.0F, -14606047));
      task.render();
      float floatValue = 8.0F;
      float floatValue2 = this.x + floatValue;
      float floatValue3 = this.y + floatValue;
      float floatValue4 = this.yG - floatValue * 2.0F;
      float floatValue5 = this.yH - floatValue * 2.0F;
      float floatValue6 = floatValue3 + floatValue5;
      this.points[0].setX(floatValue2);
      this.points[0].setY(floatValue6 - this.setting.getBegin() * floatValue5);
      this.points[1].setX(floatValue2 + this.setting.getPoints()[0][0] * floatValue4);
      this.points[1].setY(floatValue6 - this.setting.getPoints()[0][1] * floatValue5);
      this.points[2].setX(floatValue2 + this.setting.getPoints()[1][0] * floatValue4);
      this.points[2].setY(floatValue6 - this.setting.getPoints()[1][1] * floatValue5);
      this.points[3].setX(floatValue2 + floatValue4);
      this.points[3].setY(floatValue6 - this.setting.getEnd() * floatValue5);
      GL11.glEnable(2848);
      RenderTask task2 = RenderTask.tf().b(ShaderType.RECTANGLE).J(3).tm();
      VertexWriter vertexWriter = task2.tg().ty();
      float floatValue7 = task2.tg().width();
      float floatValue8 = task2.tg().height();

      for (int value3 = 0; value3 < 101; value3++) {
         float[] floatValueArray = this.setting.evaluate(value3 / 100.0F);
         float floatValue9 = floatValue2 + floatValueArray[0] * floatValue4;
         float floatValue10 = floatValue6 - floatValueArray[1] * floatValue5;
         vertexWriter.h(floatValue9 / floatValue7, floatValue10 / floatValue8).aa(-5592406);
      }

      task2.tg().L(task2.tg().tL() + 101);
      task2.render();
      GL11.glEnable(2832);
      GL11.glPointSize(10.0F);
      RenderTask task3 = RenderTask.tf().b(ShaderType.RECTANGLE).J(0).tm();
      VertexWriter vertexWriter2 = task3.tg().ty();

      for (BezierPoint bezierPoint : this.points) {
         vertexWriter2.h(bezierPoint.x() / floatValue7, bezierPoint.y() / floatValue8).aa(-1);
      }

      task3.tg().L(task3.tg().tL() + 4);
      task3.render();
      if (this.draggedPoint != null) {
         float floatValue11 = 1.0F - (value2 - floatValue3) / floatValue5;
         float floatValue12 = MathHelper.clamp_float((value - floatValue2) / floatValue4, 0.0F, 1.0F);
         boolean flag = this.draggedPoint.isControlPoint();
         if (flag) {
            this.draggedPoint.setX(floatValue12);
         }

         this.draggedPoint.setY(!flag ? MathHelper.clamp_float(floatValue11, 0.0F, 1.0F) : floatValue11);
         this.draggedPoint.notifyChanged();
      }
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      if (value3 == 0) {
         BezierPoint bezierPoint = Arrays.stream(this.points).filter(bezierPoint2 -> bezierPoint2.contains(value, value2)).findFirst().orElse(null);
         if (bezierPoint != null) {
            this.draggedPoint = bezierPoint;
         }
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      this.draggedPoint = null;
      super.mouseReleased(value, value2, value3);
   }

   @Generated
   public BezierOverlayContent(BezierSetting bezierSetting) {
      this.setting = bezierSetting;
   }
}
