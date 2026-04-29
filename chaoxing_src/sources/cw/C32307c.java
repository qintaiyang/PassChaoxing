package cw;

import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C32307c {

    /* renamed from: b */
    public static C32307c f124764b;

    /* renamed from: a */
    public InterfaceC32305a f124765a;

    /* renamed from: h */
    public static synchronized C32307c m131657h() {
        try {
            if (f124764b == null) {
                f124764b = new C32307c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f124764b;
    }

    /* renamed from: a */
    public void m131658a(RssFavoriteInfo favoriteInfo) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            interfaceC32305a.mo131653g(favoriteInfo);
        }
    }

    /* renamed from: b */
    public C25893a m131659b(Object... params) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            return interfaceC32305a.mo131647a(params);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m131660c(Object... params) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            return interfaceC32305a.mo131649c(params);
        }
        return false;
    }

    /* renamed from: d */
    public void m131661d(RssFavoriteInfo favoriteInfo) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            interfaceC32305a.mo131648b(favoriteInfo);
        }
    }

    /* renamed from: e */
    public void m131662e(String sid, String name, int type) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            interfaceC32305a.mo131655i(sid, name, type);
        }
    }

    /* renamed from: f */
    public void m131663f(String sid, String d11, String name, int type) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            interfaceC32305a.mo131652f(sid, d11, name, type);
        }
    }

    /* renamed from: g */
    public String m131664g() {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            return interfaceC32305a.mo131650d();
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC32305a m131665i() {
        return this.f124765a;
    }

    /* renamed from: j */
    public int m131666j() {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            return interfaceC32305a.mo131656j();
        }
        return -1;
    }

    /* renamed from: k */
    public String m131667k() {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        return interfaceC32305a != null ? interfaceC32305a.getUid() : "";
    }

    /* renamed from: l */
    public String m131668l() {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            return interfaceC32305a.getUsername();
        }
        return null;
    }

    /* renamed from: n */
    public boolean m131670n(String id2) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            return interfaceC32305a.mo131651e(id2);
        }
        return false;
    }

    /* renamed from: o */
    public void m131671o(int schoolId, String dxid, String ssid, String d11) {
        InterfaceC32305a interfaceC32305a = this.f124765a;
        if (interfaceC32305a != null) {
            interfaceC32305a.mo131654h(schoolId, dxid, ssid, d11);
        }
    }

    /* renamed from: p */
    public void m131672p(InterfaceC32305a scholarshipActionCallback) {
        this.f124765a = scholarshipActionCallback;
    }

    /* renamed from: m */
    public String m131669m() {
        String strM131667k = m131667k();
        if (!C26117w.m106867s(strM131667k) && !strM131667k.equals("guest")) {
            return m131667k();
        }
        return "unRegister";
    }
}
