package net.minecraft.client.renderer.vertex;

public class DefaultVertexFormats {
   public static VertexFormat aqx = new VertexFormat();
   public static VertexFormat aqy = new VertexFormat();
   private static final VertexFormat aqz = aqx;
   private static final VertexFormat aqA = aqy;
   public static final VertexFormat aqB = new VertexFormat();
   public static final VertexFormat aqC = new VertexFormat();
   public static final VertexFormat aqD = new VertexFormat();
   public static final VertexFormat aqE = new VertexFormat();
   public static final VertexFormat aqF = new VertexFormat();
   public static final VertexFormat aqG = new VertexFormat();
   public static final VertexFormat aqH = new VertexFormat();
   public static final VertexFormat aqI = new VertexFormat();
   public static final VertexFormat aqJ = new VertexFormat();
   public static final VertexFormat aqK = new VertexFormat();
   public static final VertexFormatElement POSITION_3F = new VertexFormatElement(
      0, VertexFormatElement.EnumType.FLOAT, VertexFormatElement.EnumUsage.POSITION, 3
   );
   public static final VertexFormatElement COLOR_4UB = new VertexFormatElement(0, VertexFormatElement.EnumType.UBYTE, VertexFormatElement.EnumUsage.COLOR, 4);
   public static final VertexFormatElement TEX_2F = new VertexFormatElement(0, VertexFormatElement.EnumType.FLOAT, VertexFormatElement.EnumUsage.UV, 2);
   public static final VertexFormatElement TEX_2S = new VertexFormatElement(1, VertexFormatElement.EnumType.SHORT, VertexFormatElement.EnumUsage.UV, 2);
   public static final VertexFormatElement NORMAL_3B = new VertexFormatElement(0, VertexFormatElement.EnumType.BYTE, VertexFormatElement.EnumUsage.NORMAL, 3);
   public static final VertexFormatElement PADDING_1B = new VertexFormatElement(0, VertexFormatElement.EnumType.BYTE, VertexFormatElement.EnumUsage.PADDING, 1);

   public static void WK() {
      if (cak.axp()) {
         aqx = cwe.aMz();
         aqy = cwe.aMA();
      } else {
         aqx = aqz;
         aqy = aqA;
      }
   }

   static {
      aqx.addElement(POSITION_3F);
      aqx.addElement(COLOR_4UB);
      aqx.addElement(TEX_2F);
      aqx.addElement(TEX_2S);
      aqy.addElement(POSITION_3F);
      aqy.addElement(COLOR_4UB);
      aqy.addElement(TEX_2F);
      aqy.addElement(NORMAL_3B);
      aqy.addElement(PADDING_1B);
      aqB.addElement(POSITION_3F);
      aqB.addElement(TEX_2F);
      aqB.addElement(NORMAL_3B);
      aqB.addElement(PADDING_1B);
      aqC.addElement(POSITION_3F);
      aqC.addElement(TEX_2F);
      aqC.addElement(COLOR_4UB);
      aqC.addElement(TEX_2S);
      aqD.addElement(POSITION_3F);
      aqE.addElement(POSITION_3F);
      aqE.addElement(COLOR_4UB);
      aqF.addElement(POSITION_3F);
      aqF.addElement(TEX_2F);
      aqG.addElement(POSITION_3F);
      aqG.addElement(NORMAL_3B);
      aqG.addElement(PADDING_1B);
      aqH.addElement(POSITION_3F);
      aqH.addElement(TEX_2F);
      aqH.addElement(COLOR_4UB);
      aqI.addElement(POSITION_3F);
      aqI.addElement(TEX_2F);
      aqI.addElement(NORMAL_3B);
      aqI.addElement(PADDING_1B);
      aqJ.addElement(POSITION_3F);
      aqJ.addElement(TEX_2F);
      aqJ.addElement(TEX_2S);
      aqJ.addElement(COLOR_4UB);
      aqK.addElement(POSITION_3F);
      aqK.addElement(TEX_2F);
      aqK.addElement(COLOR_4UB);
      aqK.addElement(NORMAL_3B);
      aqK.addElement(PADDING_1B);
   }
}
