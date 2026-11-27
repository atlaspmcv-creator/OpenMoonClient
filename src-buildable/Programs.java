import java.util.ArrayList;
import java.util.List;

public class Programs {
   private final List<Program> bfd = new ArrayList<>();
   private final Program bfe = this.make("", ProgramType.NONE, true);

   public Program make(String text, ProgramType programType, Program program) {
      int value = this.bfd.size();
      Program program2 = new Program(value, text, programType, program);
      this.bfd.add(program2);
      return program2;
   }

   private Program make(String text, ProgramType programType, boolean flag) {
      int value = this.bfd.size();
      Program program = new Program(value, text, programType, flag);
      this.bfd.add(program);
      return program;
   }

   public Program makeGbuffers(String text, Program program) {
      return this.make(text, ProgramType.GBUFFERS, program);
   }

   public Program makeComposite(String text) {
      return this.make(text, ProgramType.COMPOSITE, this.bfe);
   }

   public Program in(String text) {
      return this.make(text, ProgramType.DEFERRED, this.bfe);
   }

   public Program makeShadow(String text, Program program) {
      return this.make(text, ProgramType.SHADOW, program);
   }

   public Program makeVirtual(String text) {
      return this.make(text, ProgramType.NONE, true);
   }

   public Program[] makeComposites(String text, int value) {
      Program[] programArray = new Program[value];

      for (int value2 = 0; value2 < value; value2++) {
         String text2 = value2 == 0 ? text : text + value2;
         programArray[value2] = this.makeComposite(text2);
      }

      return programArray;
   }

   public Program[] makeDeferreds(String text, int value) {
      Program[] programArray = new Program[value];

      for (int value2 = 0; value2 < value; value2++) {
         String text2 = value2 == 0 ? text : text + value2;
         programArray[value2] = this.in(text2);
      }

      return programArray;
   }

   public Program getProgramNone() {
      return this.bfe;
   }

   public int getCount() {
      return this.bfd.size();
   }

   public Program getProgram(String text) {
      if (text != null) {
         for (Program program : this.bfd) {
            String text2 = program.getName();
            if (text2.equals(text)) {
               return program;
            }
         }
      }

      return null;
   }

   public String[] getProgramNames() {
      String[] textArray = new String[this.bfd.size()];

      for (int value = 0; value < textArray.length; value++) {
         textArray[value] = this.bfd.get(value).getName();
      }

      return textArray;
   }

   public Program[] getPrograms() {
      return this.bfd.toArray(new Program[0]);
   }

   public Program[] getPrograms(Program program, Program program2) {
      int value = program.getIndex();
      int value2 = program2.getIndex();
      if (value > value2) {
         int value3 = value;
         value = value2;
         value2 = value3;
      }

      Program[] programArray = new Program[value2 - value + 1];

      for (int value4 = 0; value4 < programArray.length; value4++) {
         programArray[value4] = this.bfd.get(value + value4);
      }

      return programArray;
   }

   @Override
   public String toString() {
      return this.bfd.toString();
   }
}
