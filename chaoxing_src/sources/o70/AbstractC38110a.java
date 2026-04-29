package o70;

import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC38110a {

    /* renamed from: a */
    public InterfaceC38111b<?> f140693a;

    /* renamed from: b */
    public C37396f f140694b;

    /* renamed from: c */
    public int f140695c;

    /* renamed from: d */
    public int f140696d;

    /* renamed from: e */
    public float f140697e;

    /* renamed from: f */
    public float f140698f;

    /* renamed from: g */
    public InterfaceC37403m f140699g;

    /* renamed from: h */
    public InterfaceC37404n f140700h;

    /* renamed from: i */
    public DanmakuContext f140701i;

    /* renamed from: j */
    public a f140702j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o70.a$a */
    public interface a {
        /* renamed from: a */
        void mo155004a(AbstractC37394d abstractC37394d);
    }

    /* renamed from: f */
    public abstract InterfaceC37403m mo64728f();

    /* renamed from: a */
    public InterfaceC37403m m156860a() {
        InterfaceC37403m interfaceC37403m = this.f140699g;
        if (interfaceC37403m != null) {
            return interfaceC37403m;
        }
        this.f140701i.f138984A.m154799k();
        this.f140699g = mo64728f();
        m156865h();
        this.f140701i.f138984A.m154801m();
        return this.f140699g;
    }

    /* renamed from: b */
    public InterfaceC37404n m156861b() {
        return this.f140700h;
    }

    /* renamed from: c */
    public C37396f m156862c() {
        return this.f140694b;
    }

    /* renamed from: d */
    public float mo155172d() {
        return 1.0f / (this.f140697e - 0.6f);
    }

    /* renamed from: e */
    public AbstractC38110a m156863e(InterfaceC38111b<?> interfaceC38111b) {
        this.f140693a = interfaceC38111b;
        return this;
    }

    /* renamed from: h */
    public void m156865h() {
        InterfaceC38111b<?> interfaceC38111b = this.f140693a;
        if (interfaceC38111b != null) {
            interfaceC38111b.release();
        }
        this.f140693a = null;
    }

    /* renamed from: i */
    public AbstractC38110a m156866i(DanmakuContext danmakuContext) {
        this.f140701i = danmakuContext;
        return this;
    }

    /* renamed from: j */
    public AbstractC38110a mo155173j(InterfaceC37404n interfaceC37404n) {
        this.f140700h = interfaceC37404n;
        this.f140695c = interfaceC37404n.getWidth();
        this.f140696d = interfaceC37404n.getHeight();
        this.f140697e = interfaceC37404n.mo153692h();
        this.f140698f = interfaceC37404n.mo153691g();
        this.f140701i.f138984A.m154804p(this.f140695c, this.f140696d, mo155172d());
        this.f140701i.f138984A.m154801m();
        return this;
    }

    /* renamed from: k */
    public AbstractC38110a m156867k(a aVar) {
        this.f140702j = aVar;
        return this;
    }

    /* renamed from: l */
    public AbstractC38110a m156868l(C37396f c37396f) {
        this.f140694b = c37396f;
        return this;
    }

    /* renamed from: g */
    public void m156864g() {
        m156865h();
    }
}
