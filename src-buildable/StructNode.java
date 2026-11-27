import java.util.List;

public record StructNode(String name, List<AttributeNode> flow) implements AttributeNode {
}
