package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31908bm {

    /* renamed from: a */
    private static volatile C31908bm f122058a;

    /* renamed from: a */
    private Context f122059a;

    /* renamed from: a */
    public static C31908bm m128807a(Context context) {
        if (f122058a == null) {
            synchronized (C31908bm.class) {
                try {
                    if (f122058a == null) {
                        f122058a = new C31908bm(context);
                    }
                } finally {
                }
            }
        }
        return f122058a;
    }

    private C31908bm(Context context) {
        this.f122059a = context;
    }

    /* renamed from: a */
    public synchronized void m128811a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = this.f122059a.getSharedPreferences(str, 4).edit();
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }

    /* renamed from: a */
    public synchronized void m128810a(String str, String str2, long j11) {
        SharedPreferences.Editor editorEdit = this.f122059a.getSharedPreferences(str, 4).edit();
        editorEdit.putLong(str2, j11);
        editorEdit.commit();
    }

    /* renamed from: a */
    public synchronized String m128809a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f122059a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a */
    public synchronized long m128808a(String str, String str2, long j11) {
        try {
        } catch (Throwable unused) {
            return j11;
        }
        return this.f122059a.getSharedPreferences(str, 4).getLong(str2, j11);
    }
}
