package com.umeng.ccg;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.umeng.analytics.pro.C30752av;
import com.umeng.analytics.pro.RunnableC30747aq;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.MLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CcgAgent {
    private static Object lock = new Object();
    private static Object configUpdateLock = new Object();
    private static ArrayList<ConfigListener> callbacks = new ArrayList<>();
    private static ArrayList<ConfigUpdateListener> updateCallbacks = new ArrayList<>();
    private static Object actionInfoLock = new Object();
    private static Map<String, ActionInfo> actionInfoTable = new HashMap();
    private static Map<String, ArrayList<String>> forbidSdkTable = new HashMap();
    private static volatile int actUpFlag = 0;
    private static volatile long actUpTs = 0;

    static {
        forbidSdkTable.put(C30869a.f118754e, new ArrayList<>());
        forbidSdkTable.put(C30869a.f118753d, new ArrayList<>());
        forbidSdkTable.put(C30869a.f118751b, new ArrayList<>());
        forbidSdkTable.put(C30869a.f118752c, new ArrayList<>());
    }

    public static int getActUpFlag() {
        return actUpFlag;
    }

    public static Map<String, String> getActUpInfo() {
        HashMap map = new HashMap();
        map.put("flag", String.valueOf(actUpFlag));
        map.put("ts", String.valueOf(actUpTs));
        return map;
    }

    public static String[] getCollectItemList() {
        return new String[]{C30869a.f118754e, C30869a.f118753d, C30869a.f118751b, C30869a.f118752c};
    }

    public static void getConfigInfo(ConfigResult configResult) {
        if (configResult != null) {
            configResult.onConfigInfo(C30872d.m125860a().m125887b(UMGlobalContext.getAppContext()));
        }
    }

    public static ArrayList<String> getForbidSdkArray(String str) {
        if (forbidSdkTable.containsKey(str)) {
            return forbidSdkTable.get(str);
        }
        return null;
    }

    public static ArrayList<String> getRegistedModuleList() {
        ArrayList<String> arrayList;
        synchronized (actionInfoLock) {
            arrayList = new ArrayList<>(actionInfoTable.keySet());
        }
        return arrayList;
    }

    public static boolean hasRegistedActionInfo() {
        boolean z11;
        synchronized (actionInfoLock) {
            z11 = actionInfoTable.size() > 0;
        }
        return z11;
    }

    public static void notifyConfigChanged(JSONObject jSONObject) {
        synchronized (configUpdateLock) {
            try {
                int size = updateCallbacks.size();
                if (size > 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        updateCallbacks.get(i11).onConfigUpdate(jSONObject);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void notifyConfigReady(JSONObject jSONObject) {
        synchronized (lock) {
            try {
                int size = callbacks.size();
                if (size > 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        callbacks.get(i11).onConfigReady(jSONObject);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void registerConfigListener(ConfigListener configListener) {
        if (configListener != null) {
            synchronized (lock) {
                callbacks.add(configListener);
            }
        }
    }

    public static void registerConfigUpdateListener(ConfigUpdateListener configUpdateListener) {
        if (configUpdateListener != null) {
            synchronized (configUpdateLock) {
                updateCallbacks.add(configUpdateListener);
            }
        }
    }

    public static ActionInfo getActionInfo(String str) {
        ActionInfo actionInfo = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (actionInfoLock) {
            try {
                if (actionInfoTable.containsKey(str)) {
                    actionInfo = actionInfoTable.get(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return actionInfo;
    }

    public static void init(Context context) {
        C30872d.m125860a().m125886a(context);
    }

    public static void onActUpEvent(String str, String str2, Bundle bundle) {
        boolean z11;
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "umc_cfg: call b a.");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String string = "";
            if (bundle != null) {
                try {
                    string = bundle.getString("ss");
                } catch (Throwable unused) {
                    return;
                }
            }
            String str3 = string;
            actUpFlag = 1;
            actUpTs = System.currentTimeMillis();
            long initCompleteTs = UMConfigure.getInitCompleteTs();
            if (initCompleteTs == 0 || System.currentTimeMillis() - initCompleteTs <= 6000) {
                z11 = true;
            } else {
                z11 = false;
            }
            JSONObject jSONObjectM125885a = C30872d.m125860a().m125885a(str, str2, str3, actUpTs, z11);
            if (jSONObjectM125885a != null) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "umc_cfg: upload b a. cd_flag is " + z11);
                C30752av.m125191a(new RunnableC30747aq(RunnableC30747aq.f117776b, jSONObjectM125885a), 0L, TimeUnit.SECONDS);
                Thread.sleep(C23470c.f86893b);
                return;
            }
            return;
        }
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "onActUpEvent: type or token agument is empty string, pls check!");
        MLog.m126142e("onActUpEvent: type、token参数不能为null或者空字符串！");
    }

    public static void registerActionInfo(ActionInfo actionInfo) {
        Context appContext = UMGlobalContext.getAppContext();
        if (actionInfo != null) {
            synchronized (actionInfoLock) {
                try {
                    String module = actionInfo.getModule(UMGlobalContext.getAppContext());
                    if (!TextUtils.isEmpty(module) && !actionInfoTable.containsKey(module)) {
                        String[] supportAction = actionInfo.getSupportAction(appContext);
                        if (supportAction != null) {
                            for (String str : supportAction) {
                                boolean switchState = actionInfo.getSwitchState(appContext, str);
                                if (forbidSdkTable.containsKey(str)) {
                                    ArrayList<String> arrayList = forbidSdkTable.get(str);
                                    if (!switchState) {
                                        arrayList.add(module);
                                    }
                                }
                            }
                        }
                        actionInfoTable.put(module, actionInfo);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
