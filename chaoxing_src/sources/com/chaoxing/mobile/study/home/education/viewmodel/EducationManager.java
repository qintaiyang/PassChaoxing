package com.chaoxing.mobile.study.home.education.viewmodel;

import ae.C0133a;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.education.bean.Education;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import de.C32518b;
import ie.C33960f;
import ie.C33967m;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p890qm.C39301b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EducationManager implements LifecycleOwner {

    /* renamed from: e */
    public static final String f81616e = "sp_cx_main_education_cache";

    /* renamed from: f */
    public static final String f81617f = "education_";

    /* renamed from: g */
    public static volatile EducationManager f81618g;

    /* renamed from: a */
    public LifecycleRegistry f81619a = new LifecycleRegistry(this);

    /* renamed from: b */
    public Map<LifecycleOwner, InterfaceC22134a> f81620b = new LinkedHashMap();

    /* renamed from: c */
    public boolean f81621c;

    /* renamed from: d */
    public Education f81622d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.viewmodel.EducationManager$a */
    public interface InterfaceC22134a {
        /* renamed from: a */
        void m88156a();
    }

    /* renamed from: e */
    public void m88148e() {
        this.f81622d = null;
        this.f81621c = false;
    }

    /* renamed from: f */
    public static EducationManager m88146f() {
        if (f81618g == null) {
            synchronized (EducationManager.class) {
                try {
                    if (f81618g == null) {
                        f81618g = new EducationManager();
                    }
                } finally {
                }
            }
        }
        return f81618g;
    }

    /* renamed from: d */
    public void m88147d(final LifecycleOwner owner, InterfaceC22134a listener) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || this.f81620b.get(owner) == listener) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.home.education.viewmodel.EducationManager.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    Iterator it = EducationManager.this.f81620b.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((Map.Entry) it.next()).getKey() == owner) {
                            it.remove();
                            break;
                        }
                    }
                    source.getLifecycle().removeObserver(this);
                }
            }
        });
        this.f81620b.put(owner, listener);
    }

    /* renamed from: g */
    public Education m88149g() {
        return this.f81622d;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f81619a;
    }

    /* renamed from: j */
    public final void m88152j() {
        for (InterfaceC22134a interfaceC22134a : this.f81620b.values()) {
            if (interfaceC22134a != null) {
                interfaceC22134a.m88156a();
            }
        }
    }

    /* renamed from: k */
    public void m88153k() {
        this.f81619a.markState(Lifecycle.State.DESTROYED);
        this.f81620b.clear();
        m88148e();
        f81618g = null;
    }

    /* renamed from: l */
    public void m88154l(final Education education) {
        this.f81622d = education;
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.study.home.education.viewmodel.a
            @Override // ie.InterfaceC33958d
            public final void run() {
                EducationManager.m88144b(education);
            }
        });
        m88152j();
    }

    private EducationManager() {
        this.f81619a.markState(Lifecycle.State.RESUMED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m88143a(EducationManager educationManager, C32518b c32518b) {
        T t11;
        educationManager.getClass();
        if (!c32518b.m132375f() && c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            educationManager.m88154l((Education) ((DataModel) c32518b.f125855c).getData());
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m88144b(Education education) {
        String strM107913D;
        if (!AccountManager.m97946E().m98012c0()) {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            Account accountM97969F = AccountManager.m97946E().m97969F();
            if (education == null) {
                strM107913D = "";
            } else {
                strM107913D = C0133a.m639d().m107913D(education);
            }
            C33967m.m137187A(applicationM30979m, f81616e, f81617f + accountM97969F.getPuid(), strM107913D);
        }
    }

    /* renamed from: h */
    public final void m88150h() {
        if (!AccountManager.m97946E().m98012c0() && !this.f81621c) {
            C39301b.m160003a().m160004b(AccountManager.m97946E().m97969F().getPuid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.education.viewmodel.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EducationManager.m88143a(this.f81628a, (C32518b) obj);
                }
            });
            this.f81621c = true;
        }
    }

    /* renamed from: i */
    public final void m88151i() {
        try {
            String strM137208o = C33967m.m137208o(C8104e.m30969l().m30979m(), f81616e, f81617f + AccountManager.m97946E().m97969F().getPuid(), "");
            if (C33960f.m137137m(strM137208o)) {
                this.f81622d = (Education) C0133a.m639d().m107935r(strM137208o, Education.class);
            } else {
                this.f81622d = null;
            }
            m88152j();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: m */
    public void m88155m() {
        m88151i();
        m88150h();
    }
}
