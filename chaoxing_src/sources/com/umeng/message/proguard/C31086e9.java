package com.umeng.message.proguard;

import android.graphics.Bitmap;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.e9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31086e9 {

    /* renamed from: a */
    public final C31119h9 f119884a;

    /* renamed from: b */
    public final String f119885b;

    /* renamed from: c */
    public final Bitmap f119886c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C31086e9)) {
            return false;
        }
        C31086e9 c31086e9 = (C31086e9) obj;
        if (hashCode() != c31086e9.hashCode()) {
            return false;
        }
        return TextUtils.equals(this.f119885b, c31086e9.f119885b);
    }

    public final int hashCode() {
        String str = this.f119885b;
        return str != null ? str.hashCode() : super.hashCode();
    }

    public C31086e9(C31119h9 c31119h9, Bitmap bitmap) {
        this.f119884a = c31119h9;
        this.f119885b = c31119h9.f119945b.optString("sid");
        this.f119886c = bitmap;
    }
}
