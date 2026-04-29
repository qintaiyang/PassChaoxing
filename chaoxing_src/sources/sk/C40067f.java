package sk;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40067f {

    /* renamed from: d */
    public static final String f146027d = "f";

    /* renamed from: b */
    public List<AbstractC40069h> f146029b = new ArrayList();

    /* renamed from: c */
    public List<a> f146030c = new ArrayList();

    /* renamed from: a */
    public C40065d f146028a = new C40065d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.f$a */
    public interface a {
        /* renamed from: a */
        void m162837a(C40067f loader, int count);
    }

    /* renamed from: a */
    public void m162831a(AbstractC40069h executor) {
        this.f146029b.add(executor);
        for (a aVar : this.f146030c) {
            if (aVar != null) {
                aVar.m162837a(this, this.f146029b.size());
            }
        }
    }

    /* renamed from: b */
    public void m162832b(a listener) {
        this.f146030c.add(listener);
    }

    /* renamed from: c */
    public void m162833c() {
        C40065d c40065d = this.f146028a;
        if (c40065d != null) {
            c40065d.m162822b();
        }
    }

    /* renamed from: d */
    public int m162834d() {
        return this.f146029b.size();
    }

    /* renamed from: e */
    public void m162835e(AbstractC40069h executor) {
        this.f146029b.remove(executor);
        for (a aVar : this.f146030c) {
            if (aVar != null) {
                aVar.m162837a(this, this.f146029b.size());
            }
        }
    }

    /* renamed from: f */
    public void m162836f(a listener) {
        this.f146030c.remove(listener);
    }
}
