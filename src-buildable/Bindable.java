public interface Bindable {
   int getKey();

   InputSource getInputSource();

   PressType getPressType();

   void onTrigger();
}
