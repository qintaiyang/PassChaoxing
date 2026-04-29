package com.networkbench.agent.impl.p396e;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p397a.C29310a;
import com.networkbench.agent.impl.p396e.p397a.C29311b;
import com.networkbench.agent.impl.p396e.p397a.C29314e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.p396e.p399c.C29320a;
import com.networkbench.agent.impl.p396e.p399c.C29323d;
import com.networkbench.agent.impl.p396e.p399c.C29324e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29709t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29328g {

    /* renamed from: e */
    private static final C29311b f110784e;

    /* renamed from: f */
    private static final C29310a f110785f;

    /* renamed from: g */
    private static final C29324e f110786g;

    /* renamed from: h */
    private static final C29314e f110787h;

    /* renamed from: i */
    private static boolean f110788i;

    /* renamed from: b */
    private static final InterfaceC29242e f110781b = C29243f.m117462a();

    /* renamed from: a */
    static final C29319c f110780a = new C29319c();

    /* renamed from: c */
    private static final C29320a f110782c = new C29320a();

    /* renamed from: d */
    private static final C29323d f110783d = new C29323d();

    /* renamed from: a */
    public static void m118042a() {
        f110781b.mo117454a("Measurement Engine initialized.");
        C29680ae.m119555c();
        C29319c c29319c = f110780a;
        c29319c.m118027a(f110782c);
        c29319c.m118027a(f110783d);
        C29311b c29311b = f110784e;
        c29319c.m118026a(c29311b);
        C29310a c29310a = f110785f;
        c29319c.m118026a(c29310a);
        c29319c.m118027a(f110786g);
        C29314e c29314e = f110787h;
        c29319c.m118026a(c29314e);
        Harvest.addHarvestListener(c29310a);
        Harvest.addHarvestListener(c29311b);
        Harvest.addHarvestListener(c29314e);
    }

    /* renamed from: c */
    public static void m118047c() {
        f110780a.m118025a();
    }

    /* renamed from: d */
    private static void m118048d() {
        if (f110788i) {
            m118047c();
        }
    }

    static {
        C29311b c29311b = new C29311b();
        f110784e = c29311b;
        C29310a c29310a = new C29310a();
        f110785f = c29310a;
        f110786g = new C29324e();
        f110787h = new C29314e(c29310a, c29311b);
        f110788i = true;
    }

    /* renamed from: b */
    public static void m118046b() {
        C29680ae.m119557d();
        f110781b.mo117454a("Measurement Engine shutting down.");
        C29319c c29319c = f110780a;
        c29319c.m118029b(f110782c);
        c29319c.m118029b(f110783d);
        c29319c.m118028b(f110784e);
        c29319c.m118028b(f110785f);
        c29319c.m118029b(f110786g);
        c29319c.m118028b(f110787h);
    }

    /* renamed from: a */
    public static void m118043a(C29316a c29316a) {
        if (c29316a != null && !C29709t.m120051d(c29316a.m117993f())) {
            f110783d.m118034a(c29316a);
            m118048d();
        } else {
            f110781b.mo117460d("TransactionMeasurement is null or hosname isNewlensHostName ");
        }
    }

    /* renamed from: a */
    public static void m118044a(C29318c c29318c) {
        if (c29318c == null) {
            f110781b.mo117460d("TransactionData is null. HttpError measurement not created.");
        } else {
            if (c29318c.m118022c()) {
                return;
            }
            f110786g.mo118032a(c29318c);
        }
    }

    /* renamed from: a */
    public static void m118045a(boolean z11) {
        f110788i = z11;
    }
}
