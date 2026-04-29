package com.umeng.analytics.vshelper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C30847q;
import com.umeng.analytics.pro.InterfaceC30788cd;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.vshelper.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30868b implements InterfaceC30788cd {

    /* renamed from: a */
    private static final String f118743a = "RealTimeDebugSwitch";

    /* renamed from: b */
    private static volatile int f118744b;

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: a */
    public void mo125406a() {
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: b */
    public void mo125409b() {
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: c */
    public void mo125412c() {
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: d */
    public void mo125414d(Activity activity) {
        f118744b--;
    }

    /* renamed from: d */
    public static boolean m125844d() {
        return f118744b > 0;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: a */
    public void mo125407a(Activity activity) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: b */
    public void mo125410b(Activity activity) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: c */
    public void mo125413c(Activity activity) {
        f118744b++;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: a */
    public void mo125408a(Activity activity, Bundle bundle) {
        long jLongValue;
        if (f118744b == 0) {
            Intent intent = activity.getIntent();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    String scheme = data.getScheme();
                    if (scheme != null && scheme.startsWith("um.")) {
                        String queryParameter = data.getQueryParameter("debugkey");
                        String queryParameter2 = data.getQueryParameter(AnalyticsConfig.DEBUG_MODE_PERIOD);
                        if (TextUtils.isEmpty(queryParameter)) {
                            return;
                        }
                        if (TextUtils.isEmpty(queryParameter2)) {
                            jLongValue = 0;
                        } else {
                            try {
                                jLongValue = Long.valueOf(queryParameter2).longValue();
                            } catch (Throwable unused) {
                            }
                        }
                        HashMap map = new HashMap();
                        map.put("debugkey", queryParameter);
                        if (jLongValue < 0) {
                            if (AnalyticsConfig.isRealTimeDebugMode()) {
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> call turnOffRealTimeDebug because sendaging < 0");
                                AnalyticsConfig.turnOffRealTimeDebug();
                                Context applicationContext = activity.getApplicationContext();
                                UMWorkDispatch.sendEvent(applicationContext, C30847q.a.f118624G, CoreProtocol.getInstance(applicationContext), null);
                                return;
                            }
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> Not currently in RealTimeDebug mode and doing nothing.");
                            return;
                        }
                        if (jLongValue > 0) {
                            AnalyticsConfig.turnOnRealTimeDebug(map);
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(AnalyticsConfig.RTD_START_TIME, System.currentTimeMillis());
                                if (jLongValue < 60) {
                                    jLongValue = 60;
                                }
                                if (jLongValue > 240) {
                                    jLongValue = 240;
                                }
                                jSONObject.put("period", jLongValue);
                                jSONObject.put("debugkey", queryParameter);
                            } catch (Throwable unused2) {
                            }
                            Context applicationContext2 = activity.getApplicationContext();
                            UMWorkDispatch.sendEvent(applicationContext2, C30847q.a.f118623F, CoreProtocol.getInstance(applicationContext2), jSONObject);
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> turnOnRealTimeDebug[persistent] dk: " + queryParameter + "; period: " + jLongValue);
                            return;
                        }
                        AnalyticsConfig.turnOnRealTimeDebug(map);
                        Context applicationContext3 = activity.getApplicationContext();
                        UMWorkDispatch.sendEvent(applicationContext3, C30847q.a.f118624G, CoreProtocol.getInstance(applicationContext3), null);
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> turnOnRealTimeDebug[non-persistent] dk: " + queryParameter);
                        return;
                    }
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> scheme: " + scheme);
                    return;
                }
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> uri: " + data);
                return;
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> intent: " + intent);
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: b */
    public void mo125411b(Activity activity, Bundle bundle) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC30788cd
    /* renamed from: e */
    public void mo125415e(Activity activity) {
    }
}
