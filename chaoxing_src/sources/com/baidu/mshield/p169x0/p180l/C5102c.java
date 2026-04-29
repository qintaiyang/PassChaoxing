package com.baidu.mshield.p169x0.p180l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p169x0.p171d.C5081d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.l.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5102c {

    /* renamed from: a */
    public SharedPreferences f14453a;

    /* renamed from: b */
    public SharedPreferences.Editor f14454b;

    /* renamed from: c */
    public SharedPreferences f14455c;

    /* renamed from: d */
    public SharedPreferences.Editor f14456d;

    /* renamed from: a */
    public String m15744a() {
        return this.f14453a.getString("s_h_d_id", "");
    }

    /* renamed from: b */
    public String m15746b() {
        return this.f14453a.getString("rpnewuid", "");
    }

    /* renamed from: c */
    public String m15748c() {
        String string = this.f14453a.getString("rpnewuidn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(C5044a.m15326a(Base64.decode(string, 10), C5044a.m15325a(24)), "UTF-8");
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    /* renamed from: d */
    public String m15750d() {
        return this.f14453a.getString("xytk", "");
    }

    /* renamed from: e */
    public void m15753e(String str) {
        this.f14454b.putString("xytk2", str);
        this.f14454b.apply();
    }

    /* renamed from: f */
    public void m15755f(String str) {
        this.f14454b.putString("sgud", str);
        this.f14454b.commit();
    }

    /* renamed from: a */
    public void m15745a(String str) {
        this.f14454b.putString("rpnewuid", str);
        this.f14454b.commit();
    }

    /* renamed from: b */
    public void m15747b(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f14454b.putString("rpnewuidn", "");
            this.f14454b.commit();
            return;
        }
        try {
            this.f14454b.putString("rpnewuidn", new String(Base64.encode(C5044a.m15327b(str.getBytes("UTF-8"), C5044a.m15325a(24)), 10), "UTF-8"));
            this.f14454b.commit();
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: d */
    public void m15751d(String str) {
        this.f14454b.putString("xytk", str);
        this.f14454b.apply();
    }

    public C5102c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = C5026F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f14453a = platformSharedSharedPreferences;
            this.f14454b = platformSharedSharedPreferences.edit();
            SharedPreferences platformPrivateSharedPreferences = C5026F.getInstance().getPlatformPrivateSharedPreferences(context);
            this.f14455c = platformPrivateSharedPreferences;
            this.f14456d = platformPrivateSharedPreferences.edit();
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: e */
    public String m15752e() {
        return this.f14453a.getString("xytk2", "");
    }

    /* renamed from: f */
    public String m15754f() {
        return this.f14453a.getString("sgud", "");
    }

    /* renamed from: c */
    public void m15749c(String str) {
        this.f14456d.putString("p_s_p_c", str);
        this.f14456d.commit();
    }
}
