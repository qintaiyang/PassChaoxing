package p749lp;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.InterfaceC20019i0;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20090f;
import com.chaoxing.mobile.office.utils.C20093g;
import com.chaoxing.mobile.office.utils.C20094g0;
import com.chaoxing.mobile.office.utils.C20098h1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.json.JSONObject;
import pk.C39006b2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C37546x.f138491m)
@NBSInstrumented
/* renamed from: lp.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37546x extends AbstractC22898a implements InterfaceC20019i0 {

    /* renamed from: m */
    public static final String f138491m = "FACE_MATCH_ENC";

    /* renamed from: n */
    public static final Handler f138492n = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    public int f138493k;

    /* renamed from: l */
    public int f138494l;

    @Override // com.chaoxing.mobile.office.InterfaceC20019i0
    /* renamed from: f */
    public void mo79077f(boolean input, String response) {
        m154375K(response, false);
        C6335d.m22919d().m23008u().mo22952m("onFaceRecognitionFail=" + response);
    }

    /* renamed from: I */
    public static /* synthetic */ void m154373I(C37546x c37546x, boolean z11, String str) {
        if (z11) {
            c37546x.m154376L();
        } else {
            c37546x.m154375K(str, true);
        }
        C6335d.m22919d().m23008u().mo22952m("onFaceRecognitionSuccess input=" + z11 + "response=" + str);
    }

    /* renamed from: J */
    public final void m154374J(String msg) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", msg);
            jSONObject.put("success", false);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138491m, (String) null, e11);
        }
    }

    /* renamed from: K */
    public final void m154375K(String response, boolean success) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", response);
            String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
            jSONObject.put("time", strM79496m);
            jSONObject.put("enc", C20077a2.m79235h(response, strM79496m));
            jSONObject.put("success", success);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138491m, (String) null, e11);
        }
    }

    @Override // com.chaoxing.mobile.office.InterfaceC20019i0
    /* renamed from: d */
    public void mo79076d(final boolean input, final String response) {
        f138492n.postDelayed(new Runnable() { // from class: lp.w
            @Override // java.lang.Runnable
            public final void run() {
                C37546x.m154373I(this.f138488a, input, response);
            }
        }, 200L);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22952m(f138491m + value);
        String strM79226N = C20077a2.m79226N(value);
        if (!C26117w.m106865q(strM79226N)) {
            m154374J(strM79226N);
            C6335d.m22919d().m23008u().mo22952m("FACE_MATCH_ENC verifyResult=" + strM79226N);
            return;
        }
        try {
            C20090f c20090f = new C20090f(this.f84531b);
            C20093g.m79319a().m79321c(c20090f, this);
            C20094g0.m79324a().m79326c(c20090f, this);
            JSONObject jSONObject = new JSONObject(new JSONObject(value).optString("paramJson"));
            this.f138493k = jSONObject.optInt(C20098h1.f73796h, 0);
            this.f138494l = jSONObject.optInt(C20098h1.f73797i, 2);
            String strOptString = jSONObject.optString("fid");
            WfwUnitConfig wfwUnitConfig = new WfwUnitConfig();
            wfwUnitConfig.setWfwfid(strOptString);
            C39006b2.m159040a().m159043d(wfwUnitConfig);
            if (this.f138493k == 1) {
                C20094g0.m79324a().m79328e(this.f84531b.getContext(), this.f138494l);
            } else {
                C20093g.m79319a().m79323e(this.f84531b.getContext());
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f138491m, (String) null, e11);
        }
    }

    public C37546x(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ void m154371G(C37546x c37546x, View view) {
        c37546x.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            if (c37546x.f138493k == 1) {
                C20094g0.m79324a().m79328e(c37546x.f84531b.getContext(), c37546x.f138494l);
            } else {
                C20093g.m79319a().m79323e(c37546x.f84531b.getContext());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: H */
    public static /* synthetic */ void m154372H(C37546x c37546x, View view) {
        c37546x.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.cancelTv) {
            c37546x.m154374J("用户取消人脸识别");
            C20152z1.m79534c().m79536b();
            C6335d.m22919d().m23008u().mo22952m("FACE_MATCH_ENC用户取消人脸识别");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: L */
    public final void m154376L() {
        C20152z1.m79534c().m79541h(this.f84531b.getContext(), this.f84530a.getResources().getString(C8207R.string.collect_face_success), true, new View.OnClickListener() { // from class: lp.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C37546x.m154371G(this.f138486a, view);
            }
        }, new View.OnClickListener() { // from class: lp.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C37546x.m154372H(this.f138487a, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 1001) {
            if (C20086d1.m79259b(data)) {
                C6335d.m22919d().m23008u().mo22952m("FACE_PUNCH_PHOTO handlerFile");
                C20093g.m79319a().m79320b(data, this.f84531b.getContext());
                return;
            } else {
                m154374J("用户未进行录入人脸");
                C6335d.m22919d().m23008u().mo22952m("FACE_PUNCH_PHOTO 用户未进行录入人脸");
                return;
            }
        }
        if (requestCode == 1002) {
            if (C20086d1.m79259b(data)) {
                C6335d.m22919d().m23008u().mo22952m("HAVE_FACE_PUNCH_PHOTO 用户取消人脸识别");
                C20093g.m79319a().m79320b(data, this.f84531b.getContext());
            } else {
                m154374J("用户取消人脸识别");
                C6335d.m22919d().m23008u().mo22952m("HAVE_FACE_PUNCH_PHOTO 用户取消人脸识别");
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C20093g.m79319a().m79322d();
        C20094g0.m79324a().m79327d();
        C39006b2.m159040a().m159042c();
        C6335d.m22919d().m23008u().mo22952m("FACE_MATCH_ENC destory");
    }

    @Override // com.chaoxing.mobile.office.InterfaceC20019i0
    /* renamed from: g */
    public void mo79078g(String msg) {
        m154374J(msg);
        C6335d.m22919d().m23008u().mo22952m("onFaceFlowFailed=" + msg);
    }
}
