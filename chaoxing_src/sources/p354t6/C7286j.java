package p354t6;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7286j implements InterfaceC7289m {

    /* renamed from: b */
    public InterfaceC7281e f22814b;

    /* renamed from: c */
    public a f22815c;

    /* renamed from: d */
    public volatile boolean f22816d;

    /* renamed from: a */
    public final List<InterfaceC7281e> f22813a = new ArrayList();

    /* renamed from: e */
    public final Handler f22817e = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t6.j$a */
    public interface a {
        /* renamed from: a */
        Object m24468a(InterfaceC7287k task);

        /* renamed from: b */
        void m24469b(InterfaceC7287k task);

        void onCancel();
    }

    @Override // p354t6.InterfaceC7287k
    public InterfaceC7289m getParent() {
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m24461a(C7286j c7286j, InterfaceC7287k interfaceC7287k) {
        a aVar = c7286j.f22815c;
        if (aVar != null) {
            aVar.m24469b(interfaceC7287k);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m24462f(C7286j c7286j) {
        a aVar = c7286j.f22815c;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    @Override // p354t6.InterfaceC7287k
    /* renamed from: c */
    public void mo24449c(Object params) {
        if (this.f22813a.isEmpty()) {
            m24466j(this.f22814b);
            return;
        }
        Object objM24464h = m24464h(params, this.f22814b);
        InterfaceC7281e interfaceC7281eRemove = this.f22813a.remove(0);
        if (!interfaceC7281eRemove.m24455e(objM24464h)) {
            m24466j(this.f22814b);
        } else {
            interfaceC7281eRemove.mo24449c(objM24464h);
            this.f22814b = interfaceC7281eRemove;
        }
    }

    @Override // p354t6.InterfaceC7287k
    public void cancel() {
        if (this.f22816d) {
            return;
        }
        this.f22816d = true;
        InterfaceC7281e interfaceC7281e = this.f22814b;
        if (interfaceC7281e != null) {
            interfaceC7281e.cancel();
        }
        this.f22813a.clear();
    }

    /* renamed from: h */
    public final Object m24464h(Object params, InterfaceC7281e task) {
        a aVar = this.f22815c;
        Object objM24468a = aVar != null ? aVar.m24468a(task) : null;
        return objM24468a == null ? params : objM24468a;
    }

    /* renamed from: k */
    public void m24467k(a callback) {
        this.f22815c = callback;
    }

    @Override // p354t6.InterfaceC7289m
    /* renamed from: b */
    public void mo24448b(InterfaceC7287k task, Object data) {
        mo24449c(data);
    }

    @Override // p354t6.InterfaceC7289m
    /* renamed from: d */
    public void mo24450d(InterfaceC7287k task) {
        m24465i();
    }

    /* renamed from: g */
    public void m24463g(Class<? extends InterfaceC7281e> taskClazz, Object... params) {
        InterfaceC7287k interfaceC7287kM24475c = C7290n.m24471f().m24475c(taskClazz, this, params);
        if (interfaceC7287kM24475c instanceof InterfaceC7281e) {
            this.f22813a.add((InterfaceC7281e) interfaceC7287kM24475c);
        }
    }

    /* renamed from: i */
    public void m24465i() {
        C7290n.m24471f().m24478h(hashCode() + "");
        this.f22817e.post(new Runnable() { // from class: t6.i
            @Override // java.lang.Runnable
            public final void run() {
                C7286j.m24462f(this.f22812a);
            }
        });
    }

    /* renamed from: j */
    public void m24466j(final InterfaceC7287k task) {
        C7290n.m24471f().m24478h(hashCode() + "");
        this.f22817e.post(new Runnable() { // from class: t6.h
            @Override // java.lang.Runnable
            public final void run() {
                C7286j.m24461a(this.f22810a, task);
            }
        });
    }
}
