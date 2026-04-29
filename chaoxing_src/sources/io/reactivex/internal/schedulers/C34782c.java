package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34782c extends AbstractC34354h0 {

    /* renamed from: c */
    public static final AbstractC34354h0 f131945c = new C34782c();

    /* renamed from: d */
    public static final AbstractC34354h0.c f131946d = new a();

    /* renamed from: e */
    public static final InterfaceC34340b f131947e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.c$a */
    public static final class a extends AbstractC34354h0.c {
        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return false;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            runnable.run();
            return C34782c.f131947e;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedulePeriodically(@InterfaceC38909e Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
        }
    }

    static {
        InterfaceC34340b interfaceC34340bM137946b = C34341c.m137946b();
        f131947e = interfaceC34340bM137946b;
        interfaceC34340bM137946b.dispose();
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return f131946d;
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@InterfaceC38909e Runnable runnable, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: h */
    public InterfaceC34340b mo137968h(@InterfaceC38909e Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: f */
    public InterfaceC34340b mo137966f(@InterfaceC38909e Runnable runnable) {
        runnable.run();
        return f131947e;
    }
}
