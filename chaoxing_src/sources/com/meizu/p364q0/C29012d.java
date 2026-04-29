package com.meizu.p364q0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.notification.MPushMessage;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.p337d.C28907c;
import com.meizu.p346h0.C28946a;
import com.meizu.p350j0.InterfaceC28962f;
import com.meizu.p354l0.C28971b;
import com.meizu.p355m.C28975d;
import com.meizu.p362p0.C29007e;
import com.meizu.p367t.InterfaceC29019a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.q0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29012d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.q0.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f109138a;

        /* renamed from: b */
        final /* synthetic */ Intent f109139b;

        /* renamed from: c */
        final /* synthetic */ long f109140c;

        /* renamed from: d */
        final /* synthetic */ boolean f109141d;

        /* renamed from: e */
        final /* synthetic */ Map f109142e;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context, Intent intent, long j11, boolean z11, Map map) {
            this.f109138a = context;
            this.f109139b = intent;
            this.f109140c = j11;
            this.f109141d = z11;
            this.f109142e = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f109138a.startService(this.f109139b);
                DebugLogger.m115485i("UxIPUtils", "delayed " + this.f109140c + " ms start tracker data in mz_tracker process " + this.f109139b.getStringExtra(PushConstants.EXTRA_PUSH_TRACKER_JSON_DATA));
            } catch (Exception e11) {
                e11.printStackTrace();
                DebugLogger.m115483e("UxIPUtils", "delayed startRemotePushTracker error " + e11.getMessage());
                C29012d.m116156a(this.f109138a, this.f109141d, (String) this.f109142e.get(SocializeProtocolConstants.PROTOCOL_KEY_EN), (Map<String, String>) this.f109142e);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: a */
    private static Intent m116145a(Context context, Map<String, String> map) {
        String str;
        String str2;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent(PushConstants.MZ_PUSH_TRACKER_SERVICE_ACTION), 0);
        if (listQueryIntentServices != null) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    str2 = null;
                    break;
                }
                ResolveInfo next = it.next();
                if (PushConstants.PUSH_PACKAGE_NAME.equals(next.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = next.serviceInfo;
                    str2 = serviceInfo.packageName;
                    str = serviceInfo.name;
                    break;
                }
            }
            if (TextUtils.isEmpty(str) && listQueryIntentServices.size() > 0) {
                str2 = listQueryIntentServices.get(0).serviceInfo.packageName;
                str = listQueryIntentServices.get(0).serviceInfo.name;
            }
        } else {
            str = null;
            str2 = null;
        }
        DebugLogger.m115485i("UxIPUtils", "current process packageName " + str2);
        if (!TextUtils.isEmpty(str)) {
            try {
                String string = C29007e.m116094a((Map) map).toString();
                Intent intent = new Intent();
                intent.setPackage(str2);
                intent.setAction(PushConstants.MZ_PUSH_TRACKER_SERVICE_ACTION);
                intent.putExtra(PushConstants.EXTRA_PUSH_TRACKER_JSON_DATA, string);
                return intent;
            } catch (Exception e11) {
                e11.printStackTrace();
                DebugLogger.m115483e("UxIPUtils", "getRemotePushTrackerIntent error " + e11.getMessage());
            }
        }
        return null;
    }

    /* renamed from: b */
    public static void m116159b(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "acce", str5);
    }

    /* renamed from: c */
    public static void m116161c(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "cpm", str5);
    }

    /* renamed from: d */
    public static void m116163d(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "dpm", str5);
    }

    /* renamed from: e */
    public static void m116165e(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "iopm", str5);
    }

    /* renamed from: f */
    public static void m116167f(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "ipm", str5);
    }

    /* renamed from: g */
    public static void m116169g(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, false, str, str2, str3, str4, "rpe", str5);
    }

    /* renamed from: h */
    public static void m116170h(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "rpe", str5);
    }

    /* renamed from: a */
    public static C28975d m116146a(String str) {
        String str2;
        C28975d c28975d = new C28975d();
        if (TextUtils.isEmpty(str)) {
            str2 = "the platformExtra is empty";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return C28975d.m115944a().m115958d(jSONObject.has("task_id") ? jSONObject.getString("task_id") : null).m115954a(jSONObject.has("device_id") ? jSONObject.getString("device_id") : null).m115956b(jSONObject.has(PushConstants.PUSH_TIMESTAMP) ? jSONObject.getString(PushConstants.PUSH_TIMESTAMP) : null).m115957c(jSONObject.has(PushConstants.SEQ_ID) ? jSONObject.getString(PushConstants.SEQ_ID) : null).m115955a();
            } catch (Exception unused) {
                str2 = "the platformExtra parse error";
            }
        }
        DebugLogger.m115483e("UxIPUtils", str2);
        return c28975d;
    }

    /* renamed from: b */
    public static void m116160b(Context context, String str, String str2, String str3, String str4, String str5, long j11) {
        m116155a(context, false, str, str2, str3, str4, "npm", str5, j11);
    }

    /* renamed from: c */
    public static void m116162c(Context context, String str, String str2, String str3, String str4, String str5, long j11) {
        m116155a(context, false, str, str2, str3, str4, "nspm", str5, j11);
    }

    /* renamed from: d */
    public static void m116164d(Context context, String str, String str2, String str3, String str4, String str5, long j11) {
        m116155a(context, false, str, str2, str3, str4, "rpe", str5, j11);
    }

    /* renamed from: e */
    public static void m116166e(Context context, String str, String str2, String str3, String str4, String str5, long j11) {
        m116155a(context, false, str, str2, str3, str4, "sipm", str5, j11);
    }

    /* renamed from: f */
    public static void m116168f(Context context, String str, String str2, String str3, String str4, String str5, long j11) {
        m116155a(context, true, str, str2, str3, str4, "spm", str5, j11);
    }

    /* renamed from: a */
    public static String m116147a(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_TASK_ID);
        if (TextUtils.isEmpty(stringExtra)) {
            try {
                MPushMessage mPushMessage = (MPushMessage) intent.getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
                if (mPushMessage != null) {
                    return mPushMessage.getTaskId();
                }
            } catch (Exception e11) {
                DebugLogger.m115483e("UxIPUtils", "parse MessageV2 error " + e11.getMessage());
                return "no push platform task";
            }
        }
        return stringExtra;
    }

    /* renamed from: a */
    public static void m116148a(Context context, Intent intent, String str, int i11) {
        m116149a(context, intent, PushManager.TAG, str, i11);
    }

    /* renamed from: a */
    public static void m116149a(Context context, Intent intent, String str, String str2, int i11) {
        if (TextUtils.isEmpty(m116147a(intent))) {
            return;
        }
        m116152a(context, context.getPackageName(), intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY), m116147a(intent), str, str2, i11);
    }

    /* renamed from: a */
    public static void m116150a(Context context, String str, int i11, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        m116152a(context, context.getPackageName(), str3, str2, PushManager.TAG, str, i11);
    }

    /* renamed from: a */
    public static void m116151a(Context context, String str, String str2, String str3, String str4, String str5) {
        m116154a(context, true, str, str2, str3, str4, "acsm", str5);
    }

    /* renamed from: a */
    public static void m116152a(Context context, String str, String str2, String str3, String str4, String str5, int i11) {
        HashMap map = new HashMap(8);
        map.put("taskId", str3);
        map.put("deviceId", str2);
        map.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        map.put("package_name", str);
        map.put("pushsdk_version", str4);
        map.put("push_info", str5);
        map.put("push_info_type", String.valueOf(i11));
        m116156a(context, false, "notification_service_message", (Map<String, String>) map);
    }

    /* renamed from: a */
    public static void m116153a(Context context, String str, String str2, String str3, String str4, String str5, long j11) {
        m116155a(context, false, str, str2, str3, str4, "fspm", str5, j11);
    }

    /* renamed from: a */
    public static void m116154a(Context context, boolean z11, String str, String str2, String str3, String str4, String str5, String str6) {
        m116155a(context, z11, str, str2, str3, str4, str5, str6, 0L);
    }

    /* renamed from: a */
    public static void m116155a(Context context, boolean z11, String str, String str2, String str3, String str4, String str5, String str6, long j11) {
        HashMap map = new HashMap(8);
        map.put(SocializeProtocolConstants.PROTOCOL_KEY_EN, str5);
        map.put("ti", str3);
        map.put(AppIconSetting.DEFAULT_LARGE_ICON, str2);
        map.put("fdId", C28907c.m115554b(context));
        if (TextUtils.isEmpty(str6)) {
            str6 = String.valueOf(System.currentTimeMillis() / 1000);
        }
        map.put("ts", str6);
        map.put("pn", str);
        map.put("pv", PushManager.TAG);
        map.put("nm", String.valueOf(System.currentTimeMillis() / 1000));
        if (!TextUtils.isEmpty(str4)) {
            map.put("si", str4);
        }
        if (m116158a(context, map, z11, j11)) {
            return;
        }
        m116156a(context, z11, str5, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m116156a(Context context, boolean z11, String str, Map<String, String> map) {
        DebugLogger.m115483e("UxIPUtils", "onLogEvent eventName [" + str + "] properties = " + map);
        if ("notification_service_message".equals(str)) {
            return;
        }
        C28946a.m115753a(context, (InterfaceC29019a) null, (InterfaceC28962f) null).mo116033a(((C28971b.c) C28971b.m115898d().m115915c(str).m115911a(1).m115897a(Long.valueOf(map.get("ts")).longValue())).m115913b(map.get("nm") != null ? map.get("nm") : String.valueOf(System.currentTimeMillis() / 1000)).m115912a(map.get(AppIconSetting.DEFAULT_LARGE_ICON)).m115916d(map.get("fdId")).m115918f(map.get("pn")).m115919g(map.get("pv")).m115921i(map.get("ti")).m115920h(TextUtils.isEmpty(map.get("si")) ? "" : map.get("si")).m115917e(String.valueOf(C29010b.m116125d(context, map.get("pn")))).m115914b(), z11);
    }

    /* renamed from: a */
    private static boolean m116157a(Context context, Intent intent, boolean z11, Map<String, String> map, long j11) {
        String str;
        if (intent == null) {
            str = "startRemotePushTracker error intent is null";
        } else {
            if (j11 != 0) {
                new Handler(context.getMainLooper()).postDelayed(new a(context, intent, j11, z11, map), j11);
                return true;
            }
            try {
                context.startService(intent);
                DebugLogger.m115485i("UxIPUtils", "immediately start tracker data in mz_tracker process " + intent.getStringExtra(PushConstants.EXTRA_PUSH_TRACKER_JSON_DATA));
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
                str = "startRemotePushTracker error " + e11.getMessage();
            }
        }
        DebugLogger.m115483e("UxIPUtils", str);
        return false;
    }

    /* renamed from: a */
    private static boolean m116158a(Context context, Map<String, String> map, boolean z11, long j11) {
        return m116157a(context, m116145a(context, map), z11, map, j11);
    }
}
