package c90;

import e90.C32794j;
import e90.InterfaceC32785a;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C3167a<T> extends AbstractC39923l<T> implements InterfaceC32785a<T> {

    /* renamed from: f */
    public final C32794j<T> f3815f;

    /* renamed from: J */
    public static <T> C3167a<T> m5353J(long j11) {
        C32794j c32794j = new C32794j(j11);
        C3167a<T> c3167a = new C3167a<>(c32794j);
        c3167a.m162245l(c32794j);
        return c3167a;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: A */
    public InterfaceC32785a<T> mo5354A(long j11) {
        this.f3815f.m133328p0(j11);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: B */
    public final InterfaceC32785a<T> mo5355B(Class<? extends Throwable> cls, String str, T... tArr) {
        this.f3815f.m133320c0(tArr);
        this.f3815f.m133307K(cls);
        this.f3815f.m133314W();
        String message = this.f3815f.m133329q().get(0).getMessage();
        if (message == str || (str != null && str.equals(message))) {
            return this;
        }
        throw new AssertionError("Error message differs. Expected: '" + str + "', Received: '" + message + "'");
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: C */
    public Thread mo5356C() {
        return this.f3815f.m133304C();
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: F */
    public InterfaceC32785a<T> mo5357F(Class<? extends Throwable> cls) {
        this.f3815f.m133307K(cls);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: G */
    public InterfaceC32785a<T> mo5358G() {
        this.f3815f.m133313V();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: H */
    public final int mo5359H() {
        return this.f3815f.m133305H();
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: I */
    public InterfaceC32785a<T> mo5360I() {
        this.f3815f.m133306J();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: L */
    public InterfaceC32785a<T> mo5361L() {
        this.f3815f.m133312U();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: M */
    public List<T> mo5362M() {
        return this.f3815f.m133308M();
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: N */
    public InterfaceC32785a<T> mo5363N(int i11) {
        this.f3815f.m133319b0(i11);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: O */
    public InterfaceC32785a<T> mo5364O(long j11, TimeUnit timeUnit) throws InterruptedException {
        this.f3815f.m133324g0(j11, timeUnit);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: P */
    public final InterfaceC32785a<T> mo5365P(Class<? extends Throwable> cls, T... tArr) {
        this.f3815f.m133320c0(tArr);
        this.f3815f.m133307K(cls);
        this.f3815f.m133314W();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: k */
    public InterfaceC32785a<T> mo5367k() throws InterruptedException {
        this.f3815f.m133323f0();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: m */
    public final InterfaceC32785a<T> mo5368m(T t11, T... tArr) {
        this.f3815f.m133321d0(t11, tArr);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: n */
    public final InterfaceC32785a<T> mo5369n(T... tArr) {
        this.f3815f.m133320c0(tArr);
        this.f3815f.m133311T();
        this.f3815f.m133306J();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: o */
    public InterfaceC32785a<T> mo5370o() {
        this.f3815f.m133316Y();
        return this;
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f3815f.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f3815f.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f3815f.onNext(t11);
    }

    @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
    public void onStart() {
        this.f3815f.onStart();
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: p */
    public InterfaceC32785a<T> mo5371p() {
        this.f3815f.m133311T();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: q */
    public List<Throwable> mo5372q() {
        return this.f3815f.m133329q();
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: r */
    public InterfaceC32785a<T> mo5373r(long j11, TimeUnit timeUnit) {
        this.f3815f.m133325h0(j11, timeUnit);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: s */
    public final InterfaceC32785a<T> mo5374s(int i11, long j11, TimeUnit timeUnit) {
        if (this.f3815f.m133326i0(i11, j11, timeUnit)) {
            return this;
        }
        throw new AssertionError("Did not receive enough values in time. Expected: " + i11 + ", Actual: " + this.f3815f.m133305H());
    }

    @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
    public void setProducer(InterfaceC39671g interfaceC39671g) {
        this.f3815f.setProducer(interfaceC39671g);
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: t */
    public InterfaceC32785a<T> mo5375t() {
        this.f3815f.m133314W();
        return this;
    }

    public String toString() {
        return this.f3815f.toString();
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: u */
    public InterfaceC32785a<T> mo5376u(List<T> list) {
        this.f3815f.m133315X(list);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: v */
    public InterfaceC32785a<T> mo5377v(Throwable th2) {
        this.f3815f.m133309Q(th2);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: w */
    public InterfaceC32785a<T> mo5378w(T t11) {
        this.f3815f.m133318a0(t11);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: x */
    public InterfaceC32785a<T> mo5379x() {
        this.f3815f.m133317Z();
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: y */
    public InterfaceC32785a<T> mo5380y(T... tArr) {
        this.f3815f.m133320c0(tArr);
        return this;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: z */
    public final int mo5381z() {
        return this.f3815f.m133330z();
    }

    public C3167a(C32794j<T> c32794j) {
        this.f3815f = c32794j;
    }

    @Override // e90.InterfaceC32785a
    /* renamed from: R */
    public final InterfaceC32785a<T> mo5366R(InterfaceC39645a interfaceC39645a) {
        interfaceC39645a.call();
        return this;
    }
}
