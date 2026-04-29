package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30787cc implements InterfaceC30786cb {

    /* renamed from: a */
    private static final String f118154a = "cache_domain";

    /* renamed from: b */
    private static volatile String f118155b = "";

    @Override // com.umeng.analytics.pro.InterfaceC30786cb
    /* renamed from: a */
    public void mo125399a() {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.cc$a */
    public static class a {

        /* renamed from: a */
        public static final C30787cc f118156a = new C30787cc();

        private a() {
        }
    }

    private C30787cc() {
        m125403d();
    }

    /* renamed from: b */
    public static C30787cc m125402b() {
        return a.f118156a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30786cb
    /* renamed from: a */
    public void mo125401a(Throwable th2) {
    }

    /* renamed from: c */
    public String m125405c() {
        return f118155b;
    }

    /* renamed from: d */
    private void m125403d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
        if (sharedPreferences != null) {
            f118155b = sharedPreferences.getString(f118154a, "");
        }
    }

    /* renamed from: e */
    private void m125404e() {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(f118154a, f118155b).commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30786cb
    /* renamed from: a */
    public void mo125400a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("Status") && jSONObject.getInt("Status") == 0 && jSONObject.has("Answer")) {
                String strOptString = jSONObject.optString("Answer");
                String strOptString2 = "";
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP)) {
                    strOptString2 = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
                }
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> domain下发结果：" + strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 对应domain下发请求ip：" + strOptString2);
                }
                f118155b = strOptString;
                m125404e();
            }
        } catch (Throwable unused) {
        }
    }
}
