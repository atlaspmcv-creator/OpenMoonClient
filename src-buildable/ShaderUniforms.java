import java.util.ArrayList;
import java.util.List;

public class ShaderUniforms {
   private final List<ShaderUniformBase> listUniforms = new ArrayList<>();

   public void setProgram(int value) {
      for (ShaderUniformBase shaderUniformBase : this.listUniforms) {
         shaderUniformBase.setProgram(value);
      }
   }

   public void reset() {
      for (ShaderUniformBase shaderUniformBase : this.listUniforms) {
         shaderUniformBase.reset();
      }
   }

   public ShaderUniform1i make1i(String text) {
      ShaderUniform1i shaderUniform1i = new ShaderUniform1i(text);
      this.listUniforms.add(shaderUniform1i);
      return shaderUniform1i;
   }

   public ShaderUniform2i make2i(String text) {
      ShaderUniform2i shaderUniform2i = new ShaderUniform2i(text);
      this.listUniforms.add(shaderUniform2i);
      return shaderUniform2i;
   }

   public ShaderUniform4i make4i(String text) {
      ShaderUniform4i shaderUniform4i = new ShaderUniform4i(text);
      this.listUniforms.add(shaderUniform4i);
      return shaderUniform4i;
   }

   public ShaderUniform1f make1f(String text) {
      ShaderUniform1f shaderUniform1f = new ShaderUniform1f(text);
      this.listUniforms.add(shaderUniform1f);
      return shaderUniform1f;
   }

   public ShaderUniform3f make3f(String text) {
      ShaderUniform3f shaderUniform3f = new ShaderUniform3f(text);
      this.listUniforms.add(shaderUniform3f);
      return shaderUniform3f;
   }

   public ShaderUniform4f make4f(String text) {
      ShaderUniform4f shaderUniform4f = new ShaderUniform4f(text);
      this.listUniforms.add(shaderUniform4f);
      return shaderUniform4f;
   }

   public ShaderUniformM4 makeM4(String text) {
      ShaderUniformM4 shaderUniformM4 = new ShaderUniformM4(text);
      this.listUniforms.add(shaderUniformM4);
      return shaderUniformM4;
   }
}
