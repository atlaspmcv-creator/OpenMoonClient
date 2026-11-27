import net.minecraft.util.MathHelper;

public class RotationSmoother {
   public static Vector2f smooth(Vector2f vector2f, Vector2f vector2f2) {
      Vector2f vector2f3 = new Vector2f(MathHelper.wrapAngleTo180_float(vector2f2.x() - vector2f.x()), vector2f2.y() - vector2f.y());
      RotationSmoother.RotationCandidate[] rotationCandidateArray = generateCandidates(vector2f3);
      return pickClosest(vector2f, vector2f2, rotationCandidateArray);
   }

   private static Vector2f pickClosest(Vector2f vector2f, Vector2f vector2f2, RotationSmoother.RotationCandidate[] rotationCandidateArray) {
      float floatValue = RotationUtils.getMouseSensitivity();
      float floatValue2 = Float.MAX_VALUE;
      Vector2f vector2f3 = vector2f;

      for (RotationSmoother.RotationCandidate rotationCandidate : rotationCandidateArray) {
         double doubleValue = rotationCandidate.first * floatValue * 0.15F;
         double doubleValue2 = rotationCandidate.second * floatValue * 0.15F;
         Vector2f vector2f4 = new Vector2f((float)(vector2f.x() + doubleValue), (float)(vector2f.y() + doubleValue2));
         vector2f4.setY(MathHelper.clamp_float(vector2f4.y(), -90.0F, 90.0F));
         float floatValue3 = vector2f4.x() - vector2f2.x();
         float floatValue4 = vector2f4.y() - vector2f2.y();
         float floatValue5 = (float)Math.sqrt(floatValue3 * floatValue3 + floatValue4 * floatValue4);
         if (floatValue5 < floatValue2) {
            vector2f3 = vector2f4;
            floatValue2 = floatValue5;
         }
      }

      return vector2f3;
   }

   private static RotationSmoother.RotationCandidate[] generateCandidates(Vector2f vector2f) {
      float floatValue = RotationUtils.getMouseSensitivity() * 0.15F;
      float floatValue2 = vector2f.x() / floatValue;
      float floatValue3 = vector2f.y() / floatValue;
      return new RotationSmoother.RotationCandidate[]{
         new RotationSmoother.RotationCandidate(Math.floor(floatValue2), Math.floor(floatValue3)),
         new RotationSmoother.RotationCandidate(Math.ceil(floatValue2), Math.floor(floatValue3)),
         new RotationSmoother.RotationCandidate(Math.ceil(floatValue2), Math.ceil(floatValue3)),
         new RotationSmoother.RotationCandidate(Math.floor(floatValue2), Math.ceil(floatValue3))
      };
   }

   private record RotationCandidate(double first, double second) {
   }
}
