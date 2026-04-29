package com.iflytek.cloud.msc.module;

import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.speech.UtilityConfig;
import m90.C37700a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z102z.C41834g;
import z102z.C41836i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z986z {

    /* renamed from: a */
    JSONObject f106045a = new JSONObject();

    /* renamed from: b */
    long f106046b = 0;

    /* renamed from: c */
    long f106047c = 0;

    /* renamed from: a */
    public void m113301a(C37700a c37700a) {
        this.f106047c = System.currentTimeMillis();
        this.f106046b = SystemClock.elapsedRealtime();
        m113300a("app_start", C41834g.m169186a(this.f106047c), false);
        String strM154840c = c37700a.m154840c(UtilityConfig.KEY_CALLER_APPID);
        if (!TextUtils.isEmpty(strM154840c)) {
            m113300a("app_caller_appid", strM154840c, false);
        }
        String strM154840c2 = C41836i.m169201d(null).m154840c("app.ver.code");
        if (TextUtils.isEmpty(strM154840c2)) {
            return;
        }
        m113300a("app_cver", strM154840c2, false);
    }

    /* renamed from: a */
    public synchronized void m113298a(String str) {
        m113299a(str, SystemClock.elapsedRealtime() - this.f106046b, false);
    }

    /* renamed from: a */
    public synchronized void m113299a(String str, long j11, boolean z11) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (!z11) {
                    this.f106045a.put(str, j11);
                } else {
                    JSONArray jSONArrayOptJSONArray = this.f106045a.optJSONArray(str);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                        this.f106045a.put(str, jSONArrayOptJSONArray);
                    }
                    jSONArrayOptJSONArray.put(j11);
                }
            } catch (JSONException e11) {
                DebugLog.LogE(e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m113300a(String str, String str2, boolean z11) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                if (!z11) {
                    this.f106045a.put(str, str2);
                } else {
                    JSONArray jSONArrayOptJSONArray = this.f106045a.optJSONArray(str);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                        this.f106045a.put(str, jSONArrayOptJSONArray);
                    }
                    jSONArrayOptJSONArray.put(str2);
                }
            } catch (JSONException e11) {
                DebugLog.LogE(e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized String m113297a() {
        return this.f106045a.toString();
    }
}
