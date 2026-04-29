package m70;

import l70.InterfaceC37405o;
import n70.InterfaceC37887c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m70.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37692d implements InterfaceC37405o<C37693e>, InterfaceC37887c<C37692d> {

    /* renamed from: c */
    public C37692d f138829c;

    /* renamed from: d */
    public boolean f138830d;

    /* renamed from: b */
    public int f138828b = 0;

    /* renamed from: e */
    public int f138831e = 0;

    /* renamed from: a */
    public final C37693e f138827a = new C37693e();

    @Override // l70.InterfaceC37405o
    /* renamed from: d */
    public synchronized void mo153707d() {
        this.f138831e--;
    }

    @Override // l70.InterfaceC37405o
    public synchronized boolean hasReferences() {
        return this.f138831e > 0;
    }

    @Override // l70.InterfaceC37405o
    /* renamed from: j */
    public synchronized void mo153710j() {
        this.f138831e++;
    }

    @Override // l70.InterfaceC37405o
    /* renamed from: a */
    public int mo153705a() {
        return this.f138827a.f138836e;
    }

    @Override // l70.InterfaceC37405o
    /* renamed from: b */
    public int mo153706b() {
        return this.f138827a.f138837f;
    }

    @Override // l70.InterfaceC37405o
    public void destroy() {
        C37693e c37693e = this.f138827a;
        if (c37693e != null) {
            c37693e.m154822f();
        }
        this.f138828b = 0;
        this.f138831e = 0;
    }

    @Override // l70.InterfaceC37405o
    /* renamed from: e */
    public void mo153708e(int i11, int i12, int i13, boolean z11, int i14) {
        this.f138827a.m154817a(i11, i12, i13, z11, i14);
        this.f138828b = this.f138827a.f138833b.getRowBytes() * this.f138827a.f138833b.getHeight();
    }

    @Override // l70.InterfaceC37405o
    /* renamed from: f */
    public void mo153709f() {
        this.f138827a.m154819c();
    }

    @Override // n70.InterfaceC37887c
    /* renamed from: h */
    public void mo154812h(boolean z11) {
        this.f138830d = z11;
    }

    @Override // n70.InterfaceC37887c
    /* renamed from: i */
    public boolean mo154813i() {
        return this.f138830d;
    }

    @Override // l70.InterfaceC37405o
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C37693e get() {
        C37693e c37693e = this.f138827a;
        if (c37693e.f138833b == null) {
            return null;
        }
        return c37693e;
    }

    @Override // n70.InterfaceC37887c
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C37692d mo154810c() {
        return this.f138829c;
    }

    @Override // n70.InterfaceC37887c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo154811g(C37692d c37692d) {
        this.f138829c = c37692d;
    }

    @Override // l70.InterfaceC37405o
    public int size() {
        return this.f138828b;
    }
}
