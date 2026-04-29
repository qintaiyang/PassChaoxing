package junit.extensions;

import junit.framework.AbstractC35217g;
import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.extensions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35206a extends C35221k {

    /* renamed from: a */
    public volatile int f133037a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: junit.extensions.a$a */
    public class a extends Thread {
        final /* synthetic */ C35220j val$result;
        final /* synthetic */ InterfaceC35216f val$test;

        public a(InterfaceC35216f interfaceC35216f, C35220j c35220j) {
            this.val$test = interfaceC35216f;
            this.val$result = c35220j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.val$test.run(this.val$result);
            } finally {
                C35206a.this.m140037f();
            }
        }
    }

    public C35206a() {
    }

    /* renamed from: f */
    public synchronized void m140037f() {
        this.f133037a++;
        notifyAll();
    }

    /* renamed from: g */
    public synchronized void m140038g() {
        while (this.f133037a < testCount()) {
            try {
                wait();
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // junit.framework.C35221k, junit.framework.InterfaceC35216f
    public void run(C35220j c35220j) {
        this.f133037a = 0;
        super.run(c35220j);
        m140038g();
    }

    public C35206a(Class<? extends AbstractC35217g> cls) {
        super(cls);
    }

    @Override // junit.framework.C35221k
    public void runTest(InterfaceC35216f interfaceC35216f, C35220j c35220j) {
        new a(interfaceC35216f, c35220j).start();
    }

    public C35206a(String str) {
        super(str);
    }

    public C35206a(Class<? extends AbstractC35217g> cls, String str) {
        super(cls, str);
    }
}
