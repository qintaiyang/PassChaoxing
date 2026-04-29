package com.baidu.mshield.p136x0.p147l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p136x0.p138d.C4555d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.l.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4576c {

    /* renamed from: a */
    public SharedPreferences f12726a;

    /* renamed from: b */
    public SharedPreferences.Editor f12727b;

    /* renamed from: c */
    public SharedPreferences f12728c;

    /* renamed from: d */
    public SharedPreferences.Editor f12729d;

    /* renamed from: a */
    public String m12463a() {
        return this.f12726a.getString("s_h_d_id", "");
    }

    /* renamed from: b */
    public String m12465b() {
        return this.f12726a.getString("rpnewuid", "");
    }

    /* renamed from: c */
    public String m12467c() {
        String string = this.f12726a.getString("rpnewuidn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(C4518a.m12045a(Base64.decode(string, 10), C4518a.m12044a(24)), "UTF-8");
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    /* renamed from: d */
    public String m12469d() {
        return this.f12726a.getString("xytk", "");
    }

    /* renamed from: e */
    public void m12472e(String str) {
        this.f12727b.putString("xytk2", str);
        this.f12727b.apply();
    }

    /* renamed from: f */
    public void m12474f(String str) {
        this.f12727b.putString("sgud", str);
        this.f12727b.commit();
    }

    /* renamed from: a */
    public void m12464a(String str) {
        this.f12727b.putString("rpnewuid", str);
        this.f12727b.commit();
    }

    /* renamed from: b */
    public void m12466b(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f12727b.putString("rpnewuidn", "");
            this.f12727b.commit();
            return;
        }
        try {
            this.f12727b.putString("rpnewuidn", new String(Base64.encode(C4518a.m12046b(str.getBytes("UTF-8"), C4518a.m12044a(24)), 10), "UTF-8"));
            this.f12727b.commit();
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: d */
    public void m12470d(String str) {
        this.f12727b.putString("xytk", str);
        this.f12727b.apply();
    }

    public C4576c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = C4500F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f12726a = platformSharedSharedPreferences;
            this.f12727b = platformSharedSharedPreferences.edit();
            SharedPreferences platformPrivateSharedPreferences = C4500F.getInstance().getPlatformPrivateSharedPreferences(context);
            this.f12728c = platformPrivateSharedPreferences;
            this.f12729d = platformPrivateSharedPreferences.edit();
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: e */
    public String m12471e() {
        return this.f12726a.getString("xytk2", "");
    }

    /* renamed from: f */
    public String m12473f() {
        return this.f12726a.getString("sgud", "");
    }

    /* renamed from: c */
    public void m12468c(String str) {
        this.f12729d.putString("p_s_p_c", str);
        this.f12729d.commit();
    }
}
