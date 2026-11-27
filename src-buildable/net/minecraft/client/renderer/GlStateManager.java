package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class GlStateManager {
   private static final GlStateManager.AlphaState alphaState = new GlStateManager.AlphaState();
   private static final GlStateManager.BooleanState lightingState = new GlStateManager.BooleanState(2896);
   private static final GlStateManager.BooleanState[] lightState = new GlStateManager.BooleanState[8];
   private static final GlStateManager.ColorMaterialState colorMaterialState = new GlStateManager.ColorMaterialState();
   private static final GlStateManager.BlendState blendState = new GlStateManager.BlendState();
   private static final GlStateManager.DepthState depthState = new GlStateManager.DepthState();
   private static final GlStateManager.FogState fogState = new GlStateManager.FogState();
   private static final GlStateManager.CullState cullState = new GlStateManager.CullState();
   private static final GlStateManager.PolygonOffsetState polygonOffsetState = new GlStateManager.PolygonOffsetState();
   private static final GlStateManager.ColorLogicState colorLogicState = new GlStateManager.ColorLogicState();
   private static final GlStateManager.TexGenState texGenState = new GlStateManager.TexGenState();
   private static final GlStateManager.ClearState clearState = new GlStateManager.ClearState();
   private static final GlStateManager.StencilState stencilState = new GlStateManager.StencilState();
   private static final GlStateManager.BooleanState normalizeState = new GlStateManager.BooleanState(2977);
   private static int activeTextureUnit = 0;
   private static final GlStateManager.TextureState[] textureState = new GlStateManager.TextureState[32];
   private static int activeShadeModel = 7425;
   private static final GlStateManager.BooleanState rescaleNormalState = new GlStateManager.BooleanState(32826);
   private static final GlStateManager.ColorMask colorMaskState = new GlStateManager.ColorMask();
   private static final GlStateManager.Color colorState = new GlStateManager.Color();
   public static boolean akY = true;
   private static final czm akZ = new czm();
   private static final cva ala = new cva();
   private static final czm alb = new czm();
   private static final BlendState alc = new BlendState();
   private static boolean ald;
   private static boolean ale = false;

   public static void pushAttrib() {
      GL11.glPushAttrib(8256);
   }

   public static void popAttrib() {
      GL11.glPopAttrib();
   }

   public static void Rz() {
      if (akZ.QL()) {
         ala.Sl();
      } else {
         alphaState.alphaTest.setDisabled();
      }
   }

   public static void LH() {
      if (akZ.QL()) {
         ala.Sm();
      } else {
         alphaState.alphaTest.setEnabled();
      }
   }

   public static void alphaFunc(int var0, float var1) {
      if (akZ.QL()) {
         ala.j(var0, var1);
      } else if (var0 != alphaState.func || var1 != alphaState.ref) {
         alphaState.func = var0;
         alphaState.ref = var1;
         GL11.glAlphaFunc(var0, var1);
      }
   }

   public static void enableLighting() {
      lightingState.setEnabled();
   }

   public static void disableLighting() {
      lightingState.setDisabled();
   }

   public static void enableLight(int var0) {
      lightState[var0].setEnabled();
   }

   public static void disableLight(int var0) {
      lightState[var0].setDisabled();
   }

   public static void enableColorMaterial() {
      colorMaterialState.colorMaterial.setEnabled();
   }

   public static void disableColorMaterial() {
      colorMaterialState.colorMaterial.setDisabled();
   }

   public static void colorMaterial(int var0, int var1) {
      if (var0 != colorMaterialState.face || var1 != colorMaterialState.mode) {
         colorMaterialState.face = var0;
         colorMaterialState.mode = var1;
         GL11.glColorMaterial(var0, var1);
      }
   }

   public static void disableDepth() {
      depthState.depthTest.setDisabled();
   }

   public static void enableDepth() {
      depthState.depthTest.setEnabled();
   }

   public static void depthFunc(int var0) {
      if (var0 != depthState.depthFunc) {
         depthState.depthFunc = var0;
         GL11.glDepthFunc(var0);
      }
   }

   public static void depthMask(boolean var0) {
      if (var0 != depthState.maskEnabled) {
         depthState.maskEnabled = var0;
         GL11.glDepthMask(var0);
      }
   }

   public static void RG() {
      if (alb.QL()) {
         alc.Sl();
      } else {
         blendState.blend.setDisabled();
      }
   }

   public static void RH() {
      if (alb.QL()) {
         alc.Sm();
      } else {
         blendState.blend.setEnabled();
      }
   }

   public static void bq(boolean var0) {
      ald = var0;
   }

   public static boolean RI() {
      return ald;
   }

   public static void blendFunc(int var0, int var1) {
      if (ald && var0 == 770 && var1 == 771) {
         tryBlendFuncSeparate(var0, var1, 1, 771);
      } else {
         if (alb.QL()) {
            alc.ce(var0, var1);
         } else if (var0 != blendState.srcFactor || var1 != blendState.dstFactor || var0 != blendState.srcFactorAlpha || var1 != blendState.dstFactorAlpha) {
            blendState.srcFactor = var0;
            blendState.dstFactor = var1;
            blendState.srcFactorAlpha = var0;
            blendState.dstFactorAlpha = var1;
            if (cak.axp()) {
               cwl.bko.R(var0, var1, var0, var1);
            }

            GL11.glBlendFunc(var0, var1);
         }
      }
   }

   public static void tryBlendFuncSeparate(int var0, int var1, int var2, int var3) {
      if (ald && var0 == 770 && var1 == 771) {
         var2 = 1;
         var3 = 771;
      }

      if (alb.QL()) {
         alc.N(var0, var1, var2, var3);
      } else if (var0 != blendState.srcFactor || var1 != blendState.dstFactor || var2 != blendState.srcFactorAlpha || var3 != blendState.dstFactorAlpha) {
         blendState.srcFactor = var0;
         blendState.dstFactor = var1;
         blendState.srcFactorAlpha = var2;
         blendState.dstFactorAlpha = var3;
         if (cak.axp()) {
            cwl.bko.R(var0, var1, var2, var3);
         }

         OpenGlHelper.glBlendFunc(var0, var1, var2, var3);
      }
   }

   public static void enableFog() {
      fogState.fog.setEnabled();
   }

   public static void disableFog() {
      fogState.fog.setDisabled();
   }

   public static void setFog(int var0) {
      if (var0 != fogState.mode) {
         fogState.mode = var0;
         GL11.glFogi(2917, var0);
         if (cak.axp()) {
            cwl.kg(var0);
         }
      }
   }

   public static void setFogDensity(float var0) {
      if (var0 < 0.0F) {
         var0 = 0.0F;
      }

      if (var0 != fogState.density) {
         fogState.density = var0;
         GL11.glFogf(2914, var0);
         if (cak.axp()) {
            cwl.dA(var0);
         }
      }
   }

   public static void setFogStart(float var0) {
      if (var0 != fogState.start) {
         fogState.start = var0;
         GL11.glFogf(2915, var0);
      }
   }

   public static void setFogEnd(float var0) {
      if (var0 != fogState.end) {
         fogState.end = var0;
         GL11.glFogf(2916, var0);
      }
   }

   public static void getFloat(int var0, FloatBuffer var1) {
      GL11.glFog(var0, var1);
   }

   public static void glFogi(int var0, int var1) {
      GL11.glFogi(var0, var1);
   }

   public static void enableCull() {
      cullState.cullFace.setEnabled();
   }

   public static void disableCull() {
      cullState.cullFace.setDisabled();
   }

   public static void cullFace(int var0) {
      if (var0 != cullState.mode) {
         cullState.mode = var0;
         GL11.glCullFace(var0);
      }
   }

   public static void enablePolygonOffset() {
      polygonOffsetState.polygonOffsetFill.setEnabled();
   }

   public static void disablePolygonOffset() {
      polygonOffsetState.polygonOffsetFill.setDisabled();
   }

   public static void doPolygonOffset(float var0, float var1) {
      if (var0 != polygonOffsetState.factor || var1 != polygonOffsetState.units) {
         polygonOffsetState.factor = var0;
         polygonOffsetState.units = var1;
         GL11.glPolygonOffset(var0, var1);
      }
   }

   public static void enableColorLogic() {
      colorLogicState.colorLogicOp.setEnabled();
   }

   public static void disableColorLogic() {
      colorLogicState.colorLogicOp.setDisabled();
   }

   public static void colorLogicOp(int var0) {
      if (var0 != colorLogicState.opcode) {
         colorLogicState.opcode = var0;
         GL11.glLogicOp(var0);
      }
   }

   public static void enableTexGenCoord(GlStateManager.TexGen var0) {
      texGenCoord(var0).textureGen.setEnabled();
   }

   public static void disableTexGenCoord(GlStateManager.TexGen var0) {
      texGenCoord(var0).textureGen.setDisabled();
   }

   public static void texGen(GlStateManager.TexGen var0, int var1) {
      GlStateManager.TexGenCoord var2 = texGenCoord(var0);
      if (var1 != var2.param) {
         var2.param = var1;
         GL11.glTexGeni(var2.coord, 9472, var1);
      }
   }

   public static void texGen(GlStateManager.TexGen var0, int var1, FloatBuffer var2) {
      GL11.glTexGen(texGenCoord(var0).coord, var1, var2);
   }

   private static GlStateManager.TexGenCoord texGenCoord(GlStateManager.TexGen var0) {
      switch (var0) {
         case T:
            return texGenState.t;
         case R:
            return texGenState.r;
         case Q:
            return texGenState.q;
         default:
            return texGenState.s;
      }
   }

   public static void setActiveTexture(int var0) {
      if (activeTextureUnit != var0 - OpenGlHelper.alB) {
         activeTextureUnit = var0 - OpenGlHelper.alB;
         OpenGlHelper.setActiveTexture(var0);
      }
   }

   public static void enableTexture2D() {
      textureState[activeTextureUnit].texture2DState.setEnabled();
   }

   public static void disableTexture2D() {
      textureState[activeTextureUnit].texture2DState.setDisabled();
   }

   public static int generateTexture() {
      return GL11.glGenTextures();
   }

   public static void deleteTexture(int var0) {
      if (var0 != 0) {
         GL11.glDeleteTextures(var0);

         for (GlStateManager.TextureState var4 : textureState) {
            if (var4.textureName == var0) {
               var4.textureName = 0;
            }
         }
      }
   }

   public static void bindTexture(int var0) {
      if (var0 != textureState[activeTextureUnit].textureName) {
         textureState[activeTextureUnit].textureName = var0;
         GL11.glBindTexture(3553, var0);
         if (cop.aIt()) {
            cop.jy(var0);
         }
      }
   }

   public static void enableNormalize() {
      normalizeState.setEnabled();
   }

   public static void disableNormalize() {
      normalizeState.setDisabled();
   }

   public static void shadeModel(int var0) {
      if (var0 != activeShadeModel) {
         activeShadeModel = var0;
         GL11.glShadeModel(var0);
      }
   }

   public static void enableRescaleNormal() {
      rescaleNormalState.setEnabled();
   }

   public static void disableRescaleNormal() {
      rescaleNormalState.setDisabled();
   }

   public static void viewport(int var0, int var1, int var2, int var3) {
      GL11.glViewport(var0, var1, var2, var3);
   }

   public static void colorMask(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (var0 != colorMaskState.red || var1 != colorMaskState.green || var2 != colorMaskState.blue || var3 != colorMaskState.alpha) {
         colorMaskState.red = var0;
         colorMaskState.green = var1;
         colorMaskState.blue = var2;
         colorMaskState.alpha = var3;
         GL11.glColorMask(var0, var1, var2, var3);
      }
   }

   public static void clearDepth(double var0) {
      if (var0 != clearState.depth) {
         clearState.depth = var0;
         GL11.glClearDepth(var0);
      }
   }

   public static void clearColor(float var0, float var1, float var2, float var3) {
      if (var0 != clearState.color.red || var1 != clearState.color.green || var2 != clearState.color.blue || var3 != clearState.color.alpha) {
         clearState.color.red = var0;
         clearState.color.green = var1;
         clearState.color.blue = var2;
         clearState.color.alpha = var3;
         GL11.glClearColor(var0, var1, var2, var3);
      }
   }

   public static void clear(int var0) {
      if (akY) {
         GL11.glClear(var0);
      }
   }

   public static void matrixMode(int var0) {
      GL11.glMatrixMode(var0);
   }

   public static void loadIdentity() {
      GL11.glLoadIdentity();
   }

   public static void pushMatrix() {
      GL11.glPushMatrix();
   }

   public static void popMatrix() {
      GL11.glPopMatrix();
   }

   public static void a(int var0, FloatBuffer var1) {
      GL11.glGetFloat(var0, var1);
   }

   public static void ortho(double var0, double var2, double var4, double var6, double var8, double var10) {
      GL11.glOrtho(var0, var2, var4, var6, var8, var10);
   }

   public static void rotate(float var0, float var1, float var2, float var3) {
      if (var0 != 0.0F) {
         GL11.glRotatef(var0, var1, var2, var3);
      }
   }

   public static void scale(float var0, float var1, float var2) {
      if (var0 != 1.0F || var1 != 1.0F || var2 != 1.0F) {
         GL11.glScalef(var0, var1, var2);
      }
   }

   public static void scale(double var0, double var2, double var4) {
      GL11.glScaled(var0, var2, var4);
   }

   public static void translate(float var0, float var1, float var2) {
      if (var0 != 0.0F || var1 != 0.0F || var2 != 0.0F) {
         GL11.glTranslatef(var0, var1, var2);
      }
   }

   public static void translate(double var0, double var2, double var4) {
      if (var0 != 0.0 || var2 != 0.0 || var4 != 0.0) {
         GL11.glTranslated(var0, var2, var4);
      }
   }

   public static void multMatrix(FloatBuffer var0) {
      GL11.glMultMatrix(var0);
   }

   public static void color(float var0, float var1, float var2, float var3) {
      if (var0 != colorState.red || var1 != colorState.green || var2 != colorState.blue || var3 != colorState.alpha) {
         colorState.red = var0;
         colorState.green = var1;
         colorState.blue = var2;
         colorState.alpha = var3;
         GL11.glColor4f(var0, var1, var2, var3);
      }
   }

   public static void color(float var0, float var1, float var2) {
      color(var0, var1, var2, 1.0F);
   }

   public static void resetColor() {
      colorState.red = colorState.green = colorState.blue = colorState.alpha = -1.0F;
   }

   public static void glNormalPointer(int var0, int var1, ByteBuffer var2) {
      GL11.glNormalPointer(var0, var1, var2);
   }

   public static void p(int var0, int var1, int var2, int var3) {
      GL11.glTexCoordPointer(var0, var1, var2, var3);
   }

   public static void glTexCoordPointer(int var0, int var1, int var2, ByteBuffer var3) {
      GL11.glTexCoordPointer(var0, var1, var2, var3);
   }

   public static void q(int var0, int var1, int var2, int var3) {
      GL11.glVertexPointer(var0, var1, var2, var3);
   }

   public static void glVertexPointer(int var0, int var1, int var2, ByteBuffer var3) {
      GL11.glVertexPointer(var0, var1, var2, var3);
   }

   public static void r(int var0, int var1, int var2, int var3) {
      GL11.glColorPointer(var0, var1, var2, var3);
   }

   public static void glColorPointer(int var0, int var1, int var2, ByteBuffer var3) {
      GL11.glColorPointer(var0, var1, var2, var3);
   }

   public static void glDisableClientState(int var0) {
      GL11.glDisableClientState(var0);
   }

   public static void glEnableClientState(int var0) {
      GL11.glEnableClientState(var0);
   }

   public static void glBegin(int var0) {
      GL11.glBegin(var0);
   }

   public static void glEnd() {
      GL11.glEnd();
   }

   public static void glDrawArrays(int var0, int var1, int var2) {
      GL11.glDrawArrays(var0, var1, var2);
      if (cak.axp() && !ale) {
         int var3 = cwl.blM.aMn();
         if (var3 > 1) {
            for (int var4 = 1; var4 < var3; var4++) {
               cwl.bkp.kw(var4);
               GL11.glDrawArrays(var0, var1, var2);
            }

            cwl.bkp.kw(0);
         }
      }
   }

   public static void di(int var0) {
      GL11.glCallList(var0);
      if (cak.axp() && !ale) {
         int var1 = cwl.blM.aMn();
         if (var1 > 1) {
            for (int var2 = 1; var2 < var1; var2++) {
               cwl.bkp.kw(var2);
               GL11.glCallList(var0);
            }

            cwl.bkp.kw(0);
         }
      }
   }

   public static void a(IntBuffer var0) {
      GL11.glCallLists(var0);
      if (cak.axp() && !ale) {
         int var1 = cwl.blM.aMn();
         if (var1 > 1) {
            for (int var2 = 1; var2 < var1; var2++) {
               cwl.bkp.kw(var2);
               GL11.glCallLists(var0);
            }

            cwl.bkp.kw(0);
         }
      }
   }

   public static void glDeleteLists(int var0, int var1) {
      GL11.glDeleteLists(var0, var1);
   }

   public static void glNewList(int var0, int var1) {
      GL11.glNewList(var0, var1);
      ale = true;
   }

   public static void glEndList() {
      GL11.glEndList();
      ale = false;
   }

   public static int glGetError() {
      return GL11.glGetError();
   }

   public static void glTexImage2D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, IntBuffer var8) {
      GL11.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, IntBuffer var8) {
      GL11.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glCopyTexSubImage2D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      GL11.glCopyTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glGetTexImage(int var0, int var1, int var2, int var3, IntBuffer var4) {
      GL11.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glTexParameterf(int var0, int var1, float var2) {
      GL11.glTexParameterf(var0, var1, var2);
   }

   public static void glTexParameteri(int var0, int var1, int var2) {
      GL11.glTexParameteri(var0, var1, var2);
   }

   public static int glGetTexLevelParameteri(int var0, int var1, int var2) {
      return GL11.glGetTexLevelParameteri(var0, var1, var2);
   }

   public static int Sc() {
      return OpenGlHelper.alB + activeTextureUnit;
   }

   public static void Sd() {
      GL11.glBindTexture(3553, textureState[activeTextureUnit].textureName);
   }

   public static int Se() {
      return textureState[activeTextureUnit].textureName;
   }

   public static void Sf() {
      if (cak.avL()) {
         int var0 = GL11.glGetInteger(34016);
         int var1 = GL11.glGetInteger(32873);
         int var2 = Sc();
         int var3 = Se();
         if (var3 > 0 && (var0 != var2 || var1 != var3)) {
            cak.fM("checkTexture: act: " + var2 + ", glAct: " + var0 + ", tex: " + var3 + ", glTex: " + var1);
         }
      }
   }

   public static void b(IntBuffer var0) {
      var0.rewind();

      while (var0.position() < var0.limit()) {
         int var1 = var0.get();
         deleteTexture(var1);
      }

      var0.rewind();
   }

   public static boolean Sg() {
      return fogState.fog.currentState;
   }

   public static void br(boolean var0) {
      fogState.fog.setState(var0);
   }

   public static void a(cva var0) {
      if (!akZ.QL()) {
         b(ala);
         c(var0);
         akZ.aQF();
      }
   }

   public static void Sh() {
      if (akZ.aQG()) {
         c(ala);
      }
   }

   public static void b(cva var0) {
      if (akZ.QL()) {
         var0.d(ala);
      } else {
         var0.a(alphaState.alphaTest.currentState, alphaState.func, alphaState.ref);
      }
   }

   public static void c(cva var0) {
      if (akZ.QL()) {
         ala.d(var0);
      } else {
         alphaState.alphaTest.setState(var0.aLr());
         alphaFunc(var0.aLs(), var0.aLt());
      }
   }

   public static void a(BlendState var0) {
      if (!alb.QL()) {
         c(alc);
         d(var0);
         alb.aQF();
      }
   }

   public static boolean Si() {
      return alb.QL();
   }

   public static void Sj() {
      if (alb.aQG()) {
         d(alc);
      }
   }

   public static BlendState Sk() {
      if (!alb.QL()) {
         return null;
      }

      BlendState var0 = new BlendState(
         blendState.blend.currentState, blendState.srcFactor, blendState.dstFactor, blendState.srcFactorAlpha, blendState.dstFactorAlpha
      );
      Sj();
      return var0;
   }

   public static void b(BlendState var0) {
      if (var0 != null) {
         a(var0);
      }
   }

   public static void c(BlendState var0) {
      if (alb.QL()) {
         var0.e(alc);
      } else {
         var0.a(blendState.blend.currentState, blendState.srcFactor, blendState.dstFactor, blendState.srcFactorAlpha, blendState.dstFactorAlpha);
      }
   }

   public static void d(BlendState var0) {
      if (alb.QL()) {
         alc.e(var0);
      } else {
         blendState.blend.setState(var0.aLr());
         if (!var0.aLy()) {
            blendFunc(var0.aLu(), var0.aLv());
         } else {
            tryBlendFuncSeparate(var0.aLu(), var0.aLv(), var0.aLw(), var0.aLx());
         }
      }
   }

   public static void a(int var0, IntBuffer var1, IntBuffer var2) {
      GL14.glMultiDrawArrays(var0, var1, var2);
      if (cak.axp() && !ale) {
         int var3 = cwl.blM.aMn();
         if (var3 > 1) {
            for (int var4 = 1; var4 < var3; var4++) {
               cwl.bkp.kw(var4);
               GL14.glMultiDrawArrays(var0, var1, var2);
            }

            cwl.bkp.kw(0);
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 8; var0++) {
         lightState[var0] = new GlStateManager.BooleanState(16384 + var0);
      }

      for (int var1 = 0; var1 < textureState.length; var1++) {
         textureState[var1] = new GlStateManager.TextureState();
      }
   }

   static class AlphaState {
      public GlStateManager.BooleanState alphaTest = new GlStateManager.BooleanState(3008);
      public int func = 519;
      public float ref = -1.0F;

      private AlphaState() {
      }
   }

   static class BlendState {
      public GlStateManager.BooleanState blend = new GlStateManager.BooleanState(3042);
      public int srcFactor = 1;
      public int dstFactor = 0;
      public int srcFactorAlpha = 1;
      public int dstFactorAlpha = 0;

      private BlendState() {
      }
   }

   static class BooleanState {
      private final int capability;
      private boolean currentState = false;

      public BooleanState(int var1) {
         this.capability = var1;
      }

      public void setDisabled() {
         this.setState(false);
      }

      public void setEnabled() {
         this.setState(true);
      }

      public void setState(boolean var1) {
         if (var1 != this.currentState) {
            this.currentState = var1;
            if (var1) {
               GL11.glEnable(this.capability);
            } else {
               GL11.glDisable(this.capability);
            }
         }
      }
   }

   static class ClearState {
      public double depth = 1.0;
      public GlStateManager.Color color = new GlStateManager.Color(0.0F, 0.0F, 0.0F, 0.0F);
      public int field_179204_c = 0;

      private ClearState() {
      }
   }

   static class Color {
      public float red = 1.0F;
      public float green = 1.0F;
      public float blue = 1.0F;
      public float alpha = 1.0F;

      public Color() {
      }

      public Color(float var1, float var2, float var3, float var4) {
         this.red = var1;
         this.green = var2;
         this.blue = var3;
         this.alpha = var4;
      }
   }

   static class ColorLogicState {
      public GlStateManager.BooleanState colorLogicOp = new GlStateManager.BooleanState(3058);
      public int opcode = 5379;

      private ColorLogicState() {
      }
   }

   static class ColorMask {
      public boolean red = true;
      public boolean green = true;
      public boolean blue = true;
      public boolean alpha = true;

      private ColorMask() {
      }
   }

   static class ColorMaterialState {
      public GlStateManager.BooleanState colorMaterial = new GlStateManager.BooleanState(2903);
      public int face = 1032;
      public int mode = 5634;

      private ColorMaterialState() {
      }
   }

   static class CullState {
      public GlStateManager.BooleanState cullFace = new GlStateManager.BooleanState(2884);
      public int mode = 1029;

      private CullState() {
      }
   }

   static class DepthState {
      public GlStateManager.BooleanState depthTest = new GlStateManager.BooleanState(2929);
      public boolean maskEnabled = true;
      public int depthFunc = 513;

      private DepthState() {
      }
   }

   static class FogState {
      public GlStateManager.BooleanState fog = new GlStateManager.BooleanState(2912);
      public int mode = 2048;
      public float density = 1.0F;
      public float start = 0.0F;
      public float end = 1.0F;

      private FogState() {
      }
   }

   static class PolygonOffsetState {
      public GlStateManager.BooleanState polygonOffsetFill = new GlStateManager.BooleanState(32823);
      public GlStateManager.BooleanState polygonOffsetLine = new GlStateManager.BooleanState(10754);
      public float factor = 0.0F;
      public float units = 0.0F;

      private PolygonOffsetState() {
      }
   }

   static class StencilFunc {
      public int field_179081_a = 519;
      public int field_179079_b = 0;
      public int field_179080_c = -1;

      private StencilFunc() {
      }
   }

   static class StencilState {
      public GlStateManager.StencilFunc field_179078_a = new GlStateManager.StencilFunc();
      public int field_179076_b = -1;
      public int field_179077_c = 7680;
      public int field_179074_d = 7680;
      public int field_179075_e = 7680;

      private StencilState() {
      }
   }

   public enum TexGen {
      S,
      T,
      R,
      Q;
   }

   static class TexGenCoord {
      public GlStateManager.BooleanState textureGen;
      public int coord;
      public int param = -1;

      public TexGenCoord(int var1, int var2) {
         this.coord = var1;
         this.textureGen = new GlStateManager.BooleanState(var2);
      }
   }

   static class TexGenState {
      public GlStateManager.TexGenCoord s = new GlStateManager.TexGenCoord(8192, 3168);
      public GlStateManager.TexGenCoord t = new GlStateManager.TexGenCoord(8193, 3169);
      public GlStateManager.TexGenCoord r = new GlStateManager.TexGenCoord(8194, 3170);
      public GlStateManager.TexGenCoord q = new GlStateManager.TexGenCoord(8195, 3171);

      private TexGenState() {
      }
   }

   static class TextureState {
      public GlStateManager.BooleanState texture2DState = new GlStateManager.BooleanState(3553);
      public int textureName = 0;

      private TextureState() {
      }
   }
}
