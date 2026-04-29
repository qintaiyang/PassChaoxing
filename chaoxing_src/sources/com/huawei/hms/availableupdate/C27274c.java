package com.huawei.hms.availableupdate;

import android.app.Activity;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.availableupdate.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27274c {

    /* renamed from: b */
    public static final C27274c f102720b = new C27274c();

    /* renamed from: a */
    private WeakReference<Activity> f102721a;

    /* renamed from: a */
    public boolean m109626a(Activity activity) {
        HMSLog.m112536i("UpdateAdapterMgr", "onActivityCreate");
        Activity activityM109625a = m109625a();
        if (activityM109625a == null || activityM109625a.isFinishing()) {
            this.f102721a = new WeakReference<>(activity);
            return true;
        }
        activity.finish();
        HMSLog.m112536i("UpdateAdapterMgr", "finish one");
        return false;
    }

    /* renamed from: b */
    public void m109627b(Activity activity) {
        HMSLog.m112536i("UpdateAdapterMgr", "onActivityDestroy");
        Activity activityM109625a = m109625a();
        if (activity == null || !activity.equals(activityM109625a)) {
            return;
        }
        HMSLog.m112536i("UpdateAdapterMgr", "reset");
        this.f102721a = null;
    }

    /* renamed from: a */
    private Activity m109625a() {
        WeakReference<Activity> weakReference = this.f102721a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
