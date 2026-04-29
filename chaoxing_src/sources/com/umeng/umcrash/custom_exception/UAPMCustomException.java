package com.umeng.umcrash.custom_exception;

import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.export.CrashApi;
import com.p457uc.crashsdk.export.CustomLogInfo;
import com.umeng.crash.UCrash;
import com.umeng.innner.umcrash.UMCrashThreadPoolExecutorFactory;
import com.umeng.umcrash.UMCrash;
import com.umeng.umcrash.UMCrashUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UAPMCustomException {
    private static final String TAG = "UAPMCustomException";

    public static void generateCustomLog(final boolean z11, final boolean z12, final boolean z13, final String str, final String str2, final String str3, final boolean z14, final boolean z15) {
        if (!z11 && !z12) {
            Log.e(TAG, "generate user is closed .");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e(TAG, "generate custom log failed ! e is null or type is empty .");
        } else {
            UMCrashThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.umeng.umcrash.custom_exception.UAPMCustomException.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        HashMap map = new HashMap(20);
                        map.put(UMCustomLogInfoBuilder.LOG_KEY_CT, "exception");
                        map.put(UMCustomLogInfoBuilder.LOG_KEY_AC, str2);
                        StringBuffer stringBuffer = new StringBuffer();
                        for (Map.Entry entry : map.entrySet()) {
                            stringBuffer.append((String) entry.getKey());
                            stringBuffer.append(Constants.COLON_SEPARATOR);
                            stringBuffer.append((String) entry.getValue());
                            stringBuffer.append("\n");
                        }
                        String str4 = str3;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = "Exception message:" + str4 + "\nBack traces starts.\n" + str + "\nBack traces ends.";
                        if (!TextUtils.isEmpty(str5)) {
                            stringBuffer.append(str5);
                            stringBuffer.append("\n");
                        }
                        if (z15) {
                            Map<String, String> allThreadTraces = UMCrashUtils.getAllThreadTraces();
                            stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---");
                            stringBuffer.append("\n");
                            stringBuffer.append("AllThreadsTraces: \n");
                            for (Map.Entry<String, String> entry2 : allThreadTraces.entrySet()) {
                                stringBuffer.append(entry2.getKey());
                                stringBuffer.append("\n");
                                stringBuffer.append(entry2.getValue());
                                stringBuffer.append("\n");
                            }
                        }
                        if (z11) {
                            UCrash.generateCustomLog(stringBuffer.toString(), z14);
                        } else if (z12) {
                            CustomLogInfo customLogInfo = new CustomLogInfo(null, "exception");
                            ArrayList<String> arrayList = new ArrayList<>();
                            arrayList.add(UMCrash.KEY_CALLBACK_UMID);
                            arrayList.add(UMCrash.KEY_CALLBACK_UM_INFOS);
                            arrayList.add(UMCrash.KEY_CALLBACK_USER_STRING);
                            arrayList.add(UMCrash.KEY_CALLBACK_USER_STRING_CUSTOM_LOG);
                            customLogInfo.mCallbacks = arrayList;
                            Log.i(UAPMCustomException.TAG, "upload is " + z13);
                            customLogInfo.mUploadNow = z13;
                            customLogInfo.mAddLogcat = z14;
                            customLogInfo.mData = stringBuffer;
                            CrashApi crashApi = CrashApi.getInstance();
                            if (crashApi == null) {
                                Log.e(UAPMCustomException.TAG, "CrashApi is null, not init .");
                            } else {
                                crashApi.generateCustomLog(customLogInfo);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public static void generateCustomLog(final boolean z11, final boolean z12, final boolean z13, final Throwable th2, final String str, final String str2, final boolean z14, final boolean z15) {
        if (!z11 && !z12) {
            Log.e(TAG, "generate user is closed .");
        } else if (th2 == null || TextUtils.isEmpty(str)) {
            Log.e(TAG, "generate custom log failed ! e is null or type is empty .");
        } else {
            UMCrashThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.umeng.umcrash.custom_exception.UAPMCustomException.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    CustomLogInfo customLogInfoBuild;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        UMCustomLogInfoBuilder uMCustomLogInfoBuilderAddLogCat = new UMCustomLogInfoBuilder(str).stack(th2, str2).addLogCat(z14);
                        if (z15) {
                            StringBuilder sb2 = new StringBuilder("AllThreadsTraces: \n");
                            for (Map.Entry<String, String> entry : UMCrashUtils.getAllThreadTraces().entrySet()) {
                                sb2.append(entry.getKey());
                                sb2.append("\n");
                                sb2.append(entry.getValue());
                                sb2.append("\n");
                            }
                            customLogInfoBuild = uMCustomLogInfoBuilderAddLogCat.addSection(sb2.toString()).build();
                        } else {
                            customLogInfoBuild = uMCustomLogInfoBuilderAddLogCat.build();
                        }
                        if (z11) {
                            UCrash.generateCustomLog(customLogInfoBuild.mData.toString(), z14);
                        } else if (z12) {
                            ArrayList<String> arrayList = new ArrayList<>();
                            arrayList.add(UMCrash.KEY_CALLBACK_UMID);
                            arrayList.add(UMCrash.KEY_CALLBACK_UM_INFOS);
                            arrayList.add(UMCrash.KEY_CALLBACK_USER_STRING);
                            arrayList.add(UMCrash.KEY_CALLBACK_USER_STRING_CUSTOM_LOG);
                            customLogInfoBuild.mCallbacks = arrayList;
                            Log.i(UAPMCustomException.TAG, "upload is " + z13);
                            customLogInfoBuild.mUploadNow = z13;
                            CrashApi crashApi = CrashApi.getInstance();
                            if (crashApi == null) {
                                Log.e(UAPMCustomException.TAG, "CrashApi is null, not init .");
                            } else {
                                crashApi.generateCustomLog(customLogInfoBuild);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }
}
