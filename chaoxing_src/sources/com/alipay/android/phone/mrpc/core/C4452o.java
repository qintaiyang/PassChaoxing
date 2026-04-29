package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4452o extends AbstractC4457t {

    /* renamed from: b */
    public String f9551b;

    /* renamed from: c */
    public byte[] f9552c;

    /* renamed from: g */
    public boolean f9556g;

    /* renamed from: e */
    public ArrayList<Header> f9554e = new ArrayList<>();

    /* renamed from: f */
    public Map<String, String> f9555f = new HashMap();

    /* renamed from: d */
    public String f9553d = "application/x-www-form-urlencoded";

    /* renamed from: a */
    public final String m11830a() {
        return this.f9551b;
    }

    /* renamed from: b */
    public final String m11836b(String str) {
        Map<String, String> map = this.f9555f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4452o.class != obj.getClass()) {
            return false;
        }
        C4452o c4452o = (C4452o) obj;
        byte[] bArr = this.f9552c;
        if (bArr == null) {
            if (c4452o.f9552c != null) {
                return false;
            }
        } else if (!bArr.equals(c4452o.f9552c)) {
            return false;
        }
        String str = this.f9551b;
        String str2 = c4452o.f9551b;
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
    public final void m11831a(String str) {
        this.f9553d = str;
    }

    /* renamed from: b */
    public final byte[] m11837b() {
        return this.f9552c;
    }

    /* renamed from: c */
    public final String m11838c() {
        return this.f9553d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m11839d() {
        return this.f9554e;
    }

    /* renamed from: e */
    public final boolean m11840e() {
        return this.f9556g;
    }

    public final int hashCode() {
        Map<String, String> map = this.f9555f;
        int iHashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f9555f.get("id").hashCode() + 31) * 31;
        String str = this.f9551b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f9551b, this.f9554e);
    }

    public C4452o(String str) {
        this.f9551b = str;
    }

    /* renamed from: a */
    public final void m11832a(String str, String str2) {
        if (this.f9555f == null) {
            this.f9555f = new HashMap();
        }
        this.f9555f.put(str, str2);
    }

    /* renamed from: a */
    public final void m11833a(Header header) {
        this.f9554e.add(header);
    }

    /* renamed from: a */
    public final void m11834a(boolean z11) {
        this.f9556g = z11;
    }

    /* renamed from: a */
    public final void m11835a(byte[] bArr) {
        this.f9552c = bArr;
    }
}
