package p876q7;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q7.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39232f implements InterfaceC39233g {

    /* renamed from: f */
    public static final String f142568f = "cxai_keyboard";

    /* renamed from: a */
    public boolean f142569a = false;

    /* renamed from: b */
    public int f142570b = m159660f();

    /* renamed from: c */
    public C39231e f142571c;

    /* renamed from: d */
    public DialogC39230d f142572d;

    /* renamed from: e */
    public InterfaceC39233g f142573e;

    /* renamed from: m */
    public static void m159662m(int i11) {
        if (i11 <= 0) {
            return;
        }
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f142568f).edit().putInt(RimeInputLayout.f24680o, i11).apply();
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: a */
    public void mo159635a() {
        InterfaceC39233g interfaceC39233g = this.f142573e;
        if (interfaceC39233g != null) {
            interfaceC39233g.mo159635a();
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: b */
    public void mo159636b() {
        InterfaceC39233g interfaceC39233g = this.f142573e;
        if (interfaceC39233g != null) {
            interfaceC39233g.mo159636b();
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: c */
    public void mo159637c(int i11) {
        InterfaceC39233g interfaceC39233g = this.f142573e;
        if (interfaceC39233g != null) {
            interfaceC39233g.mo159637c(i11);
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: d */
    public void mo21743d(boolean z11) {
        if (this.f142569a) {
            this.f142569a = false;
            InterfaceC39233g interfaceC39233g = this.f142573e;
            if (interfaceC39233g != null) {
                interfaceC39233g.mo21743d(z11);
            }
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: e */
    public void mo21744e(int i11, boolean z11) {
        boolean z12;
        if (i11 != this.f142570b) {
            this.f142570b = i11;
            m159662m(i11);
            z12 = true;
        } else {
            z12 = false;
        }
        if (!this.f142569a || z12) {
            this.f142569a = true;
            InterfaceC39233g interfaceC39233g = this.f142573e;
            if (interfaceC39233g != null) {
                interfaceC39233g.mo21744e(i11, z11 && !z12);
            }
        }
    }

    /* renamed from: g */
    public int m159663g() {
        return this.f142570b;
    }

    /* renamed from: i */
    public final void m159664i(Context context) {
        DialogC39230d dialogC39230d = new DialogC39230d(context);
        this.f142572d = dialogC39230d;
        dialogC39230d.m159655e();
        this.f142572d.m159654d(this);
    }

    /* renamed from: j */
    public final void m159665j(View view) {
        C39231e c39231e = new C39231e(view);
        this.f142571c = c39231e;
        c39231e.m159659d(this);
    }

    /* renamed from: k */
    public boolean m159666k() {
        return this.f142569a;
    }

    /* renamed from: l */
    public void m159667l() {
        C39231e c39231e = this.f142571c;
        if (c39231e != null) {
            c39231e.m159657b();
        }
        DialogC39230d dialogC39230d = this.f142572d;
        if (dialogC39230d != null) {
            dialogC39230d.m159653c();
        }
        this.f142573e = null;
    }

    /* renamed from: n */
    public void m159668n(boolean z11) {
        C39231e c39231e = this.f142571c;
        if (c39231e != null) {
            c39231e.m159658c(z11);
        }
        if (z11) {
            return;
        }
        this.f142569a = false;
    }

    /* renamed from: o */
    public void m159669o(InterfaceC39233g interfaceC39233g) {
        this.f142573e = interfaceC39233g;
    }

    public C39232f(Context context, View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            m159665j(view);
        } else {
            m159664i(context);
        }
    }

    /* renamed from: f */
    public static int m159660f() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f142568f).getInt(RimeInputLayout.f24680o, 0);
    }

    /* renamed from: h */
    public static boolean m159661h(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier > 0) {
            return resources.getBoolean(identifier);
        }
        return false;
    }
}
