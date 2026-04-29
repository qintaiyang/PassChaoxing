package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.availableupdate.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27273b {

    /* renamed from: b */
    public static final C27273b f102717b = new C27273b();

    /* renamed from: c */
    private static final Object f102718c = new Object();

    /* renamed from: a */
    private final List<Activity> f102719a = new ArrayList(1);

    /* renamed from: a */
    public void m109623a(Activity activity) {
        synchronized (f102718c) {
            try {
                for (Activity activity2 : this.f102719a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f102719a.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m109624b(Activity activity) {
        synchronized (f102718c) {
            this.f102719a.remove(activity);
        }
    }
}
