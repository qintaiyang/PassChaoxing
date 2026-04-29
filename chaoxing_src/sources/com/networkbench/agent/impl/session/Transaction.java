package com.networkbench.agent.impl.session;

import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Transaction extends Span {
    protected JsonArray subSpanList;

    public Transaction(String str, String str2, String str3, SpanType spanType) {
        super(str, str2, "");
        setDescription(str3);
        this.traceId = this.spanId;
        this.type = spanType == SpanType.TYPE_TRANSACTION ? "transaction" : "span";
        this.subSpanList = new JsonArray();
    }

    @Override // com.networkbench.agent.impl.session.Span
    public void processFinish() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.subSpan) {
            ISpan iSpanRetriveSpan = SessionMetrics.sessionMetrics.retriveSpan(str);
            if ((iSpanRetriveSpan instanceof Span) && iSpanRetriveSpan.isFinished()) {
                this.subSpanList.add(((Span) iSpanRetriveSpan).asJsonObject());
                arrayList.add(str);
            } else {
                Span.log.mo117460d("span type is error, type:" + iSpanRetriveSpan.getClass().getName());
            }
        }
        HarvestData.getSpanDatas().addTransactionSpan(this);
        arrayList.add(this.spanId);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SessionMetrics.sessionMetrics.removeMetric((String) it.next());
        }
    }

    @Override // com.networkbench.agent.impl.session.Span
    public JsonObject asJsonObject() {
        JsonObject jsonObjectAsJsonObject = super.asJsonObject();
        jsonObjectAsJsonObject.add("spans", this.subSpanList);
        return jsonObjectAsJsonObject;
    }
}
