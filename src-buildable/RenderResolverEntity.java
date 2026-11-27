public class RenderResolverEntity implements IRenderResolver {
   @Override
   public IExpression resolve(String text) {
      RenderEntityParameterBool renderEntityParameterBool = RenderEntityParameterBool.parse(text);
      return renderEntityParameterBool != null ? renderEntityParameterBool : RenderEntityParameterFloat.parse(text);
   }
}
