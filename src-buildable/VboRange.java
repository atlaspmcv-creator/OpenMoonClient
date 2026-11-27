public class VboRange {
   private int position = -1;
   private int size = 0;
   private final LinkedElementList.Element<VboRange> node = new LinkedElementList.Element<>(this);

   public int getPosition() {
      return this.position;
   }

   public int getSize() {
      return this.size;
   }

   public int getPositionNext() {
      return this.position + this.size;
   }

   public void y(int value) {
      this.position = value;
   }

   public void setSize(int value) {
      this.size = value;
   }

   public LinkedElementList.Element<VboRange> getNode() {
      return this.node;
   }

   public VboRange getPrev() {
      LinkedElementList.Element element = this.node.getPrevious();
      return element == null ? null : (VboRange)element.getValue();
   }

   public VboRange getNext() {
      LinkedElementList.Element element = this.node.getNext();
      return element == null ? null : (VboRange)element.getValue();
   }

   @Override
   public String toString() {
      return this.position + "/" + this.size + "/" + (this.position + this.size);
   }
}
