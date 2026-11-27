package org.lwjgl.opengl;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GraphicsDevice;
import java.awt.Point;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.HierarchyEvent;
import java.awt.event.HierarchyListener;
import org.lwjgl.PointerBuffer;

public class b extends Canvas implements ComponentListener, HierarchyListener, j {
   private static final long serialVersionUID = 1L;
   private f bxz;
   private x bxA;
   private d bxB;

   public void a(x var1) throws org.lwjgl.b {
      this.bxA = var1;
   }

   public void a(x var1, d var2) throws org.lwjgl.b {
      this.bxA = var1;
      this.bxB = var2;
   }

   public x aRR() {
      return this.bxA;
   }

   public f aRS() {
      return this.bxz;
   }

   public f aRT() throws org.lwjgl.b {
      this.bxz = new f(this.aRS().aSk(), this.bxB, null);
      return this.bxz;
   }

   public void aQp() {
   }

   public void M(float var1, float var2, float var3) {
      g.N(var1, var2, var3);
   }

   public b() throws org.lwjgl.b {
      g.create();
   }

   public b(w var1) throws org.lwjgl.b {
      g.a(var1);
   }

   public b(GraphicsDevice var1, w var2) throws org.lwjgl.b {
      this(var2);
   }

   public b(GraphicsDevice var1, w var2, j var3) throws org.lwjgl.b {
      this(var2);
   }

   public b(GraphicsDevice var1, w var2, j var3, d var4) throws org.lwjgl.b {
      this(var2);
   }

   @Override
   public void addNotify() {
   }

   @Override
   public void removeNotify() {
   }

   public void lc(int var1) {
      f.lc(var1);
   }

   public void ex(boolean var1) {
      f.lc(var1 ? 1 : 0);
   }

   public void aRU() throws org.lwjgl.b {
      f.aRU();
   }

   @Override
   public boolean aRV() throws org.lwjgl.b {
      return this.bxz.aRV();
   }

   @Override
   public void aRW() throws org.lwjgl.b {
      this.bxz.aRW();
   }

   @Override
   public void aRX() throws org.lwjgl.b {
      this.bxz.aSa();
   }

   @Override
   public final void destroy() {
      try {
         this.bxz.destroy();
      } catch (org.lwjgl.b var2) {
         throw new RuntimeException(var2);
      }
   }

   @Override
   public final void c(PointerBuffer var1) throws org.lwjgl.b {
      this.bxz.c(var1);
   }

   protected void aRY() {
   }

   protected void aRZ() {
   }

   @Override
   public final void paint(Graphics var1) {
   }

   protected void a(org.lwjgl.b var1) {
   }

   @Override
   public void update(Graphics var1) {
   }

   @Override
   public void componentShown(ComponentEvent var1) {
   }

   @Override
   public void componentHidden(ComponentEvent var1) {
   }

   @Override
   public void componentResized(ComponentEvent var1) {
   }

   @Override
   public void componentMoved(ComponentEvent var1) {
   }

   @Override
   public void setLocation(int var1, int var2) {
   }

   @Override
   public void setLocation(Point var1) {
   }

   @Override
   public void setSize(Dimension var1) {
   }

   @Override
   public void setSize(int var1, int var2) {
   }

   @Override
   public void setBounds(int var1, int var2, int var3, int var4) {
   }

   @Override
   public void hierarchyChanged(HierarchyEvent var1) {
   }
}
