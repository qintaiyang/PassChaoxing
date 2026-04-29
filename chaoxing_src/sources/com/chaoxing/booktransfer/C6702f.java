package com.chaoxing.booktransfer;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.booktransfer.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6702f {

    /* renamed from: c */
    public static final String f20907c = "#";

    /* renamed from: a */
    public String f20908a;

    /* renamed from: b */
    public InetAddress f20909b;

    public C6702f() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6702f c6702f = (C6702f) obj;
        InetAddress inetAddress = this.f20909b;
        if (inetAddress == null) {
            if (c6702f.f20909b != null) {
                return false;
            }
        } else if (!inetAddress.equals(c6702f.f20909b)) {
            return false;
        }
        return true;
    }

    public C6702f(String username, InetAddress ipAddress) {
        this.f20908a = username;
        this.f20909b = ipAddress;
    }

    /* renamed from: a */
    public static C6702f m24505a(String str) {
        C6702f c6702f = new C6702f();
        int iIndexOf = str.indexOf("#");
        try {
            c6702f.f20909b = InetAddress.getByName(str.substring(0, iIndexOf));
        } catch (UnknownHostException e11) {
            e11.printStackTrace();
        }
        c6702f.f20908a = str.substring(iIndexOf + 1);
        return c6702f;
    }

    /* renamed from: b */
    public InetAddress m24506b() {
        return this.f20909b;
    }

    /* renamed from: c */
    public String m24507c() {
        return this.f20908a;
    }

    /* renamed from: d */
    public void m24508d(InetAddress ipAddress) {
        this.f20909b = ipAddress;
    }

    /* renamed from: e */
    public void m24509e(String username) {
        this.f20908a = username;
    }

    public int hashCode() {
        InetAddress inetAddress = this.f20909b;
        return 31 + (inetAddress == null ? 0 : inetAddress.hashCode());
    }

    public String toString() {
        return this.f20909b.toString() + "#" + this.f20908a;
    }
}
