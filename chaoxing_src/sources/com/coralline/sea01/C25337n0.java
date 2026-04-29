package com.coralline.sea01;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25337n0 {

    /* renamed from: a */
    public static SharedPreferences f96431a;

    /* renamed from: a */
    public static String m103570a(String str, boolean z11) {
        try {
            if (!m103573a()) {
                return null;
            }
            synchronized (C25337n0.class) {
                try {
                    SharedPreferences sharedPreferences = f96431a;
                    if (sharedPreferences != null) {
                        String string = sharedPreferences.getString(str, "");
                        if (string.length() != 0) {
                            if (z11) {
                                string = C25325j0.m103543a(string);
                            }
                            return string;
                        }
                    }
                    return null;
                } finally {
                }
            }
        } catch (Exception unused) {
            m103572a(str);
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m103571a(String str, JSONObject jSONObject) {
        String strM103570a = m103570a(str, true);
        if (strM103570a == null) {
            return jSONObject;
        }
        try {
            return new JSONObject(strM103570a);
        } catch (Exception unused) {
            m103572a(str);
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static void m103572a(String str) {
        if (m103573a()) {
            f96431a.edit().remove(str).apply();
        }
    }

    /* renamed from: b */
    public static int m103576b(String str, int i11) {
        try {
            if (!m103573a()) {
                return i11;
            }
            synchronized (C25337n0.class) {
                try {
                    SharedPreferences sharedPreferences = f96431a;
                    if (sharedPreferences == null) {
                        return i11;
                    }
                    return sharedPreferences.getInt(str, i11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
            m103572a(str);
            return i11;
        }
    }

    /* renamed from: a */
    public static boolean m103574a(String str, int i11) {
        try {
            if (!m103573a()) {
                return false;
            }
            synchronized (C25337n0.class) {
                try {
                    SharedPreferences sharedPreferences = f96431a;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    sharedPreferences.edit().putInt(str, i11).apply();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m103575a(String str, String str2, boolean z11) {
        try {
            if (!m103573a()) {
                return false;
            }
            synchronized (C25337n0.class) {
                try {
                    if (f96431a == null) {
                        return false;
                    }
                    if (z11) {
                        str2 = C25325j0.m103544b(str2);
                    }
                    f96431a.edit().putString(str, str2).apply();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static synchronized boolean m103573a() {
        if (f96431a != null) {
            return true;
        }
        Context context = C25348r.f96470g.f96472a;
        if (context == null) {
            return false;
        }
        StringBuilder sbM103473a = C25291a.m103473a("everisk_cache");
        sbM103473a.append(C25348r.m103603d());
        f96431a = context.getSharedPreferences(sbM103473a.toString(), 0);
        return true;
    }
}
