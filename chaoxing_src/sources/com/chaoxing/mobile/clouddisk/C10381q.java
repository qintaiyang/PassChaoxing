package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10381q {

    /* renamed from: a */
    public AttVideo f35064a;

    /* renamed from: b */
    public Context f35065b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.q$a */
    public class a implements InterfaceC40498c<Result> {
        public a() {
        }

        /* renamed from: a */
        public Result m39589a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultM39585a = C10381q.this.m39585a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM39585a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Result doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultM39589a = m39589a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM39589a;
        }
    }

    /* renamed from: a */
    public Result m39585a() {
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("暂时无法播放，请稍后再试….");
        try {
            AttVideo attVideo = this.f35064a;
            if (attVideo == null) {
                return result;
            }
            String resid = attVideo.getResid();
            if (C26117w.m106865q(resid) && C26117w.m106865q(this.f35064a.getObjectId2())) {
                if (C26117w.m106865q(this.f35064a.getObjectId())) {
                    result.setStatus(0);
                    result.setMessage("暂时无法播放，请稍后再试….");
                    return result;
                }
                result.setRawData(C26107m.m106677j(C21883s.m87231r5(this.f35064a.getObjectId())));
                m39587c(result);
                return result;
            }
            String strM135959g = C33627c.m135959g(C21883s.m86945Y2());
            if (C26117w.m106865q(strM135959g)) {
                return result;
            }
            JSONObject jSONObject = new JSONObject(strM135959g);
            if (!jSONObject.optBoolean("result")) {
                return result;
            }
            String strOptString = jSONObject.optString("_token");
            return C26117w.m106865q(strOptString) ? result : m39588d(result, C33627c.m135959g(C21883s.m86903V2(AccountManager.m97946E().m97969F().getPuid(), resid, this.f35064a.getObjectId2(), strOptString)));
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: c */
    public final void m39587c(Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            if (jSONObject.optInt("result") != 1) {
                String strOptString = jSONObject.optString("errorMsg");
                if (C26117w.m106865q(strOptString)) {
                    strOptString = "暂时无法播放，请稍后再试!";
                }
                result.setMessage(strOptString);
                return;
            }
            String strOptString2 = jSONObject.optString("msg");
            if (C26117w.m106865q(strOptString2)) {
                result.setMessage("暂时无法播放，请稍后再试!");
            } else {
                result.setData(strOptString2);
                result.setStatus(1);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setMessage("暂时无法播放，请稍后再试!");
        }
    }

    /* renamed from: d */
    public final Result m39588d(Result result, String crcResult) throws JSONException {
        JSONObject jSONObject = new JSONObject(crcResult);
        if (!jSONObject.optBoolean("result")) {
            result.setMessage(jSONObject.optString("msg"));
            return result;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString = jSONObjectOptJSONObject.optString("hd");
        if (!C26117w.m106865q(strOptString)) {
            result.setStatus(1);
            result.setData(strOptString);
            return result;
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("sd");
        if (C26117w.m106865q(strOptString2)) {
            result.setStatus(0);
            return result;
        }
        result.setStatus(1);
        result.setData(strOptString2);
        return result;
    }

    public C10381q(Context context, AttVideo attVideo) {
        this.f35064a = attVideo;
        this.f35065b = context;
    }

    /* renamed from: b */
    public void m39586b(LifecycleOwner owner, InterfaceC40499d<Result> jobCallback) {
        C40496a.m164887c().mo31222a(new a()).mo31204a(owner, jobCallback);
    }
}
