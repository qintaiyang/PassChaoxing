package cn.com.chinatelecom.account.api.p069b;

import android.content.Context;
import android.net.Network;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.C3230b;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC3236c;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import cn.com.chinatelecom.account.api.p070c.C3238b;
import cn.com.chinatelecom.account.api.p070c.C3239c;
import cn.com.chinatelecom.account.api.p070c.C3243g;
import cn.com.chinatelecom.account.api.p070c.C3244h;
import cn.com.chinatelecom.account.api.p071d.C3246a;
import cn.com.chinatelecom.account.api.p071d.C3247b;
import cn.com.chinatelecom.account.api.p071d.C3249d;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3253h;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import com.chaoxing.camera.JCameraView;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3231a {

    /* renamed from: a */
    private static final String f4044a = "a";

    /* renamed from: b */
    private boolean f4045b = false;

    /* renamed from: c */
    private Context f4046c;

    /* renamed from: d */
    private String f4047d;

    /* renamed from: e */
    private String f4048e;

    /* renamed from: f */
    private C3233c f4049f;

    /* renamed from: cn.com.chinatelecom.account.api.b.a$2, reason: invalid class name */
    public class AnonymousClass2 implements InterfaceC3232b {

        /* renamed from: a */
        final /* synthetic */ int f4058a;

        /* renamed from: b */
        final /* synthetic */ String f4059b;

        /* renamed from: c */
        final /* synthetic */ CtSetting f4060c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC3236c f4061d;

        /* renamed from: e */
        final /* synthetic */ String f4062e;

        /* renamed from: f */
        final /* synthetic */ String f4063f;

        /* renamed from: g */
        final /* synthetic */ int f4064g;

        @Override // cn.com.chinatelecom.account.api.p069b.InterfaceC3232b
        /* renamed from: a */
        public void mo5709a() {
            C3231a.this.m5698a(80800, C3229d.m5688a(C3255j.f4201o), this.f4062e, 2500L, "Switching network timeout (4.x)", this.f4061d);
        }

        public AnonymousClass2(int i11, String str, CtSetting ctSetting, InterfaceC3236c interfaceC3236c, String str2, String str3, int i12) {
            this.f4058a = i11;
            this.f4059b = str;
            this.f4060c = ctSetting;
            this.f4061d = interfaceC3236c;
            this.f4062e = str2;
            this.f4063f = str3;
            this.f4064g = i12;
        }

        @Override // cn.com.chinatelecom.account.api.p069b.InterfaceC3232b
        /* renamed from: a */
        public void mo5710a(long j11) {
            C3231a.this.m5698a(80801, C3229d.m5688a(C3255j.f4202p), this.f4062e, j11, "Switching network failed (4.x)", this.f4061d);
        }

        @Override // cn.com.chinatelecom.account.api.p069b.InterfaceC3232b
        /* renamed from: a */
        public void mo5711a(Network network, long j11) {
            long j12 = this.f4058a - j11;
            if (j12 > 100) {
                C3231a.this.m5702a(this.f4059b, this.f4060c, null, this.f4061d, j12, this.f4062e, this.f4063f, this.f4064g);
            } else {
                C3225a.m5674a(this.f4062e, C3255j.m5863c(), this.f4061d);
            }
            C3251f.m5821a(this.f4062e).m5811b(j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m5695a(Context context, String str, String str2, String str3, CtSetting ctSetting, Network network, String str4, String str5, int i11) {
        String strM5852b;
        String strM5853b;
        boolean z11;
        try {
            long jM5768a = C3246a.m5768a(context);
            if (i11 == C3230b.f4042d) {
                strM5852b = C3252g.m5847l(context);
                strM5853b = C3253h.m5850a(context, str, str2, str3, jM5768a, "");
            } else {
                strM5852b = C3253h.m5852b();
                strM5853b = C3253h.m5853b(context, str, str2, str3, jM5768a, "");
            }
            if (C3252g.m5831a() != null) {
                strM5852b = strM5852b.replace(C3229d.m5688a(C3247b.f4143f), C3252g.m5831a());
            }
            String str6 = strM5852b;
            JSONObject jSONObject = new JSONObject(strM5853b);
            String strOptString = jSONObject.optString("p");
            String strOptString2 = jSONObject.optString("k");
            C3243g.a aVar = new C3243g.a();
            aVar.m5760a(str5);
            String strM5732a = C3239c.m5732a();
            byte[] bArr = C3247b.f4143f;
            aVar.m5762a(false, strM5732a, C3229d.m5688a(bArr));
            aVar.m5765b(str4);
            aVar.m5759a(network);
            aVar.m5758a(CtSetting.getConnTimeout(ctSetting));
            aVar.m5764b(CtSetting.getReadTimeout(ctSetting));
            C3243g c3243gM5763a = aVar.m5763a();
            C3238b c3238b = new C3238b(context);
            C3244h c3244hMo5729a = c3238b.mo5729a(str6, strOptString, 1, c3243gM5763a, true);
            if (c3244hMo5729a.f4134d) {
                synchronized (this) {
                    z11 = this.f4045b;
                }
                if (!z11) {
                    C3243g c3243gM5763a2 = aVar.m5761a(true).m5762a(false, "", "").m5763a();
                    String strM5849a = C3253h.m5849a();
                    if (c3244hMo5729a.f4135e.equals("2")) {
                        strM5849a = strM5849a.replace(C3229d.m5688a(bArr), C3229d.m5688a(C3247b.f4144g));
                    }
                    c3244hMo5729a = c3238b.mo5729a(strM5849a, strOptString, 1, c3243gM5763a2, false);
                    strOptString = strOptString;
                    C3251f.m5821a(str4).m5810b(1).m5812b(C3252g.m5841f(context));
                }
            }
            JSONObject jSONObjectM5773a = C3246a.m5773a(context, c3244hMo5729a, strOptString2, network, true, str4);
            C3251f.m5827b(str4, jSONObjectM5773a, strOptString);
            return jSONObjectM5773a;
        } catch (Throwable th2) {
            JSONObject jSONObjectM5869i = C3255j.m5869i();
            C3251f.m5821a(str4).m5820g("gpm ：" + th2.getMessage()).m5812b(C3252g.m5841f(context)).m5807a(80102).m5818e(C3229d.m5688a(C3255j.f4197k));
            C3225a.m5673a(f4044a, "GPM Throwable", th2);
            return jSONObjectM5869i;
        }
    }

    /* renamed from: b */
    public void m5708b(final String str, final CtSetting ctSetting, final int i11, final InterfaceC3236c interfaceC3236c) {
        final int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        final String strM5787a = C3249d.m5787a();
        String strM5788a = C3249d.m5788a(this.f4046c);
        final String strM5771a = C3246a.m5771a(i11);
        C3251f.m5821a(strM5787a).m5808a(strM5788a).m5814c(strM5771a).m5812b("BOTH").m5819f(C3252g.m5844i(this.f4046c));
        C3233c c3233c = new C3233c(this.f4046c);
        this.f4049f = c3233c;
        c3233c.m5723a(new InterfaceC3232b() { // from class: cn.com.chinatelecom.account.api.b.a.1
            @Override // cn.com.chinatelecom.account.api.p069b.InterfaceC3232b
            /* renamed from: a */
            public void mo5709a() {
                C3231a.this.m5697a();
                C3231a.this.m5698a(80800, C3229d.m5688a(C3255j.f4201o), strM5787a, 2500L, "", interfaceC3236c);
            }

            @Override // cn.com.chinatelecom.account.api.p069b.InterfaceC3232b
            /* renamed from: a */
            public void mo5710a(long j11) {
                C3231a.this.m5697a();
                C3231a.this.m5698a(80801, C3229d.m5688a(C3255j.f4202p), strM5787a, j11, "", interfaceC3236c);
            }

            @Override // cn.com.chinatelecom.account.api.p069b.InterfaceC3232b
            /* renamed from: a */
            public void mo5711a(Network network, long j11) {
                long j12 = totalTimeout - j11;
                if (j12 <= 100) {
                    C3231a.this.m5697a();
                    C3225a.m5674a(strM5787a, C3255j.m5863c(), interfaceC3236c);
                } else {
                    C3231a.this.m5702a(str, ctSetting, network, interfaceC3236c, j12, strM5787a, strM5771a, i11);
                }
                C3251f.m5821a(strM5787a).m5811b(j11);
            }
        });
    }

    public C3231a(Context context, String str, String str2) {
        this.f4046c = context;
        this.f4047d = str;
        this.f4048e = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5697a() {
        C3233c c3233c = this.f4049f;
        if (c3233c != null) {
            c3233c.m5722a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5698a(int i11, String str, String str2, long j11, String str3, InterfaceC3236c interfaceC3236c) {
        C3251f.m5821a(str2).m5807a(i11).m5818e(str).m5811b(j11).m5820g(str3).m5812b(C3252g.m5841f(this.f4046c));
        C3251f.m5828c(str2);
        String strM5858a = C3255j.m5858a(i11, str, str2);
        if (interfaceC3236c != null) {
            interfaceC3236c.mo5726a(strM5858a);
        }
    }

    /* renamed from: a */
    public void m5707a(String str, CtSetting ctSetting, int i11, InterfaceC3236c interfaceC3236c) {
        int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        String strM5787a = C3249d.m5787a();
        String strM5788a = C3249d.m5788a(this.f4046c);
        String strM5771a = C3246a.m5771a(i11);
        C3251f.m5821a(strM5787a).m5808a(strM5788a).m5814c(strM5771a).m5812b(C3252g.m5840e(this.f4046c)).m5819f(C3252g.m5844i(this.f4046c));
        m5702a(str, ctSetting, null, interfaceC3236c, totalTimeout, strM5787a, strM5771a, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5702a(final String str, final CtSetting ctSetting, final Network network, final InterfaceC3236c interfaceC3236c, long j11, final String str2, final String str3, final int i11) {
        new C3234d().m5725a(new AbstractRunnableC3235e(j11) { // from class: cn.com.chinatelecom.account.api.b.a.3
            @Override // cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e
            public void runTask() {
                C3231a c3231a = C3231a.this;
                JSONObject jSONObjectM5695a = c3231a.m5695a(c3231a.f4046c, C3231a.this.f4047d, C3231a.this.f4048e, str, ctSetting, network, str2, str3, i11);
                synchronized (this) {
                    try {
                        if (!isCompleted()) {
                            setCompleted(true);
                            removeTimeoutTask();
                            C3225a.m5674a(str2, jSONObjectM5695a, interfaceC3236c);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (network != null) {
                    C3231a.this.m5697a();
                }
            }

            @Override // cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e
            public void timeout() {
                super.timeout();
                synchronized (C3231a.this) {
                    C3231a.this.f4045b = true;
                }
                synchronized (this) {
                    try {
                        if (!isCompleted()) {
                            setCompleted(true);
                            C3231a.this.m5698a(JCameraView.MEDIA_QUALITY_SORRY, C3229d.m5688a(C3255j.f4187a), str2, 0L, "", interfaceC3236c);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (network != null) {
                    C3231a.this.m5697a();
                }
            }
        });
    }
}
