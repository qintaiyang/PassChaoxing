package com.chaoxing.fanya;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.view.PPTActiveFloatWindow;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.fanzhou.util.C26117w;
import ga.C33328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PPTActiveController implements LifecycleOwner {

    /* renamed from: g */
    public static volatile PPTActiveController f21803g;

    /* renamed from: a */
    public PPTActiveFloatWindow f21804a;

    /* renamed from: b */
    public String f21805b = null;

    /* renamed from: c */
    public int f21806c = 0;

    /* renamed from: d */
    public LifecycleRegistry f21807d = new LifecycleRegistry(this);

    /* renamed from: e */
    public InterfaceC8103d f21808e = new C6926c();

    /* renamed from: f */
    public InterfaceC24745b f21809f = new C6927d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.PPTActiveController$a */
    public class C6924a extends C24062c0 {
        public C6924a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            ClassCastScreenManager.m101093h().m101125e();
            PPTActiveController.this.m25586d();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.PPTActiveController$b */
    public class C6925b implements PPTActiveFloatWindow.InterfaceC7394c {
        public C6925b() {
        }

        @Override // com.chaoxing.fanya.aphone.view.PPTActiveFloatWindow.InterfaceC7394c
        public void onClick() {
            if (C26117w.m106867s(PPTActiveController.this.f21805b)) {
                return;
            }
            PPTActiveController.this.m25588g();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.PPTActiveController$c */
    public class C6926c extends C8115p {
        public C6926c() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (PPTActiveController.this.f21804a != null) {
                PPTActiveController.this.f21804a.m27448k();
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (PPTActiveController.this.f21804a != null) {
                PPTActiveController.this.f21804a.m27442e();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.PPTActiveController$d */
    public class C6927d implements InterfaceC24745b {
        public C6927d() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            if (state == 0) {
                PPTActiveController.this.m25586d();
            }
        }
    }

    /* renamed from: d */
    public synchronized void m25586d() {
        try {
            this.f21807d.markState(Lifecycle.State.DESTROYED);
            PPTActiveFloatWindow pPTActiveFloatWindow = this.f21804a;
            if (pPTActiveFloatWindow != null) {
                pPTActiveFloatWindow.m27446i();
                this.f21804a = null;
                C8104e.m30969l().m30988v(this.f21808e);
            }
            ClassCastScreenManager.m101093h().m101118W(this.f21809f);
            synchronized (PPTActiveController.class) {
                f21803g = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public synchronized void m25589h() {
        try {
            try {
                if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                    if (C33328b.m135101a(C8104e.m30969l().m30979m())) {
                        PPTActiveFloatWindow pPTActiveFloatWindow = this.f21804a;
                        if (pPTActiveFloatWindow == null || !pPTActiveFloatWindow.m27445h()) {
                            m25590i("https://x.chaoxing.com/screenApp", null, C8207R.drawable.ic_web_float_sceen_on, 1);
                        }
                    } else {
                        C6518a.m23606k(C8104e.m30969l().m30979m(), C8104e.m30969l().m30979m().getResources().getString(C8207R.string.public_permission_tip_allow_system_alert_window)).m23623s();
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: i */
    public synchronized void m25590i(String url, String logoUrl, int logoResource, int enabled) {
        try {
            this.f21806c = enabled;
            this.f21805b = url;
            C8104e.m30969l().m30971d(this.f21808e);
            if (this.f21804a == null) {
                PPTActiveFloatWindow pPTActiveFloatWindow = new PPTActiveFloatWindow(C8104e.m30969l().m30979m());
                this.f21804a = pPTActiveFloatWindow;
                pPTActiveFloatWindow.setup(true);
            }
            this.f21804a.m27449l(logoUrl, logoResource);
            this.f21804a.m27447j();
            this.f21804a.setOnClickListener(new C6925b());
            m25591j();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public static PPTActiveController m25585e() {
        if (f21803g == null) {
            synchronized (PPTActiveController.class) {
                try {
                    if (f21803g == null) {
                        f21803g = new PPTActiveController();
                    }
                } finally {
                }
            }
        }
        return f21803g;
    }

    /* renamed from: f */
    public boolean m25587f() {
        PPTActiveFloatWindow pPTActiveFloatWindow = this.f21804a;
        return pPTActiveFloatWindow != null && pPTActiveFloatWindow.m27445h();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f21807d;
    }

    /* renamed from: j */
    public final void m25591j() {
        if (this.f21804a == null) {
            return;
        }
        if (!C33328b.m135101a(C8104e.m30969l().m30979m())) {
            C6518a.m23606k(C8104e.m30969l().m30979m(), C8104e.m30969l().m30979m().getResources().getString(C8207R.string.public_permission_tip_allow_system_alert_window)).m23623s();
        } else if (ClassCastScreenManager.m101093h().m101129m() != 1) {
            m25586d();
        } else {
            if (this.f21804a.m27445h()) {
                return;
            }
            this.f21804a.m27448k();
        }
    }

    public PPTActiveController() {
        this.f21807d.markState(Lifecycle.State.CREATED);
        AccountManager.m97946E().m98021l(new LifecycleOwner() { // from class: ob.b
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.f140739a.getLifecycle();
            }
        }, new C6924a());
        ClassCastScreenManager.m101093h().m101123c(new LifecycleOwner() { // from class: ob.b
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.f140739a.getLifecycle();
            }
        }, this.f21809f);
    }

    /* renamed from: g */
    public final void m25588g() {
        C22674c.m90872c(C8104e.m30969l().m30979m(), null, this.f21805b);
    }
}
