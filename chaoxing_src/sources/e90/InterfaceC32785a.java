package e90;

import java.util.List;
import java.util.concurrent.TimeUnit;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC32785a<T> extends InterfaceC39631f<T>, InterfaceC39924m {
    /* renamed from: A */
    InterfaceC32785a<T> mo5354A(long j11);

    /* renamed from: B */
    InterfaceC32785a<T> mo5355B(Class<? extends Throwable> cls, String str, T... tArr);

    /* renamed from: C */
    Thread mo5356C();

    /* renamed from: F */
    InterfaceC32785a<T> mo5357F(Class<? extends Throwable> cls);

    /* renamed from: G */
    InterfaceC32785a<T> mo5358G();

    /* renamed from: H */
    int mo5359H();

    /* renamed from: I */
    InterfaceC32785a<T> mo5360I();

    /* renamed from: L */
    InterfaceC32785a<T> mo5361L();

    /* renamed from: M */
    List<T> mo5362M();

    /* renamed from: N */
    InterfaceC32785a<T> mo5363N(int i11);

    /* renamed from: O */
    InterfaceC32785a<T> mo5364O(long j11, TimeUnit timeUnit);

    /* renamed from: P */
    InterfaceC32785a<T> mo5365P(Class<? extends Throwable> cls, T... tArr);

    /* renamed from: R */
    InterfaceC32785a<T> mo5366R(InterfaceC39645a interfaceC39645a);

    @Override // p933rx.InterfaceC39924m
    boolean isUnsubscribed();

    /* renamed from: k */
    InterfaceC32785a<T> mo5367k();

    /* renamed from: m */
    InterfaceC32785a<T> mo5368m(T t11, T... tArr);

    /* renamed from: n */
    InterfaceC32785a<T> mo5369n(T... tArr);

    /* renamed from: o */
    InterfaceC32785a<T> mo5370o();

    void onStart();

    /* renamed from: p */
    InterfaceC32785a<T> mo5371p();

    /* renamed from: q */
    List<Throwable> mo5372q();

    /* renamed from: r */
    InterfaceC32785a<T> mo5373r(long j11, TimeUnit timeUnit);

    /* renamed from: s */
    InterfaceC32785a<T> mo5374s(int i11, long j11, TimeUnit timeUnit);

    void setProducer(InterfaceC39671g interfaceC39671g);

    /* renamed from: t */
    InterfaceC32785a<T> mo5375t();

    /* renamed from: u */
    InterfaceC32785a<T> mo5376u(List<T> list);

    @Override // p933rx.InterfaceC39924m
    void unsubscribe();

    /* renamed from: v */
    InterfaceC32785a<T> mo5377v(Throwable th2);

    /* renamed from: w */
    InterfaceC32785a<T> mo5378w(T t11);

    /* renamed from: x */
    InterfaceC32785a<T> mo5379x();

    /* renamed from: y */
    InterfaceC32785a<T> mo5380y(T... tArr);

    /* renamed from: z */
    int mo5381z();
}
