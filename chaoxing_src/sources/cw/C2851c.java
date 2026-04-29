package cw;

import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.util.w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2851c {

    /* renamed from: b */
    public static C2851c f3719b;

    /* renamed from: a */
    public InterfaceC2849a f3720a;

    /* renamed from: h */
    public static synchronized C2851c m4056h() {
        try {
            if (f3719b == null) {
                f3719b = new C2851c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3719b;
    }

    /* renamed from: a */
    public void m4057a(RssFavoriteInfo favoriteInfo) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            interfaceC2849a.m4052g(favoriteInfo);
        }
    }

    /* renamed from: b */
    public com.fanzhou.scholarship.document.a m4058b(Object... params) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            return interfaceC2849a.m4046a(params);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m4059c(Object... params) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            return interfaceC2849a.m4048c(params);
        }
        return false;
    }

    /* renamed from: d */
    public void m4060d(RssFavoriteInfo favoriteInfo) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            interfaceC2849a.m4047b(favoriteInfo);
        }
    }

    /* renamed from: e */
    public void m4061e(String sid, String name, int type) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            interfaceC2849a.m4054i(sid, name, type);
        }
    }

    /* renamed from: f */
    public void m4062f(String sid, String d2, String name, int type) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            interfaceC2849a.m4051f(sid, d2, name, type);
        }
    }

    /* renamed from: g */
    public String m4063g() {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            return interfaceC2849a.m4049d();
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC2849a m4064i() {
        return this.f3720a;
    }

    /* renamed from: j */
    public int m4065j() {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            return interfaceC2849a.m4055j();
        }
        return -1;
    }

    /* renamed from: k */
    public String m4066k() {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        return interfaceC2849a != null ? interfaceC2849a.getUid() : "";
    }

    /* renamed from: l */
    public String m4067l() {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            return interfaceC2849a.getUsername();
        }
        return null;
    }

    /* renamed from: n */
    public boolean m4069n(String id) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            return interfaceC2849a.m4050e(id);
        }
        return false;
    }

    /* renamed from: o */
    public void m4070o(int schoolId, String dxid, String ssid, String d2) {
        InterfaceC2849a interfaceC2849a = this.f3720a;
        if (interfaceC2849a != null) {
            interfaceC2849a.m4053h(schoolId, dxid, ssid, d2);
        }
    }

    /* renamed from: p */
    public void m4071p(InterfaceC2849a scholarshipActionCallback) {
        this.f3720a = scholarshipActionCallback;
    }

    /* renamed from: m */
    public String m4068m() {
        String strM4066k = m4066k();
        if (!w.s(strM4066k) && !strM4066k.equals("guest")) {
            return m4066k();
        }
        return "unRegister";
    }
}
