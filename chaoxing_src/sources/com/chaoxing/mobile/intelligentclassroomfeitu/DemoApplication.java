package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.Context;
import android.content.res.Configuration;
import android.os.StrictMode;
import android.util.Log;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DemoApplication extends MultiDexApplication {

    /* renamed from: a */
    public static final String f57830a = "DemoApplication";

    /* renamed from: b */
    public static DemoApplication f57831b;

    /* renamed from: a */
    public static DemoApplication m62543a() {
        return f57831b;
    }

    /* renamed from: b */
    public final void m62544b() {
        StringBuilder sb2 = new StringBuilder();
        String str = f57830a;
        sb2.append(str);
        sb2.append(" initTffSdk() enter");
        Log.e("test_sdk", sb2.toString());
        C41515b.m167933g().m167976n(getApplicationContext());
        C41515b.m167933g().m167955V(getApplicationContext());
        Log.e("test_sdk", str + " initTffSdk() exit");
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(base);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f57831b = this;
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());
        builder.detectFileUriExposure();
        m62544b();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        Log.e("test_sdk", f57830a + " onTerminate() enter");
    }
}
