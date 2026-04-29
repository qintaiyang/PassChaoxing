package com.coralline.sea01;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25357u {

    /* renamed from: h */
    public static final String[] f96510h = {"tmp_d4", "tmp_d3", "key_udid"};

    /* renamed from: i */
    public static final ArrayList<String> f96511i = new a();

    /* renamed from: j */
    public static C25357u f96512j;

    /* renamed from: a */
    public ReentrantLock f96513a;

    /* renamed from: b */
    public Condition f96514b;

    /* renamed from: c */
    public final Context f96515c;

    /* renamed from: d */
    public String f96516d;

    /* renamed from: e */
    public String f96517e;

    /* renamed from: f */
    public boolean f96518f;

    /* renamed from: g */
    public boolean f96519g;

    /* renamed from: a */
    public static synchronized void m103650a(Context context, boolean z11) {
        C25291a.m103473a("instance====").append(f96512j);
        if (f96512j != null) {
            return;
        }
        f96512j = new C25357u(context, z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.u$a */
    public static class a extends ArrayList<String> {
        public a() {
            add("152d459f-09d3-3c16-b83e-e16144607802");
            add("1e4a1b03-d1b6-3d8a-974a-826f76e009f4");
            add("9e0e8ffd-fee3-3de3-8492-fa0dc5ab5f1d");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C25357u(Context context, boolean z11) {
        String str;
        String str2;
        String str3;
        String string;
        C25348r c25348r;
        String strOptString;
        String string2;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f96513a = reentrantLock;
        this.f96514b = reentrantLock.newCondition();
        this.f96518f = false;
        this.f96519g = false;
        Context applicationContext = context.getApplicationContext();
        this.f96515c = applicationContext;
        this.f96519g = z11;
        try {
            string2 = applicationContext.getSharedPreferences("tmp_d2", 0).getString("tmp_d5", null);
        } catch (Exception unused) {
        }
        String strM103543a = string2 != null ? C25325j0.m103543a(string2) : null;
        String strM103633a = C25354t.m103633a(this.f96515c, f96510h);
        try {
            String strM103644b = C25354t.m103644b(this.f96515c);
            if (!TextUtils.isEmpty(strM103633a) && !TextUtils.isEmpty(strM103644b)) {
                JSONObject jSONObject = new JSONObject(strM103644b);
                JSONObject jSONObjectM103571a = C25337n0.m103571a("collection", new JSONObject());
                if (jSONObjectM103571a.has("sensitive_info_collect_switch")) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectM103571a.optJSONObject("sensitive_info_collect_switch");
                    if (jSONObjectOptJSONObject.optLong("getHardwareAddress") > 0 && !TextUtils.isEmpty(jSONObject.optString("mac", ""))) {
                        C25351s.f96482h = C25351s.m103609a(this.f96515c).m103620e();
                    }
                    if (jSONObjectOptJSONObject.optLong("getDeviceId") > 0) {
                        jSONObject = new JSONObject(strM103644b);
                        if (!TextUtils.isEmpty(jSONObject.optString("imei", "")) && Build.VERSION.SDK_INT < 29) {
                            C25351s.f96484j = C25351s.m103609a(this.f96515c).m103618d();
                        }
                    }
                    if (Build.VERSION.SDK_INT <= 26 && TextUtils.isEmpty(C25337n0.m103570a("getSerial", false)) && !TextUtils.isEmpty(jSONObject.optString("serial", ""))) {
                        C25351s.f96485k = C25351s.m103609a(this.f96515c).m103622f();
                    }
                    if (!TextUtils.isEmpty(jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, ""))) {
                        C25351s.f96483i = C25351s.m103609a(this.f96515c).m103612a();
                    }
                }
            }
        } catch (Exception unused2) {
        }
        String str4 = "server";
        if (strM103543a == null && (strM103543a = C25354t.m103633a(this.f96515c, f96510h)) != null) {
            if (C25354t.m103644b(this.f96515c).equals("")) {
                Context context2 = this.f96515c;
                C25354t.m103646b(context2, C25351s.m103609a(context2).m103615b().toString());
            }
            str4 = "share";
        }
        strM103543a = f96511i.contains(strM103543a) ? null : strM103543a;
        if (strM103543a == null) {
            C25351s c25351sM103609a = C25351s.m103609a(this.f96515c);
            JSONObject jSONObjectM103615b = c25351sM103609a.m103615b();
            str = str4;
            str2 = "tmp_d2";
            if (Build.VERSION.SDK_INT > 26) {
                strOptString = jSONObjectM103615b.optString(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, "unknown");
                C25291a.m103474a("[getUUID]key==android_id==", strOptString);
                c25351sM103609a.f96497b = SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID;
                if (!c25351sM103609a.m103619d(strOptString)) {
                    strOptString = jSONObjectM103615b.optString("drmid", "unknown");
                    c25351sM103609a.f96497b = "drmid";
                    if (!c25351sM103609a.m103619d(strOptString)) {
                        strOptString = jSONObjectM103615b.optString("mac", "unknown");
                        c25351sM103609a.f96497b = "mac";
                        if (!c25351sM103609a.m103619d(strOptString) || !c25351sM103609a.m103617c(strOptString)) {
                            strOptString = jSONObjectM103615b.optString("imei", "unknown");
                            c25351sM103609a.f96497b = "imei";
                            if (!c25351sM103609a.m103619d(strOptString)) {
                                strOptString = jSONObjectM103615b.optString("serial", "unknown");
                                c25351sM103609a.f96497b = "serial";
                                C25291a.m103474a("[getUUID]key==serial==", strOptString);
                            }
                        }
                    }
                }
            } else {
                strOptString = jSONObjectM103615b.optString("mac", "unknown");
                c25351sM103609a.f96497b = "mac";
                if (!c25351sM103609a.m103619d(strOptString) || !c25351sM103609a.m103617c(strOptString)) {
                    strOptString = jSONObjectM103615b.optString("imei", "unknown");
                    c25351sM103609a.f96497b = "imei";
                    C25291a.m103474a("[getUUID]key==imei==", strOptString);
                }
                if (!c25351sM103609a.m103619d(strOptString)) {
                    strOptString = jSONObjectM103615b.optString("serial", "unknown");
                    c25351sM103609a.f96497b = "serial";
                    C25291a.m103474a("[getUUID]key==serial==", strOptString);
                }
                if (!c25351sM103609a.m103619d(strOptString)) {
                    strOptString = jSONObjectM103615b.optString(C41468i.f150785a, "unknown");
                    c25351sM103609a.f96497b = C41468i.f150785a;
                    C25291a.m103474a("[getUUID]key==oaid==", strOptString);
                }
                if (!c25351sM103609a.m103619d(strOptString)) {
                    String strOptString2 = jSONObjectM103615b.optString(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, "unknown");
                    c25351sM103609a.f96497b = SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID;
                    C25291a.m103474a("[getUUID]key==android_id==", strOptString2);
                    strOptString = strOptString2;
                }
                if (!c25351sM103609a.m103619d(strOptString)) {
                    strOptString = jSONObjectM103615b.optString("drmid", "unknown");
                    c25351sM103609a.f96497b = "drmid";
                    C25291a.m103474a("[getUUID]key==drmid==", strOptString);
                }
            }
            if (TextUtils.isEmpty(strOptString) || strOptString.equals("unknown") || !c25351sM103609a.m103619d(strOptString)) {
                C25291a.m103474a("[getUUID]key==777==", strOptString);
                jSONObjectM103615b = null;
            } else {
                try {
                    jSONObjectM103615b.put("udid", UUID.nameUUIDFromBytes(strOptString.getBytes()).toString());
                    jSONObjectM103615b.put("fg_factor", strOptString);
                    jSONObjectM103615b.put("udid_from", c25351sM103609a.f96497b);
                } catch (Exception unused3) {
                }
            }
            if (jSONObjectM103615b == null) {
                string = null;
                if (string == null) {
                    str3 = "construction";
                } else {
                    strM103543a = string;
                }
            } else {
                String strOptString3 = jSONObjectM103615b.optString("udid");
                if (!TextUtils.isEmpty(strOptString3)) {
                    C25354t.m103646b(this.f96515c, jSONObjectM103615b.toString());
                    string = strOptString3;
                }
                if (string == null) {
                }
            }
            this.f96516d = string;
            this.f96517e = str3;
            if (!"construction".equals(str3) || "random".equals(str3)) {
                try {
                    this.f96515c.getSharedPreferences(str2, 0).edit().putString("tmp_d4", C25325j0.m103544b(this.f96516d)).apply();
                } catch (Exception unused4) {
                }
            }
            if (m103652a() && (c25348r = C25348r.f96470g) != null) {
                c25348r.m103606a(this.f96516d);
            }
            String.format("setup -> app_udid : %s(%s).", this.f96516d, this.f96517e);
        }
        str = str4;
        str2 = "tmp_d2";
        if (strM103543a == null) {
            String string3 = Double.toString(new SecureRandom().nextDouble());
            try {
                C25354t.m103646b(this.f96515c, new JSONObject().put("fg_factor", string3).toString());
            } catch (JSONException unused5) {
            }
            string = UUID.nameUUIDFromBytes(string3.getBytes()).toString();
            str3 = "random";
        } else {
            str3 = str;
            string = strM103543a;
        }
        this.f96516d = string;
        this.f96517e = str3;
        if (!"construction".equals(str3)) {
            this.f96515c.getSharedPreferences(str2, 0).edit().putString("tmp_d4", C25325j0.m103544b(this.f96516d)).apply();
        }
        if (m103652a()) {
            c25348r.m103606a(this.f96516d);
        }
        String.format("setup -> app_udid : %s(%s).", this.f96516d, this.f96517e);
    }

    /* renamed from: a */
    public boolean m103652a() {
        return this.f96518f || "server".equals(this.f96517e) || this.f96519g;
    }

    /* renamed from: b */
    public String m103653b() {
        return f96512j.f96516d;
    }

    /* renamed from: c */
    public String m103654c() {
        return f96512j.f96517e;
    }

    /* renamed from: a */
    public void m103651a(Object obj) {
        if (!(obj instanceof Pair)) {
            C25291a.m103473a("set udid received object is not Pair. but ").append(obj.getClass().getName());
            return;
        }
        Pair pair = (Pair) obj;
        this.f96516d = (String) pair.first;
        this.f96517e = (String) pair.second;
        this.f96518f = true;
        this.f96513a.lock();
        this.f96514b.signalAll();
        this.f96513a.unlock();
        C25348r.f96470g.m103606a(this.f96516d);
    }
}
