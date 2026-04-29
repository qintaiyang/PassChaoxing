package p886qi;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qi.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C39291c {

    /* renamed from: c */
    public static C39291c f142889c = new C39291c();

    /* renamed from: a */
    public volatile int f142890a;

    /* renamed from: b */
    public Lock f142891b = new ReentrantLock();

    /* renamed from: a */
    public static C39291c m159899a() {
        return f142889c;
    }

    /* renamed from: b */
    public void m159900b(int flag) {
        this.f142891b.lock();
        this.f142890a = flag;
        this.f142891b.unlock();
    }
}
