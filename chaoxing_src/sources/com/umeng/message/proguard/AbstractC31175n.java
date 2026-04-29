package com.umeng.message.proguard;

import android.app.Activity;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31175n {

    /* renamed from: a */
    public static final C31230s f120087a = new C31230s();

    /* renamed from: b */
    public static WeakReference f120088b;

    /* renamed from: c */
    public static ScheduledFuture f120089c;

    /* renamed from: a */
    public static void m126785a(Activity activity) {
        try {
            ScheduledFuture scheduledFuture = f120089c;
            boolean zIsShown = false;
            if (scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
                scheduledFuture.cancel(false);
            }
            f120089c = null;
            C31230s c31230s = f120087a;
            if (activity != null && !activity.isFinishing()) {
                C30996a4 c30996a4 = c31230s.f120225a;
                if (c30996a4 != null) {
                    zIsShown = c30996a4.f119685b.isShown();
                }
                if (zIsShown) {
                    activity.runOnUiThread(new RunnableC31208q((WindowManager) activity.getSystemService("window"), c31230s.f120225a.f119685b));
                    c31230s.f120225a = null;
                }
            }
        } catch (Throwable unused) {
        }
        f120088b = null;
    }

    /* renamed from: a */
    public static void m126786a(Activity activity, C31252u c31252u, C31028b c31028b) {
        ScheduledFuture scheduledFuture = f120089c;
        if (scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
            scheduledFuture.cancel(false);
        }
        f120089c = null;
        f120088b = new WeakReference(activity);
        activity.runOnUiThread(new RunnableC31186o(activity, new C30996a4(activity, c31252u), c31028b));
        f120089c = AbstractC31173m8.m126782b(new RunnableC31164m(), C31087f.f119887e.f119891d.f120041a, TimeUnit.MILLISECONDS);
    }
}
