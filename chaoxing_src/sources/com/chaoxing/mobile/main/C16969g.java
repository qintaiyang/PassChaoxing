package com.chaoxing.mobile.main;

import android.content.Context;
import com.chaoxing.mobile.util.C22775j0;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16969g {

    /* renamed from: d */
    public static final String f60367d = "moduleCover";

    /* renamed from: e */
    public static final String f60368e = "newVersionCoverInModel";

    /* renamed from: f */
    public static final String f60369f = "moduleNewversionCover";

    /* renamed from: g */
    public static final String f60370g = "newVersionGuidePager00";

    /* renamed from: h */
    public static final String f60371h = "newVersion_3.1.2";

    /* renamed from: i */
    public static final String f60372i = "firstComeCourseCoverView";

    /* renamed from: j */
    public static final String f60373j = "firstCreateNoteCoverView";

    /* renamed from: k */
    public static final String f60374k = "newNoteCoverView_3.2.1";

    /* renamed from: l */
    public static final String f60375l = "newNoteCoverView_3.2.2";

    /* renamed from: m */
    public static final String f60376m = "course_boot_page";

    /* renamed from: n */
    public static final String f60377n = "save_su_ke_dialog";

    /* renamed from: o */
    public static final int f60378o = 1;

    /* renamed from: p */
    public static final int f60379p = 0;

    /* renamed from: q */
    public static final int f60380q = 0;

    /* renamed from: r */
    public static final int f60381r = 1;

    /* renamed from: s */
    public static C16969g f60382s;

    /* renamed from: a */
    public a f60383a;

    /* renamed from: b */
    public int f60384b;

    /* renamed from: c */
    public b f60385c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.g$a */
    public interface a {
        /* renamed from: m5 */
        void mo65780m5();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.g$b */
    public interface b {
        /* renamed from: A1 */
        void mo65781A1(int type);
    }

    /* renamed from: l */
    public static C16969g m65746l() {
        if (f60382s == null) {
            synchronized (C16969g.class) {
                try {
                    if (f60382s == null) {
                        f60382s = new C16969g();
                    }
                } finally {
                }
            }
        }
        return f60382s;
    }

    /* renamed from: A */
    public void m65747A(int mode) {
        this.f60384b = mode;
    }

    /* renamed from: B */
    public boolean m65748B() {
        return C39327a.f143044v != 1;
    }

    /* renamed from: C */
    public boolean m65749C(Context context) {
        return C39327a.f143029g != 1;
    }

    /* renamed from: D */
    public boolean m65750D(Context context) {
        return C39327a.f143026d != 1;
    }

    /* renamed from: E */
    public boolean m65751E() {
        return C39327a.f143043u != 1;
    }

    /* renamed from: F */
    public boolean m65752F() {
        return C39327a.f143045w != 1;
    }

    /* renamed from: G */
    public boolean m65753G() {
        return C39327a.f143046x != 1;
    }

    /* renamed from: H */
    public boolean m65754H() {
        return C39327a.f143042t != 1;
    }

    /* renamed from: a */
    public int m65755a(Context context) {
        return !C26117w.m106867s(C22775j0.m91367f(context, f60373j, "")) ? 1 : 0;
    }

    /* renamed from: b */
    public int m65756b(Context context) {
        return C22775j0.m91364c(context, f60376m, 0);
    }

    /* renamed from: c */
    public int m65757c(Context context) {
        return C26117w.m106867s(C22775j0.m91367f(context, f60372i, "")) ? 0 : 1;
    }

    /* renamed from: d */
    public int m65758d(Context context) {
        return C22775j0.m91364c(context, f60367d, 0);
    }

    /* renamed from: e */
    public int m65759e(Context context) {
        return !C26117w.m106867s(C22775j0.m91367f(context, f60368e, "")) ? 1 : 0;
    }

    /* renamed from: f */
    public int m65760f(Context context) {
        return C26117w.m106867s(C22775j0.m91367f(context, f60371h, "")) ? 0 : 1;
    }

    /* renamed from: g */
    public int m65761g() {
        return this.f60384b;
    }

    /* renamed from: h */
    public int m65762h(Context context) {
        return C26117w.m106867s(C22775j0.m91367f(context, f60374k, "")) ? 0 : 1;
    }

    /* renamed from: i */
    public int m65763i(Context context) {
        return C26117w.m106867s(C22775j0.m91367f(context, f60375l, "")) ? 0 : 1;
    }

    /* renamed from: j */
    public int m65764j(Context context) {
        return !C26117w.m106867s(C22775j0.m91367f(context, f60370g, "")) ? 1 : 0;
    }

    /* renamed from: k */
    public int m65765k(Context context) {
        return C22775j0.m91364c(context, f60377n, 0);
    }

    /* renamed from: m */
    public void m65766m() {
        a aVar = this.f60383a;
        if (aVar != null) {
            aVar.mo65780m5();
        }
    }

    /* renamed from: n */
    public void m65767n(int type) {
        this.f60385c.mo65781A1(type);
    }

    /* renamed from: o */
    public void m65768o(Context context) {
        C22775j0.m91369h(context, f60376m, 1);
        C39327a.f143027e = 1;
    }

    /* renamed from: r */
    public void m65771r(Context context) {
        C22775j0.m91369h(context, f60367d, 1);
        C39327a.f143026d = 1;
    }

    /* renamed from: x */
    public void m65777x(Context context) {
        C22775j0.m91369h(context, f60377n, 1);
        C39327a.f143028f = 1;
    }

    /* renamed from: y */
    public void m65778y(a listener) {
        this.f60383a = listener;
    }

    /* renamed from: z */
    public void m65779z(b onShowNewNoteCoverViewListener) {
        this.f60385c = onShowNewNoteCoverViewListener;
    }

    /* renamed from: p */
    public void m65769p(Context context) {
        C22775j0.m91371j(context, f60372i, C26119y.m106908Y(context));
        C39327a.f143044v = 1;
    }

    /* renamed from: q */
    public void m65770q(Context context) {
        C22775j0.m91371j(context, f60373j, C26119y.m106908Y(context));
    }

    /* renamed from: s */
    public void m65772s(Context context) {
        C22775j0.m91371j(context, f60368e, C26119y.m106908Y(context));
        C39327a.f143029g = 1;
    }

    /* renamed from: t */
    public void m65773t(Context context) {
        C22775j0.m91371j(context, f60371h, C26119y.m106908Y(context));
        C39327a.f143043u = 1;
    }

    /* renamed from: u */
    public void m65774u(Context context) {
        C22775j0.m91371j(context, f60374k, C26119y.m106908Y(context));
        C39327a.f143045w = 1;
    }

    /* renamed from: v */
    public void m65775v(Context context) {
        C22775j0.m91371j(context, f60375l, C26119y.m106908Y(context));
        C39327a.f143046x = 1;
    }

    /* renamed from: w */
    public void m65776w(Context context, int type) {
        C22775j0.m91371j(context, f60370g, C26119y.m106908Y(context));
        C39327a.f143042t = 1;
    }
}
