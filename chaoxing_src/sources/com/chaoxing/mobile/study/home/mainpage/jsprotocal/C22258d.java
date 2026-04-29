package com.chaoxing.mobile.study.home.mainpage.jsprotocal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ml.C37768e;
import ml.C37773j;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22258d extends AbstractC22255a {

    /* renamed from: g */
    public Handler f82020g;

    /* renamed from: h */
    public Context f82021h;

    /* renamed from: i */
    public Fragment f82022i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$value;

        public a(final String val$value) {
            this.val$value = val$value;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22258d.this.m88577o(this.val$value);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$response;

        public b(final String val$response) {
            this.val$response = val$response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C22258d.this.f82022i != null && C22258d.this.f82022i.isAdded()) {
                C22258d c22258d = C22258d.this;
                c22258d.m88555k(c22258d.m88550f(), this.val$response);
                C6335d.m22919d().mo22952m(C22258d.this.m88550f() + " : " + this.val$response);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.jsprotocal.AbstractC22255a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        try {
            new Thread(new a(value)).start();
        } catch (OutOfMemoryError unused) {
            System.gc();
        }
    }

    /* renamed from: p */
    public boolean m88578p(String cataId, String key) {
        return C26117w.m106852d(cataId, "100000002") ? C37768e.m155323q(this.f82021h).m155328k(AccountManager.m97946E().m97969F().getUid(), cataId, key, "") : C37773j.m155402w(this.f82021h).m155416p(AccountManager.m97946E().m97969F().getUid(), cataId, key);
    }

    public C22258d(Fragment fragment, WebView vWeb) {
        super(fragment.getActivity(), vWeb);
        this.f82020g = new Handler(Looper.getMainLooper());
        this.f82005b = "CLIENT_RES_SUBSCRIPTION_STATUS";
        this.f82021h = fragment.getContext();
        this.f82022i = fragment;
    }

    /* renamed from: o */
    public void m88577o(String str) {
        if (C26117w.m106865q(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("status", m88578p(jSONObject.optString("cataid"), jSONObject.optString("key")) ? 1 : 0);
            this.f82020g.post(new b(jSONObject.toString()));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
