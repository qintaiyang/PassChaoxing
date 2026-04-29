package com.chaoxing.mobile.resource;

import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21225i {

    /* renamed from: a */
    public Account f78024a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.i$a */
    public class a implements InterfaceC40498c<TMsgList<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ String f78025a;

        public a(final String val$url) {
            this.f78025a = val$url;
        }

        /* renamed from: a */
        public TMsgList<Resource> m83805a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            TMsgList<Resource> tMsgList = new TMsgList<>();
            String strM106675h = C26107m.m106675h(this.f78025a);
            int iM84000g = C21267t.m84000g(strM106675h, arrayList, null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Resource resource = (Resource) it.next();
                if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                    if (C21225i.this.f78024a.getCopyRight() < ((AppInfo) resource.getContents()).getLevel()) {
                        it.remove();
                    } else {
                        resource.setContents(null);
                    }
                }
            }
            if (iM84000g == 1) {
                tMsgList.setResult(1);
                tMsgList.setMsg(arrayList);
            } else {
                tMsgList.setResult(0);
                tMsgList.setErrorMsg(C21225i.this.m83803c(strM106675h));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsgList<Resource> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsgList<Resource> tMsgListM83805a = m83805a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgListM83805a;
        }
    }

    public C21225i(Account user) {
        this.f78024a = user;
    }

    /* renamed from: c */
    public final String m83803c(String jsonString) {
        if (C26117w.m106865q(jsonString)) {
            return "数据加载失败了噢";
        }
        try {
            return new JSONObject(jsonString).optString("errorMsg");
        } catch (JSONException unused) {
            return "数据加载失败了噢";
        }
    }

    /* renamed from: d */
    public void m83804d(LifecycleOwner owner, String url, InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new a(url)).mo31204a(owner, callback);
    }
}
