import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class PageManager {
   private static final float UH = 145.0F;
   private static final float UI = 5.0F;
   private static final float UJ = 5.0F;
   private static final float UK = 8.0F;
   private static final float UL = 51.0F;
   private static final float UM = 10000.0F;
   private static final long UN = 120L;
   private static final long UO = 100L;
   private static final long UQ = 25L;
   private static final long UR = 160L;
   private static final int[][][] US = new int[][][]{
      {{0, 1, 2, 3, 4, 5}},
      {{0, 1, 2}, {3, 4, 5}},
      {{0, 2}, {1, 3}, {4, 5}},
      {{0, 2}, {1}, {3}, {4, 5}},
      {{0, 2}, {1}, {3}, {4}, {5}},
      {{0}, {1}, {2}, {3}, {4}, {5}}
   };
   private final List<GuiComponent> UT;
   private final List<Page> UU = new ArrayList<>();
   private final List<Page> UW = new ArrayList<>();
   private final ConfigsPage UX;
   private final ScriptsPage UY;
   private boolean UZ;
   private String searchQuery = "";
   private Page selectedPage;
   private boolean layoutPending;
   private Page searchResultPage;

   public PageManager(List<GuiComponent> list) {
      this.UT = list;

      for (SettingsSection settingsSection : Settings.getGlobalSettings().sections()) {
         this.UU.add(new ModuleSettingsPage(this, settingsSection));
      }

      this.UX = new ConfigsPage(this);
      this.UY = new ScriptsPage(this);
      this.UU.add(this.UX);
      this.UU.add(this.UY);
      this.UW.addAll(this.UU);

      for (Page page : this.UU) {
         page.init();
         page.getExpandAnimation().setValue(0.0F);
      }
   }

   public void toggleSearch() {
      if (this.UZ) {
         this.closeSearch();
      } else {
         this.openSearchResult(null);
      }
   }

   public void openSearchResult(SearchResult searchResult) {
      if (!this.UZ) {
         this.UZ = true;

         for (GuiComponent guiComponent : this.UT) {
            if (guiComponent instanceof Panel panel) {
               panel.getExpandAnimation().animateTo(0.0F, 0L, 120L);
               panel.CQ();
               panel.setSelected(false);
            }
         }

         for (int value = 0; value < this.UU.size(); value++) {
            Page page = this.UU.get(value);
            page.getExpandAnimation().animateTo(1.0F, 100L + 25L * value, 160L);
            page.BB();
         }

         this.layoutPending = true;
      }

      if (searchResult != null) {
         this.searchResultPage = searchResult.panel();
         this.selectedPage = searchResult.panel();
         searchResult.panel().setExpanded(false);
         searchResult.panel().CO();
         searchResult.panel().CP();
         this.UW.remove(searchResult.panel());
         this.UW.add(searchResult.panel());
      }
   }

   public void closeSearch() {
      if (this.UZ) {
         this.UZ = false;

         for (Page page : this.UU) {
            page.reset();
            page.getExpandAnimation().animateTo(0.0F, 0L, 120L);
         }

         for (int value = 0; value < this.UT.size(); value++) {
            if (this.UT.get(value) instanceof Panel panel) {
               panel.getExpandAnimation().animateTo(1.0F, 100L + 25L * value, 160L);
            }
         }

         this.selectedPage = null;
      }
   }

   public void reset() {
      this.UZ = false;
      this.searchResultPage = null;
      this.selectedPage = null;

      for (Page page : this.UU) {
         page.reset();
         page.getExpandAnimation().setValue(0.0F);
      }

      for (GuiComponent guiComponent : this.UT) {
         if (guiComponent instanceof Panel panel) {
            panel.getExpandAnimation().setValue(1.0F);
         }
      }

      this.setSearchQuery("");
   }

   public boolean isAnimating() {
      for (Page page : this.UU) {
         if (!page.getExpandAnimation().isFinished()) {
            return true;
         }
      }

      for (GuiComponent guiComponent : this.UT) {
         if (guiComponent instanceof Panel panel && !panel.getExpandAnimation().isFinished()) {
            return true;
         }
      }

      return false;
   }

   public void setSearchQuery(String text) {
      this.searchQuery = text;

      for (Page page : this.UU) {
         page.setSearchQuery(text);
      }
   }

   public SearchResult search(String text) {
      SearchResult searchResult = null;

      for (Page page : this.UU) {
         SearchResult searchResult2 = page.search(text);
         if (searchResult2 != null) {
            if (!searchResult2.carryQuery()) {
               return searchResult2;
            }

            if (searchResult == null) {
               searchResult = searchResult2;
            }
         }
      }

      return searchResult;
   }

   public boolean AD() {
      if (!this.UZ) {
         return false;
      }

      for (Page page : this.UU) {
         if (page.AD()) {
            return true;
         }
      }

      return false;
   }

   public void hidePages() {
      for (Page page : this.UU) {
         page.reset();
      }
   }

   public void refreshPageOrder() {
      this.UW.clear();
      this.UW.addAll(this.UU);

      for (Page page : this.UU) {
         page.setMoved(false);
      }
   }

   public void updatePages() {
      if (!this.UZ) {
         for (Page page : this.UU) {
            if (page.getExpandAnimation().isFinished()) {
               page.refresh();
            }
         }
      }
   }

   public void layoutColumns(float floatValue, float floatValue2, float floatValue3) {
      int value = Math.clamp((int)Math.floor((floatValue - 5.0F) / 145.0F), 1, US.length);
      int[][] valueArray = US[value - 1];
      float floatValue4 = floatValue2 - floatValue3 - 8.0F;

      for (int value2 = 0; value2 < valueArray.length; value2++) {
         ArrayList list = new ArrayList();

         for (int value3 : valueArray[value2]) {
            Page page = this.UU.get(Math.min(value3, this.UU.size() - 1));
            if (this.layoutPending && value <= 2 && page != this.searchResultPage) {
               page.setExpanded(value3 != valueArray[value2][0]);
            }

            if (page.DE()) {
               page.setCustomHeight(-1.0F);
            } else {
               list.add(page);
            }
         }

         float[] floatValueArray = distributeWidths(list, floatValue4);
         float floatValue5 = floatValue3;

         for (int value4 = 0; value4 < list.size(); value4++) {
            Page page2 = (Page)list.get(value4);
            page2.setCustomHeight(floatValueArray[value4]);
            page2.setX(5.0F + 145.0F * value2);
            page2.setY(floatValue5);
            floatValue5 += page2.height() + 5.0F;
         }
      }

      this.layoutPending = false;
      this.searchResultPage = null;
   }

   private static float[] distributeWidths(List<Page> list, float floatValue) {
      int value = list.size();
      float[] floatValueArray = new float[value];
      if (value == 0) {
         return floatValueArray;
      }

      float floatValue2 = floatValue - 5.0F * (value - 1);
      float[] floatValueArray2 = new float[value];
      float floatValue3 = 0.0F;

      for (int value2 = 0; value2 < value; value2++) {
         floatValueArray2[value2] = ((Page)list.get(value2)).CS();
         floatValue3 += floatValueArray2[value2];
      }

      if (floatValue3 <= floatValue2) {
         for (int value3 = 0; value3 < value; value3++) {
            floatValueArray[value3] = 10000.0F;
         }

         return floatValueArray;
      } else {
         boolean[] flagArray = new boolean[value];
         int value4 = value;
         boolean flag = true;

         while (flag && value4 > 0) {
            flag = false;
            float floatValue4 = floatValue2 / value4;

            for (int value5 = 0; value5 < value; value5++) {
               if (!flagArray[value5] && floatValueArray2[value5] <= floatValue4) {
                  floatValueArray[value5] = 10000.0F;
                  floatValue2 -= floatValueArray2[value5];
                  flagArray[value5] = true;
                  value4--;
                  flag = true;
               }
            }
         }

         float floatValue5 = value4 > 0 ? floatValue2 / value4 : 0.0F;

         for (int value6 = 0; value6 < value; value6++) {
            if (!flagArray[value6]) {
               floatValueArray[value6] = Math.max(51.0F, floatValue5);
            }
         }

         return floatValueArray;
      }
   }

   @Generated
   public List<Page> getPages() {
      return this.UU;
   }

   @Generated
   public List<Page> getSortedPages() {
      return this.UW;
   }

   @Generated
   public ConfigsPage getConfigsPage() {
      return this.UX;
   }

   @Generated
   public ScriptsPage getScriptsPage() {
      return this.UY;
   }

   @Generated
   public boolean isSearchOpen() {
      return this.UZ;
   }

   @Generated
   public String getSearchQuery() {
      return this.searchQuery;
   }

   @Generated
   public Page getSelectedPage() {
      return this.selectedPage;
   }

   @Generated
   public PageManager setSelectedPage(Page page) {
      this.selectedPage = page;
      return this;
   }
}
