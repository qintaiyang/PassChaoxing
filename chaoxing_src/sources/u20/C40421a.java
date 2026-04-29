package u20;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40421a {

    /* renamed from: c */
    public static C40421a f147372c = new C40421a();

    /* renamed from: a */
    public volatile int f147373a;

    /* renamed from: b */
    public Lock f147374b = new ReentrantLock();

    /* renamed from: a */
    public static C40421a m164298a() {
        return f147372c;
    }

    /* renamed from: b */
    public void m164299b(int i11) {
        this.f147374b.lock();
        this.f147373a = i11;
        this.f147374b.unlock();
    }
}
