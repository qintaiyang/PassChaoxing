package com.alibaba.sdk.android.utils;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.utils.crashdefend.C4420b;
import com.alibaba.sdk.android.utils.crashdefend.C4421c;
import com.alibaba.sdk.android.utils.crashdefend.SDKMessageCallback;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AlicloudTrackerManager {

    /* renamed from: a */
    private static AlicloudTrackerManager f9464a;

    /* renamed from: a */
    private C4417a f9465a = new C4417a();

    /* renamed from: a */
    private C4420b f9466a;

    /* renamed from: b */
    private Map<String, AlicloudTracker> f9467b;

    public static synchronized AlicloudTrackerManager getInstance(Application application) {
        if (application == null) {
            return null;
        }
        try {
            if (f9464a == null) {
                f9464a = new AlicloudTrackerManager(application);
            }
            return f9464a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean registerCrashDefend(String str, String str2, int i11, int i12, SDKMessageCallback sDKMessageCallback) {
        if (this.f9466a == null) {
            return false;
        }
        C4421c c4421c = new C4421c();
        c4421c.f9488a = str;
        c4421c.f9491b = str2;
        c4421c.f9485a = i11;
        c4421c.f9489b = i12;
        return this.f9466a.m11777a(c4421c, sDKMessageCallback);
    }

    public void unregisterCrashDefend(String str, String str2) {
        this.f9466a.m11778b(str, str2);
    }

    private AlicloudTrackerManager(Application application) {
        this.f9466a = null;
        HashMap map = new HashMap(4);
        map.put("kVersion", "2.0.0");
        map.put("packageName", application.getPackageName());
        this.f9465a.m11761a(application, map);
        this.f9467b = new HashMap();
        this.f9466a = C4420b.m11765a(application, this.f9465a);
    }

    public AlicloudTracker getTracker(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = str + str2;
            if (this.f9467b.containsKey(str3)) {
                return this.f9467b.get(str3);
            }
            AlicloudTracker alicloudTracker = new AlicloudTracker(this.f9465a, str, str2);
            this.f9467b.put(str3, alicloudTracker);
            return alicloudTracker;
        }
        Log.e("AlicloudTrackerManager", "sdkId or sdkVersion is null");
        return null;
    }
}
