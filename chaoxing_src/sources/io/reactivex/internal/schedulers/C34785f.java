package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC34354h0;
import java.util.concurrent.ThreadFactory;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34785f extends AbstractC34354h0 {

    /* renamed from: c */
    public final ThreadFactory f131967c;

    /* renamed from: d */
    public static final String f131964d = "RxNewThreadScheduler";

    /* renamed from: f */
    public static final String f131966f = "rx2.newthread-priority";

    /* renamed from: e */
    public static final RxThreadFactory f131965e = new RxThreadFactory(f131964d, Math.max(1, Math.min(10, Integer.getInteger(f131966f, 5).intValue())));

    public C34785f() {
        this(f131965e);
    }

    public C34785f(ThreadFactory threadFactory) {
        this.f131967c = threadFactory;
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new C34786g(this.f131967c);
    }
}
