package cw;

import com.chaoxing.aicore.persistent.message.C5281m;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.scholarship.document.C5644a;
import com.fanzhou.util.w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C5650c {

    /* renamed from: b */
    public static C5650c f17232b;

    /* renamed from: a */
    public InterfaceC5648a f17233a;

    /* renamed from: h */
    public static synchronized C5650c m19047h() {
        try {
            if (f17232b == null) {
                f17232b = new C5650c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f17232b;
    }

    /* renamed from: a */
    public void m19048a(RssFavoriteInfo favoriteInfo) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            interfaceC5648a.m19043g(favoriteInfo);
        }
    }

    /* renamed from: b */
    public C5644a m19049b(Object... params) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            return interfaceC5648a.m19037a(params);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m19050c(Object... params) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            return interfaceC5648a.m19039c(params);
        }
        return false;
    }

    /* renamed from: d */
    public void m19051d(RssFavoriteInfo favoriteInfo) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            interfaceC5648a.m19038b(favoriteInfo);
        }
    }

    /* renamed from: e */
    public void m19052e(String sid, String name, int type) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            interfaceC5648a.m19045i(sid, name, type);
        }
    }

    /* renamed from: f */
    public void m19053f(String sid, String d10, String name, int type) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            interfaceC5648a.m19042f(sid, d10, name, type);
        }
    }

    /* renamed from: g */
    public String m19054g() {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            return interfaceC5648a.m19040d();
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC5648a m19055i() {
        return this.f17233a;
    }

    /* renamed from: j */
    public int m19056j() {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            return interfaceC5648a.m19046j();
        }
        return -1;
    }

    /* renamed from: k */
    public String m19057k() {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        return interfaceC5648a != null ? interfaceC5648a.getUid() : "";
    }

    /* renamed from: l */
    public String m19058l() {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            return interfaceC5648a.getUsername();
        }
        return null;
    }

    /* renamed from: n */
    public boolean m19060n(String id) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            return interfaceC5648a.m19041e(id);
        }
        return false;
    }

    /* renamed from: o */
    public void m19061o(int schoolId, String dxid, String ssid, String d10) {
        InterfaceC5648a interfaceC5648a = this.f17233a;
        if (interfaceC5648a != null) {
            interfaceC5648a.m19044h(schoolId, dxid, ssid, d10);
        }
    }

    /* renamed from: p */
    public void m19062p(InterfaceC5648a scholarshipActionCallback) {
        this.f17233a = scholarshipActionCallback;
    }

    /* renamed from: m */
    public String m19059m() {
        String strM19057k = m19057k();
        if (!w.s(strM19057k) && !strM19057k.equals(C5281m.f15346b)) {
            return m19057k();
        }
        return "unRegister";
    }
}
