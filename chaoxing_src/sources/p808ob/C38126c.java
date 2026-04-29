package p808ob;

import android.app.Activity;
import android.content.Context;
import com.chaoxing.fanya.aphone.view.WebFloatWindow;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.study.util.C22674c;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ob.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38126c {

    /* renamed from: f */
    public static C38126c f140740f;

    /* renamed from: a */
    public WebFloatWindow f140741a;

    /* renamed from: b */
    public Context f140742b;

    /* renamed from: c */
    public String f140743c = null;

    /* renamed from: d */
    public int f140744d = 0;

    /* renamed from: e */
    public InterfaceC8103d f140745e = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ob.c$a */
    public class a implements WebFloatWindow.InterfaceC7397c {
        public a() {
        }

        @Override // com.chaoxing.fanya.aphone.view.WebFloatWindow.InterfaceC7397c
        public void onClick() {
            if (C26117w.m106867s(C38126c.this.f140743c)) {
                return;
            }
            C38126c.this.m156939f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ob.c$b */
    public class b extends C8115p {
        public b() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (C38126c.this.f140741a != null) {
                C38126c.this.f140741a.m27460k();
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (C38126c.this.f140741a != null) {
                C38126c.this.f140741a.m27454e();
            }
        }
    }

    /* renamed from: e */
    public static C38126c m156937e() {
        if (f140740f == null) {
            synchronized (C38126c.class) {
                try {
                    if (f140740f == null) {
                        f140740f = new C38126c();
                    }
                } finally {
                }
            }
        }
        return f140740f;
    }

    /* renamed from: d */
    public void m156938d() {
        WebFloatWindow webFloatWindow = this.f140741a;
        if (webFloatWindow != null) {
            webFloatWindow.m27458i();
            this.f140741a = null;
            C8104e.m30969l().m30988v(this.f140745e);
        }
        f140740f = null;
    }

    /* renamed from: f */
    public final void m156939f() {
        C22674c.m90872c(this.f140742b, null, this.f140743c);
    }

    /* renamed from: g */
    public void m156940g(Context context, String url, int enabled, int ballType) {
        this.f140742b = context.getApplicationContext();
        this.f140744d = enabled;
        this.f140743c = url;
        C8104e.m30969l().m30971d(this.f140745e);
        WebFloatWindow webFloatWindow = this.f140741a;
        if (webFloatWindow == null) {
            WebFloatWindow webFloatWindow2 = new WebFloatWindow(this.f140742b);
            this.f140741a = webFloatWindow2;
            webFloatWindow2.m27459j(true, ballType);
            this.f140741a.m27460k();
        } else {
            webFloatWindow.m27460k();
        }
        this.f140741a.setOnClickListener(new a());
    }
}
