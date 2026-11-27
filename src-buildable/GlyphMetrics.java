import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class GlyphMetrics {
   @SerializedName("id")
   private int id;
   @SerializedName("ClientboundLocationPacket")
   private int x;
   @SerializedName("ClientboundPitEventsPacket")
   private int y;
   @SerializedName("ClientboundGameStartPacket")
   private int width;
   @SerializedName("PacketErrorHandler")
   private int height;

   @Generated
   public int getId() {
      return this.id;
   }

   @Generated
   public int getX() {
      return this.x;
   }

   @Generated
   public int getY() {
      return this.y;
   }

   @Generated
   public int getWidth() {
      return this.width;
   }

   @Generated
   public int getHeight() {
      return this.height;
   }

   @Generated
   public GlyphMetrics setId(int value) {
      this.id = value;
      return this;
   }

   @Generated
   public GlyphMetrics setX(int value) {
      this.x = value;
      return this;
   }

   @Generated
   public GlyphMetrics setY(int value) {
      this.y = value;
      return this;
   }

   @Generated
   public GlyphMetrics setWidth(int value) {
      this.width = value;
      return this;
   }

   @Generated
   public GlyphMetrics setHeight(int value) {
      this.height = value;
      return this;
   }
}
