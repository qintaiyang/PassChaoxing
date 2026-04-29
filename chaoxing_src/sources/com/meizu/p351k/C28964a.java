package com.meizu.p351k;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.p337d.C28913i;
import com.meizu.p338d0.C28915a;
import com.meizu.p351k.C28965b;
import com.meizu.p363q.C29008a;
import com.meizu.p365r.C29015c;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.k.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28964a {

    /* renamed from: b */
    private static final String[] f108969b = {"^MEIZU17(Pro)*$", "^MEIZU18(Pro)*$"};

    /* renamed from: c */
    private static final String[] f108970c = {"^.+$", "^.+$"};

    /* renamed from: a */
    private C28965b f108971a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.k.a$b */
    public static class b {

        /* renamed from: a */
        private static C28964a f108972a = new C28964a();
    }

    private C28964a() {
    }

    /* renamed from: a */
    public static C28964a m115844a() {
        return b.f108972a;
    }

    /* renamed from: b */
    private C28965b m115851b() {
        C28965b c28965b = new C28965b();
        c28965b.m115860a(System.currentTimeMillis());
        c28965b.m115859a(2);
        c28965b.m115862a("^com\\.(meizu|flyme)(\\..+)+$");
        String[] strArr = f108969b;
        String str = strArr[0];
        String[] strArr2 = f108970c;
        c28965b.m115861a(new C28965b.a(str, strArr2[0]));
        c28965b.m115861a(new C28965b.a(strArr[1], strArr2[1]));
        return c28965b;
    }

    /* renamed from: a */
    private synchronized C28965b m115845a(Context context) {
        DebugLogger.m115485i("PushConfig", "getPushConfigInfo start, mPushConfigInfo = " + this.f108971a);
        C28965b c28965b = this.f108971a;
        if (c28965b != null && c28965b.m115866d()) {
            DebugLogger.m115485i("PushConfig", "getPushConfigInfo have cache and effective time, return directly");
            return this.f108971a;
        }
        if (this.f108971a == null) {
            C28965b c28965bM115852b = m115852b(context);
            this.f108971a = c28965bM115852b;
            if (c28965bM115852b != null) {
                DebugLogger.m115485i("PushConfig", "getPushConfigInfo to load, mPushConfigInfo = " + this.f108971a);
                return this.f108971a;
            }
        }
        C28965b c28965bM115854c = m115854c(context);
        this.f108971a = c28965bM115854c;
        if (c28965bM115854c != null) {
            DebugLogger.m115485i("PushConfig", "getPushConfigInfo to network, mPushConfigInfo = " + this.f108971a);
            return this.f108971a;
        }
        this.f108971a = m115851b();
        DebugLogger.m115485i("PushConfig", "getPushConfigInfo to default, mPushConfigInfo = " + this.f108971a);
        return this.f108971a;
    }

    /* renamed from: b */
    private C28965b m115852b(Context context) {
        C28965b c28965bM115846a = m115846a(m115855d(context));
        if (c28965bM115846a == null || !c28965bM115846a.m115866d()) {
            return null;
        }
        return c28965bM115846a;
    }

    /* renamed from: c */
    private C28965b m115854c(Context context) throws Throwable {
        C29015c c29015cM116183c = C29008a.m116101a(PushConstants.GET_PUSH_CONFIG).m116224a().m116183c();
        if (c29015cM116183c == null) {
            DebugLogger.m115483e("PushConfig", "network request config fail");
            return null;
        }
        JSONObject jSONObject = (JSONObject) c29015cM116183c.m116263b();
        DebugLogger.m115485i("PushConfig", "network request config result is:" + c29015cM116183c.m116263b());
        if (jSONObject != null) {
            try {
                if (jSONObject.has("code") && BasicPushStatus.SUCCESS_CODE.equals(jSONObject.getString("code")) && jSONObject.has("value")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("value");
                    if (jSONObject2 == null) {
                        DebugLogger.m115483e("PushConfig", "network request config fail");
                        return null;
                    }
                    jSONObject2.put("requestTime", System.currentTimeMillis());
                    m115847a(context, jSONObject2);
                    return m115846a(jSONObject2);
                }
            } catch (Exception e11) {
                DebugLogger.m115483e("PushConfig", "network request config error, " + e11.getMessage());
                e11.printStackTrace();
                return null;
            }
        }
        DebugLogger.m115483e("PushConfig", "network request config fail");
        return null;
    }

    /* renamed from: d */
    private JSONObject m115855d(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            return null;
        }
        try {
            String strM115574c = C28915a.m115574c(externalFilesDir.getPath() + "/push_config");
            if (!TextUtils.isEmpty(strM115574c)) {
                return new JSONObject(strM115574c);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: a */
    private C28965b m115846a(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        DebugLogger.m115485i("PushConfig", "analysis config jsonObjectValue = " + jSONObject);
        if (jSONObject == null) {
            return null;
        }
        try {
            C28965b c28965b = new C28965b();
            if (jSONObject.has("requestTime")) {
                c28965b.m115860a(jSONObject.getLong("requestTime"));
            }
            if (jSONObject.has("intervalHour")) {
                c28965b.m115859a(jSONObject.getInt("intervalHour"));
            }
            if (jSONObject.has("shieldPackage") && (jSONArray3 = jSONObject.getJSONArray("shieldPackage")) != null) {
                for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                    c28965b.m115862a(jSONArray3.getString(i11));
                }
            }
            if (jSONObject.has("whitePackage") && (jSONArray2 = jSONObject.getJSONArray("whitePackage")) != null) {
                for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                    c28965b.m115864b(jSONArray2.getString(i12));
                }
            }
            if (jSONObject.has("shieldConfig") && (jSONArray = jSONObject.getJSONArray("shieldConfig")) != null) {
                for (int i13 = 0; i13 < jSONArray.length(); i13++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i13);
                    if (jSONObject2 != null && jSONObject2.has(Constants.KEY_MODEL) && jSONObject2.has("os")) {
                        c28965b.m115861a(new C28965b.a(jSONObject2.getString(Constants.KEY_MODEL), jSONObject2.getString("os")));
                    }
                }
            }
            return c28965b;
        } catch (Exception e11) {
            DebugLogger.m115483e("PushConfig", "analysis config error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private boolean m115853b(C28965b c28965b, String str) {
        if (!TextUtils.isEmpty(str) && c28965b != null && c28965b.m115865c() != null) {
            for (int i11 = 0; i11 < c28965b.m115865c().size(); i11++) {
                String str2 = c28965b.m115865c().get(i11);
                if (!TextUtils.isEmpty(str2) && m115850a(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m115847a(Context context, JSONObject jSONObject) throws Throwable {
        DebugLogger.m115485i("PushConfig", "save local config jsonObjectValue = " + jSONObject);
        String string = jSONObject.toString();
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            C28915a.m115575c(externalFilesDir.getPath() + "/push_config", string);
        }
    }

    /* renamed from: a */
    public boolean m115856a(Context context, String str) {
        String str2;
        C28965b c28965bM115845a = m115845a(context);
        if (c28965bM115845a == null) {
            str2 = "check message effective, pushConfigInfo is null";
        } else {
            if (!m115853b(c28965bM115845a, str)) {
                if (!m115849a(c28965bM115845a, str) || !m115848a(c28965bM115845a)) {
                    return true;
                }
                DebugLogger.m115485i("PushConfig", "check message effective, matching shield package success");
                return false;
            }
            str2 = "check message effective, matching white package success";
        }
        DebugLogger.m115485i("PushConfig", str2);
        return true;
    }

    /* renamed from: a */
    private boolean m115848a(C28965b c28965b) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (c28965b != null && c28965b.m115858a() != null) {
            String strM115566a = C28913i.m115566a("ro.product.model");
            String strM115566a2 = C28913i.m115566a("ro.build.display.id");
            if (!TextUtils.isEmpty(strM115566a) && !TextUtils.isEmpty(strM115566a2)) {
                for (int i11 = 0; i11 < c28965b.m115858a().size(); i11++) {
                    C28965b.a aVar = c28965b.m115858a().get(i11);
                    if (aVar != null && !TextUtils.isEmpty(aVar.m115867a()) && !TextUtils.isEmpty(aVar.m115868b()) && m115850a(aVar.m115867a(), strM115566a) && m115850a(aVar.m115868b(), strM115566a2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m115849a(C28965b c28965b, String str) {
        if (!TextUtils.isEmpty(str) && c28965b != null && c28965b.m115863b() != null) {
            for (int i11 = 0; i11 < c28965b.m115863b().size(); i11++) {
                String str2 = c28965b.m115863b().get(i11);
                if (!TextUtils.isEmpty(str2) && m115850a(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m115850a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String strReplace = str2.toLowerCase().replace(" ", "");
        if (lowerCase.startsWith("^") || lowerCase.endsWith("$")) {
            boolean zMatches = Pattern.compile(lowerCase).matcher(strReplace).matches();
            DebugLogger.m115485i("PushConfig", lowerCase + " matches " + strReplace + " is " + zMatches);
            return zMatches;
        }
        if (!lowerCase.equalsIgnoreCase(strReplace)) {
            return false;
        }
        DebugLogger.m115485i("PushConfig", lowerCase + " equalsIgnoreCase " + strReplace + " is true");
        return true;
    }
}
