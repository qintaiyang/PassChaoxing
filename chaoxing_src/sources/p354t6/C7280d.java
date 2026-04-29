package p354t6;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7280d implements InterfaceC7289m {

    /* renamed from: b */
    public CountDownLatch f22800b;

    /* renamed from: c */
    public a f22801c;

    /* renamed from: d */
    public volatile boolean f22802d;

    /* renamed from: a */
    public final List<InterfaceC7287k> f22799a = new ArrayList();

    /* renamed from: e */
    public final Handler f22803e = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t6.d$a */
    public interface a {
        /* renamed from: a */
        void m24454a(List<InterfaceC7287k> taskList);

        void onCancel();
    }

    @Override // p354t6.InterfaceC7287k
    public InterfaceC7289m getParent() {
        return null;
    }

    /* renamed from: f */
    public static /* synthetic */ void m24445f(C7280d c7280d) {
        a aVar = c7280d.f22801c;
        if (aVar != null) {
            aVar.m24454a(c7280d.f22799a);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m24446g(C7280d c7280d) {
        a aVar = c7280d.f22801c;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    @Override // p354t6.InterfaceC7289m
    /* renamed from: b */
    public void mo24448b(InterfaceC7287k task, Object data) {
        CountDownLatch countDownLatch = this.f22800b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // p354t6.InterfaceC7287k
    /* renamed from: c */
    public void mo24449c(Object params) {
        if (this.f22799a.isEmpty()) {
            return;
        }
        this.f22800b = new CountDownLatch(this.f22799a.size());
        new Thread(new Runnable() { // from class: t6.c
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                C7280d.m24444a(this.f22798a);
            }
        }).start();
        Iterator<InterfaceC7287k> it = this.f22799a.iterator();
        while (it.hasNext()) {
            it.next().mo24449c(params);
        }
    }

    @Override // p354t6.InterfaceC7287k
    public void cancel() {
        if (this.f22802d) {
            return;
        }
        this.f22802d = true;
        Iterator<InterfaceC7287k> it = this.f22799a.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.f22799a.clear();
    }

    @Override // p354t6.InterfaceC7289m
    /* renamed from: d */
    public void mo24450d(InterfaceC7287k task) {
        CountDownLatch countDownLatch = this.f22800b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    /* renamed from: k */
    public void m24453k(a callback) {
        this.f22801c = callback;
    }

    /* renamed from: a */
    public static /* synthetic */ void m24444a(C7280d c7280d) throws InterruptedException {
        c7280d.getClass();
        try {
            c7280d.f22800b.await();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (c7280d.f22802d) {
            c7280d.m24447i();
        } else {
            c7280d.m24452j();
        }
    }

    /* renamed from: i */
    private void m24447i() {
        C7290n.m24471f().m24478h(hashCode() + "");
        this.f22803e.post(new Runnable() { // from class: t6.a
            @Override // java.lang.Runnable
            public final void run() {
                C7280d.m24446g(this.f22796a);
            }
        });
    }

    /* renamed from: h */
    public void m24451h(Class<? extends InterfaceC7287k> taskClazz, Object... params) {
        InterfaceC7287k interfaceC7287kM24475c = C7290n.m24471f().m24475c(taskClazz, this, params);
        if (interfaceC7287kM24475c != null) {
            this.f22799a.add(interfaceC7287kM24475c);
        }
    }

    /* renamed from: j */
    public final void m24452j() {
        C7290n.m24471f().m24478h(hashCode() + "");
        this.f22803e.post(new Runnable() { // from class: t6.b
            @Override // java.lang.Runnable
            public final void run() {
                C7280d.m24445f(this.f22797a);
            }
        });
    }
}
