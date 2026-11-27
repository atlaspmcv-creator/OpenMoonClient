import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.util.MathHelper;

public class ClippingHelperShadow extends ClippingHelper {
   private static final ClippingHelperShadow instance = new ClippingHelperShadow();
   float[] frustumTest = new float[6];
   float[][] shadowClipPlanes = new float[10][4];
   int shadowClipPlaneCount;
   float[] matInvMP = new float[16];
   float[] vecIntersection = new float[4];

   public boolean isBoxInFrustum(double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4, double doubleValue5, double doubleValue6) {
      for (int value = 0; value < this.shadowClipPlaneCount; value++) {
         float[] floatValueArray = this.shadowClipPlanes[value];
         if (this.dot4(floatValueArray, doubleValue, doubleValue2, doubleValue3) <= 0.0
            && this.dot4(floatValueArray, doubleValue4, doubleValue2, doubleValue3) <= 0.0
            && this.dot4(floatValueArray, doubleValue, doubleValue5, doubleValue3) <= 0.0
            && this.dot4(floatValueArray, doubleValue4, doubleValue5, doubleValue3) <= 0.0
            && this.dot4(floatValueArray, doubleValue, doubleValue2, doubleValue6) <= 0.0
            && this.dot4(floatValueArray, doubleValue4, doubleValue2, doubleValue6) <= 0.0
            && this.dot4(floatValueArray, doubleValue, doubleValue5, doubleValue6) <= 0.0
            && this.dot4(floatValueArray, doubleValue4, doubleValue5, doubleValue6) <= 0.0) {
            return false;
         }
      }

      return true;
   }

   private double dot4(float[] floatValueArray, double doubleValue, double doubleValue2, double doubleValue3) {
      return floatValueArray[0] * doubleValue + floatValueArray[1] * doubleValue2 + floatValueArray[2] * doubleValue3 + floatValueArray[3];
   }

   private double dot3(float[] floatValueArray, float[] floatValueArray2) {
      return (double)floatValueArray[0] * floatValueArray2[0] + (double)floatValueArray[1] * floatValueArray2[1] + (double)floatValueArray[2] * floatValueArray2[2];
   }

   public static ClippingHelper getInstance() {
      instance.init();
      return instance;
   }

   private void normalizePlane(float[] floatValueArray) {
      float floatValue = MathHelper.sqrt_float(floatValueArray[0] * floatValueArray[0] + floatValueArray[1] * floatValueArray[1] + floatValueArray[2] * floatValueArray[2]);
      floatValueArray[0] /= floatValue;
      floatValueArray[1] /= floatValue;
      floatValueArray[2] /= floatValue;
      floatValueArray[3] /= floatValue;
   }

   private void normalize3(float[] floatValueArray) {
      float floatValue = MathHelper.sqrt_float(floatValueArray[0] * floatValueArray[0] + floatValueArray[1] * floatValueArray[1] + floatValueArray[2] * floatValueArray[2]);
      if (floatValue == 0.0F) {
         floatValue = 1.0F;
      }

      floatValueArray[0] /= floatValue;
      floatValueArray[1] /= floatValue;
      floatValueArray[2] /= floatValue;
   }

   private void assignPlane(float[] floatValueArray, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      float floatValue5 = (float)Math.sqrt(floatValue * floatValue + floatValue2 * floatValue2 + floatValue3 * floatValue3);
      floatValueArray[0] = floatValue / floatValue5;
      floatValueArray[1] = floatValue2 / floatValue5;
      floatValueArray[2] = floatValue3 / floatValue5;
      floatValueArray[3] = floatValue4 / floatValue5;
   }

   private void copyPlane(float[] floatValueArray, float[] floatValueArray2) {
      floatValueArray[0] = floatValueArray2[0];
      floatValueArray[1] = floatValueArray2[1];
      floatValueArray[2] = floatValueArray2[2];
      floatValueArray[3] = floatValueArray2[3];
   }

   private void cross3(float[] floatValueArray, float[] floatValueArray2, float[] floatValueArray3) {
      floatValueArray[0] = floatValueArray2[1] * floatValueArray3[2] - floatValueArray2[2] * floatValueArray3[1];
      floatValueArray[1] = floatValueArray2[2] * floatValueArray3[0] - floatValueArray2[0] * floatValueArray3[2];
      floatValueArray[2] = floatValueArray2[0] * floatValueArray3[1] - floatValueArray2[1] * floatValueArray3[0];
   }

   private void addShadowClipPlane(float[] floatValueArray) {
      this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], floatValueArray);
   }

   private float length(float floatValue, float floatValue2, float floatValue3) {
      return (float)Math.sqrt(floatValue * floatValue + floatValue2 * floatValue2 + floatValue3 * floatValue3);
   }

   private float distance(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6) {
      return this.length(floatValue - floatValue4, floatValue2 - floatValue5, floatValue3 - floatValue6);
   }

   private void makeShadowPlane(float[] floatValueArray, float[] floatValueArray2, float[] floatValueArray3, float[] floatValueArray4) {
      this.cross3(this.vecIntersection, floatValueArray2, floatValueArray3);
      this.cross3(floatValueArray, this.vecIntersection, floatValueArray4);
      this.normalize3(floatValueArray);
      float floatValue = (float)this.dot3(floatValueArray2, floatValueArray3);
      float floatValue2 = (float)this.dot3(floatValueArray, floatValueArray3);
      float floatValue3 = this.distance(floatValueArray[0], floatValueArray[1], floatValueArray[2], floatValueArray3[0] * floatValue2, floatValueArray3[1] * floatValue2, floatValueArray3[2] * floatValue2);
      float floatValue4 = this.distance(floatValueArray2[0], floatValueArray2[1], floatValueArray2[2], floatValueArray3[0] * floatValue, floatValueArray3[1] * floatValue, floatValueArray3[2] * floatValue);
      float floatValue5 = floatValue3 / floatValue4;
      float floatValue6 = (float)this.dot3(floatValueArray, floatValueArray2);
      float floatValue7 = this.distance(floatValueArray[0], floatValueArray[1], floatValueArray[2], floatValueArray2[0] * floatValue6, floatValueArray2[1] * floatValue6, floatValueArray2[2] * floatValue6);
      float floatValue8 = this.distance(floatValueArray3[0], floatValueArray3[1], floatValueArray3[2], floatValueArray2[0] * floatValue, floatValueArray2[1] * floatValue, floatValueArray2[2] * floatValue);
      float floatValue9 = floatValue7 / floatValue8;
      floatValueArray[3] = floatValueArray2[3] * floatValue5 + floatValueArray3[3] * floatValue9;
   }

   public void init() {
      float[] floatValueArray = this.projectionMatrix;
      float[] floatValueArray2 = this.modelviewMatrix;
      float[] floatValueArray3 = this.clippingMatrix;
      System.arraycopy(Shaders.faProjection, 0, floatValueArray, 0, 16);
      System.arraycopy(Shaders.faModelView, 0, floatValueArray2, 0, 16);
      SMath.multiplyMat4xMat4(floatValueArray3, floatValueArray2, floatValueArray);
      this.assignPlane(this.frustum[0], floatValueArray3[3] - floatValueArray3[0], floatValueArray3[7] - floatValueArray3[4], floatValueArray3[11] - floatValueArray3[8], floatValueArray3[15] - floatValueArray3[12]);
      this.assignPlane(this.frustum[1], floatValueArray3[3] + floatValueArray3[0], floatValueArray3[7] + floatValueArray3[4], floatValueArray3[11] + floatValueArray3[8], floatValueArray3[15] + floatValueArray3[12]);
      this.assignPlane(this.frustum[2], floatValueArray3[3] + floatValueArray3[1], floatValueArray3[7] + floatValueArray3[5], floatValueArray3[11] + floatValueArray3[9], floatValueArray3[15] + floatValueArray3[13]);
      this.assignPlane(this.frustum[3], floatValueArray3[3] - floatValueArray3[1], floatValueArray3[7] - floatValueArray3[5], floatValueArray3[11] - floatValueArray3[9], floatValueArray3[15] - floatValueArray3[13]);
      this.assignPlane(this.frustum[4], floatValueArray3[3] - floatValueArray3[2], floatValueArray3[7] - floatValueArray3[6], floatValueArray3[11] - floatValueArray3[10], floatValueArray3[15] - floatValueArray3[14]);
      this.assignPlane(this.frustum[5], floatValueArray3[3] + floatValueArray3[2], floatValueArray3[7] + floatValueArray3[6], floatValueArray3[11] + floatValueArray3[10], floatValueArray3[15] + floatValueArray3[14]);
      float[] floatValueArray4 = Shaders.shadowLightPositionVector;
      float floatValue = (float)this.dot3(this.frustum[0], floatValueArray4);
      float floatValue2 = (float)this.dot3(this.frustum[1], floatValueArray4);
      float floatValue3 = (float)this.dot3(this.frustum[2], floatValueArray4);
      float floatValue4 = (float)this.dot3(this.frustum[3], floatValueArray4);
      float floatValue5 = (float)this.dot3(this.frustum[4], floatValueArray4);
      float floatValue6 = (float)this.dot3(this.frustum[5], floatValueArray4);
      this.shadowClipPlaneCount = 0;
      if (floatValue >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0]);
         if (floatValue > 0.0F) {
            if (floatValue3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[2], floatValueArray4);
            }

            if (floatValue4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[3], floatValueArray4);
            }

            if (floatValue5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[4], floatValueArray4);
            }

            if (floatValue6 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[5], floatValueArray4);
            }
         }
      }

      if (floatValue2 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1]);
         if (floatValue2 > 0.0F) {
            if (floatValue3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[2], floatValueArray4);
            }

            if (floatValue4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[3], floatValueArray4);
            }

            if (floatValue5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[4], floatValueArray4);
            }

            if (floatValue6 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[5], floatValueArray4);
            }
         }
      }

      if (floatValue3 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2]);
         if (floatValue3 > 0.0F) {
            if (floatValue < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[0], floatValueArray4);
            }

            if (floatValue2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[1], floatValueArray4);
            }

            if (floatValue5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[4], floatValueArray4);
            }

            if (floatValue6 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[5], floatValueArray4);
            }
         }
      }

      if (floatValue4 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3]);
         if (floatValue4 > 0.0F) {
            if (floatValue < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[0], floatValueArray4);
            }

            if (floatValue2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[1], floatValueArray4);
            }

            if (floatValue5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[4], floatValueArray4);
            }

            if (floatValue6 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[5], floatValueArray4);
            }
         }
      }

      if (floatValue5 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4]);
         if (floatValue5 > 0.0F) {
            if (floatValue < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[0], floatValueArray4);
            }

            if (floatValue2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[1], floatValueArray4);
            }

            if (floatValue3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[2], floatValueArray4);
            }

            if (floatValue4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[3], floatValueArray4);
            }
         }
      }

      if (floatValue6 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5]);
         if (floatValue6 > 0.0F) {
            if (floatValue < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[0], floatValueArray4);
            }

            if (floatValue2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[1], floatValueArray4);
            }

            if (floatValue3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[2], floatValueArray4);
            }

            if (floatValue4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[3], floatValueArray4);
            }
         }
      }
   }
}
