package com.networkbench.agent.impl.base;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class JavaHeap {

    @InterfaceC38922g
    public long free;

    @InterfaceC38922g
    public long max;

    @InterfaceC38922g
    public float rate;

    @InterfaceC38922g
    public long total;

    @InterfaceC38922g
    public long used;

    public JavaHeap() {
        this(0L, 0L, 0L, 0L, 0.0f, 31, null);
    }

    public JavaHeap(long j11, long j12, long j13, long j14, float f11) {
        this.max = j11;
        this.total = j12;
        this.free = j13;
        this.used = j14;
        this.rate = f11;
    }

    public /* synthetic */ JavaHeap(long j11, long j12, long j13, long j14, float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j11, (i11 & 2) != 0 ? 0L : j12, (i11 & 4) != 0 ? 0L : j13, (i11 & 8) != 0 ? 0L : j14, (i11 & 16) != 0 ? 0.0f : f11);
    }
}
