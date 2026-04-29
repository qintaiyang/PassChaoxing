package com.chaoxing.mobile.webapp.jsprotocal.login;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import ml.C37778o;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_LOGIN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23073a extends C23075c {

    /* renamed from: k */
    public String f85171k;

    /* renamed from: l */
    public InterfaceC24057a f85172l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.a$a */
    public class a implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ String f85173a;

        public a(final String val$value) {
            this.f85173a = val$value;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C23073a.this.m92571G(this.f85173a);
            if (!AccountManager.m97946E().m98012c0()) {
                WebViewerUtil.m93623c().m93626e();
            }
            C23073a.this.f85171k = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.a$b */
    public class b extends C24062c0 {
        public b() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            if (TextUtils.isEmpty(C23073a.this.f85171k)) {
                return;
            }
            C23073a c23073a = C23073a.this;
            c23073a.m92571G(c23073a.f85171k);
            C23073a.this.f85171k = null;
        }
    }

    public C23073a(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85172l = new b();
        AccountManager.m97946E().m98021l(m91910k(), this.f85172l);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m92570J(String value) {
        JSONObject jSONObject;
        String strOptString;
        if (!TextUtils.isEmpty(value)) {
            try {
                jSONObject = new JSONObject(value);
                try {
                    strOptString = jSONObject.optString(C37778o.f139430l);
                } catch (JSONException e11) {
                    e = e11;
                    e.printStackTrace();
                    strOptString = null;
                    if (jSONObject == null) {
                    }
                }
            } catch (JSONException e12) {
                e = e12;
                jSONObject = null;
            }
            if (jSONObject == null) {
                this.f85171k = value;
                if (!AccountManager.m97946E().m98012c0()) {
                    if (C33960f.m137127c(strOptString)) {
                        m92571G(value);
                        this.f85171k = null;
                        return;
                    }
                    int iM97981L = AccountManager.m97946E().m97981L(strOptString);
                    if (!AccountManager.m97946E().m98009Z(iM97981L)) {
                        AccountManager.m97946E().m98029q(iM97981L);
                        return;
                    } else if (!AccountManager.m97946E().m98014e0(iM97981L)) {
                        AccountManager.m97946E().m98036t0(iM97981L);
                        return;
                    } else {
                        m92571G(value);
                        this.f85171k = null;
                        return;
                    }
                }
                AccountManager.m97946E().m98008Y0(m91910k(), new a(value));
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.login.C23075c, com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92570J(value);
    }
}
