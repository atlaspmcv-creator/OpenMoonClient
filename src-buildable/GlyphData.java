import com.google.gson.annotations.SerializedName;
import javax.annotation.Nullable;
import lombok.Generated;

public class GlyphData {
   @SerializedName("unicode")
   private int unicode;
   @SerializedName("advance")
   private float advance;
   @SerializedName("planeBounds")
   @Nullable
   private Bounds plane;
   @SerializedName("atlasBounds")
   @Nullable
   private Bounds atlas;

   @Generated
   public int getUnicode() {
      return this.unicode;
   }

   @Generated
   public float getAdvance() {
      return this.advance;
   }

   @Nullable
   @Generated
   public Bounds getPlaneBounds() {
      return this.plane;
   }

   @Nullable
   @Generated
   public Bounds getAtlasBounds() {
      return this.atlas;
   }

   @Generated
   public GlyphData setUnicode(int value) {
      this.unicode = value;
      return this;
   }

   @Generated
   public GlyphData setAdvance(float floatValue) {
      this.advance = floatValue;
      return this;
   }

   @Generated
   public GlyphData setPlaneBounds(@Nullable Bounds bounds) {
      this.plane = bounds;
      return this;
   }

   @Generated
   public GlyphData setAtlasBounds(@Nullable Bounds bounds) {
      this.atlas = bounds;
      return this;
   }
}
