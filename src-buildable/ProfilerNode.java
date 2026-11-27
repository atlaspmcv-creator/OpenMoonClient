import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

final class ProfilerNode {
   private final ProfilerSection section;
   private final ProfilerNode parent;
   private final int depthLevel;
   private final Map<ProfilerSection, ProfilerNode> children = new LinkedHashMap<>();
   private final long[] cpuTimes = new long[240];
   private final long[] cpuMaxTimes = new long[240];
   private final long[] gpuTimes = new long[240];
   private final long[] callCounts = new long[240];
   private final long[] drawCounts = new long[240];
   private final long[] vertexCounts = new long[240];
   private long startTime;
   private int gpuQueryId = -1;
   private long pendingCpuTime;
   private long pendingCpuMax;
   private long pendingCalls;
   private long pendingDraws;
   private long pendingVertices;

   ProfilerNode(ProfilerSection profilerSection, ProfilerNode profilerNode) {
      this.section = profilerSection;
      this.parent = profilerNode;
      this.depthLevel = profilerNode == null ? 0 : profilerNode.depthLevel + 1;
   }

   ProfilerSection getSection() {
      return this.section;
   }

   ProfilerNode getParent() {
      return this.parent;
   }

   int depth() {
      return this.depthLevel;
   }

   int getGpuQueryId() {
      return this.gpuQueryId;
   }

   Collection<ProfilerNode> getChildren() {
      return this.children.values();
   }

   long[] getCpuTimes() {
      return this.cpuTimes;
   }

   long[] getCpuMaxTimes() {
      return this.cpuMaxTimes;
   }

   long[] getGpuTimes() {
      return this.gpuTimes;
   }

   long[] getCallCounts() {
      return this.callCounts;
   }

   long[] getDrawCounts() {
      return this.drawCounts;
   }

   long[] getVertexCounts() {
      return this.vertexCounts;
   }

   ProfilerNode getOrCreateChild(ProfilerSection profilerSection) {
      return this.children.computeIfAbsent(profilerSection, profilerSection2 -> new ProfilerNode(profilerSection2, this));
   }

   void begin(long longValue, int value) {
      this.startTime = longValue;
      this.gpuQueryId = value;
   }

   void end(long longValue) {
      long longValue2 = longValue - this.startTime;
      this.pendingCpuTime += longValue2;
      this.pendingCpuMax = Math.max(this.pendingCpuMax, longValue2);
      this.pendingCalls++;
      this.gpuQueryId = -1;
   }

   void addDrawCall(long longValue) {
      this.pendingDraws++;
      this.pendingVertices += longValue;
   }

   void addGpuTime(int value, long longValue) {
      this.gpuTimes[value] = this.gpuTimes[value] + longValue;
   }

   void commitFrame(int value) {
      this.cpuTimes[value] = this.pendingCpuTime;
      this.cpuMaxTimes[value] = this.pendingCpuMax;
      this.gpuTimes[value] = 0L;
      this.callCounts[value] = this.pendingCalls;
      this.drawCounts[value] = this.pendingDraws;
      this.vertexCounts[value] = this.pendingVertices;
      this.pendingCpuTime = 0L;
      this.pendingCpuMax = 0L;
      this.pendingCalls = 0L;
      this.pendingDraws = 0L;
      this.pendingVertices = 0L;

      for (ProfilerNode profilerNode : this.children.values()) {
         profilerNode.commitFrame(value);
      }
   }

   void clear() {
      this.children.clear();
      Arrays.fill(this.cpuTimes, 0L);
      Arrays.fill(this.cpuMaxTimes, 0L);
      Arrays.fill(this.gpuTimes, 0L);
      Arrays.fill(this.callCounts, 0L);
      Arrays.fill(this.drawCounts, 0L);
      Arrays.fill(this.vertexCounts, 0L);
      this.pendingCpuTime = 0L;
      this.pendingCpuMax = 0L;
      this.pendingCalls = 0L;
      this.pendingDraws = 0L;
      this.pendingVertices = 0L;
      this.gpuQueryId = -1;
   }
}
