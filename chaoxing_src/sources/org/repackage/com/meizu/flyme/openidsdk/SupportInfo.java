package org.repackage.com.meizu.flyme.openidsdk;

import android.text.TextUtils;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class SupportInfo {

    /* renamed from: a */
    String f141372a;

    /* renamed from: b */
    Boolean f141373b;

    /* renamed from: a */
    public void m158197a(boolean z11) {
        this.f141373b = Boolean.valueOf(z11);
    }

    /* renamed from: b */
    public void m158200b(String str) {
        this.f141372a = str;
    }

    /* renamed from: a */
    public boolean m158198a() {
        return this.f141373b != null;
    }

    /* renamed from: b */
    public boolean m158201b() {
        Boolean bool = this.f141373b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: a */
    public boolean m158199a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f141372a, str);
    }
}
