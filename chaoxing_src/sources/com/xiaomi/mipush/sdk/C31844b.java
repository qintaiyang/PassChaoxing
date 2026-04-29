package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32084i;
import java.util.HashMap;
import java.util.Map;
import me.C37737b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31844b {

    /* renamed from: a */
    private static volatile C31844b f121798a;

    /* renamed from: a */
    private Context f121799a;

    /* renamed from: a */
    private a f121800a;

    /* renamed from: a */
    String f121801a;

    /* renamed from: a */
    private Map<String, a> f121802a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.b$a */
    public static class a {

        /* renamed from: a */
        private Context f121804a;

        /* renamed from: a */
        public String f121805a;

        /* renamed from: b */
        public String f121807b;

        /* renamed from: c */
        public String f121809c;

        /* renamed from: d */
        public String f121810d;

        /* renamed from: e */
        public String f121811e;

        /* renamed from: f */
        public String f121812f;

        /* renamed from: g */
        public String f121813g;

        /* renamed from: h */
        public String f121814h;

        /* renamed from: a */
        public boolean f121806a = true;

        /* renamed from: b */
        public boolean f121808b = false;

        /* renamed from: a */
        public int f121803a = 1;

        /* renamed from: a */
        public void m128389a(String str, String str2, String str3) {
            this.f121805a = str;
            this.f121807b = str2;
            this.f121813g = str3;
            SharedPreferences.Editor editorEdit = C31844b.m128355a(this.f121804a).edit();
            editorEdit.putString(C37737b.f139172f, this.f121805a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }

        /* renamed from: b */
        public void m128394b(String str, String str2, String str3) {
            this.f121809c = str;
            this.f121810d = str2;
            this.f121812f = C32084i.m130535h(this.f121804a);
            this.f121811e = m128384a();
            this.f121806a = true;
            this.f121814h = str3;
            SharedPreferences.Editor editorEdit = C31844b.m128355a(this.f121804a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f121812f);
            editorEdit.putString("vName", m128384a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }

        /* renamed from: c */
        public void m128395c(String str, String str2, String str3) {
            this.f121805a = str;
            this.f121807b = str2;
            this.f121813g = str3;
        }

        public a(Context context) {
            this.f121804a = context;
        }

        /* renamed from: a */
        public void m128388a(String str, String str2) {
            this.f121809c = str;
            this.f121810d = str2;
            this.f121812f = C32084i.m130535h(this.f121804a);
            this.f121811e = m128384a();
            this.f121806a = true;
        }

        /* renamed from: a */
        public boolean m128392a(String str, String str2) {
            boolean zEquals = TextUtils.equals(this.f121805a, str);
            boolean zEquals2 = TextUtils.equals(this.f121807b, str2);
            boolean zIsEmpty = TextUtils.isEmpty(this.f121809c);
            boolean z11 = !zIsEmpty;
            boolean zIsEmpty2 = TextUtils.isEmpty(this.f121810d);
            boolean z12 = !zIsEmpty2;
            boolean z13 = TextUtils.isEmpty(C32084i.m130524b(this.f121804a)) || TextUtils.equals(this.f121812f, C32084i.m130535h(this.f121804a)) || TextUtils.equals(this.f121812f, C32084i.m130534g(this.f121804a));
            boolean z14 = zEquals && zEquals2 && !zIsEmpty && !zIsEmpty2 && z13;
            if (!z14) {
                AbstractC31818b.m128243e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13)));
            }
            return z14;
        }

        /* renamed from: b */
        public void m128393b() {
            this.f121806a = false;
            C31844b.m128355a(this.f121804a).edit().putBoolean("valid", this.f121806a).commit();
        }

        /* renamed from: a */
        public boolean m128391a() {
            return m128392a(this.f121805a, this.f121807b);
        }

        /* renamed from: a */
        private String m128384a() {
            Context context = this.f121804a;
            return C32030g.m129812a(context, context.getPackageName());
        }

        /* renamed from: a */
        public void m128386a() {
            C31844b.m128355a(this.f121804a).edit().clear().commit();
            this.f121805a = null;
            this.f121807b = null;
            this.f121809c = null;
            this.f121810d = null;
            this.f121812f = null;
            this.f121811e = null;
            this.f121806a = false;
            this.f121808b = false;
            this.f121814h = null;
            this.f121803a = 1;
        }

        /* renamed from: a */
        public void m128390a(boolean z11) {
            this.f121808b = z11;
        }

        /* renamed from: a */
        public void m128387a(int i11) {
            this.f121803a = i11;
        }

        /* renamed from: a */
        public static a m128383a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f121805a = jSONObject.getString(C37737b.f139172f);
                aVar.f121807b = jSONObject.getString("appToken");
                aVar.f121809c = jSONObject.getString("regId");
                aVar.f121810d = jSONObject.getString("regSec");
                aVar.f121812f = jSONObject.getString("devId");
                aVar.f121811e = jSONObject.getString("vName");
                aVar.f121806a = jSONObject.getBoolean("valid");
                aVar.f121808b = jSONObject.getBoolean("paused");
                aVar.f121803a = jSONObject.getInt("envType");
                aVar.f121813g = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th2) {
                AbstractC31818b.m128231a(th2);
                return null;
            }
        }

        /* renamed from: a */
        public static String m128385a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C37737b.f139172f, aVar.f121805a);
                jSONObject.put("appToken", aVar.f121807b);
                jSONObject.put("regId", aVar.f121809c);
                jSONObject.put("regSec", aVar.f121810d);
                jSONObject.put("devId", aVar.f121812f);
                jSONObject.put("vName", aVar.f121811e);
                jSONObject.put("valid", aVar.f121806a);
                jSONObject.put("paused", aVar.f121808b);
                jSONObject.put("envType", aVar.f121803a);
                jSONObject.put("regResource", aVar.f121813g);
                return jSONObject.toString();
            } catch (Throwable th2) {
                AbstractC31818b.m128231a(th2);
                return null;
            }
        }
    }

    /* renamed from: a */
    public static C31844b m128356a(Context context) {
        if (f121798a == null) {
            synchronized (C31844b.class) {
                try {
                    if (f121798a == null) {
                        f121798a = new C31844b(context);
                    }
                } finally {
                }
            }
        }
        return f121798a;
    }

    /* renamed from: c */
    private void m128357c() {
        this.f121800a = new a(this.f121799a);
        this.f121802a = new HashMap();
        SharedPreferences sharedPreferencesM128355a = m128355a(this.f121799a);
        this.f121800a.f121805a = sharedPreferencesM128355a.getString(C37737b.f139172f, null);
        this.f121800a.f121807b = sharedPreferencesM128355a.getString("appToken", null);
        this.f121800a.f121809c = sharedPreferencesM128355a.getString("regId", null);
        this.f121800a.f121810d = sharedPreferencesM128355a.getString("regSec", null);
        this.f121800a.f121812f = sharedPreferencesM128355a.getString("devId", null);
        if (!TextUtils.isEmpty(this.f121800a.f121812f) && C32084i.m130521a(this.f121800a.f121812f)) {
            this.f121800a.f121812f = C32084i.m130535h(this.f121799a);
            sharedPreferencesM128355a.edit().putString("devId", this.f121800a.f121812f).commit();
        }
        this.f121800a.f121811e = sharedPreferencesM128355a.getString("vName", null);
        this.f121800a.f121806a = sharedPreferencesM128355a.getBoolean("valid", true);
        this.f121800a.f121808b = sharedPreferencesM128355a.getBoolean("paused", false);
        this.f121800a.f121803a = sharedPreferencesM128355a.getInt("envType", 1);
        this.f121800a.f121813g = sharedPreferencesM128355a.getString("regResource", null);
        this.f121800a.f121814h = sharedPreferencesM128355a.getString("appRegion", null);
    }

    /* renamed from: b */
    public boolean m128374b() {
        if (this.f121800a.m128391a()) {
            return true;
        }
        AbstractC31818b.m128227a("Don't send message before initialization succeeded!");
        return false;
    }

    /* renamed from: d */
    public String m128377d() {
        return this.f121800a.f121810d;
    }

    /* renamed from: e */
    public String m128379e() {
        return this.f121800a.f121813g;
    }

    /* renamed from: f */
    public String m128381f() {
        return this.f121800a.f121814h;
    }

    /* renamed from: d */
    public boolean m128378d() {
        return (TextUtils.isEmpty(this.f121800a.f121805a) || TextUtils.isEmpty(this.f121800a.f121807b) || TextUtils.isEmpty(this.f121800a.f121809c) || TextUtils.isEmpty(this.f121800a.f121810d)) ? false : true;
    }

    /* renamed from: e */
    public boolean m128380e() {
        return this.f121800a.f121808b;
    }

    /* renamed from: f */
    public boolean m128382f() {
        return !this.f121800a.f121806a;
    }

    private C31844b(Context context) {
        this.f121799a = context;
        m128357c();
    }

    /* renamed from: b */
    public String m128370b() {
        return this.f121800a.f121807b;
    }

    /* renamed from: b */
    public void m128373b(String str, String str2, String str3) {
        this.f121800a.m128394b(str, str2, str3);
    }

    /* renamed from: b */
    public void m128372b(String str) {
        this.f121802a.remove(str);
        m128355a(this.f121799a).edit().remove("hybrid_app_info_" + str).commit();
    }

    /* renamed from: a */
    public boolean m128367a() {
        Context context = this.f121799a;
        return !TextUtils.equals(C32030g.m129812a(context, context.getPackageName()), this.f121800a.f121811e);
    }

    /* renamed from: b */
    public void m128371b() {
        this.f121800a.m128393b();
    }

    /* renamed from: a */
    public void m128363a(String str) {
        SharedPreferences.Editor editorEdit = m128355a(this.f121799a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f121800a.f121811e = str;
    }

    /* renamed from: a */
    public String m128360a() {
        return this.f121800a.f121805a;
    }

    /* renamed from: a */
    public boolean m128368a(String str, String str2) {
        return this.f121800a.m128392a(str, str2);
    }

    /* renamed from: a */
    public void m128365a(String str, String str2, String str3) {
        this.f121800a.m128389a(str, str2, str3);
    }

    /* renamed from: a */
    public void m128361a() {
        this.f121800a.m128386a();
    }

    /* renamed from: a */
    public a m128359a(String str) {
        if (this.f121802a.containsKey(str)) {
            return this.f121802a.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences sharedPreferencesM128355a = m128355a(this.f121799a);
        if (!sharedPreferencesM128355a.contains(str2)) {
            return null;
        }
        a aVarM128383a = a.m128383a(this.f121799a, sharedPreferencesM128355a.getString(str2, ""));
        this.f121802a.put(str2, aVarM128383a);
        return aVarM128383a;
    }

    /* renamed from: c */
    public String m128375c() {
        return this.f121800a.f121809c;
    }

    /* renamed from: c */
    public boolean m128376c() {
        return this.f121800a.m128391a();
    }

    /* renamed from: a */
    public void m128364a(String str, a aVar) {
        this.f121802a.put(str, aVar);
        m128355a(this.f121799a).edit().putString("hybrid_app_info_" + str, a.m128385a(aVar)).commit();
    }

    /* renamed from: a */
    public boolean m128369a(String str, String str2, String str3) {
        a aVarM128359a = m128359a(str3);
        return aVarM128359a != null && TextUtils.equals(str, aVarM128359a.f121805a) && TextUtils.equals(str2, aVarM128359a.f121807b);
    }

    /* renamed from: a */
    public static SharedPreferences m128355a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* renamed from: a */
    public int m128358a() {
        return this.f121800a.f121803a;
    }

    /* renamed from: a */
    public void m128366a(boolean z11) {
        this.f121800a.m128390a(z11);
        m128355a(this.f121799a).edit().putBoolean("paused", z11).commit();
    }

    /* renamed from: a */
    public void m128362a(int i11) {
        this.f121800a.m128387a(i11);
        m128355a(this.f121799a).edit().putInt("envType", i11).commit();
    }
}
