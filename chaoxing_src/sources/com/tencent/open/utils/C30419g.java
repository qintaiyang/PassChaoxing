package com.tencent.open.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.open.log.SLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30419g {

    /* renamed from: a */
    private String f115802a;

    /* renamed from: b */
    private String f115803b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.utils.g$a */
    public static class a {

        /* renamed from: a */
        private static C30419g f115804a = new C30419g();
    }

    /* renamed from: a */
    public static C30419g m123206a() {
        return a.f115804a;
    }

    /* renamed from: b */
    public String m123210b(Context context) {
        return this.f115802a;
    }

    private C30419g() {
        this.f115802a = "";
        this.f115803b = "";
    }

    /* renamed from: a */
    public void m123207a(Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("device_info_file", 4);
        String str = this.f115803b;
        if (str == null || str.trim().isEmpty()) {
            this.f115803b = sharedPreferences.getString("build_model", "");
            SLog.m123118i("openSDK_LOG.DeviceInfoUtils", "init, model = " + this.f115803b);
        }
        String str2 = this.f115802a;
        if (str2 == null || str2.trim().isEmpty()) {
            this.f115802a = sharedPreferences.getString("build_device", "");
            SLog.m123118i("openSDK_LOG.DeviceInfoUtils", "init, device = " + this.f115802a);
        }
    }

    /* renamed from: b */
    public String m123209b() {
        return this.f115803b;
    }

    /* renamed from: c */
    public String m123211c() {
        return C30426n.m123320k(m123209b());
    }

    /* renamed from: a */
    public void m123208a(Context context, String str) {
        SLog.m123118i("openSDK_LOG.DeviceInfoUtils", "setBuildModel, model = " + str);
        if (str != null && !str.trim().isEmpty()) {
            String str2 = this.f115803b;
            if (str2 != null && str2.equals(str)) {
                SLog.m123118i("openSDK_LOG.DeviceInfoUtils", "setBuildModel, needn't update sp.");
                return;
            }
            this.f115803b = str;
            if (context != null) {
                context.getSharedPreferences("device_info_file", 4).edit().putString("build_model", this.f115803b).commit();
                SLog.m123118i("openSDK_LOG.DeviceInfoUtils", "setBuildModel, update sp.");
                return;
            }
            return;
        }
        this.f115803b = "";
        if (context != null) {
            context.getSharedPreferences("device_info_file", 4).edit().remove("build_model").commit();
        }
    }
}
