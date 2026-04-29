package com.huawei.hms.api;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class BindingFailedResolveMgr {

    /* renamed from: b */
    static final BindingFailedResolveMgr f102660b = new BindingFailedResolveMgr();

    /* renamed from: c */
    private static final Object f102661c = new Object();

    /* renamed from: a */
    List<Activity> f102662a = new ArrayList(1);

    /* renamed from: a */
    public void m109575a(Activity activity) {
        synchronized (f102661c) {
            try {
                for (Activity activity2 : this.f102662a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f102662a.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m109576b(Activity activity) {
        synchronized (f102661c) {
            this.f102662a.remove(activity);
        }
    }
}
