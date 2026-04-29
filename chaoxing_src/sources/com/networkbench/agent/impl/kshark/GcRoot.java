package com.networkbench.agent.impl.kshark;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class GcRoot {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Debugger extends GcRoot {

        /* renamed from: id */
        private final long f111287id;

        public Debugger(long j11) {
            super(null);
            this.f111287id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111287id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Finalizing extends GcRoot {

        /* renamed from: id */
        private final long f111288id;

        public Finalizing(long j11) {
            super(null);
            this.f111288id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111288id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InternedString extends GcRoot {

        /* renamed from: id */
        private final long f111289id;

        public InternedString(long j11) {
            super(null);
            this.f111289id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111289id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JavaFrame extends GcRoot {
        private final int frameNumber;

        /* renamed from: id */
        private final long f111290id;
        private final int threadSerialNumber;

        public JavaFrame(long j11, int i11, int i12) {
            super(null);
            this.f111290id = j11;
            this.threadSerialNumber = i11;
            this.frameNumber = i12;
        }

        public final int getFrameNumber() {
            return this.frameNumber;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111290id;
        }

        public final int getThreadSerialNumber() {
            return this.threadSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JniGlobal extends GcRoot {

        /* renamed from: id */
        private final long f111291id;
        private final long jniGlobalRefId;

        public JniGlobal(long j11, long j12) {
            super(null);
            this.f111291id = j11;
            this.jniGlobalRefId = j12;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111291id;
        }

        public final long getJniGlobalRefId() {
            return this.jniGlobalRefId;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JniLocal extends GcRoot {
        private final int frameNumber;

        /* renamed from: id */
        private final long f111292id;
        private final int threadSerialNumber;

        public JniLocal(long j11, int i11, int i12) {
            super(null);
            this.f111292id = j11;
            this.threadSerialNumber = i11;
            this.frameNumber = i12;
        }

        public final int getFrameNumber() {
            return this.frameNumber;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111292id;
        }

        public final int getThreadSerialNumber() {
            return this.threadSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JniMonitor extends GcRoot {

        /* renamed from: id */
        private final long f111293id;
        private final int stackDepth;
        private final int stackTraceSerialNumber;

        public JniMonitor(long j11, int i11, int i12) {
            super(null);
            this.f111293id = j11;
            this.stackTraceSerialNumber = i11;
            this.stackDepth = i12;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111293id;
        }

        public final int getStackDepth() {
            return this.stackDepth;
        }

        public final int getStackTraceSerialNumber() {
            return this.stackTraceSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MonitorUsed extends GcRoot {

        /* renamed from: id */
        private final long f111294id;

        public MonitorUsed(long j11) {
            super(null);
            this.f111294id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111294id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class NativeStack extends GcRoot {

        /* renamed from: id */
        private final long f111295id;
        private final int threadSerialNumber;

        public NativeStack(long j11, int i11) {
            super(null);
            this.f111295id = j11;
            this.threadSerialNumber = i11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111295id;
        }

        public final int getThreadSerialNumber() {
            return this.threadSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReferenceCleanup extends GcRoot {

        /* renamed from: id */
        private final long f111296id;

        public ReferenceCleanup(long j11) {
            super(null);
            this.f111296id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111296id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StickyClass extends GcRoot {

        /* renamed from: id */
        private final long f111297id;

        public StickyClass(long j11) {
            super(null);
            this.f111297id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111297id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ThreadBlock extends GcRoot {

        /* renamed from: id */
        private final long f111298id;
        private final int threadSerialNumber;

        public ThreadBlock(long j11, int i11) {
            super(null);
            this.f111298id = j11;
            this.threadSerialNumber = i11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111298id;
        }

        public final int getThreadSerialNumber() {
            return this.threadSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ThreadObject extends GcRoot {

        /* renamed from: id */
        private final long f111299id;
        private final int stackTraceSerialNumber;
        private final int threadSerialNumber;

        public ThreadObject(long j11, int i11, int i12) {
            super(null);
            this.f111299id = j11;
            this.threadSerialNumber = i11;
            this.stackTraceSerialNumber = i12;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111299id;
        }

        public final int getStackTraceSerialNumber() {
            return this.stackTraceSerialNumber;
        }

        public final int getThreadSerialNumber() {
            return this.threadSerialNumber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Unknown extends GcRoot {

        /* renamed from: id */
        private final long f111300id;

        public Unknown(long j11) {
            super(null);
            this.f111300id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111300id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Unreachable extends GcRoot {

        /* renamed from: id */
        private final long f111301id;

        public Unreachable(long j11) {
            super(null);
            this.f111301id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111301id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class VmInternal extends GcRoot {

        /* renamed from: id */
        private final long f111302id;

        public VmInternal(long j11) {
            super(null);
            this.f111302id = j11;
        }

        @Override // com.networkbench.agent.impl.kshark.GcRoot
        public long getId() {
            return this.f111302id;
        }
    }

    private GcRoot() {
    }

    public abstract long getId();

    public /* synthetic */ GcRoot(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
