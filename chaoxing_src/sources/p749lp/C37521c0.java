package p749lp;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import com.baidu.location.BDLocation;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20095g1;
import com.chaoxing.mobile.office.utils.C20107k1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C37521c0.f138446m)
/* renamed from: lp.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37521c0 extends AbstractC22898a {

    /* renamed from: m */
    public static final String f138446m = "LOCATION_INFO";

    /* renamed from: n */
    public static final int f138447n = 24576;

    /* renamed from: k */
    public boolean f138448k;

    /* renamed from: l */
    public C38876c f138449l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lp.c0$a */
    public class a implements C20095g1.c {
        public a() {
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        /* renamed from: b */
        public void mo79096b(String permission) {
            C37521c0.this.m154332O();
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        public void onCancel() {
            if (Build.VERSION.SDK_INT < 28) {
                C37521c0.this.m154333Q();
            }
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        /* renamed from: a */
        public void mo79095a(String permission) {
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        /* renamed from: c */
        public void mo79097c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lp.c0$b */
    public class b implements C20107k1.a {
        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: c */
        public boolean mo78317c() {
            return true;
        }

        public b() {
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: a */
        public void mo78315a(BDLocation location) throws Resources.NotFoundException {
            String string = C37521c0.this.m91910k().getResources().getString(C8207R.string.punch_location_failed);
            if (location != null && location.getLocType() == 167) {
                string = C37521c0.this.m91910k().getResources().getString(C8207R.string.exact_location_need_open);
            }
            C37521c0.this.m154334N(null, false, string);
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: d */
        public void mo78318d(BDLocation location, boolean closeExactLocationPermission) {
            C37521c0 c37521c0 = C37521c0.this;
            c37521c0.m154334N(null, false, c37521c0.m91910k().getResources().getString(C8207R.string.exact_location_need_open));
        }

        @Override // com.chaoxing.mobile.office.utils.C20107k1.a
        /* renamed from: b */
        public void mo78316b(BDLocation location) {
            if (location.getMockGnssProbability() <= 1 || !C37521c0.this.f138448k) {
                C37521c0.this.m154334N(location, true, "");
            } else {
                C37521c0 c37521c0 = C37521c0.this;
                c37521c0.m154334N(location, true, c37521c0.m91910k().getResources().getString(C8207R.string.mock_gnss_location_hint));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m154332O() {
        this.f138449l = new C38876c(m91910k());
        if (!C20077a2.m79213A() || this.f138449l.m158736j("android.permission.ACCESS_FINE_LOCATION")) {
            m154333Q();
        } else {
            if (this.f138449l.m158736j("android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            this.f138449l.m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: lp.a0
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    C37521c0.m154325G(this.f138438a, (C38875b) obj);
                }
            }, new InterfaceC39432g() { // from class: lp.b0
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    this.f138440a.m154335P();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m154333Q() {
        C20107k1.m79358e(this.f84530a).m79361h(new b(), this.f138448k);
        C20107k1.m79358e(this.f84530a).m79362i();
    }

    /* renamed from: N */
    public final void m154334N(BDLocation bdLocation, boolean success, String msg) {
        JSONObject jSONObject = new JSONObject();
        if (success) {
            try {
                String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("longitude", C20077a2.m79240m(bdLocation));
                jSONObject2.put("latitude", C20077a2.m79237j(bdLocation));
                jSONObject2.put("address", C20077a2.m79231d(bdLocation));
                jSONObject2.put("notRealDataProbability", C20086d1.m79259b(bdLocation) ? bdLocation.getMockGnssProbability() : -1);
                jSONObject.put("result", jSONObject2.toString());
                jSONObject.put("time", strM79496m);
                jSONObject.put("enc", C20077a2.m79234g(jSONObject2, strM79496m));
            } catch (Exception unused) {
                m91917r(this.f84532c, jSONObject.toString());
                return;
            }
        }
        jSONObject.put("success", success);
        jSONObject.put("msg", msg);
        m91917r(this.f84532c, jSONObject.toString());
    }

    /* renamed from: P */
    public final void m154335P() {
        if (!this.f84531b.isAdded() || C26119y.m106919e0(this.f84531b.getActivity())) {
            return;
        }
        C20095g1.m79331b(this.f84531b.getActivity(), "android.permission.ACCESS_COARSE_LOCATION", this.f84531b.getString(C8207R.string.permission_get_location), 24576, new a(), C20077a2.m79213A(), true);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        try {
            Activity activity = this.f84530a;
            if (activity != null) {
                C20107k1.m79358e(activity).m79363j();
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138446m, (String) null, e11);
        }
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        if (this.f84530a.isFinishing()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22952m(f138446m + value);
        String strM79226N = C20077a2.m79226N(value);
        if (C26117w.m106865q(strM79226N)) {
            C33968n.m137221b(new InterfaceC33958d() { // from class: lp.z
                @Override // ie.InterfaceC33958d
                public final void run() {
                    C37521c0.m154327I(this.f138495a, value);
                }
            });
            m154332O();
            return;
        }
        m154334N(null, false, strM79226N);
        C6335d.m22919d().m23008u().mo22952m("LOCATION_INFO verifyResult=" + strM79226N);
    }

    public C37521c0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ void m154325G(C37521c0 c37521c0, C38875b c38875b) {
        c37521c0.getClass();
        if (c38875b.f141759b && C20077a2.m79213A()) {
            c37521c0.m154333Q();
        } else {
            if (c38875b.f141760c) {
                if (C20077a2.m79213A()) {
                    c37521c0.m154335P();
                    return;
                }
                return;
            }
            c37521c0.m154335P();
        }
    }

    /* renamed from: I */
    public static /* synthetic */ void m154327I(C37521c0 c37521c0, String str) {
        c37521c0.getClass();
        boolean z11 = true;
        if (((Integer) new JSONObject(new JSONObject(str).getString("paramJson")).get("cheatOpen")).intValue() != 1) {
            z11 = false;
        }
        c37521c0.f138448k = z11;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
    }
}
