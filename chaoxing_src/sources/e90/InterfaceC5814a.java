package e90;

import java.util.List;
import java.util.concurrent.TimeUnit;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC5814a<T> extends InterfaceC6848f<T>, InterfaceC7141m {
    /* renamed from: A */
    InterfaceC5814a<T> mo2235A(long j9);

    /* renamed from: B */
    InterfaceC5814a<T> mo2236B(Class<? extends Throwable> cls, String str, T... tArr);

    /* renamed from: C */
    Thread mo2237C();

    /* renamed from: F */
    InterfaceC5814a<T> mo2238F(Class<? extends Throwable> cls);

    /* renamed from: G */
    InterfaceC5814a<T> mo2239G();

    /* renamed from: H */
    int mo2240H();

    /* renamed from: I */
    InterfaceC5814a<T> mo2241I();

    /* renamed from: L */
    InterfaceC5814a<T> mo2242L();

    /* renamed from: M */
    List<T> mo2243M();

    /* renamed from: N */
    InterfaceC5814a<T> mo2244N(int i9);

    /* renamed from: O */
    InterfaceC5814a<T> mo2245O(long j9, TimeUnit timeUnit);

    /* renamed from: P */
    InterfaceC5814a<T> mo2246P(Class<? extends Throwable> cls, T... tArr);

    /* renamed from: R */
    InterfaceC5814a<T> mo2247R(InterfaceC6862a interfaceC6862a);

    @Override // p336rx.InterfaceC7141m
    boolean isUnsubscribed();

    /* renamed from: k */
    InterfaceC5814a<T> mo2248k();

    /* renamed from: m */
    InterfaceC5814a<T> mo2249m(T t9, T... tArr);

    /* renamed from: n */
    InterfaceC5814a<T> mo2250n(T... tArr);

    /* renamed from: o */
    InterfaceC5814a<T> mo2251o();

    void onStart();

    /* renamed from: p */
    InterfaceC5814a<T> mo2252p();

    /* renamed from: q */
    List<Throwable> mo2253q();

    /* renamed from: r */
    InterfaceC5814a<T> mo2254r(long j9, TimeUnit timeUnit);

    /* renamed from: s */
    InterfaceC5814a<T> mo2255s(int i9, long j9, TimeUnit timeUnit);

    void setProducer(InterfaceC6888g interfaceC6888g);

    /* renamed from: t */
    InterfaceC5814a<T> mo2256t();

    /* renamed from: u */
    InterfaceC5814a<T> mo2257u(List<T> list);

    @Override // p336rx.InterfaceC7141m
    void unsubscribe();

    /* renamed from: v */
    InterfaceC5814a<T> mo2258v(Throwable th);

    /* renamed from: w */
    InterfaceC5814a<T> mo2259w(T t9);

    /* renamed from: x */
    InterfaceC5814a<T> mo2260x();

    /* renamed from: y */
    InterfaceC5814a<T> mo2261y(T... tArr);

    /* renamed from: z */
    int mo2262z();
}
