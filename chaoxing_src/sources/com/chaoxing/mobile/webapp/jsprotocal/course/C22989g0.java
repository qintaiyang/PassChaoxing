package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.course.C22989g0;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ga.C33328b;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WEB_PPTLIFECYCLE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22989g0 extends AbstractC22898a {

    /* renamed from: k */
    public int f84859k;

    /* renamed from: l */
    public int f84860l;

    /* renamed from: m */
    public String f84861m;

    /* renamed from: n */
    public String f84862n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.g0$a */
    public class a implements InterfaceC33958d {
        public a() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (C22989g0.this.f84859k == 1 && C22989g0.this.f84860l == 1) {
                if (!C33328b.m135101a(C22989g0.this.f84530a)) {
                    new AlertDialog.Builder(C22989g0.this.f84530a).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.course.f0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            C22989g0.a aVar = this.f84858a;
                            C22989g0.this.f84530a.startActivity(C33328b.m135102b(C22989g0.this.f84530a));
                        }
                    }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
                    return;
                }
                C22989g0.this.f84861m = ClassCastScreenManager.m101093h().m101132p(C22989g0.this.f84530a);
                if (C26117w.m106867s(C22989g0.this.f84861m) || !C22989g0.this.f84861m.startsWith("http") || !C22989g0.this.f84861m.startsWith("https")) {
                    C22989g0 c22989g0 = C22989g0.this;
                    c22989g0.f84861m = c22989g0.f84535f.getUrl();
                }
                PPTActiveController.m25585e().m25590i(C22989g0.this.f84861m, ClassCastScreenManager.m101093h().m101127k(C22989g0.this.f84530a), 0, C22989g0.this.f84859k);
            }
        }
    }

    /* renamed from: R */
    public final void m92259R(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f84859k = jSONObject.optInt("enabled");
            this.f84861m = jSONObject.optString("url");
            this.f84860l = jSONObject.optInt("show", 0);
            this.f84862n = jSONObject.optString("logoUrl");
            HashMap map = new HashMap();
            map.put("url", this.f84861m);
            map.put("logoUrl", this.f84862n);
            ClassCastScreenManager.m101093h().m101119X(this.f84530a, value);
            PPTActiveController.m25585e().m25586d();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        C33968n.m137221b(new a());
    }

    public C22989g0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92259R(value);
    }
}
