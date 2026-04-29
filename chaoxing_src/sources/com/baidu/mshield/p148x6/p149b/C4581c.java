package com.baidu.mshield.p148x6.p149b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p148x6.p153f.C4599f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4581c {

    /* renamed from: a */
    public SharedPreferences f12756a;

    /* renamed from: b */
    public SharedPreferences.Editor f12757b;

    /* renamed from: a */
    public void m12575a(String str) {
        this.f12757b.putString("xytk", str);
        this.f12757b.commit();
    }

    /* renamed from: b */
    public String m12576b() {
        return this.f12756a.getString("xytk", "");
    }

    /* renamed from: c */
    public String m12578c() {
        return this.f12756a.getString("xytk2", "");
    }

    /* renamed from: d */
    public void m12581d(String str) {
        this.f12757b.putString("xytkrt", str);
        this.f12757b.commit();
    }

    /* renamed from: b */
    public void m12577b(String str) {
        this.f12757b.putString("xytk2", str);
        this.f12757b.commit();
    }

    /* renamed from: c */
    public void m12579c(String str) {
        this.f12757b.putString("xytkrt2", str);
        this.f12757b.commit();
    }

    /* renamed from: e */
    public String m12582e() {
        return this.f12756a.getString("xytk_m", "");
    }

    /* renamed from: f */
    public String m12583f() {
        return this.f12756a.getString("xytkrt", "");
    }

    public C4581c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = C4500F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f12756a = platformSharedSharedPreferences;
            this.f12757b = platformSharedSharedPreferences.edit();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public String m12574a() {
        return this.f12756a.getString("wmcudd", "");
    }

    /* renamed from: d */
    public String m12580d() {
        return this.f12756a.getString("xytkrt2", "");
    }
}
