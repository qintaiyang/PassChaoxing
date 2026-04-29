package com.alibaba.sdk.android.httpdns.p069k;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3826c extends Exception {

    /* renamed from: a */
    private final int f7503a;

    /* renamed from: a */
    public int m8265a() {
        return this.f7503a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3826c c3826c = (C3826c) obj;
            if (this.f7503a == c3826c.f7503a && getMessage().equals(c3826c.getMessage())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C3826c m8263a(int i9, String str) {
        return new C3826c(i9, m8264a(str));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7503a), getMessage()});
    }

    private C3826c(int i9, String str) {
        super(str);
        this.f7503a = i9;
    }

    /* renamed from: a */
    private static String m8264a(String str) {
        try {
            return new JSONObject(str).getString(TombstoneParser.f24050v);
        } catch (JSONException unused) {
            return str;
        }
    }

    /* renamed from: b */
    public boolean m8267b() {
        String message = getMessage();
        if (!"UnsignedInterfaceDisabled".equals(message) && !"SignatureExpired".equals(message) && !"InvalidSignature".equals(message) && !"InvalidAccount".equals(message) && !"AccountNotExists".equals(message) && !"InvalidDuration".equals(message) && !"InvalidHost".equals(message)) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public boolean m8268c() {
        String message = getMessage();
        if (!"UnsignedInterfaceDisabled".equals(message) && !"SignatureExpired".equals(message) && !"InvalidSignature".equals(message) && !"InvalidAccount".equals(message) && !"AccountNotExists".equals(message) && !"InvalidDuration".equals(message) && !"InvalidHost".equals(message)) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m8266a() {
        String message = getMessage();
        return "UnsignedInterfaceDisabled".equals(message) || "InvalidAccount".equals(message) || "AccountNotExists".equals(message);
    }
}
