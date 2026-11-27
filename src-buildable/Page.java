import lombok.Generated;

public abstract class Page extends Panel {
   public static final float Vk = 140.0F;
   protected final PageManager Vl;
   private final String Vm;
   private final String Vn;
   private final String Vo;
   protected String Va = "";

   protected Page(PageManager pageManager, String text, String text2, String text3) {
      super(0.0F, 0.0F, 140.0F, 28.0F);
      this.Vl = pageManager;
      this.Vm = text;
      this.Vn = text2;
      this.Vo = text3;
   }

   public abstract SearchResult bR(String text);

   public abstract boolean BA();

   public void bQ(String text) {
      if (!text.equals(this.Va)) {
         this.Va = text;
         this.CO();
      }
   }

   public void BB() {
   }

   public void Bn() {
      this.n(-1073741824, -1073741824, 0);
      this.o(-1073741824, -1073741824, 0);
      this.CQ();
      this.aq(false);
   }

   public boolean aG(int value) {
      return false;
   }

   public void Bo() {
   }

   @Override
   protected String icon() {
      return this.Vn;
   }

   @Override
   protected String title() {
      return this.Vm;
   }

   @Override
   protected String BC() {
      return this.Vo;
   }

   protected boolean bL(String text) {
      return this.Va.isEmpty() || text != null && text.toLowerCase().contains(this.Va);
   }

   @Generated
   public PageManager Au() {
      return this.Vl;
   }

   @Generated
   public String BD() {
      return this.Vm;
   }

   @Generated
   public String BE() {
      return this.Vn;
   }

   @Generated
   public String bV() {
      return this.Vo;
   }

   @Generated
   public String Bu() {
      return this.Va;
   }
}
