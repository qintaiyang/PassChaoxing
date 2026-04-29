package p006a5;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.MainThread;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p759m4.C37629b;
import p759m4.InterfaceC37630c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0092b {

    /* renamed from: c */
    public static volatile C0092b f288c;

    /* renamed from: a */
    public final Application f289a;

    /* renamed from: b */
    public final C37629b f290b;

    /* renamed from: f */
    public static C0092b m378f() {
        return f288c;
    }

    /* renamed from: l */
    public static C0092b m379l(Application application) {
        if (f288c == null) {
            synchronized (C0092b.class) {
                try {
                    if (f288c == null) {
                        f288c = new C0092b(application);
                    }
                } finally {
                }
            }
        }
        return f288c;
    }

    /* renamed from: a */
    public void m380a(InterfaceC37630c appFrontBackSwitchListener) {
        this.f290b.m154679b(appFrontBackSwitchListener);
    }

    /* renamed from: b */
    public void m381b(Activity activity) {
        Iterator<WeakReference<Activity>> it = this.f290b.m154683f().iterator();
        while (it.hasNext()) {
            Activity activity2 = it.next().get();
            if (activity != activity2 && activity2 != null && activity.getClass() == activity2.getClass()) {
                activity2.finish();
            }
        }
    }

    /* renamed from: c */
    public Activity m382c(Class<? extends Activity> activityClazz) {
        return this.f290b.m154680c(activityClazz);
    }

    /* renamed from: d */
    public void m383d(Class<? extends Activity> activityClass) {
        this.f290b.m154681d(activityClass);
    }

    @MainThread
    /* renamed from: e */
    public void m384e() {
        this.f290b.m154682e();
    }

    /* renamed from: g */
    public Application m385g() {
        return this.f289a;
    }

    /* renamed from: h */
    public Activity m386h() {
        return this.f290b.m154684g();
    }

    @MainThread
    /* renamed from: i */
    public Activity m387i(Activity activity) {
        return this.f290b.m154685h(activity);
    }

    /* renamed from: j */
    public boolean m388j() {
        return this.f290b.m154686i();
    }

    /* renamed from: k */
    public void m389k(InterfaceC37630c appFrontBackSwitchListener) {
        this.f290b.m154687j(appFrontBackSwitchListener);
    }

    public C0092b(Application application) {
        this.f289a = application;
        C37629b c37629b = new C37629b();
        this.f290b = c37629b;
        application.registerActivityLifecycleCallbacks(c37629b);
    }
}
