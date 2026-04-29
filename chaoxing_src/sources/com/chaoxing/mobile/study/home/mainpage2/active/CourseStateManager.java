package com.chaoxing.mobile.study.home.mainpage2.active;

import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.resource.C21097f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p514df.C32562m;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CourseStateManager {

    /* renamed from: c */
    public static volatile CourseStateManager f82554c;

    /* renamed from: a */
    public List<String> f82555a = new ArrayList();

    /* renamed from: b */
    public List<InterfaceC22396c> f82556b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager$a */
    public class C22394a implements InterfaceC40499d<List<String>> {
        public C22394a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> courseList) {
            CourseStateManager.this.f82555a.clear();
            CourseStateManager.this.f82555a.addAll(courseList);
            CourseStateManager.this.m89272f();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager$b */
    public class C22395b implements InterfaceC40498c<List<String>> {
        public C22395b() {
        }

        /* renamed from: a */
        public List<String> m89278a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM83295r = C21097f.m83252H().m83295r(C8104e.m30969l().m30979m());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM83295r;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM89278a = m89278a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM89278a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager$c */
    public interface InterfaceC22396c {
        /* renamed from: a */
        void mo89279a(List<String> courseList);
    }

    /* renamed from: d */
    public static CourseStateManager m89269d() {
        if (f82554c == null) {
            synchronized (CourseStateManager.class) {
                try {
                    if (f82554c == null) {
                        f82554c = new CourseStateManager();
                    }
                } finally {
                }
            }
        }
        return f82554c;
    }

    /* renamed from: c */
    public void m89270c(LifecycleOwner owner, final InterfaceC22396c onCourseChangeListener) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager.3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    CourseStateManager.this.m89275i(onCourseChangeListener);
                }
            }
        });
        this.f82556b.add(onCourseChangeListener);
    }

    /* renamed from: e */
    public List<String> m89271e() {
        return new ArrayList(this.f82555a);
    }

    /* renamed from: f */
    public final void m89272f() {
        for (InterfaceC22396c interfaceC22396c : this.f82556b) {
            if (interfaceC22396c != null) {
                interfaceC22396c.mo89279a(new ArrayList(this.f82555a));
            }
        }
    }

    /* renamed from: i */
    public void m89275i(InterfaceC22396c onCourseChangeListener) {
        Iterator<InterfaceC22396c> it = this.f82556b.iterator();
        while (it.hasNext()) {
            if (it.next() == onCourseChangeListener) {
                it.remove();
            }
        }
    }

    /* renamed from: g */
    public final void m89273g() {
        C40496a.m164886b().mo31222a(new C22395b()).mo31205b(new C22394a());
    }

    /* renamed from: h */
    public void m89274h() {
        EventBus.getDefault().unregister(this);
        this.f82555a.clear();
        f82554c = null;
    }

    /* renamed from: j */
    public void m89276j() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        m89273g();
    }

    @Subscribe
    public void onReceiveCourseEvent(C32562m event) {
        m89273g();
    }
}
