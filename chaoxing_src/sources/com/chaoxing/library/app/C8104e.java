package com.chaoxing.library.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Service;
import android.content.Intent;
import androidx.annotation.MainThread;
import be.C2947a;
import de.C32522f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8104e {

    /* renamed from: i */
    public static final String f26337i = UUID.randomUUID().toString();

    /* renamed from: j */
    public static volatile C8104e f26338j;

    /* renamed from: a */
    public Application f26339a;

    /* renamed from: b */
    public C8105f f26340b;

    /* renamed from: d */
    public ProtectionModeWindow f26342d;

    /* renamed from: f */
    public InterfaceC8102c f26344f;

    /* renamed from: c */
    public InterfaceC8113n f26341c = new a();

    /* renamed from: e */
    public Set<Class<? extends Service>> f26343e = new HashSet();

    /* renamed from: g */
    public InterfaceC8103d f26345g = new b();

    /* renamed from: h */
    public InterfaceC8110k f26346h = new c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.e$a */
    public class a implements InterfaceC8113n {
        @Override // com.chaoxing.library.app.InterfaceC8113n
        /* renamed from: a */
        public int mo30992a() {
            return 0;
        }

        @Override // com.chaoxing.library.app.InterfaceC8113n
        /* renamed from: b */
        public boolean mo30993b() {
            return false;
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.e$b */
    public class b implements InterfaceC8103d {
        public b() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            C8104e.this.m30973f();
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            C8104e.this.m30973f();
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: c */
        public void mo4566c(Activity activity) {
            C8104e.this.m30973f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.e$c */
    public class c implements InterfaceC8110k {
        public c() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8110k
        /* renamed from: a */
        public void mo30994a() {
            C32522f.m132404k(C32522f.m132397d(), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.e$d */
    public class d implements InterfaceC33958d {
        public d() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (C8104e.this.f26344f != null) {
                C8104e.this.f26344f.mo30965a(C8104e.this.f26339a);
            }
        }
    }

    /* renamed from: f */
    public final synchronized void m30973f() {
        try {
            if (m30985s()) {
                ProtectionModeWindow protectionModeWindow = this.f26342d;
                if (protectionModeWindow != null) {
                    protectionModeWindow.m30963a();
                    this.f26342d = null;
                }
            } else if (!m30986t()) {
                ProtectionModeWindow protectionModeWindow2 = this.f26342d;
                if (protectionModeWindow2 != null) {
                    protectionModeWindow2.m30963a();
                    this.f26342d = null;
                }
            } else if (this.f26342d == null) {
                this.f26342d = new ProtectionModeWindow(m30979m());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public static C8104e m30969l() {
        return f26338j;
    }

    /* renamed from: y */
    public static C8104e m30970y(Application application) {
        if (f26338j == null) {
            synchronized (C8104e.class) {
                try {
                    if (f26338j == null) {
                        f26338j = new C8104e(application);
                    }
                } finally {
                }
            }
        }
        return f26338j;
    }

    /* renamed from: d */
    public void m30971d(InterfaceC8103d appFrontBackSwitchListener) {
        this.f26340b.m30997c(appFrontBackSwitchListener);
    }

    /* renamed from: e */
    public void m30972e(Class<? extends Service> serviceClazz) {
        this.f26343e.add(serviceClazz);
    }

    /* renamed from: g */
    public void m30974g(Activity activity) {
        Iterator<WeakReference<Activity>> it = this.f26340b.m31001g().iterator();
        while (it.hasNext()) {
            Activity activity2 = it.next().get();
            if (activity != activity2 && activity2 != null && activity.getClass() == activity2.getClass()) {
                activity2.finish();
            }
        }
    }

    /* renamed from: h */
    public void m30975h() {
        C33968n.m137221b(new d());
        m30991z();
        try {
            Iterator<ActivityManager.AppTask> it = ((ActivityManager) this.f26339a.getSystemService("activity")).getAppTasks().iterator();
            while (it.hasNext()) {
                it.next().finishAndRemoveTask();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: i */
    public Activity m30976i(Class<? extends Activity> activityClazz) {
        return this.f26340b.m30998d(activityClazz);
    }

    /* renamed from: j */
    public void m30977j(Class<? extends Activity> activityClass) {
        this.f26340b.m30999e(activityClass);
    }

    @MainThread
    /* renamed from: k */
    public void m30978k() {
        this.f26340b.m31000f();
    }

    /* renamed from: m */
    public Application m30979m() {
        return this.f26339a;
    }

    /* renamed from: n */
    public Activity m30980n() {
        return this.f26340b.m31002h();
    }

    @MainThread
    /* renamed from: o */
    public Activity m30981o(Activity activity) {
        return this.f26340b.m31003i(activity);
    }

    /* renamed from: p */
    public int m30982p() {
        InterfaceC8113n interfaceC8113n = this.f26341c;
        if (interfaceC8113n != null) {
            return interfaceC8113n.mo30992a();
        }
        return 0;
    }

    /* renamed from: q */
    public InterfaceC8113n m30983q() {
        return this.f26341c;
    }

    /* renamed from: r */
    public String m30984r() {
        return f26337i;
    }

    /* renamed from: s */
    public boolean m30985s() {
        return this.f26340b.m31004j();
    }

    /* renamed from: t */
    public boolean m30986t() {
        InterfaceC8113n interfaceC8113n = this.f26341c;
        if (interfaceC8113n != null) {
            return interfaceC8113n.mo30993b();
        }
        return false;
    }

    /* renamed from: u */
    public void m30987u() {
        C2947a.m4224h(f26337i, Boolean.class).postValue(Boolean.valueOf(m30986t()));
        m30973f();
    }

    /* renamed from: v */
    public void m30988v(InterfaceC8103d appFrontBackSwitchListener) {
        this.f26340b.m31005k(appFrontBackSwitchListener);
    }

    /* renamed from: w */
    public void m30989w(InterfaceC8102c callback) {
        this.f26344f = callback;
    }

    /* renamed from: x */
    public void m30990x(InterfaceC8113n protectionModeCallback) {
        this.f26341c = protectionModeCallback;
    }

    /* renamed from: z */
    public void m30991z() {
        Iterator<Class<? extends Service>> it = this.f26343e.iterator();
        while (it.hasNext()) {
            try {
                this.f26339a.stopService(new Intent(this.f26339a, it.next()));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public C8104e(Application application) {
        this.f26339a = application;
        C8105f c8105f = new C8105f();
        this.f26340b = c8105f;
        this.f26339a.registerActivityLifecycleCallbacks(c8105f);
        this.f26340b.m30997c(this.f26345g);
        C8111l.m31062a(this.f26346h);
    }
}
