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
   public int xc() {
      return this.unicode;
   }

   @Generated
   public float wO() {
      return this.advance;
   }

   @Nullable
   @Generated
   public Bounds xd() {
      return this.plane;
   }

   @Nullable
   @Generated
   public Bounds xe() {
      return this.atlas;
   }

   @Generated
   public GlyphData ap(int value) {
      this.unicode = value;
      return this;
   }

   @Generated
   public GlyphData aZ(float floatValue) {
      this.advance = floatValue;
      return this;
   }

   @Generated
   public GlyphData a(@Nullable Bounds bounds) {
      this.plane = bounds;
      return this;
   }

   @Generated
   public GlyphData b(@Nullable Bounds bounds) {
      this.atlas = bounds;
      return this;
   }
}
