package q40;

import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.C34506g;
import io.reactivex.internal.operators.flowable.FlowablePublishAlt;
import io.reactivex.internal.operators.flowable.FlowableRefCount;
import io.reactivex.internal.operators.flowable.InterfaceC34537s0;
import io.reactivex.internal.util.C34809e;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38905a;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38911g;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC39196a<T> extends AbstractC34821j<T> {
    @InterfaceC38909e
    /* renamed from: g */
    public AbstractC34821j<T> m159608g() {
        return m159609h(1);
    }

    /* renamed from: k */
    public abstract void mo138229k(@InterfaceC38909e InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g);

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    /* renamed from: q */
    public final AbstractC34821j<T> m159617q(long j11, TimeUnit timeUnit) {
        return m159616p(1, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    /* renamed from: r */
    public final AbstractC34821j<T> m159618r(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m159616p(1, j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38909e
    /* renamed from: i */
    public AbstractC34821j<T> m159610i(int i11, @InterfaceC38909e InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        if (i11 > 0) {
            return C41128a.m166341P(new C34506g(this, i11, interfaceC39432g));
        }
        mo138229k(interfaceC39432g);
        return C41128a.m166345T(this);
    }

    /* renamed from: j */
    public final InterfaceC34340b m159611j() {
        C34809e c34809e = new C34809e();
        mo138229k(c34809e);
        return c34809e.f132036a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final AbstractC39196a<T> m159612l() {
        if (!(this instanceof InterfaceC34537s0)) {
            return this;
        }
        InterfaceC34537s0 interfaceC34537s0 = (InterfaceC34537s0) this;
        return C41128a.m166345T(new FlowablePublishAlt(interfaceC34537s0.mo138227a(), interfaceC34537s0.mo138228c()));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public AbstractC34821j<T> m159613m() {
        return C41128a.m166341P(new FlowableRefCount(m159612l()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    /* renamed from: n */
    public final AbstractC34821j<T> m159614n(int i11) {
        return m159616p(i11, 0L, TimeUnit.NANOSECONDS, C34864b.m138674i());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    /* renamed from: p */
    public final AbstractC34821j<T> m159616p(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138171h(i11, "subscriberCount");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableRefCount(m159612l(), i11, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38909e
    /* renamed from: h */
    public AbstractC34821j<T> m159609h(int i11) {
        return m159610i(i11, Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    /* renamed from: o */
    public final AbstractC34821j<T> m159615o(int i11, long j11, TimeUnit timeUnit) {
        return m159616p(i11, j11, timeUnit, C34864b.m138666a());
    }
}
