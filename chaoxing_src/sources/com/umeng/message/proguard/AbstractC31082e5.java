package com.umeng.message.proguard;

import android.app.Activity;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.baidu.mapapi.UIMsg;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.e5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31082e5 {

    /* renamed from: a */
    public static long f119876a;

    /* renamed from: b */
    public static WeakReference f119877b;

    /* renamed from: c */
    public static WeakReference f119878c;

    /* renamed from: d */
    public static final CallableC31072d6 f119879d = new CallableC31072d6();

    /* renamed from: e */
    public static final C31084e7 f119880e = new C31084e7();

    /* renamed from: f */
    public static volatile ScheduledFuture f119881f;

    /* renamed from: a */
    public static void m126711a(Activity activity, C31086e9 c31086e9, long j11, C31151k8 c31151k8) {
        C31089f1 c31089f1;
        if (activity != null) {
            C31119h9 c31119h9 = c31086e9.f119884a;
            if (AbstractC31231s0.m126815a(activity)) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner: activity window not match skipped."));
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, UIMsg.m_AppUI.V_WM_PERMCHECK));
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - f119876a;
            if (jElapsedRealtime < 1000) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("skipped floating banner show interval:", Long.valueOf(jElapsedRealtime)));
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2007));
                return;
            }
            f119876a = SystemClock.elapsedRealtime();
            m126708a();
            C31084e7 c31084e7 = f119880e;
            WeakReference weakReference = c31084e7.f119883a;
            if ((weakReference == null || (c31089f1 = (C31089f1) weakReference.get()) == null) ? false : c31089f1.f119895c.isShown()) {
                m126709a(2052);
                c31084e7.m126715a(activity);
            }
            C31089f1 c31089f12 = new C31089f1(activity, c31086e9);
            f119878c = new WeakReference(c31151k8);
            f119877b = new WeakReference(activity);
            C31085e8 c31085e8 = new C31085e8();
            C31075d9 c31075d9 = new C31075d9(j11, c31089f12, c31119h9, c31151k8, c31085e8);
            ViewOnClickListenerC31077e0 viewOnClickListenerC31077e0 = new ViewOnClickListenerC31077e0(c31151k8);
            c31089f12.f119895c.setDismissListener(viewOnClickListenerC31077e0);
            c31089f12.f119894b.setOnClickListener(viewOnClickListenerC31077e0);
            c31089f12.f119895c.setOnClickListener(new ViewOnClickListenerC31079e2(c31119h9, c31075d9, c31151k8));
            c31089f12.f119895c.setOnStatusListener(c31075d9);
            c31089f12.f119896d = new ViewOnClickListenerC31080e3(c31151k8);
            try {
                if (activity.isFinishing()) {
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("Activity is finishing or does not have valid window token. Cannot show"));
                    return;
                }
                WindowManager.LayoutParams layoutParamsM126714a = C31084e7.m126714a(activity, c31089f12);
                WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                C31154l0 c31154l0 = c31089f12.f119895c;
                if (c31154l0.getParent() != null) {
                    ((ViewGroup) c31154l0.getParent()).removeView(c31154l0);
                }
                windowManager.addView(c31154l0, layoutParamsM126714a);
                if (c31086e9.f119884a.f119945b.optInt("f_close", 0) == 1) {
                    C31154l0 c31154l02 = c31089f12.f119895c;
                    c31154l02.setOnTouchListener(new ViewOnTouchListenerC31229r9(c31154l02, new ViewOnClickListenerC31083e6(c31089f12)));
                }
                c31084e7.f119883a = new WeakReference(c31089f12);
                C31063c8.f119840g.m126696b().f119839a.add(c31085e8);
                AbstractC31066d0.m126697a(c31089f12.f119895c);
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("show failed:", th2.getMessage()));
            }
        }
    }

    /* renamed from: b */
    public static void m126713b(Activity activity, C31086e9 c31086e9, long j11, C31151k8 c31151k8) {
        if (C31118h8.m126746b().m126748a(activity.getClass())) {
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = c31086e9.f119884a;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2006));
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("current activity not allow show ad:", activity.getClass().getName()));
            return;
        }
        activity.getWindow().getDecorView().post(new RunnableC31081e4(activity, c31086e9, j11, c31151k8));
    }

    /* renamed from: a */
    public static void m126712a(C31086e9 c31086e9, long j11, C31151k8 c31151k8) {
        C31063c8 c31063c8 = C31063c8.f119840g;
        if (!c31063c8.f119842b) {
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = c31086e9.f119884a;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2003));
            return;
        }
        Activity activityM126695a = c31063c8.m126695a();
        if (activityM126695a != null && !activityM126695a.isFinishing()) {
            m126713b(activityM126695a, c31086e9, j11, c31151k8);
            return;
        }
        C31132j0 c31132j0M126755a2 = C31132j0.m126755a();
        C31119h9 c31119h92 = c31086e9.f119884a;
        c31132j0M126755a2.getClass();
        AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h92, 2005));
    }

    /* renamed from: a */
    public static void m126709a(int i11) {
        WeakReference weakReference = f119880e.f119883a;
        C31089f1 c31089f1 = weakReference == null ? null : (C31089f1) weakReference.get();
        if (c31089f1 != null) {
            AbstractC31213q4 onStatusListener = c31089f1.f119895c.getOnStatusListener();
            C31119h9 c31119h9 = c31089f1.f119893a.f119884a;
            if (onStatusListener != null) {
                try {
                    c31119h9.f119945b.put("exposed_duration", onStatusListener.m126796a());
                    C31132j0.m126755a().getClass();
                    AbstractC31172m7.m126776b(new RunnableC31126i5(c31119h9, i11));
                } catch (Throwable th2) {
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
                }
            }
        }
    }

    /* renamed from: a */
    public static void m126710a(Activity activity) {
        C31089f1 c31089f1;
        try {
            C31084e7 c31084e7 = f119880e;
            WeakReference weakReference = c31084e7.f119883a;
            if ((weakReference == null || (c31089f1 = (C31089f1) weakReference.get()) == null) ? false : c31089f1.f119895c.isShown()) {
                m126709a(2053);
                c31084e7.m126715a(activity);
            }
            m126708a();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner dismiss err:" + th2.getMessage()));
        }
        f119877b = null;
    }

    /* renamed from: a */
    public static void m126708a() {
        ScheduledFuture scheduledFuture = f119881f;
        if (scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
            scheduledFuture.cancel(false);
        }
        f119881f = null;
    }
}
