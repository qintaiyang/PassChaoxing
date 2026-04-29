package com.baidu.mshield.p181x6.p182b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p181x6.p186f.C5125f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5107c {

    /* renamed from: a */
    public SharedPreferences f14483a;

    /* renamed from: b */
    public SharedPreferences.Editor f14484b;

    /* renamed from: a */
    public void m15856a(String str) {
        this.f14484b.putString("xytk", str);
        this.f14484b.commit();
    }

    /* renamed from: b */
    public String m15857b() {
        return this.f14483a.getString("xytk", "");
    }

    /* renamed from: c */
    public String m15859c() {
        return this.f14483a.getString("xytk2", "");
    }

    /* renamed from: d */
    public void m15862d(String str) {
        this.f14484b.putString("xytkrt", str);
        this.f14484b.commit();
    }

    /* renamed from: b */
    public void m15858b(String str) {
        this.f14484b.putString("xytk2", str);
        this.f14484b.commit();
    }

    /* renamed from: c */
    public void m15860c(String str) {
        this.f14484b.putString("xytkrt2", str);
        this.f14484b.commit();
    }

    /* renamed from: e */
    public String m15863e() {
        return this.f14483a.getString("xytk_m", "");
    }

    /* renamed from: f */
    public String m15864f() {
        return this.f14483a.getString("xytkrt", "");
    }

    public C5107c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = C5026F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f14483a = platformSharedSharedPreferences;
            this.f14484b = platformSharedSharedPreferences.edit();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public String m15855a() {
        return this.f14483a.getString("wmcudd", "");
    }

    /* renamed from: d */
    public String m15861d() {
        return this.f14483a.getString("xytkrt2", "");
    }
}
