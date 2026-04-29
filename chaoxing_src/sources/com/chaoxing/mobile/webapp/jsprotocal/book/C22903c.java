package com.chaoxing.mobile.webapp.jsprotocal.book;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.reader.pdz.C23800b;
import com.chaoxing.reader.pdz.CReadRecord;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ONLINE_BOOK_RECORD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22903c extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.c$a */
    public class a implements InterfaceC40499d<String> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (!TextUtils.isEmpty(s11)) {
                C22903c.this.m91916q(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.c$b */
    public class b implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f84555a;

        public b(final String val$ssid) {
            this.f84555a = val$ssid;
        }

        /* renamed from: a */
        public String m91937a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            CReadRecord cReadRecordM96452a = C23800b.m96452a(this.f84555a);
            if (cReadRecordM96452a != null) {
                String strM163454g = C40262a.m163454g(cReadRecordM96452a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM163454g;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM91937a = m91937a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM91937a;
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            String strOptString = new JSONObject(value).optString("ssid");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            m91935G(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22903c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m91935G(String ssid) {
        C40496a.m164887c().mo31222a(new b(ssid)).mo31205b(new a());
    }
}
