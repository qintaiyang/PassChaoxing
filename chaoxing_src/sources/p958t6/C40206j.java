package p958t6;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40206j implements InterfaceC40209m {

    /* renamed from: b */
    public InterfaceC40201e f146478b;

    /* renamed from: c */
    public a f146479c;

    /* renamed from: d */
    public volatile boolean f146480d;

    /* renamed from: a */
    public final List<InterfaceC40201e> f146477a = new ArrayList();

    /* renamed from: e */
    public final Handler f146481e = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t6.j$a */
    public interface a {
        /* renamed from: a */
        Object mo2885a(InterfaceC40207k task);

        /* renamed from: b */
        void mo2886b(InterfaceC40207k task);

        void onCancel();
    }

    @Override // p958t6.InterfaceC40207k
    public InterfaceC40209m getParent() {
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m163357a(C40206j c40206j, InterfaceC40207k interfaceC40207k) {
        a aVar = c40206j.f146479c;
        if (aVar != null) {
            aVar.mo2886b(interfaceC40207k);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m163358f(C40206j c40206j) {
        a aVar = c40206j.f146479c;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    @Override // p958t6.InterfaceC40207k
    /* renamed from: c */
    public void mo163350c(Object params) {
        if (this.f146477a.isEmpty()) {
            m163362j(this.f146478b);
            return;
        }
        Object objM163360h = m163360h(params, this.f146478b);
        InterfaceC40201e interfaceC40201eRemove = this.f146477a.remove(0);
        if (!interfaceC40201eRemove.mo131617e(objM163360h)) {
            m163362j(this.f146478b);
        } else {
            interfaceC40201eRemove.mo163350c(objM163360h);
            this.f146478b = interfaceC40201eRemove;
        }
    }

    @Override // p958t6.InterfaceC40207k
    public void cancel() {
        if (this.f146480d) {
            return;
        }
        this.f146480d = true;
        InterfaceC40201e interfaceC40201e = this.f146478b;
        if (interfaceC40201e != null) {
            interfaceC40201e.cancel();
        }
        this.f146477a.clear();
    }

    /* renamed from: h */
    public final Object m163360h(Object params, InterfaceC40201e task) {
        a aVar = this.f146479c;
        Object objMo2885a = aVar != null ? aVar.mo2885a(task) : null;
        return objMo2885a == null ? params : objMo2885a;
    }

    /* renamed from: k */
    public void m163363k(a callback) {
        this.f146479c = callback;
    }

    @Override // p958t6.InterfaceC40209m
    /* renamed from: b */
    public void mo163349b(InterfaceC40207k task, Object data) {
        mo163350c(data);
    }

    @Override // p958t6.InterfaceC40209m
    /* renamed from: d */
    public void mo163351d(InterfaceC40207k task) {
        m163361i();
    }

    /* renamed from: g */
    public void m163359g(Class<? extends InterfaceC40201e> taskClazz, Object... params) {
        InterfaceC40207k interfaceC40207kM163369c = C40210n.m163365f().m163369c(taskClazz, this, params);
        if (interfaceC40207kM163369c instanceof InterfaceC40201e) {
            this.f146477a.add((InterfaceC40201e) interfaceC40207kM163369c);
        }
    }

    /* renamed from: i */
    public void m163361i() {
        C40210n.m163365f().m163372h(hashCode() + "");
        this.f146481e.post(new Runnable() { // from class: t6.i
            @Override // java.lang.Runnable
            public final void run() {
                C40206j.m163358f(this.f146476a);
            }
        });
    }

    /* renamed from: j */
    public void m163362j(final InterfaceC40207k task) {
        C40210n.m163365f().m163372h(hashCode() + "");
        this.f146481e.post(new Runnable() { // from class: t6.h
            @Override // java.lang.Runnable
            public final void run() {
                C40206j.m163357a(this.f146474a, task);
            }
        });
    }
}
