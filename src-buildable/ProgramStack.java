import java.util.ArrayDeque;
import java.util.Deque;

public class ProgramStack {
   private final Deque<Program> bfc = new ArrayDeque<>();

   public void push(Program program) {
      this.bfc.addLast(program);
      if (this.bfc.size() > 100) {
         throw new RuntimeException("Program stack overflow: " + this.bfc.size());
      }
   }

   public Program pop() {
      if (this.bfc.isEmpty()) {
         throw new RuntimeException("Program stack empty");
      } else {
         return this.bfc.pollLast();
      }
   }
}
