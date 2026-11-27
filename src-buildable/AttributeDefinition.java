import java.util.List;

public record AttributeDefinition(String name, List<AttributeNode> flow) implements AttributeNode {
}
