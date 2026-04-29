package u20;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u20.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40423c {

    /* renamed from: c */
    public static C40423c f147394c = new C40423c();

    /* renamed from: a */
    public volatile int f147395a;

    /* renamed from: b */
    public Lock f147396b = new ReentrantLock();

    /* renamed from: a */
    public static C40423c m164300a() {
        return f147394c;
    }

    /* renamed from: b */
    public void m164301b(int i11) {
        this.f147396b.lock();
        this.f147395a = i11;
        this.f147396b.unlock();
    }
}
