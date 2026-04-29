package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.availableupdate.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27272a {

    /* renamed from: c */
    public static final C27272a f102713c = new C27272a();

    /* renamed from: d */
    private static final Object f102714d = new Object();

    /* renamed from: a */
    private final AtomicBoolean f102715a = new AtomicBoolean(false);

    /* renamed from: b */
    private final List<Activity> f102716b = new ArrayList(1);

    /* renamed from: a */
    public void m109620a(Activity activity) {
        synchronized (f102714d) {
            try {
                for (Activity activity2 : this.f102716b) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f102716b.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m109622b(Activity activity) {
        synchronized (f102714d) {
            this.f102716b.remove(activity);
        }
    }

    /* renamed from: a */
    public void m109621a(boolean z11) {
        this.f102715a.set(z11);
    }

    /* renamed from: a */
    public AtomicBoolean m109619a() {
        return this.f102715a;
    }
}
