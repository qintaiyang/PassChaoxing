package com.networkbench.agent.impl.util;

import android.util.Log;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29708s {

    /* renamed from: N */
    private static final InterfaceC29242e f112315N = C29243f.m117462a();

    /* renamed from: a */
    public static final int f112316a = 4;

    /* renamed from: b */
    public static final int f112317b = 8;

    /* renamed from: c */
    public static final int f112318c = 128;

    /* renamed from: d */
    public static final int f112319d = 16384;

    /* renamed from: e */
    public static final int f112320e = 32768;

    /* renamed from: f */
    public static final int f112321f = 65536;

    /* renamed from: g */
    public static final int f112322g = 131071;

    /* renamed from: h */
    private static final int f112323h = 1;

    /* renamed from: i */
    private static final int f112324i = 2;

    /* renamed from: j */
    private static final int f112325j = 16;

    /* renamed from: k */
    private static final int f112326k = 32;

    /* renamed from: l */
    private static final int f112327l = 64;

    /* renamed from: m */
    private static final int f112328m = 256;

    /* renamed from: n */
    private static final int f112329n = 512;

    /* renamed from: o */
    private static final int f112330o = 1024;

    /* renamed from: p */
    private static final int f112331p = 2048;

    /* renamed from: q */
    private static final int f112332q = 4096;

    /* renamed from: r */
    private static final int f112333r = 8192;

    /* renamed from: t */
    private boolean f112349t;

    /* renamed from: u */
    private boolean f112350u;

    /* renamed from: v */
    private boolean f112351v;

    /* renamed from: w */
    private boolean f112352w;

    /* renamed from: s */
    private boolean f112348s = false;

    /* renamed from: x */
    private boolean f112353x = true;

    /* renamed from: y */
    private boolean f112354y = false;

    /* renamed from: z */
    private boolean f112355z = true;

    /* renamed from: A */
    private boolean f112334A = false;

    /* renamed from: B */
    private boolean f112335B = false;

    /* renamed from: C */
    private boolean f112336C = true;

    /* renamed from: D */
    private boolean f112337D = true;

    /* renamed from: E */
    private boolean f112338E = true;

    /* renamed from: F */
    private boolean f112339F = false;

    /* renamed from: G */
    private boolean f112340G = false;

    /* renamed from: H */
    private boolean f112341H = false;

    /* renamed from: I */
    private boolean f112342I = false;

    /* renamed from: J */
    private boolean f112343J = false;

    /* renamed from: K */
    private boolean f112344K = false;

    /* renamed from: L */
    private boolean f112345L = false;

    /* renamed from: M */
    private boolean f112346M = false;

    /* renamed from: O */
    private boolean f112347O = false;

    /* renamed from: a */
    public boolean m119992a() {
        return this.f112336C && this.f112337D && this.f112344K;
    }

    /* renamed from: b */
    public boolean m119994b() {
        return this.f112336C && this.f112346M;
    }

    /* renamed from: c */
    public boolean m119996c() {
        return this.f112336C && this.f112337D && this.f112345L;
    }

    /* renamed from: d */
    public void m119997d() {
        C29245h.m117488o("setModuleSwitch : \n" + ("Network Switch is " + this.f112348s + "\nUI Switch is " + this.f112355z + "\nCrash Switch is " + this.f112353x + "\nWebView Switch is " + this.f112354y + "\nsocketdata Switch is " + this.f112349t + "\ncross_app Switch is " + this.f112334A + "\nANR monitor Switch is " + this.f112350u + "\nUserAction Switch  is " + this.f112351v + "\ncdnSwitch Switch  is " + this.f112352w + "\nbetaOn Switch is " + this.f112337D));
    }

    /* renamed from: e */
    public boolean m120000e() {
        return this.f112336C;
    }

    /* renamed from: f */
    public boolean m120002f() {
        return this.f112336C && this.f112348s;
    }

    /* renamed from: g */
    public boolean m120004g() {
        return this.f112336C && this.f112349t;
    }

    /* renamed from: h */
    public boolean m120006h() {
        return this.f112336C && this.f112350u;
    }

    /* renamed from: i */
    public boolean m120008i() {
        return this.f112336C && this.f112351v;
    }

    /* renamed from: j */
    public boolean m120010j() {
        return this.f112336C && this.f112352w;
    }

    /* renamed from: k */
    public boolean m120012k() {
        return this.f112336C && this.f112353x;
    }

    /* renamed from: l */
    public boolean m120014l() {
        return this.f112336C && this.f112338E && this.f112337D;
    }

    /* renamed from: m */
    public boolean m120016m() {
        return this.f112336C && this.f112355z;
    }

    /* renamed from: n */
    public boolean m120018n() {
        return this.f112336C && this.f112354y;
    }

    /* renamed from: o */
    public boolean m120020o() {
        return this.f112336C && this.f112335B && this.f112337D;
    }

    /* renamed from: p */
    public boolean m120022p() {
        return this.f112336C && this.f112355z;
    }

    /* renamed from: a */
    public void m119991a(boolean z11) {
        this.f112341H = z11;
    }

    /* renamed from: b */
    public void m119993b(boolean z11) {
        this.f112342I = z11;
    }

    /* renamed from: c */
    public void m119995c(boolean z11) {
        this.f112343J = z11;
    }

    /* renamed from: e */
    public void m119999e(boolean z11) {
        this.f112348s = z11;
    }

    /* renamed from: f */
    public void m120001f(boolean z11) {
        this.f112349t = z11;
    }

    /* renamed from: g */
    public void m120003g(boolean z11) {
        this.f112350u = z11;
    }

    /* renamed from: h */
    public void m120005h(boolean z11) {
        this.f112351v = z11;
    }

    /* renamed from: i */
    public void m120007i(boolean z11) {
        this.f112352w = z11;
    }

    /* renamed from: j */
    public void m120009j(boolean z11) {
        this.f112353x = z11;
    }

    /* renamed from: k */
    public void m120011k(boolean z11) {
        this.f112354y = z11;
    }

    /* renamed from: l */
    public void m120013l(boolean z11) {
        this.f112355z = z11;
    }

    /* renamed from: m */
    public void m120015m(boolean z11) {
        this.f112334A = z11;
    }

    /* renamed from: n */
    public void m120017n(boolean z11) {
        this.f112337D = z11;
    }

    /* renamed from: o */
    public void m120019o(boolean z11) {
        this.f112335B = z11;
    }

    /* renamed from: p */
    public void m120021p(boolean z11) {
        this.f112338E = z11;
    }

    /* renamed from: q */
    public boolean m120023q() {
        return this.f112336C && this.f112334A;
    }

    /* renamed from: r */
    public boolean m120024r() {
        return this.f112336C && this.f112341H;
    }

    /* renamed from: s */
    public boolean m120025s() {
        return this.f112336C && this.f112342I;
    }

    /* renamed from: t */
    public boolean m120026t() {
        return this.f112336C && this.f112343J;
    }

    /* renamed from: u */
    public boolean m120027u() {
        return this.f112337D;
    }

    /* renamed from: v */
    public boolean m120028v() {
        return this.f112336C && this.f112339F;
    }

    /* renamed from: w */
    public boolean m120029w() {
        return this.f112336C && this.f112340G;
    }

    /* renamed from: a */
    public void m119989a(int i11) {
        m119990a(i11, false);
    }

    /* renamed from: d */
    public void m119998d(boolean z11) {
        this.f112336C = z11;
    }

    /* renamed from: a */
    public void m119990a(int i11, boolean z11) {
        if (!z11 && (i11 < 0 || this.f112347O)) {
            f112315N.mo117454a("启动的时候已经设置过了, 忽略这一次features设置! ");
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o("启动的时候已经设置过了, 忽略这一次features设置! ");
                return;
            }
            return;
        }
        boolean z12 = (i11 & 1) != 0;
        m119999e(z12);
        Log.d("TingYun", "networkModule is " + z12);
        boolean z13 = (i11 & 2) != 0;
        m120013l(z13);
        Log.d("TingYun", "uiModule is " + z13);
        boolean z14 = (i11 & 4) != 0;
        m120009j(z14);
        Log.d("TingYun", "crashModule is " + z14);
        boolean z15 = (i11 & 8) != 0;
        m120011k(z15);
        Log.d("TingYun", "webviewModule is " + z15);
        boolean z16 = (i11 & 16) != 0;
        m120001f(z16);
        Log.d("TingYun", "socketDataModule is " + z16);
        boolean z17 = (i11 & 32) != 0;
        m120015m(z17);
        Log.d("TingYun", "crossAppModule is " + z17);
        boolean z18 = (i11 & 64) != 0;
        m120003g(z18);
        Log.d("TingYun", "anrModule is " + z18);
        boolean z19 = (i11 & 128) != 0;
        m120005h(z19);
        Log.d("TingYun", "userActionModule is " + z19);
        boolean z21 = (i11 & 256) != 0;
        m120007i(z21);
        Log.d("TingYun", "cdnModule is " + z21);
        boolean z22 = (i11 & 512) != 0;
        Log.d("TingYun", "recordModule is " + z22);
        m119991a(z22);
        boolean z23 = (i11 & 1024) != 0;
        Log.d("TingYun", "allTraceCollectModule is " + z23);
        m119993b(z23);
        boolean z24 = (i11 & 2048) != 0;
        StringBuilder sb2 = new StringBuilder();
        boolean z25 = z23;
        sb2.append("violenceModule is ");
        sb2.append(z24);
        Log.d("TingYun", sb2.toString());
        m119995c(z24);
        this.f112339F = (i11 & 4096) != 0;
        Log.d("TingYun", "logModule is " + this.f112339F);
        this.f112340G = (i11 & 8192) != 0;
        Log.d("TingYun", "oomModule is " + this.f112340G);
        this.f112344K = (i11 & 16384) != 0;
        Log.d("TingYun", "batteryModule is " + this.f112344K);
        this.f112345L = (32768 & i11) != 0;
        Log.d("TingYun", "batteryErrorEnabled is " + this.f112345L);
        this.f112346M = (i11 & 65536) != 0;
        Log.d("TingYun", "recordNetworkEnabled is " + this.f112346M);
        if (C29705p.m119822v().m119948k()) {
            C29245h.m117488o("setModuleSwitch : \n" + ("Network Switch is " + z12 + "\nUI Switch is " + z13 + "\nCrash Switch is " + z14 + "\nWebView Switch is " + z15 + "\nsocketdata Switch is " + z16 + "\ncross_app Switch is " + z17 + "\nANR monitor Switch is " + z18 + "\nUserAction Switch  is " + z19 + "\ncdnSwitch Switch  is " + z21 + "\nrecord Switch  is " + z22 + "\nallTraceCollectEnabled Switch  is " + z25 + "\nviolenceSwitch  is " + z24 + "\nbetaOn Switch is " + this.f112337D + "\noomModule Switch is " + this.f112340G + "\nbatteryModuleEnabled Switch is " + this.f112344K + "\nbatteryErrorEnabled Switch is " + this.f112345L + "\nrecordNetworkEnabled Switch is " + this.f112346M));
        }
        this.f112347O = true;
    }
}
