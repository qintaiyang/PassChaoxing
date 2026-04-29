package p949sq;

import java.util.concurrent.atomic.AtomicInteger;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC40082a {

    /* renamed from: d */
    public static final int f146077d = 3;

    /* renamed from: a */
    public C39599g f146078a;

    /* renamed from: c */
    public AtomicInteger f146080c = new AtomicInteger(3);

    /* renamed from: b */
    public C40084c f146079b = new C40084c();

    /* renamed from: b */
    public boolean m162933b() {
        if (this.f146080c.get() <= 0) {
            return true;
        }
        this.f146080c.decrementAndGet();
        return false;
    }

    /* renamed from: c */
    public void m162934c() {
        this.f146080c.incrementAndGet();
    }

    public void destroy() {
        C40084c c40084c = this.f146079b;
        if (c40084c != null) {
            c40084c.m162944b();
        }
    }

    public AbstractC40082a(C39599g bookStorage) {
        this.f146078a = bookStorage;
    }
}
