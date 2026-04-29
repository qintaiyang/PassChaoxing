package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3926o extends AbstractC3931t {

    /* renamed from: b */
    public String f7824b;

    /* renamed from: c */
    public byte[] f7825c;

    /* renamed from: g */
    public boolean f7829g;

    /* renamed from: e */
    public ArrayList<Header> f7827e = new ArrayList<>();

    /* renamed from: f */
    public Map<String, String> f7828f = new HashMap();

    /* renamed from: d */
    public String f7826d = "application/x-www-form-urlencoded";

    /* renamed from: a */
    public final String m8548a() {
        return this.f7824b;
    }

    /* renamed from: b */
    public final String m8554b(String str) {
        Map<String, String> map = this.f7828f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3926o.class != obj.getClass()) {
            return false;
        }
        C3926o c3926o = (C3926o) obj;
        byte[] bArr = this.f7825c;
        if (bArr == null) {
            if (c3926o.f7825c != null) {
                return false;
            }
        } else if (!bArr.equals(c3926o.f7825c)) {
            return false;
        }
        String str = this.f7824b;
        String str2 = c3926o.f7824b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public final void m8549a(String str) {
        this.f7826d = str;
    }

    /* renamed from: b */
    public final byte[] m8555b() {
        return this.f7825c;
    }

    /* renamed from: c */
    public final String m8556c() {
        return this.f7826d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m8557d() {
        return this.f7827e;
    }

    /* renamed from: e */
    public final boolean m8558e() {
        return this.f7829g;
    }

    public final int hashCode() {
        Map<String, String> map = this.f7828f;
        int iHashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f7828f.get("id").hashCode() + 31) * 31;
        String str = this.f7824b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f7824b, this.f7827e);
    }

    public C3926o(String str) {
        this.f7824b = str;
    }

    /* renamed from: a */
    public final void m8550a(String str, String str2) {
        if (this.f7828f == null) {
            this.f7828f = new HashMap();
        }
        this.f7828f.put(str, str2);
    }

    /* renamed from: a */
    public final void m8551a(Header header) {
        this.f7827e.add(header);
    }

    /* renamed from: a */
    public final void m8552a(boolean z9) {
        this.f7829g = z9;
    }

    /* renamed from: a */
    public final void m8553a(byte[] bArr) {
        this.f7825c = bArr;
    }
}
