package cn.com.chinatelecom.account.api.p036b;

import android.content.Context;
import android.net.Network;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.C2717b;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC2723c;
import cn.com.chinatelecom.account.api.p035a.C2716d;
import cn.com.chinatelecom.account.api.p037c.C2725b;
import cn.com.chinatelecom.account.api.p037c.C2726c;
import cn.com.chinatelecom.account.api.p037c.C2730g;
import cn.com.chinatelecom.account.api.p037c.C2731h;
import cn.com.chinatelecom.account.api.p038d.C2733a;
import cn.com.chinatelecom.account.api.p038d.C2734b;
import cn.com.chinatelecom.account.api.p038d.C2736d;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2740h;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2718a {

    /* renamed from: a */
    private static final String f2343a = "a";

    /* renamed from: b */
    private boolean f2344b = false;

    /* renamed from: c */
    private Context f2345c;

    /* renamed from: d */
    private String f2346d;

    /* renamed from: e */
    private String f2347e;

    /* renamed from: f */
    private C2720c f2348f;

    /* renamed from: cn.com.chinatelecom.account.api.b.a$2, reason: invalid class name */
    public class AnonymousClass2 implements InterfaceC2719b {

        /* renamed from: a */
        final /* synthetic */ int f2357a;

        /* renamed from: b */
        final /* synthetic */ String f2358b;

        /* renamed from: c */
        final /* synthetic */ CtSetting f2359c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC2723c f2360d;

        /* renamed from: e */
        final /* synthetic */ String f2361e;

        /* renamed from: f */
        final /* synthetic */ String f2362f;

        /* renamed from: g */
        final /* synthetic */ int f2363g;

        @Override // cn.com.chinatelecom.account.api.p036b.InterfaceC2719b
        /* renamed from: a */
        public void mo2418a() throws JSONException {
            C2718a.this.m2407a(80800, C2716d.m2397a(C2742j.f2500o), this.f2361e, 2500L, "Switching network timeout (4.x)", this.f2360d);
        }

        public AnonymousClass2(int i9, String str, CtSetting ctSetting, InterfaceC2723c interfaceC2723c, String str2, String str3, int i10) {
            this.f2357a = i9;
            this.f2358b = str;
            this.f2359c = ctSetting;
            this.f2360d = interfaceC2723c;
            this.f2361e = str2;
            this.f2362f = str3;
            this.f2363g = i10;
        }

        @Override // cn.com.chinatelecom.account.api.p036b.InterfaceC2719b
        /* renamed from: a */
        public void mo2419a(long j9) throws JSONException {
            C2718a.this.m2407a(80801, C2716d.m2397a(C2742j.f2501p), this.f2361e, j9, "Switching network failed (4.x)", this.f2360d);
        }

        @Override // cn.com.chinatelecom.account.api.p036b.InterfaceC2719b
        /* renamed from: a */
        public void mo2420a(Network network, long j9) {
            long j10 = this.f2357a - j9;
            if (j10 > 100) {
                C2718a.this.m2411a(this.f2358b, this.f2359c, null, this.f2360d, j10, this.f2361e, this.f2362f, this.f2363g);
            } else {
                C2712a.m2383a(this.f2361e, C2742j.m2572c(), this.f2360d);
            }
            C2738f.m2530a(this.f2361e).m2520b(j9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m2404a(Context context, String str, String str2, String str3, CtSetting ctSetting, Network network, String str4, String str5, int i9) {
        String strM2561b;
        String strM2562b;
        boolean z9;
        try {
            long jM2477a = C2733a.m2477a(context);
            if (i9 == C2717b.f2341d) {
                strM2561b = C2739g.m2556l(context);
                strM2562b = C2740h.m2559a(context, str, str2, str3, jM2477a, "");
            } else {
                strM2561b = C2740h.m2561b();
                strM2562b = C2740h.m2562b(context, str, str2, str3, jM2477a, "");
            }
            if (C2739g.m2540a() != null) {
                strM2561b = strM2561b.replace(C2716d.m2397a(C2734b.f2442f), C2739g.m2540a());
            }
            String str6 = strM2561b;
            JSONObject jSONObject = new JSONObject(strM2562b);
            String strOptString = jSONObject.optString("p");
            String strOptString2 = jSONObject.optString("k");
            C2730g.a aVar = new C2730g.a();
            aVar.m2469a(str5);
            String strM2441a = C2726c.m2441a();
            byte[] bArr = C2734b.f2442f;
            aVar.m2471a(false, strM2441a, C2716d.m2397a(bArr));
            aVar.m2474b(str4);
            aVar.m2468a(network);
            aVar.m2467a(CtSetting.getConnTimeout(ctSetting));
            aVar.m2473b(CtSetting.getReadTimeout(ctSetting));
            C2730g c2730gM2472a = aVar.m2472a();
            C2725b c2725b = new C2725b(context);
            C2731h c2731hMo2438a = c2725b.mo2438a(str6, strOptString, 1, c2730gM2472a, true);
            if (c2731hMo2438a.f2433d) {
                synchronized (this) {
                    z9 = this.f2344b;
                }
                if (!z9) {
                    C2730g c2730gM2472a2 = aVar.m2470a(true).m2471a(false, "", "").m2472a();
                    String strM2558a = C2740h.m2558a();
                    if (c2731hMo2438a.f2434e.equals("2")) {
                        strM2558a = strM2558a.replace(C2716d.m2397a(bArr), C2716d.m2397a(C2734b.f2443g));
                    }
                    c2731hMo2438a = c2725b.mo2438a(strM2558a, strOptString, 1, c2730gM2472a2, false);
                    strOptString = strOptString;
                    C2738f.m2530a(str4).m2519b(1).m2521b(C2739g.m2550f(context));
                }
            }
            JSONObject jSONObjectM2482a = C2733a.m2482a(context, c2731hMo2438a, strOptString2, network, true, str4);
            C2738f.m2536b(str4, jSONObjectM2482a, strOptString);
            return jSONObjectM2482a;
        } catch (Throwable th) {
            JSONObject jSONObjectM2578i = C2742j.m2578i();
            C2738f.m2530a(str4).m2529g("gpm ：" + th.getMessage()).m2521b(C2739g.m2550f(context)).m2516a(80102).m2527e(C2716d.m2397a(C2742j.f2496k));
            C2712a.m2382a(f2343a, "GPM Throwable", th);
            return jSONObjectM2578i;
        }
    }

    /* renamed from: b */
    public void m2417b(final String str, final CtSetting ctSetting, final int i9, final InterfaceC2723c interfaceC2723c) {
        final int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        final String strM2496a = C2736d.m2496a();
        String strM2497a = C2736d.m2497a(this.f2345c);
        final String strM2480a = C2733a.m2480a(i9);
        C2738f.m2530a(strM2496a).m2517a(strM2497a).m2523c(strM2480a).m2521b("BOTH").m2528f(C2739g.m2553i(this.f2345c));
        C2720c c2720c = new C2720c(this.f2345c);
        this.f2348f = c2720c;
        c2720c.m2432a(new InterfaceC2719b() { // from class: cn.com.chinatelecom.account.api.b.a.1
            @Override // cn.com.chinatelecom.account.api.p036b.InterfaceC2719b
            /* renamed from: a */
            public void mo2418a() throws JSONException {
                C2718a.this.m2406a();
                C2718a.this.m2407a(80800, C2716d.m2397a(C2742j.f2500o), strM2496a, 2500L, "", interfaceC2723c);
            }

            @Override // cn.com.chinatelecom.account.api.p036b.InterfaceC2719b
            /* renamed from: a */
            public void mo2419a(long j9) throws JSONException {
                C2718a.this.m2406a();
                C2718a.this.m2407a(80801, C2716d.m2397a(C2742j.f2501p), strM2496a, j9, "", interfaceC2723c);
            }

            @Override // cn.com.chinatelecom.account.api.p036b.InterfaceC2719b
            /* renamed from: a */
            public void mo2420a(Network network, long j9) {
                long j10 = totalTimeout - j9;
                if (j10 <= 100) {
                    C2718a.this.m2406a();
                    C2712a.m2383a(strM2496a, C2742j.m2572c(), interfaceC2723c);
                } else {
                    C2718a.this.m2411a(str, ctSetting, network, interfaceC2723c, j10, strM2496a, strM2480a, i9);
                }
                C2738f.m2530a(strM2496a).m2520b(j9);
            }
        });
    }

    public C2718a(Context context, String str, String str2) {
        this.f2345c = context;
        this.f2346d = str;
        this.f2347e = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2406a() {
        C2720c c2720c = this.f2348f;
        if (c2720c != null) {
            c2720c.m2431a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2407a(int i9, String str, String str2, long j9, String str3, InterfaceC2723c interfaceC2723c) throws JSONException {
        C2738f.m2530a(str2).m2516a(i9).m2527e(str).m2520b(j9).m2529g(str3).m2521b(C2739g.m2550f(this.f2345c));
        C2738f.m2537c(str2);
        String strM2567a = C2742j.m2567a(i9, str, str2);
        if (interfaceC2723c != null) {
            interfaceC2723c.mo2435a(strM2567a);
        }
    }

    /* renamed from: a */
    public void m2416a(String str, CtSetting ctSetting, int i9, InterfaceC2723c interfaceC2723c) {
        int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        String strM2496a = C2736d.m2496a();
        String strM2497a = C2736d.m2497a(this.f2345c);
        String strM2480a = C2733a.m2480a(i9);
        C2738f.m2530a(strM2496a).m2517a(strM2497a).m2523c(strM2480a).m2521b(C2739g.m2549e(this.f2345c)).m2528f(C2739g.m2553i(this.f2345c));
        m2411a(str, ctSetting, null, interfaceC2723c, totalTimeout, strM2496a, strM2480a, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2411a(final String str, final CtSetting ctSetting, final Network network, final InterfaceC2723c interfaceC2723c, long j9, final String str2, final String str3, final int i9) {
        new C2721d().m2434a(new AbstractRunnableC2722e(j9) { // from class: cn.com.chinatelecom.account.api.b.a.3
            @Override // cn.com.chinatelecom.account.api.p036b.AbstractRunnableC2722e
            public void runTask() {
                C2718a c2718a = C2718a.this;
                JSONObject jSONObjectM2404a = c2718a.m2404a(c2718a.f2345c, C2718a.this.f2346d, C2718a.this.f2347e, str, ctSetting, network, str2, str3, i9);
                synchronized (this) {
                    try {
                        if (!isCompleted()) {
                            setCompleted(true);
                            removeTimeoutTask();
                            C2712a.m2383a(str2, jSONObjectM2404a, interfaceC2723c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (network != null) {
                    C2718a.this.m2406a();
                }
            }

            @Override // cn.com.chinatelecom.account.api.p036b.AbstractRunnableC2722e
            public void timeout() {
                super.timeout();
                synchronized (C2718a.this) {
                    C2718a.this.f2344b = true;
                }
                synchronized (this) {
                    try {
                        if (!isCompleted()) {
                            setCompleted(true);
                            C2718a.this.m2407a(80000, C2716d.m2397a(C2742j.f2486a), str2, 0L, "", interfaceC2723c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (network != null) {
                    C2718a.this.m2406a();
                }
            }
        });
    }
}
