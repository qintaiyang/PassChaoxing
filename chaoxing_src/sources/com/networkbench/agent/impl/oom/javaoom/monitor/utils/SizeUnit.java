package com.networkbench.agent.impl.oom.javaoom.monitor.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class SizeUnit {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BYTE extends SizeUnit {

        @NotNull
        public static final BYTE INSTANCE = new BYTE();

        private BYTE() {
            super(null);
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toByte(int i11) {
            return i11;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toKB(int i11) {
            return i11 / 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toMB(int i11) {
            return (i11 / 1024.0f) / 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toByte(long j11) {
            return j11;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toKB(long j11) {
            return j11 / 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toMB(long j11) {
            return (j11 / 1024.0f) / 1024.0f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit$KB */
    public static final class C29563KB extends SizeUnit {

        @NotNull
        public static final C29563KB INSTANCE = new C29563KB();

        private C29563KB() {
            super(null);
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toByte(int i11) {
            return i11 * 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toKB(int i11) {
            return i11;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toMB(int i11) {
            return i11 / 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toByte(long j11) {
            return j11 * 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toKB(long j11) {
            return j11;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toMB(long j11) {
            return j11 / 1024.0f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit$MB */
    public static final class C29564MB extends SizeUnit {

        @NotNull
        public static final C29564MB INSTANCE = new C29564MB();

        private C29564MB() {
            super(null);
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toByte(int i11) {
            return i11 * 1024.0f * 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toKB(int i11) {
            return i11 * 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toMB(int i11) {
            return i11;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toByte(long j11) {
            return j11 * 1024.0f * 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toKB(long j11) {
            return j11 * 1024.0f;
        }

        @Override // com.networkbench.agent.impl.oom.javaoom.monitor.utils.SizeUnit
        public float toMB(long j11) {
            return j11;
        }
    }

    private SizeUnit() {
    }

    public abstract float toByte(int i11);

    public abstract float toByte(long j11);

    public abstract float toKB(int i11);

    public abstract float toKB(long j11);

    public abstract float toMB(int i11);

    public abstract float toMB(long j11);

    public /* synthetic */ SizeUnit(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
