package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.custommapping.InnerCustomMappingManager;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.memleaksdk.MemLeakManager;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorConfigJava;
import com.efs.sdk.memleaksdk.monitor.UMonitorReporter;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25570a {
    /* renamed from: a */
    public static void m104444a(final Context context, final EfsReporter efsReporter) {
        if (context == null) {
            Log.e("JavaMonitorManager", "JavaMonitorManager init failed: context is null.");
            return;
        }
        try {
            if (MemLeakManager.getMemLeakConfigManager() == null || !MemLeakManager.getMemLeakConfigManager().enableTracer()) {
                return;
            }
            UMonitor.init((Application) context.getApplicationContext());
            UMonitor.initJavaMonitor(new UMonitorConfigJava.Builder().setHeapThreshold(0.8f).setEnableHprofDumpAnalysis(true).setReporter(new UMonitorReporter() { // from class: com.efs.sdk.memleaksdk.monitor.internal.a.1
                @Override // com.efs.sdk.memleaksdk.monitor.UMonitorReporter
                public void onJavaHeap(File file, JSONObject jSONObject) {
                    try {
                        EfsJSONLog efsJSONLog = new EfsJSONLog("memanalysisperf");
                        efsJSONLog.put("analysis_json", jSONObject);
                        efsJSONLog.put("diskInfo", C25658df.m104949b(context));
                        efsJSONLog.put("batteryInfo", C25658df.m104945a(context));
                        efsJSONLog.put("memInfo", C25658df.m104948b());
                        efsJSONLog.put("memoryInfo", C25658df.m104944a());
                        efsJSONLog.put("um_custom_info", MemLeakManager.getUMCustomInfo());
                        try {
                            String strOnGetCallbackInfo = MemLeakManager.getMemLeakClient().onGetCallbackInfo(UMCrash.KEY_CALLBACK_USER_STRING);
                            if (MemLeakManager.getMemLeakClient() != null && !TextUtils.isEmpty(strOnGetCallbackInfo)) {
                                efsJSONLog.put(UMCrash.KEY_CALLBACK_USER_STRING, strOnGetCallbackInfo);
                            }
                            String strOnGetCallbackInfo2 = MemLeakManager.getMemLeakClient().onGetCallbackInfo(UMCrash.KEY_CALLBACK_PAGE_ACTION);
                            if (MemLeakManager.getMemLeakClient() != null && !TextUtils.isEmpty(strOnGetCallbackInfo2)) {
                                efsJSONLog.put(UMCrash.KEY_CALLBACK_PAGE_ACTION, strOnGetCallbackInfo2);
                            }
                            String customMappingJsonStr = InnerCustomMappingManager.getCustomMappingJsonStr();
                            if (!TextUtils.isEmpty(customMappingJsonStr)) {
                                efsJSONLog.put(UMCrash.KEY_CALLBACK_CUSTOM_MAPPING, customMappingJsonStr);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        EfsReporter efsReporter2 = efsReporter;
                        if (efsReporter2 != null) {
                            efsReporter2.send(efsJSONLog);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }).build());
            UMonitor.startJavaMonitor(C23470c.f86893b);
        } catch (Throwable unused) {
        }
    }
}
