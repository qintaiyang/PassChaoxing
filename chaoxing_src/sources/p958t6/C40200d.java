package p958t6;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40200d implements InterfaceC40209m {

    /* renamed from: b */
    public CountDownLatch f146464b;

    /* renamed from: c */
    public a f146465c;

    /* renamed from: d */
    public volatile boolean f146466d;

    /* renamed from: a */
    public final List<InterfaceC40207k> f146463a = new ArrayList();

    /* renamed from: e */
    public final Handler f146467e = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t6.d$a */
    public interface a {
        /* renamed from: a */
        void mo4558a(List<InterfaceC40207k> taskList);

        void onCancel();
    }

    @Override // p958t6.InterfaceC40207k
    public InterfaceC40209m getParent() {
        return null;
    }

    /* renamed from: f */
    public static /* synthetic */ void m163346f(C40200d c40200d) {
        a aVar = c40200d.f146465c;
        if (aVar != null) {
            aVar.mo4558a(c40200d.f146463a);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m163347g(C40200d c40200d) {
        a aVar = c40200d.f146465c;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    @Override // p958t6.InterfaceC40209m
    /* renamed from: b */
    public void mo163349b(InterfaceC40207k task, Object data) {
        CountDownLatch countDownLatch = this.f146464b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // p958t6.InterfaceC40207k
    /* renamed from: c */
    public void mo163350c(Object params) {
        if (this.f146463a.isEmpty()) {
            return;
        }
        this.f146464b = new CountDownLatch(this.f146463a.size());
        new Thread(new Runnable() { // from class: t6.c
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                C40200d.m163345a(this.f146462a);
            }
        }).start();
        Iterator<InterfaceC40207k> it = this.f146463a.iterator();
        while (it.hasNext()) {
            it.next().mo163350c(params);
        }
    }

    @Override // p958t6.InterfaceC40207k
    public void cancel() {
        if (this.f146466d) {
            return;
        }
        this.f146466d = true;
        Iterator<InterfaceC40207k> it = this.f146463a.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.f146463a.clear();
    }

    @Override // p958t6.InterfaceC40209m
    /* renamed from: d */
    public void mo163351d(InterfaceC40207k task) {
        CountDownLatch countDownLatch = this.f146464b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    /* renamed from: k */
    public void m163354k(a callback) {
        this.f146465c = callback;
    }

    /* renamed from: a */
    public static /* synthetic */ void m163345a(C40200d c40200d) throws InterruptedException {
        c40200d.getClass();
        try {
            c40200d.f146464b.await();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (c40200d.f146466d) {
            c40200d.m163348i();
        } else {
            c40200d.m163353j();
        }
    }

    /* renamed from: i */
    private void m163348i() {
        C40210n.m163365f().m163372h(hashCode() + "");
        this.f146467e.post(new Runnable() { // from class: t6.a
            @Override // java.lang.Runnable
            public final void run() {
                C40200d.m163347g(this.f146460a);
            }
        });
    }

    /* renamed from: h */
    public void m163352h(Class<? extends InterfaceC40207k> taskClazz, Object... params) {
        InterfaceC40207k interfaceC40207kM163369c = C40210n.m163365f().m163369c(taskClazz, this, params);
        if (interfaceC40207kM163369c != null) {
            this.f146463a.add(interfaceC40207kM163369c);
        }
    }

    /* renamed from: j */
    public final void m163353j() {
        C40210n.m163365f().m163372h(hashCode() + "");
        this.f146467e.post(new Runnable() { // from class: t6.b
            @Override // java.lang.Runnable
            public final void run() {
                C40200d.m163346f(this.f146461a);
            }
        });
    }
}
