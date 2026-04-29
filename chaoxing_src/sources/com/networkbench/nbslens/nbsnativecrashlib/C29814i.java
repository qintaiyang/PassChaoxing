package com.networkbench.nbslens.nbsnativecrashlib;

import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.crash.NativeCrashInterface;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.nbslens.nbsnativecrashlib.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29814i {

    /* renamed from: a */
    String f112906a;

    /* renamed from: b */
    JsonArray f112907b;

    /* renamed from: c */
    JsonArray f112908c;

    /* renamed from: d */
    List<Map.Entry<Thread, StackTraceElement[]>> f112909d;

    /* renamed from: e */
    private Map<String, String> f112910e;

    /* renamed from: f */
    private boolean f112911f;

    /* renamed from: g */
    private String f112912g = NativeCrashInterface.getSuuid();

    /* renamed from: a */
    public String m120591a() {
        return this.f112912g;
    }

    /* renamed from: b */
    public String m120593b() {
        return this.f112910e.get(C29817l.f112962x);
    }

    /* renamed from: c */
    public JsonArray m120595c() {
        JsonArray jsonArray = new JsonArray();
        String str = this.f112910e.get("build id") == null ? "" : this.f112910e.get("build id");
        if (str != null && !str.isEmpty()) {
            Map<String, String> mapM120586b = m120586b(str);
            String strM120589f = m120589f();
            for (Map.Entry<String, String> entry : mapM120586b.entrySet()) {
                String key = entry.getKey();
                jsonArray.add(new JsonPrimitive(key.startsWith("/system/") ? m120587c(key) + "," + ((Object) entry.getValue()) + "," + strM120589f + ",0" : m120587c(key) + "," + ((Object) entry.getValue()) + "," + strM120589f + ",1"));
            }
        }
        this.f112907b = jsonArray;
        return jsonArray;
    }

    /* renamed from: b */
    private Map<String, String> m120586b(String str) {
        HashMap map = new HashMap();
        try {
            for (String str2 : str.split("\n")) {
                String[] strArrSplit = str2.split("\\(");
                if (strArrSplit.length == 2) {
                    String strTrim = strArrSplit[0].trim();
                    String strTrim2 = strArrSplit[1].trim();
                    String strTrim3 = strTrim2.substring(0, strTrim2.indexOf(C3734b.f7400h)).split(Constants.COLON_SEPARATOR)[1].trim();
                    if (!map.containsKey(strTrim)) {
                        if (strTrim3.length() > 32) {
                            strTrim3 = strTrim3.substring(strTrim3.length() - 32);
                        }
                        map.put(strTrim, strTrim3);
                    }
                }
            }
            return map;
        } catch (Throwable th2) {
            NBSNativeCrash.m120494d().mo120561e("NBSAgent", "parseBuildInfo error:" + th2.getMessage());
            return map;
        }
    }

    /* renamed from: d */
    public static String m120588d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        String str = (strArr == null || strArr.length <= 0) ? "" : strArr[0];
        if (!TextUtils.isEmpty(str)) {
            return str.toLowerCase(Locale.US);
        }
        NBSNativeCrash.m120494d().mo120555b("NBSAgent", "Architecture#getValue()::Build.CPU_ABI returned null or empty");
        return "";
    }

    /* renamed from: a */
    public JsonArray m120590a(JsonArray jsonArray, String str) {
        JsonArray jsonArray2 = new JsonArray();
        jsonArray2.add(new JsonPrimitive((Number) Long.valueOf(NativeCrashInterface.getExcursionOfMsNotConvert(System.currentTimeMillis()))));
        jsonArray2.add(new JsonPrimitive((Number) Long.valueOf(NativeCrashInterface.getInitAgentTime())));
        jsonArray2.add(new JsonPrimitive((Number) Integer.valueOf(NativeCrashInterface.isInitSuccess() ? 1 : 0)));
        jsonArray2.add(new JsonPrimitive(new UUID(new SecureRandom().nextLong(), new SecureRandom().nextLong()).toString()));
        jsonArray2.add(new JsonPrimitive(this.f112910e.get(C29817l.f112962x) == null ? "" : this.f112910e.get(C29817l.f112962x)));
        jsonArray2.add(jsonArray);
        jsonArray2.add(new JsonPrimitive(NativeCrashInterface.getCurrentActivity()));
        jsonArray2.add(NativeCrashInterface.getDeviceData());
        jsonArray2.add(NativeCrashInterface.getAppInfo());
        jsonArray2.add(new JsonPrimitive(NativeCrashInterface.getAddAppInfo()));
        jsonArray2.add(new JsonPrimitive(""));
        jsonArray2.add(this.f112907b);
        jsonArray2.add(new JsonPrimitive(NativeCrashInterface.getSystemLogs()));
        jsonArray2.add(new JsonPrimitive((Number) Integer.valueOf(NativeCrashInterface.getAppPhase())));
        jsonArray2.add(new JsonPrimitive(NativeCrashInterface.getUserActionId()));
        JsonObject jsonObject = new JsonObject();
        if (!TextUtils.isEmpty(str)) {
            jsonObject.add("registers", new JsonPrimitive(str));
        }
        jsonArray2.add(jsonObject);
        try {
            if (NativeCrashInterface.isEnableBrsAgent()) {
                jsonArray2.add(new JsonPrimitive(this.f112912g));
                jsonArray2.add(new JsonPrimitive(NativeCrashInterface.getCustData().toString()));
            }
        } catch (Throwable unused) {
        }
        return jsonArray2;
    }

    /* renamed from: e */
    public JsonArray m120596e() {
        JsonArray jsonArray = new JsonArray();
        String str = this.f112910e.get("backtrace") == null ? "" : this.f112910e.get("backtrace");
        this.f112906a = str;
        String strM120584a = m120584a(str);
        this.f112906a = strM120584a;
        if (strM120584a != null && !strM120584a.isEmpty()) {
            JsonArray jsonArray2 = new JsonArray();
            boolean z11 = true;
            if (this.f112911f) {
                jsonArray2.add(new JsonPrimitive((Number) Long.valueOf(Looper.getMainLooper().getThread().getId())));
                jsonArray2.add(new JsonPrimitive(Looper.getMainLooper().getThread().getName()));
            } else {
                jsonArray2.add(new JsonPrimitive((Number) 1));
                jsonArray2.add(new JsonPrimitive("subthread"));
            }
            jsonArray2.add(new JsonPrimitive(m120592a(this.f112906a, this.f112910e.get("java stacktrace"), NativeCrashInterface.getCrashStackCount())));
            jsonArray.add(jsonArray2);
            if (!this.f112911f) {
                String string = new C29815j(Looper.getMainLooper().getThread()).m120597a().toString();
                JsonArray jsonArray3 = new JsonArray();
                jsonArray3.add(new JsonPrimitive((Number) Long.valueOf(Looper.getMainLooper().getThread().getId())));
                jsonArray3.add(new JsonPrimitive(Looper.getMainLooper().getThread().getName()));
                jsonArray3.add(new JsonPrimitive(string));
                if (string == null || string.length() == 0) {
                    z11 = false;
                } else {
                    jsonArray.add(jsonArray3);
                }
            }
            if (this.f112909d != null) {
                m120585a(jsonArray, z11);
            }
        }
        this.f112908c = jsonArray;
        return jsonArray;
    }

    public C29814i(Map<String, String> map, boolean z11, List<Map.Entry<Thread, StackTraceElement[]>> list) {
        this.f112910e = map;
        this.f112911f = z11;
        this.f112909d = list;
    }

    /* renamed from: f */
    private String m120589f() {
        return m120588d();
    }

    /* renamed from: c */
    private static String m120587c(String str) {
        return str.substring(str.lastIndexOf("/") + 1, str.length());
    }

    /* renamed from: b */
    public String m120594b(String str, String str2, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = str.split("\n");
        int i12 = 0;
        while (true) {
            if (i12 >= strArrSplit.length) {
                break;
            }
            if (i12 >= i11) {
                stringBuffer.append("... ");
                stringBuffer.append(strArrSplit.length - i12);
                stringBuffer.append(" more\n");
                break;
            }
            stringBuffer.append(str2 + strArrSplit[i12] + "\n");
            i12++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private void m120585a(JsonArray jsonArray, boolean z11) {
        List<Map.Entry<Thread, StackTraceElement[]>> list = this.f112909d;
        if (list == null) {
            return;
        }
        for (Map.Entry<Thread, StackTraceElement[]> entry : list) {
            if (!entry.getKey().getName().equals(Looper.getMainLooper().getThread().getName()) || !z11) {
                StackTraceElement[] value = entry.getValue();
                if (value.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < value.length; i11++) {
                        if (i11 <= 100) {
                            sb2.append("\tat " + value[i11] + "\n");
                        }
                    }
                    jsonArray.add(m120583a(entry.getKey().getId(), entry.getKey().getName(), sb2.toString()));
                }
            }
        }
    }

    /* renamed from: a */
    private JsonArray m120583a(long j11, String str, String str2) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        jsonArray.add(new JsonPrimitive(str));
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        return jsonArray;
    }

    /* renamed from: a */
    public static String m120584a(String str) {
        return (str == null || str.isEmpty()) ? str : str.replace("  ", " ");
    }

    /* renamed from: a */
    public String m120592a(String str, String str2, int i11) {
        if (str2 == null) {
            return str;
        }
        return m120594b(str, "", i11) + m120594b(str2, "1##", i11);
    }
}
