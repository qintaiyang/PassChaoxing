package n70;

import n70.InterfaceC37887c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37885a<T extends InterfaceC37887c<T>> implements InterfaceC37886b<T> {

    /* renamed from: a */
    public final InterfaceC37888d<T> f139912a;

    /* renamed from: b */
    public final int f139913b;

    /* renamed from: c */
    public final boolean f139914c;

    /* renamed from: d */
    public T f139915d;

    /* renamed from: e */
    public int f139916e;

    public C37885a(InterfaceC37888d<T> interfaceC37888d) {
        this.f139912a = interfaceC37888d;
        this.f139913b = 0;
        this.f139914c = true;
    }

    @Override // n70.InterfaceC37886b
    public T acquire() {
        T t11 = this.f139915d;
        if (t11 != null) {
            this.f139915d = (T) t11.mo154810c();
            this.f139916e--;
        } else {
            t11 = (T) this.f139912a.mo154826b();
        }
        if (t11 != null) {
            t11.mo154811g(null);
            t11.mo154812h(false);
            this.f139912a.mo154825a(t11);
        }
        return t11;
    }

    @Override // n70.InterfaceC37886b
    /* renamed from: a */
    public void mo155875a(T t11) {
        if (!t11.mo154813i()) {
            if (this.f139914c || this.f139916e < this.f139913b) {
                this.f139916e++;
                t11.mo154811g(this.f139915d);
                t11.mo154812h(true);
                this.f139915d = t11;
            }
            this.f139912a.mo154827c(t11);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t11);
    }

    public C37885a(InterfaceC37888d<T> interfaceC37888d, int i11) {
        if (i11 > 0) {
            this.f139912a = interfaceC37888d;
            this.f139913b = i11;
            this.f139914c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }
}
