import java.util.ArrayList;
import java.util.List;

public class AttributeParserState {
   public final List<AttributeDefinition> definitions = new ArrayList<>();
   public boolean definingType;
   public boolean definingArray;
   public boolean structArrayDefinition;
   public boolean definingStruct;
   public boolean definingStructType;
   public boolean parsingString;
   public AttributeDefinition typeDefinition;
   public ArrayNode arrayAssign;
   public StructNode structAssign;
   public String currentDefinition = "";
   public String assignName;
}
