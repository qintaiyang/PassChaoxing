package com.hihonor.push.sdk;

import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27191w {

    /* renamed from: a */
    public final String f102329a;

    /* renamed from: b */
    public final int f102330b;

    /* renamed from: a */
    public static C27191w m109308a(String str) {
        return new C27191w(str);
    }

    /* renamed from: a */
    public static int m109307a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C27191w.class != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f102329a, ((C27191w) obj).f102329a);
    }

    public final int hashCode() {
        return this.f102330b;
    }

    public C27191w(String str) {
        this.f102329a = str;
        this.f102330b = m109307a(str);
    }
}
