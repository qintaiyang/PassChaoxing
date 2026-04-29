package com.alibaba.sdk.android.httpdns.p102k;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4352c extends Exception {

    /* renamed from: a */
    private final int f9230a;

    /* renamed from: a */
    public int m11547a() {
        return this.f9230a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4352c c4352c = (C4352c) obj;
            if (this.f9230a == c4352c.f9230a && getMessage().equals(c4352c.getMessage())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C4352c m11545a(int i11, String str) {
        return new C4352c(i11, m11546a(str));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9230a), getMessage()});
    }

    private C4352c(int i11, String str) {
        super(str);
        this.f9230a = i11;
    }

    /* renamed from: a */
    private static String m11546a(String str) {
        try {
            return new JSONObject(str).getString("code");
        } catch (JSONException unused) {
            return str;
        }
    }

    /* renamed from: b */
    public boolean m11549b() {
        String message = getMessage();
        if (!"UnsignedInterfaceDisabled".equals(message) && !"SignatureExpired".equals(message) && !"InvalidSignature".equals(message) && !"InvalidAccount".equals(message) && !"AccountNotExists".equals(message) && !"InvalidDuration".equals(message) && !"InvalidHost".equals(message)) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public boolean m11550c() {
        String message = getMessage();
        if (!"UnsignedInterfaceDisabled".equals(message) && !"SignatureExpired".equals(message) && !"InvalidSignature".equals(message) && !"InvalidAccount".equals(message) && !"AccountNotExists".equals(message) && !"InvalidDuration".equals(message) && !"InvalidHost".equals(message)) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m11548a() {
        String message = getMessage();
        return "UnsignedInterfaceDisabled".equals(message) || "InvalidAccount".equals(message) || "AccountNotExists".equals(message);
    }
}
