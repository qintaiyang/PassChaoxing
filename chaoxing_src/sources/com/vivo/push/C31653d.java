package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.util.C31802u;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31653d {

    /* renamed from: a */
    private Bundle f121382a;

    /* renamed from: b */
    private String f121383b;

    /* renamed from: c */
    private String f121384c;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C31653d m127752a(Intent intent) {
        String string;
        if (intent == null) {
            C31802u.m128134a("BundleWapper", "create error : intent is null");
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            string = extras.getString("client_pkgname");
            if (TextUtils.isEmpty(string)) {
                string = null;
            }
        }
        if (TextUtils.isEmpty(string)) {
            C31802u.m128143b("BundleWapper", "create warning: pkgName is null");
        }
        String str = intent.getPackage();
        if (TextUtils.isEmpty(str)) {
            String packageName = intent.getComponent() != null ? intent.getComponent().getPackageName() : null;
            if (TextUtils.isEmpty(packageName)) {
                C31802u.m128143b("BundleWapper", "create warning: targetPkgName is null");
            }
            str = packageName;
        }
        return new C31653d(string, str, extras);
    }

    /* renamed from: b */
    public final int m127762b(String str, int i11) {
        Bundle bundle = this.f121382a;
        return bundle == null ? i11 : bundle.getInt(str, i11);
    }

    /* renamed from: b */
    public final byte[] m127765b(String str) {
        Bundle bundle = this.f121382a;
        if (bundle == null) {
            return null;
        }
        return bundle.getByteArray(str);
    }

    /* renamed from: c */
    public final ArrayList<String> m127766c(String str) {
        Bundle bundle = this.f121382a;
        if (bundle == null) {
            return null;
        }
        return bundle.getStringArrayList(str);
    }

    /* renamed from: d */
    public final Serializable m127767d(String str) {
        Bundle bundle = this.f121382a;
        if (bundle == null) {
            return null;
        }
        return bundle.getSerializable(str);
    }

    /* renamed from: e */
    public final boolean m127768e(String str) {
        Bundle bundle = this.f121382a;
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean(str, false);
    }

    public C31653d(String str, String str2, Bundle bundle) {
        this.f121383b = str;
        this.f121384c = str2;
        this.f121382a = bundle;
    }

    /* renamed from: b */
    public final long m127763b(String str, long j11) {
        Bundle bundle = this.f121382a;
        return bundle == null ? j11 : bundle.getLong(str, j11);
    }

    /* renamed from: b */
    public final Bundle m127764b() {
        return this.f121382a;
    }

    /* renamed from: a */
    public final void m127755a(String str, int i11) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putInt(str, i11);
    }

    /* renamed from: a */
    public final void m127756a(String str, long j11) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putLong(str, j11);
    }

    /* renamed from: a */
    public final void m127758a(String str, String str2) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putString(str, str2);
    }

    /* renamed from: a */
    public final void m127761a(String str, byte[] bArr) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putByteArray(str, bArr);
    }

    /* renamed from: a */
    public final void m127757a(String str, Serializable serializable) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putSerializable(str, serializable);
    }

    /* renamed from: a */
    public final void m127760a(String str, boolean z11) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putBoolean(str, z11);
    }

    /* renamed from: a */
    public final void m127759a(String str, ArrayList<String> arrayList) {
        if (this.f121382a == null) {
            this.f121382a = new Bundle();
        }
        this.f121382a.putStringArrayList(str, arrayList);
    }

    /* renamed from: a */
    public final String m127754a(String str) {
        Bundle bundle = this.f121382a;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str);
    }

    /* renamed from: a */
    public final String m127753a() {
        return this.f121383b;
    }
}
