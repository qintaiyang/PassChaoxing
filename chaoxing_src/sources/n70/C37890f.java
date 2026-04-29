package n70;

import n70.InterfaceC37887c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n70.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37890f<T extends InterfaceC37887c<T>> implements InterfaceC37886b<T> {

    /* renamed from: a */
    public final InterfaceC37886b<T> f139917a;

    /* renamed from: b */
    public final Object f139918b;

    public C37890f(InterfaceC37886b<T> interfaceC37886b) {
        this.f139917a = interfaceC37886b;
        this.f139918b = this;
    }

    @Override // n70.InterfaceC37886b
    /* renamed from: a */
    public void mo155875a(T t11) {
        synchronized (this.f139918b) {
            this.f139917a.mo155875a(t11);
        }
    }

    @Override // n70.InterfaceC37886b
    public T acquire() {
        T t11;
        synchronized (this.f139918b) {
            t11 = (T) this.f139917a.acquire();
        }
        return t11;
    }

    public C37890f(InterfaceC37886b<T> interfaceC37886b, Object obj) {
        this.f139917a = interfaceC37886b;
        this.f139918b = obj;
    }
}
