package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.os.AsyncTask;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_IMGROUP_PERSONS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23138f extends AbstractC22898a {

    /* renamed from: k */
    public static Executor f85358k = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.f$a */
    public class a extends AsyncTask<Void, Void, List<String>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$groupid;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ List<String> doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listDoInBackground2;
        }

        public a(final String val$groupid) {
            this.val$groupid = val$groupid;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public List<String> doInBackground2(Void... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.val$groupid);
            if (eMGroupM33298n0 != null) {
                ArrayList arrayList = new ArrayList(eMGroupM33298n0.getAdminList());
                arrayList.addAll(eMGroupM33298n0.getMembers());
                if (!arrayList.isEmpty()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return arrayList;
                }
            }
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(this.val$groupid);
                C8717g0.m33259Y(eMGroupM33300o0);
                ArrayList arrayList2 = new ArrayList(eMGroupM33300o0.getAdminList());
                arrayList2.addAll(eMGroupM33300o0.getMembers());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList2;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(List<String> listPerson) {
            if (C23138f.this.f84533d == null || C23138f.this.m91909j() == null || C23138f.this.m91909j().isFinishing()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("grouid", this.val$groupid);
                jSONObject.put("users", new JSONArray((Collection) listPerson));
                C23138f.this.f84533d.m106555y(C23138f.this.f84532c, jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    public C23138f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106867s(value)) {
            try {
                String strOptString = new JSONObject(value).optString("groupid");
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                new a(strOptString).executeOnExecutor(f85358k, new Void[0]);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
