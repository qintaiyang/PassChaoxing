package p625hf;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.hyphenate.util.EMLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p576ff.C33050b;
import p576ff.C33054f;
import p576ff.InterfaceC33052d;
import p576ff.InterfaceC33053e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33631a {

    /* renamed from: a */
    public static final String f128463a = "EaseCallKitUtils";

    /* renamed from: b */
    public static final String f128464b = "updateUserInfo";

    /* renamed from: c */
    public static final String f128465c = "updateCallInfo";

    /* renamed from: d */
    public static String f128466d;

    /* renamed from: a */
    public static JSONObject m135972a(Map<String, Object> map) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Map) {
                value = m135972a((Map) value);
            } else {
                if (value instanceof List) {
                    jSONArray = new JSONArray();
                    Iterator it = ((List) value).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                } else if (value instanceof Object[]) {
                    jSONArray = new JSONArray();
                    for (Object obj : (Object[]) value) {
                        jSONArray.put(obj);
                    }
                }
                value = jSONArray;
            }
            try {
                jSONObject.put(entry.getKey(), value);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static String m135973b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("a");
        try {
            String strM135977f = m135977f();
            if (!TextUtils.isEmpty(strM135977f)) {
                sb2.append("id");
                sb2.append(strM135977f);
                return sb2.toString();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            sb2.append("id");
            sb2.append(m135977f());
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m135974c(int length) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyz".charAt(random.nextInt(26)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public static int m135976e() {
        return Build.VERSION.SDK_INT >= 26 ? 2038 : 2003;
    }

    /* renamed from: i */
    public static boolean m135980i(Context ctx) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) ctx.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = ctx.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m135981j(InterfaceC33052d listener) throws NoSuchMethodException, SecurityException {
        if (listener != null) {
            try {
                EMLog.m113210d(f128463a, "realizeGetToken result:" + listener.getClass().getDeclaredMethod("onGenerateToken", String.class, String.class, String.class, InterfaceC33053e.class).toString());
                return true;
            } catch (NoSuchMethodException e11) {
                EMLog.m113211e(f128463a, "realizeGetToken result:" + e11.getLocalizedMessage());
            }
        }
        return false;
    }

    /* renamed from: d */
    public static String m135975d() {
        C33050b c33050bM34376o = EaseCallKit.m34361v().m34376o();
        if (c33050bM34376o != null && c33050bM34376o.m134291d() != null) {
            return c33050bM34376o.m134291d();
        }
        return null;
    }

    /* renamed from: f */
    public static String m135977f() {
        SharedPreferences sharedPreferences = EaseCallKit.m34361v().m34374m().getSharedPreferences("uuid", 0);
        if (sharedPreferences != null) {
            f128466d = sharedPreferences.getString("uuid", "");
        }
        if (TextUtils.isEmpty(f128466d)) {
            f128466d = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("uuid", f128466d).commit();
        }
        return f128466d;
    }

    /* renamed from: g */
    public static String m135978g(String uersId) {
        C33054f c33054f;
        C33050b c33050bM34376o = EaseCallKit.m34361v().m34376o();
        if (c33050bM34376o != null) {
            Map<String, C33054f> mapM134292e = c33050bM34376o.m134292e();
            if (mapM134292e != null && (c33054f = mapM134292e.get(uersId)) != null && c33054f.m134304a() != null && c33054f.m134304a().length() > 0) {
                return c33054f.m134304a();
            }
            return c33050bM34376o.m134290c();
        }
        return null;
    }

    /* renamed from: h */
    public static String m135979h(String uersId) {
        Map<String, C33054f> mapM134292e;
        C33054f c33054f;
        C33050b c33050bM34376o = EaseCallKit.m34361v().m34376o();
        if (c33050bM34376o != null && (mapM134292e = c33050bM34376o.m134292e()) != null && (c33054f = mapM134292e.get(uersId)) != null && c33054f.m134305b() != null && c33054f.m134305b().length() > 0) {
            return c33054f.m134305b();
        }
        return uersId;
    }
}
