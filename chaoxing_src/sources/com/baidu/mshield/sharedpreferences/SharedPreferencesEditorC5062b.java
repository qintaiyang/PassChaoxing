package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5070g;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.sharedpreferences.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesEditorC5062b implements SharedPreferences.Editor {

    /* renamed from: a */
    public SharedPreferences.Editor f14340a;

    /* renamed from: b */
    public Context f14341b;

    /* renamed from: c */
    public int f14342c;

    /* renamed from: d */
    public String f14343d;

    /* renamed from: e */
    public boolean f14344e;

    /* renamed from: f */
    public String f14345f;

    /* renamed from: a */
    public final Bundle m15493a(Bundle bundle) {
        try {
            C5036a.m15291b("SPT callProviderPut:" + bundle);
            bundle.putString("pref_name", this.f14343d);
            return this.f14344e ? TextUtils.isEmpty(this.f14345f) ? C5070g.m15556a(this.f14341b, "CallPreferences", bundle) : C5070g.m15558a(this.f14341b, "CallPreferences", bundle, this.f14345f) : C5070g.m15556a(this.f14341b, "CallPreferences", bundle);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return null;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        SharedPreferences.Editor editor;
        if (this.f14342c == 1) {
            if ((!this.f14344e || TextUtils.isEmpty(this.f14345f)) && (editor = this.f14340a) != null) {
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
        if (this.f14342c != 1 || ((this.f14344e && !TextUtils.isEmpty(this.f14345f)) || (editor = this.f14340a) == null)) {
            return true;
        }
        return editor.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z11) {
        try {
            if (this.f14342c != 1 || (this.f14344e && !TextUtils.isEmpty(this.f14345f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putBoolean");
                bundle.putString("key", str);
                bundle.putBoolean("value", z11);
                m15493a(bundle);
                return this;
            }
            if (this.f14340a != null) {
                C5036a.m15291b("SPT putBoolean:put by mBase");
                SharedPreferences.Editor editor = this.f14340a;
                if (editor != null) {
                    editor.putBoolean(str, z11);
                }
            }
            return this;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f11) {
        try {
            if (this.f14342c != 1 || (this.f14344e && !TextUtils.isEmpty(this.f14345f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putFloat");
                bundle.putString("key", str);
                bundle.putFloat("value", f11);
                m15493a(bundle);
                return this;
            }
            if (this.f14340a != null) {
                C5036a.m15291b("SPT putFloat:put by mBase");
                SharedPreferences.Editor editor = this.f14340a;
                if (editor != null) {
                    editor.putFloat(str, f11);
                }
            }
            return this;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i11) {
        try {
            if (this.f14342c != 1 || (this.f14344e && !TextUtils.isEmpty(this.f14345f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putInt");
                bundle.putString("key", str);
                bundle.putInt("value", i11);
                m15493a(bundle);
                return this;
            }
            if (this.f14340a != null) {
                C5036a.m15291b("SPT putInt:put by mBase");
                SharedPreferences.Editor editor = this.f14340a;
                if (editor != null) {
                    editor.putInt(str, i11);
                }
            }
            return this;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j11) {
        try {
            if (this.f14342c != 1 || (this.f14344e && !TextUtils.isEmpty(this.f14345f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putLong");
                bundle.putString("key", str);
                bundle.putLong("value", j11);
                m15493a(bundle);
                return this;
            }
            if (this.f14340a != null) {
                C5036a.m15291b("SPT putLong:put by mBase");
                SharedPreferences.Editor editor = this.f14340a;
                if (editor != null) {
                    editor.putLong(str, j11);
                }
            }
            return this;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.f14342c != 1 || (this.f14344e && !TextUtils.isEmpty(this.f14345f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putString");
                bundle.putString("key", str);
                bundle.putString("value", str2);
                m15493a(bundle);
                return this;
            }
            if (this.f14340a != null) {
                C5036a.m15291b("SPT putString:put by mBase");
                SharedPreferences.Editor editor = this.f14340a;
                if (editor != null) {
                    editor.putString(str, str2);
                }
            }
            return this;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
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

    public SharedPreferencesEditorC5062b(Context context, SharedPreferences.Editor editor, String str, boolean z11, int i11, String str2) {
        this.f14341b = context;
        this.f14340a = editor;
        this.f14342c = i11;
        this.f14343d = str;
        this.f14344e = z11;
        this.f14345f = str2;
    }
}
