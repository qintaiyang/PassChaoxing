package cn.com.chinatelecom.account.api.p021b;

import android.content.Context;
import android.net.Network;
import androidx.exifinterface.media.ExifInterface;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.C2634b;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC2640c;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import cn.com.chinatelecom.account.api.p022c.C2642b;
import cn.com.chinatelecom.account.api.p022c.C2643c;
import cn.com.chinatelecom.account.api.p022c.C2647g;
import cn.com.chinatelecom.account.api.p022c.C2648h;
import cn.com.chinatelecom.account.api.p023d.C2650a;
import cn.com.chinatelecom.account.api.p023d.C2651b;
import cn.com.chinatelecom.account.api.p023d.C2653d;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2657h;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2635a {

    /* renamed from: a */
    private static final String f2101a = "a";

    /* renamed from: b */
    private boolean f2102b = false;

    /* renamed from: c */
    private Context f2103c;

    /* renamed from: d */
    private String f2104d;

    /* renamed from: e */
    private String f2105e;

    /* renamed from: f */
    private C2637c f2106f;

    /* renamed from: cn.com.chinatelecom.account.api.b.a$2, reason: invalid class name */
    public class AnonymousClass2 implements InterfaceC2636b {

        /* renamed from: a */
        final /* synthetic */ int f2115a;

        /* renamed from: b */
        final /* synthetic */ String f2116b;

        /* renamed from: c */
        final /* synthetic */ CtSetting f2117c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC2640c f2118d;

        /* renamed from: e */
        final /* synthetic */ String f2119e;

        /* renamed from: f */
        final /* synthetic */ String f2120f;

        /* renamed from: g */
        final /* synthetic */ int f2121g;

        @Override // cn.com.chinatelecom.account.api.p021b.InterfaceC2636b
        /* renamed from: a */
        public void mo2113a() throws JSONException {
            C2635a.this.m2102a(80800, C2633d.m2092a(C2659j.f2258o), this.f2119e, 2500L, "Switching network timeout (4.x)", this.f2118d);
        }

        public AnonymousClass2(int i2, String str, CtSetting ctSetting, InterfaceC2640c interfaceC2640c, String str2, String str3, int i3) {
            this.f2115a = i2;
            this.f2116b = str;
            this.f2117c = ctSetting;
            this.f2118d = interfaceC2640c;
            this.f2119e = str2;
            this.f2120f = str3;
            this.f2121g = i3;
        }

        @Override // cn.com.chinatelecom.account.api.p021b.InterfaceC2636b
        /* renamed from: a */
        public void mo2114a(long j2) throws JSONException {
            C2635a.this.m2102a(80801, C2633d.m2092a(C2659j.f2259p), this.f2119e, j2, "Switching network failed (4.x)", this.f2118d);
        }

        @Override // cn.com.chinatelecom.account.api.p021b.InterfaceC2636b
        /* renamed from: a */
        public void mo2115a(Network network, long j2) {
            long j3 = this.f2115a - j2;
            if (j3 > 100) {
                C2635a.this.m2106a(this.f2116b, this.f2117c, null, this.f2118d, j3, this.f2119e, this.f2120f, this.f2121g);
            } else {
                C2629a.m2078a(this.f2119e, C2659j.m2267c(), this.f2118d);
            }
            C2655f.m2225a(this.f2119e).m2215b(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m2099a(Context context, String str, String str2, String str3, CtSetting ctSetting, Network network, String str4, String str5, int i2) {
        String strM2256b;
        String strM2257b;
        boolean z;
        try {
            long jM2172a = C2650a.m2172a(context);
            if (i2 == C2634b.f2099d) {
                strM2256b = C2656g.m2251l(context);
                strM2257b = C2657h.m2254a(context, str, str2, str3, jM2172a, "");
            } else {
                strM2256b = C2657h.m2256b();
                strM2257b = C2657h.m2257b(context, str, str2, str3, jM2172a, "");
            }
            if (C2656g.m2235a() != null) {
                strM2256b = strM2256b.replace(C2633d.m2092a(C2651b.f2200f), C2656g.m2235a());
            }
            String str6 = strM2256b;
            JSONObject jSONObject = new JSONObject(strM2257b);
            String strOptString = jSONObject.optString("p");
            String strOptString2 = jSONObject.optString("k");
            C2647g.a aVar = new C2647g.a();
            aVar.m2164a(str5);
            String strM2136a = C2643c.m2136a();
            byte[] bArr = C2651b.f2200f;
            aVar.m2166a(false, strM2136a, C2633d.m2092a(bArr));
            aVar.m2169b(str4);
            aVar.m2163a(network);
            aVar.m2162a(CtSetting.getConnTimeout(ctSetting));
            aVar.m2168b(CtSetting.getReadTimeout(ctSetting));
            C2647g c2647gM2167a = aVar.m2167a();
            C2642b c2642b = new C2642b(context);
            C2648h c2648hMo2133a = c2642b.mo2133a(str6, strOptString, 1, c2647gM2167a, true);
            if (c2648hMo2133a.f2191d) {
                synchronized (this) {
                    z = this.f2102b;
                }
                if (!z) {
                    C2647g c2647gM2167a2 = aVar.m2165a(true).m2166a(false, "", "").m2167a();
                    String strM2253a = C2657h.m2253a();
                    if (c2648hMo2133a.f2192e.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                        strM2253a = strM2253a.replace(C2633d.m2092a(bArr), C2633d.m2092a(C2651b.f2201g));
                    }
                    c2648hMo2133a = c2642b.mo2133a(strM2253a, strOptString, 1, c2647gM2167a2, false);
                    strOptString = strOptString;
                    C2655f.m2225a(str4).m2214b(1).m2216b(C2656g.m2245f(context));
                }
            }
            JSONObject jSONObjectM2177a = C2650a.m2177a(context, c2648hMo2133a, strOptString2, network, true, str4);
            C2655f.m2231b(str4, jSONObjectM2177a, strOptString);
            return jSONObjectM2177a;
        } catch (Throwable th) {
            JSONObject jSONObjectM2273i = C2659j.m2273i();
            C2655f.m2225a(str4).m2224g("gpm ：" + th.getMessage()).m2216b(C2656g.m2245f(context)).m2211a(80102).m2222e(C2633d.m2092a(C2659j.f2254k));
            C2629a.m2077a(f2101a, "GPM Throwable", th);
            return jSONObjectM2273i;
        }
    }

    /* renamed from: b */
    public void m2112b(final String str, final CtSetting ctSetting, final int i2, final InterfaceC2640c interfaceC2640c) {
        final int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        final String strM2191a = C2653d.m2191a();
        String strM2192a = C2653d.m2192a(this.f2103c);
        final String strM2175a = C2650a.m2175a(i2);
        C2655f.m2225a(strM2191a).m2212a(strM2192a).m2218c(strM2175a).m2216b("BOTH").m2223f(C2656g.m2248i(this.f2103c));
        C2637c c2637c = new C2637c(this.f2103c);
        this.f2106f = c2637c;
        c2637c.m2127a(new InterfaceC2636b() { // from class: cn.com.chinatelecom.account.api.b.a.1
            @Override // cn.com.chinatelecom.account.api.p021b.InterfaceC2636b
            /* renamed from: a */
            public void mo2113a() throws JSONException {
                C2635a.this.m2101a();
                C2635a.this.m2102a(80800, C2633d.m2092a(C2659j.f2258o), strM2191a, 2500L, "", interfaceC2640c);
            }

            @Override // cn.com.chinatelecom.account.api.p021b.InterfaceC2636b
            /* renamed from: a */
            public void mo2114a(long j2) throws JSONException {
                C2635a.this.m2101a();
                C2635a.this.m2102a(80801, C2633d.m2092a(C2659j.f2259p), strM2191a, j2, "", interfaceC2640c);
            }

            @Override // cn.com.chinatelecom.account.api.p021b.InterfaceC2636b
            /* renamed from: a */
            public void mo2115a(Network network, long j2) {
                long j3 = totalTimeout - j2;
                if (j3 <= 100) {
                    C2635a.this.m2101a();
                    C2629a.m2078a(strM2191a, C2659j.m2267c(), interfaceC2640c);
                } else {
                    C2635a.this.m2106a(str, ctSetting, network, interfaceC2640c, j3, strM2191a, strM2175a, i2);
                }
                C2655f.m2225a(strM2191a).m2215b(j2);
            }
        });
    }

    public C2635a(Context context, String str, String str2) {
        this.f2103c = context;
        this.f2104d = str;
        this.f2105e = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2101a() {
        C2637c c2637c = this.f2106f;
        if (c2637c != null) {
            c2637c.m2126a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2102a(int i2, String str, String str2, long j2, String str3, InterfaceC2640c interfaceC2640c) throws JSONException {
        C2655f.m2225a(str2).m2211a(i2).m2222e(str).m2215b(j2).m2224g(str3).m2216b(C2656g.m2245f(this.f2103c));
        C2655f.m2232c(str2);
        String strM2262a = C2659j.m2262a(i2, str, str2);
        if (interfaceC2640c != null) {
            interfaceC2640c.mo2130a(strM2262a);
        }
    }

    /* renamed from: a */
    public void m2111a(String str, CtSetting ctSetting, int i2, InterfaceC2640c interfaceC2640c) {
        int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        String strM2191a = C2653d.m2191a();
        String strM2192a = C2653d.m2192a(this.f2103c);
        String strM2175a = C2650a.m2175a(i2);
        C2655f.m2225a(strM2191a).m2212a(strM2192a).m2218c(strM2175a).m2216b(C2656g.m2244e(this.f2103c)).m2223f(C2656g.m2248i(this.f2103c));
        m2106a(str, ctSetting, null, interfaceC2640c, totalTimeout, strM2191a, strM2175a, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2106a(final String str, final CtSetting ctSetting, final Network network, final InterfaceC2640c interfaceC2640c, long j2, final String str2, final String str3, final int i2) {
        new C2638d().m2129a(new AbstractRunnableC2639e(j2) { // from class: cn.com.chinatelecom.account.api.b.a.3
            @Override // cn.com.chinatelecom.account.api.p021b.AbstractRunnableC2639e
            public void runTask() {
                C2635a c2635a = C2635a.this;
                JSONObject jSONObjectM2099a = c2635a.m2099a(c2635a.f2103c, C2635a.this.f2104d, C2635a.this.f2105e, str, ctSetting, network, str2, str3, i2);
                synchronized (this) {
                    try {
                        if (!isCompleted()) {
                            setCompleted(true);
                            removeTimeoutTask();
                            C2629a.m2078a(str2, jSONObjectM2099a, interfaceC2640c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (network != null) {
                    C2635a.this.m2101a();
                }
            }

            @Override // cn.com.chinatelecom.account.api.p021b.AbstractRunnableC2639e
            public void timeout() {
                super.timeout();
                synchronized (C2635a.this) {
                    C2635a.this.f2102b = true;
                }
                synchronized (this) {
                    try {
                        if (!isCompleted()) {
                            setCompleted(true);
                            C2635a.this.m2102a(80000, C2633d.m2092a(C2659j.f2244a), str2, 0L, "", interfaceC2640c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (network != null) {
                    C2635a.this.m2101a();
                }
            }
        });
    }
}
