package u40;

import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.C34676i;
import io.reactivex.internal.operators.observable.InterfaceC34663d1;
import io.reactivex.internal.operators.observable.ObservablePublishAlt;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import io.reactivex.internal.util.C34809e;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38911g;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC40440a<T> extends AbstractC34882z<T> {
    @InterfaceC38909e
    /* renamed from: f */
    public AbstractC34882z<T> m164372f() {
        return m164373g(1);
    }

    /* renamed from: j */
    public abstract void mo138325j(@InterfaceC38909e InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g);

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    /* renamed from: p */
    public final AbstractC34882z<T> m164381p(long j11, TimeUnit timeUnit) {
        return m164380o(1, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    /* renamed from: q */
    public final AbstractC34882z<T> m164382q(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m164380o(1, j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38909e
    /* renamed from: h */
    public AbstractC34882z<T> m164374h(int i11, @InterfaceC38909e InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        if (i11 > 0) {
            return C41128a.m166343R(new C34676i(this, i11, interfaceC39432g));
        }
        mo138325j(interfaceC39432g);
        return C41128a.m166346U(this);
    }

    /* renamed from: i */
    public final InterfaceC34340b m164375i() {
        C34809e c34809e = new C34809e();
        mo138325j(c34809e);
        return c34809e.f132036a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final AbstractC40440a<T> m164376k() {
        return this instanceof InterfaceC34663d1 ? C41128a.m166346U(new ObservablePublishAlt(((InterfaceC34663d1) this).mo138324a())) : this;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: l */
    public AbstractC34882z<T> m164377l() {
        return C41128a.m166343R(new ObservableRefCount(m164376k()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: m */
    public final AbstractC34882z<T> m164378m(int i11) {
        return m164380o(i11, 0L, TimeUnit.NANOSECONDS, C34864b.m138674i());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    /* renamed from: o */
    public final AbstractC34882z<T> m164380o(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138171h(i11, "subscriberCount");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableRefCount(m164376k(), i11, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38909e
    /* renamed from: g */
    public AbstractC34882z<T> m164373g(int i11) {
        return m164374h(i11, Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    /* renamed from: n */
    public final AbstractC34882z<T> m164379n(int i11, long j11, TimeUnit timeUnit) {
        return m164380o(i11, j11, timeUnit, C34864b.m138666a());
    }
}
