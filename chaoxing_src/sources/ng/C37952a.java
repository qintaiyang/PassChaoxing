package ng;

import android.app.Activity;
import android.content.Context;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ng.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37952a {

    /* renamed from: b */
    public static volatile C37952a f140199b = null;

    /* renamed from: c */
    public static final String f140200c = "sp_speed_class_";

    /* renamed from: d */
    public static final String f140201d = "webUrl";

    /* renamed from: a */
    public Activity f140202a;

    /* renamed from: a */
    public static C37952a m156319a() {
        if (f140199b == null) {
            synchronized (C37952a.class) {
                try {
                    if (f140199b == null) {
                        f140199b = new C37952a();
                    }
                } finally {
                }
            }
        }
        return f140199b;
    }

    /* renamed from: b */
    public final boolean m156320b(Context context) {
        if ((this.f140202a instanceof WebAppViewerActivity) && ((C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) || C16621d3.m64609c())) {
            return true;
        }
        if (this.f140202a == null) {
            C33960f.m137137m(m156321c(context));
        }
        return false;
    }

    /* renamed from: c */
    public String m156321c(Context context) {
        return C33967m.m137208o(context, f140200c, m156322d(f140201d), "");
    }

    /* renamed from: d */
    public String m156322d(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: e */
    public Activity m156323e() {
        return this.f140202a;
    }

    /* renamed from: g */
    public void m156325g(Context context, String pptWebUrl) {
        C33967m.m137187A(context, f140200c, m156322d(f140201d), pptWebUrl);
    }

    /* renamed from: h */
    public void m156326h(Activity webActivity) {
        this.f140202a = webActivity;
    }

    /* renamed from: f */
    public boolean m156324f(Context context) {
        return m156320b(context);
    }
}
