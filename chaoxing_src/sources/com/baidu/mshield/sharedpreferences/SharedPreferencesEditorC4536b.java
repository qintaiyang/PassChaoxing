package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4544g;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.sharedpreferences.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesEditorC4536b implements SharedPreferences.Editor {

    /* renamed from: a */
    public SharedPreferences.Editor f12613a;

    /* renamed from: b */
    public Context f12614b;

    /* renamed from: c */
    public int f12615c;

    /* renamed from: d */
    public String f12616d;

    /* renamed from: e */
    public boolean f12617e;

    /* renamed from: f */
    public String f12618f;

    /* renamed from: a */
    public final Bundle m12212a(Bundle bundle) {
        try {
            C4510a.m12010b("SPT callProviderPut:" + bundle);
            bundle.putString("pref_name", this.f12616d);
            return this.f12617e ? TextUtils.isEmpty(this.f12618f) ? C4544g.m12275a(this.f12614b, "CallPreferences", bundle) : C4544g.m12277a(this.f12614b, "CallPreferences", bundle, this.f12618f) : C4544g.m12275a(this.f12614b, "CallPreferences", bundle);
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return null;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        SharedPreferences.Editor editor;
        if (this.f12615c == 1) {
            if ((!this.f12617e || TextUtils.isEmpty(this.f12618f)) && (editor = this.f12613a) != null) {
                editor.apply();
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        throw new RuntimeException("This editor not allow to call clear.");
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        SharedPreferences.Editor editor;
        if (this.f12615c != 1 || ((this.f12617e && !TextUtils.isEmpty(this.f12618f)) || (editor = this.f12613a) == null)) {
            return true;
        }
        return editor.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z9) {
        try {
            if (this.f12615c != 1 || (this.f12617e && !TextUtils.isEmpty(this.f12618f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putBoolean");
                bundle.putString("key", str);
                bundle.putBoolean("value", z9);
                m12212a(bundle);
                return this;
            }
            if (this.f12613a != null) {
                C4510a.m12010b("SPT putBoolean:put by mBase");
                SharedPreferences.Editor editor = this.f12613a;
                if (editor != null) {
                    editor.putBoolean(str, z9);
                }
            }
            return this;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f10) {
        try {
            if (this.f12615c != 1 || (this.f12617e && !TextUtils.isEmpty(this.f12618f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putFloat");
                bundle.putString("key", str);
                bundle.putFloat("value", f10);
                m12212a(bundle);
                return this;
            }
            if (this.f12613a != null) {
                C4510a.m12010b("SPT putFloat:put by mBase");
                SharedPreferences.Editor editor = this.f12613a;
                if (editor != null) {
                    editor.putFloat(str, f10);
                }
            }
            return this;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i9) {
        try {
            if (this.f12615c != 1 || (this.f12617e && !TextUtils.isEmpty(this.f12618f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putInt");
                bundle.putString("key", str);
                bundle.putInt("value", i9);
                m12212a(bundle);
                return this;
            }
            if (this.f12613a != null) {
                C4510a.m12010b("SPT putInt:put by mBase");
                SharedPreferences.Editor editor = this.f12613a;
                if (editor != null) {
                    editor.putInt(str, i9);
                }
            }
            return this;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j9) {
        try {
            if (this.f12615c != 1 || (this.f12617e && !TextUtils.isEmpty(this.f12618f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putLong");
                bundle.putString("key", str);
                bundle.putLong("value", j9);
                m12212a(bundle);
                return this;
            }
            if (this.f12613a != null) {
                C4510a.m12010b("SPT putLong:put by mBase");
                SharedPreferences.Editor editor = this.f12613a;
                if (editor != null) {
                    editor.putLong(str, j9);
                }
            }
            return this;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.f12615c != 1 || (this.f12617e && !TextUtils.isEmpty(this.f12618f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putString");
                bundle.putString("key", str);
                bundle.putString("value", str2);
                m12212a(bundle);
                return this;
            }
            if (this.f12613a != null) {
                C4510a.m12010b("SPT putString:put by mBase");
                SharedPreferences.Editor editor = this.f12613a;
                if (editor != null) {
                    editor.putString(str, str2);
                }
            }
            return this;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        throw new RuntimeException("This editor not allow to call putStringSet.");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        throw new RuntimeException("This editor not allow to call remove.");
    }

    public SharedPreferencesEditorC4536b(Context context, SharedPreferences.Editor editor, String str, boolean z9, int i9, String str2) {
        this.f12614b = context;
        this.f12613a = editor;
        this.f12615c = i9;
        this.f12616d = str;
        this.f12617e = z9;
        this.f12618f = str2;
    }
}
