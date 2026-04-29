package com.umeng.socialize.p459a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.socialize.utils.ContextUtil;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31335b {

    /* renamed from: a */
    private static volatile C31335b f120538a;

    /* renamed from: b */
    private final SharedPreferences f120539b = ContextUtil.getContext().getSharedPreferences("um_social_azx", 0);

    /* renamed from: a */
    public static C31335b m126964a() {
        if (f120538a == null) {
            synchronized (C31335b.class) {
                try {
                    if (f120538a == null) {
                        f120538a = new C31335b();
                    }
                } finally {
                }
            }
        }
        return f120538a;
    }

    /* renamed from: b */
    public String m126968b(String str, String str2) {
        return this.f120539b.getString(str, str2);
    }

    /* renamed from: b */
    public Map<String, ?> m126969b() {
        return this.f120539b.getAll();
    }

    private C31335b() {
    }

    /* renamed from: a */
    public void m126967a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f120539b.edit().putString(str, str2).apply();
    }

    /* renamed from: a */
    public int m126965a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return 0;
        }
        SharedPreferences.Editor editorEdit = this.f120539b.edit();
        int i11 = 0;
        for (String str : strArr) {
            if (this.f120539b.contains(str)) {
                editorEdit.remove(str);
                i11++;
            }
        }
        if (i11 > 0) {
            editorEdit.apply();
        }
        return i11;
    }

    /* renamed from: a */
    public void m126966a(String str) {
        if (this.f120539b.contains(str)) {
            this.f120539b.edit().remove(str).apply();
        }
    }
}
