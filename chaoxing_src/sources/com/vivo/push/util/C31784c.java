package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31784c {

    /* renamed from: a */
    protected Context f121649a;

    /* renamed from: b */
    private String f121650b;

    /* renamed from: c */
    private volatile SharedPreferences f121651c;

    /* renamed from: d */
    private HashMap<String, String> f121652d = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, Long> f121653e = new HashMap<>();

    /* renamed from: f */
    private HashMap<String, Integer> f121654f = new HashMap<>();

    /* renamed from: g */
    private HashMap<String, Boolean> f121655g = new HashMap<>();

    /* renamed from: a */
    public final void m128081a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("sharedFileName can't be null");
        }
        this.f121650b = str;
        this.f121651c = context.getSharedPreferences(str, 0);
        this.f121649a = context;
        List<String> listM128078b = m128078b("local_iv");
        if (listM128078b == null || listM128078b.size() < 4) {
            C31802u.m128134a("BaseSharePreference", " initSecureCode error list is null ");
            return;
        }
        HashMap map = new HashMap();
        map.put("com.vivo.push.secure_sub_iv", listM128078b.get(1));
        map.put("com.vivo.push.secure_sub_key", listM128078b.get(2));
        map.put("com.vivo.push.secure_cache_iv", listM128078b.get(3));
        map.put("com.vivo.push.secure_cache_key", listM128078b.get(0));
        m128077a(map);
    }

    /* renamed from: b */
    public final String m128088b(String str, String str2) {
        String string = this.f121652d.get(str);
        if (string != null) {
            return string;
        }
        m128079b();
        if (this.f121651c != null) {
            string = this.f121651c.getString(str, str2);
            if (!TextUtils.isEmpty(string) && !string.equals(str2)) {
                this.f121652d.put(str, string);
            }
        }
        return string;
    }

    /* renamed from: b */
    public final int m128086b(String str, int i11) {
        Integer numValueOf = this.f121654f.get(str);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        m128079b();
        if (this.f121651c != null) {
            numValueOf = Integer.valueOf(this.f121651c.getInt(str, i11));
            if (!numValueOf.equals(Integer.valueOf(i11))) {
                this.f121654f.put(str, numValueOf);
            }
        }
        return numValueOf.intValue();
    }

    /* renamed from: a */
    public final void m128085a(String str, String str2) {
        this.f121652d.put(str, str2);
        m128079b();
        if (this.f121651c != null) {
            SharedPreferences.Editor editorEdit = this.f121651c.edit();
            editorEdit.putString(str, str2);
            m128076a(editorEdit);
        }
    }

    /* renamed from: b */
    public final long m128087b(String str, long j11) {
        Long lValueOf = this.f121653e.get(str);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        m128079b();
        if (this.f121651c != null) {
            lValueOf = Long.valueOf(this.f121651c.getLong(str, j11));
            if (!lValueOf.equals(Long.valueOf(j11))) {
                this.f121653e.put(str, lValueOf);
            }
        }
        return lValueOf.longValue();
    }

    /* renamed from: a */
    private void m128077a(Map<String, String> map) {
        if (map.size() > 0) {
            m128079b();
            if (this.f121651c != null) {
                SharedPreferences.Editor editorEdit = this.f121651c.edit();
                for (String str : map.keySet()) {
                    String str2 = map.get(str);
                    this.f121652d.put(str, str2);
                    editorEdit.putString(str, str2);
                }
                m128076a(editorEdit);
            }
        }
    }

    /* renamed from: b */
    private synchronized void m128079b() {
        try {
            if (this.f121651c == null) {
                Context context = this.f121649a;
                if (context != null) {
                    this.f121651c = context.getSharedPreferences(this.f121650b, 0);
                } else {
                    throw new RuntimeException("SharedPreferences is not init", new Throwable());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private List<String> m128078b(String str) {
        String[] strArrSplit;
        if (this.f121649a == null) {
            C31802u.m128148c("BaseSharePreference", " parsLocalIv error mContext is null ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Context context = this.f121649a;
            Object objM128051a = C31782ag.m128051a(context, context.getPackageName(), str);
            if (objM128051a == null) {
                return null;
            }
            String str2 = new String(Base64.decode(objM128051a.toString(), 2));
            if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split(",#@")) != null && strArrSplit.length >= 4) {
                for (String str3 : strArrSplit) {
                    arrayList.add(str3.replace(",#@", ""));
                }
                if (arrayList.size() < 4) {
                    return null;
                }
                return arrayList;
            }
            return null;
        } catch (Exception e11) {
            C31802u.m128148c("BaseSharePreference", " parsLocalIv error e =" + e11.getMessage());
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: a */
    public final void m128083a(String str, int i11) {
        this.f121654f.put(str, Integer.valueOf(i11));
        m128079b();
        if (this.f121651c != null) {
            SharedPreferences.Editor editorEdit = this.f121651c.edit();
            editorEdit.putInt(str, i11);
            m128076a(editorEdit);
        }
    }

    /* renamed from: a */
    public final void m128084a(String str, long j11) {
        this.f121653e.put(str, Long.valueOf(j11));
        m128079b();
        if (this.f121651c != null) {
            SharedPreferences.Editor editorEdit = this.f121651c.edit();
            editorEdit.putLong(str, j11);
            m128076a(editorEdit);
        }
    }

    /* renamed from: a */
    public final void m128082a(String str) {
        this.f121653e.remove(str);
        this.f121654f.remove(str);
        this.f121655g.remove(str);
        this.f121652d.remove(str);
        m128079b();
        if (this.f121651c != null) {
            SharedPreferences.Editor editorEdit = this.f121651c.edit();
            if (this.f121651c.contains(str)) {
                editorEdit.remove(str);
                m128076a(editorEdit);
            }
        }
    }

    /* renamed from: a */
    public static void m128076a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            editor.apply();
        } else {
            editor.commit();
        }
    }

    /* renamed from: a */
    public final void m128080a() {
        this.f121653e.clear();
        this.f121654f.clear();
        this.f121655g.clear();
        this.f121652d.clear();
        m128079b();
        if (this.f121651c != null) {
            SharedPreferences.Editor editorEdit = this.f121651c.edit();
            editorEdit.clear();
            m128076a(editorEdit);
        }
    }
}
