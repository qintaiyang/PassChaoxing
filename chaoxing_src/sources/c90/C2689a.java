package c90;

import e90.C5823j;
import e90.InterfaceC5814a;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC7140l;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C2689a<T> extends AbstractC7140l<T> implements InterfaceC5814a<T> {

    /* renamed from: f */
    public final C5823j<T> f2244f;

    /* renamed from: J */
    public static <T> C2689a<T> m2234J(long j9) {
        C5823j c5823j = new C5823j(j9);
        C2689a<T> c2689a = new C2689a<>(c5823j);
        c2689a.m23799l(c5823j);
        return c2689a;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: A */
    public InterfaceC5814a<T> mo2235A(long j9) {
        this.f2244f.m19641p0(j9);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: B */
    public final InterfaceC5814a<T> mo2236B(Class<? extends Throwable> cls, String str, T... tArr) {
        this.f2244f.m19633c0(tArr);
        this.f2244f.m19620K(cls);
        this.f2244f.m19627W();
        String message = this.f2244f.m19642q().get(0).getMessage();
        if (message == str || (str != null && str.equals(message))) {
            return this;
        }
        throw new AssertionError("Error message differs. Expected: '" + str + "', Received: '" + message + "'");
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: C */
    public Thread mo2237C() {
        return this.f2244f.m19617C();
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: F */
    public InterfaceC5814a<T> mo2238F(Class<? extends Throwable> cls) {
        this.f2244f.m19620K(cls);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: G */
    public InterfaceC5814a<T> mo2239G() {
        this.f2244f.m19626V();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: H */
    public final int mo2240H() {
        return this.f2244f.m19618H();
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: I */
    public InterfaceC5814a<T> mo2241I() {
        this.f2244f.m19619J();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: L */
    public InterfaceC5814a<T> mo2242L() {
        this.f2244f.m19625U();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: M */
    public List<T> mo2243M() {
        return this.f2244f.m19621M();
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: N */
    public InterfaceC5814a<T> mo2244N(int i9) {
        this.f2244f.m19632b0(i9);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: O */
    public InterfaceC5814a<T> mo2245O(long j9, TimeUnit timeUnit) throws InterruptedException {
        this.f2244f.m19637g0(j9, timeUnit);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: P */
    public final InterfaceC5814a<T> mo2246P(Class<? extends Throwable> cls, T... tArr) {
        this.f2244f.m19633c0(tArr);
        this.f2244f.m19620K(cls);
        this.f2244f.m19627W();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: k */
    public InterfaceC5814a<T> mo2248k() throws InterruptedException {
        this.f2244f.m19636f0();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: m */
    public final InterfaceC5814a<T> mo2249m(T t9, T... tArr) {
        this.f2244f.m19634d0(t9, tArr);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: n */
    public final InterfaceC5814a<T> mo2250n(T... tArr) {
        this.f2244f.m19633c0(tArr);
        this.f2244f.m19624T();
        this.f2244f.m19619J();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: o */
    public InterfaceC5814a<T> mo2251o() {
        this.f2244f.m19629Y();
        return this;
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f2244f.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f2244f.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f2244f.onNext(t9);
    }

    @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
    public void onStart() {
        this.f2244f.onStart();
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: p */
    public InterfaceC5814a<T> mo2252p() {
        this.f2244f.m19624T();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: q */
    public List<Throwable> mo2253q() {
        return this.f2244f.m19642q();
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: r */
    public InterfaceC5814a<T> mo2254r(long j9, TimeUnit timeUnit) {
        this.f2244f.m19638h0(j9, timeUnit);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: s */
    public final InterfaceC5814a<T> mo2255s(int i9, long j9, TimeUnit timeUnit) {
        if (this.f2244f.m19639i0(i9, j9, timeUnit)) {
            return this;
        }
        throw new AssertionError("Did not receive enough values in time. Expected: " + i9 + ", Actual: " + this.f2244f.m19618H());
    }

    @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
    public void setProducer(InterfaceC6888g interfaceC6888g) {
        this.f2244f.setProducer(interfaceC6888g);
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: t */
    public InterfaceC5814a<T> mo2256t() {
        this.f2244f.m19627W();
        return this;
    }

    public String toString() {
        return this.f2244f.toString();
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: u */
    public InterfaceC5814a<T> mo2257u(List<T> list) {
        this.f2244f.m19628X(list);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: v */
    public InterfaceC5814a<T> mo2258v(Throwable th) {
        this.f2244f.m19622Q(th);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: w */
    public InterfaceC5814a<T> mo2259w(T t9) {
        this.f2244f.m19631a0(t9);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: x */
    public InterfaceC5814a<T> mo2260x() {
        this.f2244f.m19630Z();
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: y */
    public InterfaceC5814a<T> mo2261y(T... tArr) {
        this.f2244f.m19633c0(tArr);
        return this;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: z */
    public final int mo2262z() {
        return this.f2244f.m19643z();
    }

    public C2689a(C5823j<T> c5823j) {
        this.f2244f = c5823j;
    }

    @Override // e90.InterfaceC5814a
    /* renamed from: R */
    public final InterfaceC5814a<T> mo2247R(InterfaceC6862a interfaceC6862a) {
        interfaceC6862a.call();
        return this;
    }
}
