package p324q7;

import a5.b;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q7.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6701f implements InterfaceC6702g {

    /* renamed from: f */
    public static final String f20244f = "cxai_keyboard";

    /* renamed from: a */
    public boolean f20245a = false;

    /* renamed from: b */
    public int f20246b = m22110f();

    /* renamed from: c */
    public C6700e f20247c;

    /* renamed from: d */
    public DialogC6699d f20248d;

    /* renamed from: e */
    public InterfaceC6702g f20249e;

    /* renamed from: m */
    public static void m22112m(int i9) {
        if (i9 <= 0) {
            return;
        }
        SharedPreferencesC5136g.m15555h(b.f().g(), f20244f).edit().putInt("keyboard_height", i9).apply();
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: a */
    public void mo22085a() {
        InterfaceC6702g interfaceC6702g = this.f20249e;
        if (interfaceC6702g != null) {
            interfaceC6702g.mo22085a();
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: b */
    public void mo22086b() {
        InterfaceC6702g interfaceC6702g = this.f20249e;
        if (interfaceC6702g != null) {
            interfaceC6702g.mo22086b();
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: c */
    public void mo22087c(int i9) {
        InterfaceC6702g interfaceC6702g = this.f20249e;
        if (interfaceC6702g != null) {
            interfaceC6702g.mo22087c(i9);
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: d */
    public void mo18495d(boolean z9) {
        if (this.f20245a) {
            this.f20245a = false;
            InterfaceC6702g interfaceC6702g = this.f20249e;
            if (interfaceC6702g != null) {
                interfaceC6702g.mo18495d(z9);
            }
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: e */
    public void mo18496e(int i9, boolean z9) {
        boolean z10;
        if (i9 != this.f20246b) {
            this.f20246b = i9;
            m22112m(i9);
            z10 = true;
        } else {
            z10 = false;
        }
        if (!this.f20245a || z10) {
            this.f20245a = true;
            InterfaceC6702g interfaceC6702g = this.f20249e;
            if (interfaceC6702g != null) {
                interfaceC6702g.mo18496e(i9, z9 && !z10);
            }
        }
    }

    /* renamed from: g */
    public int m22113g() {
        return this.f20246b;
    }

    /* renamed from: i */
    public final void m22114i(Context context) {
        DialogC6699d dialogC6699d = new DialogC6699d(context);
        this.f20248d = dialogC6699d;
        dialogC6699d.m22105e();
        this.f20248d.m22104d(this);
    }

    /* renamed from: j */
    public final void m22115j(View view) {
        C6700e c6700e = new C6700e(view);
        this.f20247c = c6700e;
        c6700e.m22109d(this);
    }

    /* renamed from: k */
    public boolean m22116k() {
        return this.f20245a;
    }

    /* renamed from: l */
    public void m22117l() {
        C6700e c6700e = this.f20247c;
        if (c6700e != null) {
            c6700e.m22107b();
        }
        DialogC6699d dialogC6699d = this.f20248d;
        if (dialogC6699d != null) {
            dialogC6699d.m22103c();
        }
        this.f20249e = null;
    }

    /* renamed from: n */
    public void m22118n(boolean z9) {
        C6700e c6700e = this.f20247c;
        if (c6700e != null) {
            c6700e.m22108c(z9);
        }
        if (z9) {
            return;
        }
        this.f20245a = false;
    }

    /* renamed from: o */
    public void m22119o(InterfaceC6702g interfaceC6702g) {
        this.f20249e = interfaceC6702g;
    }

    public C6701f(Context context, View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            m22115j(view);
        } else {
            m22114i(context);
        }
    }

    /* renamed from: f */
    public static int m22110f() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), f20244f).getInt("keyboard_height", 0);
    }

    /* renamed from: h */
    public static boolean m22111h(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier > 0) {
            return resources.getBoolean(identifier);
        }
        return false;
    }
}
