import lombok.Generated;

public abstract class Page extends Panel {
   public static final float pageWidth = 140.0F;
   protected final PageManager pageManager;
   private final String pageTitle;
   private final String pageIcon;
   private final String pageDescription;
   protected String searchQuery = "";

   protected Page(PageManager pageManager, String text, String text2, String text3) {
      super(0.0F, 0.0F, 140.0F, 28.0F);
      this.pageManager = pageManager;
      this.pageTitle = text;
      this.pageIcon = text2;
      this.pageDescription = text3;
   }

   public abstract SearchResult search(String text);

   public abstract boolean BA();

   public void setSearchQuery(String text) {
      if (!text.equals(this.searchQuery)) {
         this.searchQuery = text;
         this.CO();
      }
   }

   public void BB() {
   }

   public void reset() {
      this.onContentClicked(-1073741824, -1073741824, 0);
      this.onContentReleased(-1073741824, -1073741824, 0);
      this.CQ();
      this.setSelected(false);
   }

   public boolean handleKey(int value) {
      return false;
   }

   public void refresh() {
   }

   @Override
   protected String icon() {
      return this.pageIcon;
   }

   @Override
   protected String title() {
      return this.pageTitle;
   }

   @Override
   protected String BC() {
      return this.pageDescription;
   }

   protected boolean matchesSearch(String text) {
      return this.searchQuery.isEmpty() || text != null && text.toLowerCase().contains(this.searchQuery);
   }

   @Generated
   public PageManager getPageManager() {
      return this.pageManager;
   }

   @Generated
   public String BD() {
      return this.pageTitle;
   }

   @Generated
   public String BE() {
      return this.pageIcon;
   }

   @Generated
   public String getDescription() {
      return this.pageDescription;
   }

   @Generated
   public String getSearchQuery() {
      return this.searchQuery;
   }
}
