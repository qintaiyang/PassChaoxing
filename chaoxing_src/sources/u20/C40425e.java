package u20;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u20.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40425e {

    /* renamed from: c */
    public static C40425e f147430c = new C40425e();

    /* renamed from: a */
    public volatile int f147431a;

    /* renamed from: b */
    public Lock f147432b = new ReentrantLock();

    /* renamed from: a */
    public static C40425e m164302a() {
        return f147430c;
    }

    /* renamed from: b */
    public void m164303b(int i11) {
        this.f147432b.lock();
        this.f147431a = i11;
        this.f147432b.unlock();
    }
}
