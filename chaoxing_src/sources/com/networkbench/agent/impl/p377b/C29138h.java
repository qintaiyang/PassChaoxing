package com.networkbench.agent.impl.p377b;

import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29138h extends HarvestableArray {

    /* renamed from: d */
    private static InterfaceC29242e f109907d = C29243f.m117462a();

    /* renamed from: a */
    private long f109908a;

    /* renamed from: b */
    private ActionData f109909b;

    /* renamed from: c */
    private long f109910c;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        try {
            long jLongValue = (this.f109909b.getTimestamp().longValue() - this.f109909b.getTotalTime()) - this.f109910c;
            if (jLongValue < 0) {
                return null;
            }
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(jLongValue)));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f109908a - this.f109910c)));
            String appDataNew = "";
            jsonArray.add(new JsonPrimitive(this.f109909b.getUrl() == null ? "" : this.f109909b.getUrl()));
            jsonArray.add(new JsonPrimitive(this.f109909b.getUrlParams() == null ? "" : this.f109909b.getUrlParams()));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getRequestMethod().ordinal())));
            jsonArray.add(new JsonPrimitive(this.f109909b.getIP() == null ? "" : this.f109909b.getIP()));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getTime_to_dns())));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getTime_to_connect())));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getTime_first_package())));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getTime_ssl_handshake())));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getStatusCode())));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f109909b.getErrorCode())));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f109909b.getBytesSent())));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f109909b.getBytesReceived())));
            jsonArray.add(new JsonPrimitive(this.f109909b.getAppData() == null ? "" : this.f109909b.getAppData()));
            if (!C29705p.m119822v().m119844V()) {
                return jsonArray;
            }
            if (this.f109909b.getAppDataNew() != null) {
                appDataNew = this.f109909b.getAppDataNew();
            }
            jsonArray.add(new JsonPrimitive(appDataNew));
            return jsonArray;
        } catch (Exception e11) {
            f109907d.mo117460d("ANR NBSANRNetWorkTrace has an error " + e11);
            return null;
        }
    }

    public C29138h(ActionData actionData, long j11, long j12) {
        this.f109909b = actionData;
        this.f109910c = j11;
        this.f109908a = j12;
    }
}
