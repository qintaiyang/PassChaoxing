package com.umeng.commonsdk.service;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMGlobalContext {
    private static final String TAG = "UMGlobalContext";
    private String mAppVersion;
    private String mAppkey;
    private Context mApplicationContext;
    private String mChannel;
    private String mProcessName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.service.UMGlobalContext$a */
    public static class C30920a {

        /* renamed from: a */
        private static final UMGlobalContext f119123a = new UMGlobalContext();

        private C30920a() {
        }
    }

    public static Context getAppContext(Context context) {
        if (C30920a.f119123a.mApplicationContext == null && context != null) {
            C30920a.f119123a.mApplicationContext = context.getApplicationContext();
        }
        return C30920a.f119123a.mApplicationContext;
    }

    private UMGlobalContext() {
        this.mProcessName = "";
    }

    public String getAppVersion() {
        if (TextUtils.isEmpty(this.mAppVersion)) {
            this.mAppVersion = UMUtils.getAppVersionName(this.mApplicationContext);
        }
        return this.mAppVersion;
    }

    public String getAppkey() {
        if (TextUtils.isEmpty(this.mAppkey)) {
            this.mAppkey = UMConfigure.sAppkey;
        }
        return this.mAppkey;
    }

    public String getChannel() {
        if (TextUtils.isEmpty(this.mChannel)) {
            this.mChannel = UMConfigure.sChannel;
        }
        return this.mChannel;
    }

    public String getProcessName(Context context) {
        if (TextUtils.isEmpty(this.mProcessName)) {
            if (context != null) {
                Context context2 = C30920a.f119123a.mApplicationContext;
                if (context2 != null) {
                    this.mProcessName = UMFrUtils.getCurrentProcessName(context2);
                } else {
                    this.mProcessName = UMFrUtils.getCurrentProcessName(context);
                }
            } else {
                this.mProcessName = UMFrUtils.getCurrentProcessName(C30920a.f119123a.mApplicationContext);
            }
        }
        return this.mProcessName;
    }

    public static UMGlobalContext getInstance(Context context) {
        if (C30920a.f119123a.mApplicationContext == null && context != null) {
            C30920a.f119123a.mApplicationContext = context;
        }
        return C30920a.f119123a;
    }

    public boolean isMainProcess(Context context) {
        return UMUtils.isMainProgress(context);
    }

    public String toString() {
        if (C30920a.f119123a.mApplicationContext != null) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append("appkey:" + this.mAppkey + ",");
            sb2.append("channel:" + this.mChannel + ",");
            sb2.append("procName:" + this.mProcessName + "]");
            return sb2.toString();
        }
        return "uninitialized.";
    }

    public static Context getAppContext() {
        return C30920a.f119123a.mApplicationContext;
    }
}
