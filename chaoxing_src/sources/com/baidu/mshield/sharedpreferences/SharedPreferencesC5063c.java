package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5070g;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.sharedpreferences.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesC5063c implements SharedPreferences {

    /* renamed from: a */
    public SharedPreferences f14346a;

    /* renamed from: b */
    public Context f14347b;

    /* renamed from: c */
    public int f14348c;

    /* renamed from: d */
    public SharedPreferences.Editor f14349d;

    /* renamed from: e */
    public boolean f14350e;

    /* renamed from: f */
    public String f14351f;

    /* renamed from: g */
    public String f14352g;

    public SharedPreferencesC5063c(Context context, SharedPreferences sharedPreferences, String str, boolean z11, int i11) {
        this(context, sharedPreferences, str, z11, i11, null);
    }

    public SharedPreferencesC5063c(Context context, SharedPreferences sharedPreferences, String str, boolean z11, int i11, String str2) {
        this.f14347b = context;
        this.f14348c = i11;
        this.f14346a = sharedPreferences;
        this.f14349d = new SharedPreferencesEditorC5062b(context, sharedPreferences != null ? sharedPreferences.edit() : null, str, z11, this.f14348c, str2);
        this.f14350e = z11;
        this.f14351f = str;
        this.f14352g = str2;
    }

    /* renamed from: a */
    public final Bundle m15494a(String str, String str2, String str3) {
        try {
            C5036a.m15291b("SPT callProviderGet:" + str + "_" + str2 + "_" + str3);
            Bundle bundle = new Bundle();
            bundle.putString("operation", str);
            bundle.putString("pref_name", this.f14351f);
            bundle.putString("key", str2);
            bundle.putString("defult_value", str3);
            return this.f14350e ? TextUtils.isEmpty(this.f14352g) ? C5070g.m15556a(this.f14347b, "CallPreferences", bundle) : C5070g.m15558a(this.f14347b, "CallPreferences", bundle, this.f14352g) : C5070g.m15556a(this.f14347b, "CallPreferences", bundle);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        throw new RuntimeException("This preference not allow to call contains.");
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor editor = this.f14349d;
        if (editor != null) {
            return editor;
        }
        SharedPreferences sharedPreferences = this.f14346a;
        if (sharedPreferences != null) {
            return sharedPreferences.edit();
        }
        return null;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new RuntimeException("This preference not allow to call getAll.");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z11) {
        try {
            if (this.f14348c != 1 || (this.f14350e && !TextUtils.isEmpty(this.f14352g))) {
                Bundle bundleM15494a = m15494a("getBoolean", str, String.valueOf(z11));
                if (bundleM15494a != null) {
                    C5036a.m15291b("SPT getBoolean:return by resultBundle");
                    return bundleM15494a.getBoolean("result", z11);
                }
            } else if (this.f14346a != null) {
                C5036a.m15291b("SPT getBoolean:return by mBase");
                return this.f14346a.getBoolean(str, z11);
            }
            return z11;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return z11;
        }
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f11) {
        try {
            if (this.f14348c != 1 || (this.f14350e && !TextUtils.isEmpty(this.f14352g))) {
                Bundle bundleM15494a = m15494a("getFloat", str, String.valueOf(f11));
                if (bundleM15494a != null) {
                    C5036a.m15291b("SPT getFloat:return by resultBundle");
                    return bundleM15494a.getFloat("result", f11);
                }
            } else if (this.f14346a != null) {
                C5036a.m15291b("SPT getFloat:return by mBase");
                return this.f14346a.getFloat(str, f11);
            }
            return f11;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return f11;
        }
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i11) {
        try {
            if (this.f14348c != 1 || (this.f14350e && !TextUtils.isEmpty(this.f14352g))) {
                Bundle bundleM15494a = m15494a("getInt", str, String.valueOf(i11));
                if (bundleM15494a != null) {
                    C5036a.m15291b("SPT getInt:return by resultBundle");
                    return bundleM15494a.getInt("result", i11);
                }
            } else if (this.f14346a != null) {
                C5036a.m15291b("SPT getInt:return by mBase");
                return this.f14346a.getInt(str, i11);
            }
            return i11;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return i11;
        }
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j11) {
        try {
            if (this.f14348c != 1 || (this.f14350e && !TextUtils.isEmpty(this.f14352g))) {
                Bundle bundleM15494a = m15494a("getLong", str, String.valueOf(j11));
                if (bundleM15494a != null) {
                    C5036a.m15291b("SPT getLong:return by resultBundle");
                    return bundleM15494a.getLong("result", j11);
                }
            } else if (this.f14346a != null) {
                C5036a.m15291b("SPT getLong:return by mBase");
                return this.f14346a.getLong(str, j11);
            }
            return j11;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return j11;
        }
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            if (this.f14348c != 1 || (this.f14350e && !TextUtils.isEmpty(this.f14352g))) {
                Bundle bundleM15494a = m15494a("getString", str, str2);
                if (bundleM15494a != null) {
                    C5036a.m15291b("SPT getString:return by resultBundle");
                    return bundleM15494a.getString("result", str2);
                }
            } else if (this.f14346a != null) {
                C5036a.m15291b("SPT getString:return by mBase");
                return this.f14346a.getString(str, str2);
            }
            return str2;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return str2;
        }
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        throw new RuntimeException("This preference not allow to call getStringSet.");
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f14346a;
            if (sharedPreferences != null) {
                sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f14346a;
            if (sharedPreferences != null) {
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }
}
