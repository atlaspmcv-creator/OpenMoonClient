import lombok.Generated;

public abstract class AttributeTokenHandler {
   private final AttributeTokenType type;

   public abstract void handleToken(AttributeParserState attributeParserState, char character);

   protected boolean hasPendingValue(AttributeParserState attributeParserState) {
      return attributeParserState.definingArray && !attributeParserState.parsingString && !attributeParserState.currentDefinition.isBlank() && !attributeParserState.structArrayDefinition;
   }

   @Generated
   public AttributeTokenType getType() {
      return this.type;
   }

   @Generated
   public AttributeTokenHandler(AttributeTokenType attributeTokenType) {
      this.type = attributeTokenType;
   }
}
