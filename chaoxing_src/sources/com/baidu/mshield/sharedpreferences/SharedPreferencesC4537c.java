package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4544g;
import java.util.Map;
import java.util.Set;
import p284n2.C6276i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.sharedpreferences.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesC4537c implements SharedPreferences {

    /* renamed from: a */
    public SharedPreferences f12619a;

    /* renamed from: b */
    public Context f12620b;

    /* renamed from: c */
    public int f12621c;

    /* renamed from: d */
    public SharedPreferences.Editor f12622d;

    /* renamed from: e */
    public boolean f12623e;

    /* renamed from: f */
    public String f12624f;

    /* renamed from: g */
    public String f12625g;

    public SharedPreferencesC4537c(Context context, SharedPreferences sharedPreferences, String str, boolean z9, int i9) {
        this(context, sharedPreferences, str, z9, i9, null);
    }

    public SharedPreferencesC4537c(Context context, SharedPreferences sharedPreferences, String str, boolean z9, int i9, String str2) {
        this.f12620b = context;
        this.f12621c = i9;
        this.f12619a = sharedPreferences;
        this.f12622d = new SharedPreferencesEditorC4536b(context, sharedPreferences != null ? sharedPreferences.edit() : null, str, z9, this.f12621c, str2);
        this.f12623e = z9;
        this.f12624f = str;
        this.f12625g = str2;
    }

    /* renamed from: a */
    public final Bundle m12213a(String str, String str2, String str3) {
        try {
            C4510a.m12010b("SPT callProviderGet:" + str + "_" + str2 + "_" + str3);
            Bundle bundle = new Bundle();
            bundle.putString("operation", str);
            bundle.putString("pref_name", this.f12624f);
            bundle.putString("key", str2);
            bundle.putString("defult_value", str3);
            return this.f12623e ? TextUtils.isEmpty(this.f12625g) ? C4544g.m12275a(this.f12620b, "CallPreferences", bundle) : C4544g.m12277a(this.f12620b, "CallPreferences", bundle, this.f12625g) : C4544g.m12275a(this.f12620b, "CallPreferences", bundle);
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        throw new RuntimeException("This preference not allow to call contains.");
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor editor = this.f12622d;
        if (editor != null) {
            return editor;
        }
        SharedPreferences sharedPreferences = this.f12619a;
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
    public boolean getBoolean(String str, boolean z9) {
        try {
            if (this.f12621c != 1 || (this.f12623e && !TextUtils.isEmpty(this.f12625g))) {
                Bundle bundleM12213a = m12213a("getBoolean", str, String.valueOf(z9));
                if (bundleM12213a != null) {
                    C4510a.m12010b("SPT getBoolean:return by resultBundle");
                    return bundleM12213a.getBoolean(C6276i.f19320c, z9);
                }
            } else if (this.f12619a != null) {
                C4510a.m12010b("SPT getBoolean:return by mBase");
                return this.f12619a.getBoolean(str, z9);
            }
            return z9;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return z9;
        }
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        try {
            if (this.f12621c != 1 || (this.f12623e && !TextUtils.isEmpty(this.f12625g))) {
                Bundle bundleM12213a = m12213a("getFloat", str, String.valueOf(f10));
                if (bundleM12213a != null) {
                    C4510a.m12010b("SPT getFloat:return by resultBundle");
                    return bundleM12213a.getFloat(C6276i.f19320c, f10);
                }
            } else if (this.f12619a != null) {
                C4510a.m12010b("SPT getFloat:return by mBase");
                return this.f12619a.getFloat(str, f10);
            }
            return f10;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return f10;
        }
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i9) {
        try {
            if (this.f12621c != 1 || (this.f12623e && !TextUtils.isEmpty(this.f12625g))) {
                Bundle bundleM12213a = m12213a("getInt", str, String.valueOf(i9));
                if (bundleM12213a != null) {
                    C4510a.m12010b("SPT getInt:return by resultBundle");
                    return bundleM12213a.getInt(C6276i.f19320c, i9);
                }
            } else if (this.f12619a != null) {
                C4510a.m12010b("SPT getInt:return by mBase");
                return this.f12619a.getInt(str, i9);
            }
            return i9;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return i9;
        }
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j9) {
        try {
            if (this.f12621c != 1 || (this.f12623e && !TextUtils.isEmpty(this.f12625g))) {
                Bundle bundleM12213a = m12213a("getLong", str, String.valueOf(j9));
                if (bundleM12213a != null) {
                    C4510a.m12010b("SPT getLong:return by resultBundle");
                    return bundleM12213a.getLong(C6276i.f19320c, j9);
                }
            } else if (this.f12619a != null) {
                C4510a.m12010b("SPT getLong:return by mBase");
                return this.f12619a.getLong(str, j9);
            }
            return j9;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return j9;
        }
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            if (this.f12621c != 1 || (this.f12623e && !TextUtils.isEmpty(this.f12625g))) {
                Bundle bundleM12213a = m12213a("getString", str, str2);
                if (bundleM12213a != null) {
                    C4510a.m12010b("SPT getString:return by resultBundle");
                    return bundleM12213a.getString(C6276i.f19320c, str2);
                }
            } else if (this.f12619a != null) {
                C4510a.m12010b("SPT getString:return by mBase");
                return this.f12619a.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            C4538a.m12229a(th);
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
            SharedPreferences sharedPreferences = this.f12619a;
            if (sharedPreferences != null) {
                sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f12619a;
            if (sharedPreferences != null) {
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }
}
