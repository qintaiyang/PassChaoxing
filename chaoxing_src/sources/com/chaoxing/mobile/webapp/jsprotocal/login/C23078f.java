package com.chaoxing.mobile.webapp.jsprotocal.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.study.account.LoginActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_THIRD_LOGIN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23078f extends AbstractC22898a {

    /* renamed from: k */
    public int f85177k;

    /* renamed from: l */
    public InterfaceC24057a f85178l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.f$a */
    public class a extends C24062c0 {

        /* renamed from: a */
        public final boolean f85179a = !AccountManager.m97946E().m98012c0();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.f$a$a, reason: collision with other inner class name */
        public class C42161a implements InterfaceC33958d {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.f$a$a$a, reason: collision with other inner class name */
            public class RunnableC42162a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42162a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C23078f.this.m91909j() != null && !C23078f.this.m91909j().isFinishing()) {
                        LoginActivity.m87874W5(C23078f.this.m91909j(), 1);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public C42161a() {
            }

            @Override // ie.InterfaceC33958d
            public void run() throws Throwable {
                if (C23078f.this.f84533d != null) {
                    C23078f.this.f84533d.m106547q();
                    if (C23078f.this.f85177k == 1) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", 1);
                        C23078f.this.m91917r("CLIENT_THIRD_LOGIN", jSONObject.toString());
                    } else {
                        if (!a.this.f85179a && C8104e.m30969l().m30976i(LoginActivity.class) != null) {
                            new Handler().post(new RunnableC42162a());
                            return;
                        }
                        Intent intent = new Intent(C23078f.this.m91909j(), (Class<?>) MainTabActivity.class);
                        intent.setFlags(67108864);
                        intent.addFlags(536870912);
                        C23078f.this.m91909j().startActivity(intent);
                    }
                }
            }
        }

        public a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            C33968n.m137221b(new C42161a());
        }
    }

    public C23078f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            if (this.f85178l == null) {
                this.f85178l = new a();
            }
            AccountManager.m97946E().m98021l(m91910k(), this.f85178l);
            JSONObject jSONObject = new JSONObject(value);
            jSONObject.optString("name");
            String strOptString = jSONObject.optString("loginUrl");
            this.f85177k = jSONObject.optInt("retainStatus");
            AccountManager.m97946E().m97980K0(strOptString, 3);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
