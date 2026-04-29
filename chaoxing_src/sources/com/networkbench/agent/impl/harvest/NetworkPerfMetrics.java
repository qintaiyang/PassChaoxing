package com.networkbench.agent.impl.harvest;

import com.baidu.speech.asr.SpeechConstant;
import com.fanzhou.document.SpeechInfo;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.C29286g;
import com.networkbench.agent.impl.data.C29287h;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.plugin.p416a.C29566a;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.socket.C29648q;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NetworkPerfMetrics extends HarvestableObject implements SpanFormat {
    private C29566a cellInfoCollect;
    private ActionDatas actionDatas = new ActionDatas();
    private C29286g errorDatas = new C29286g();
    private C29648q socketdatas = new C29648q();
    private C29287h hijackData = new C29287h();

    private boolean isSingleCellInfoShouldCollect() {
        try {
            List<String> cellInfoConfig = HarvestConfiguration.getCellInfoConfig();
            if (cellInfoConfig != null) {
                return cellInfoConfig.size() > 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        C29566a c29566a;
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("networkPerfMetrics"));
        jsonObject.add(SpeechInfo.BEGIN, new JsonPrimitive((Number) Integer.valueOf(C29705p.f112228q)));
        jsonObject.add("interval", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119970s())));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJson());
        jsonObject.add("actions", this.actionDatas.asJson());
        jsonObject.add("sockets", this.socketdatas.asJson());
        jsonObject.add("metrics", NBSAgent.getSystemInfo().asJson());
        jsonObject.add("errs", new JsonArray());
        jsonObject.add("hijack", this.hijackData.asJson());
        if (isSingleCellInfoShouldCollect() && (c29566a = this.cellInfoCollect) != null) {
            jsonObject.add("cellInfo", c29566a.asJson());
        }
        return jsonObject;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.actionDatas.getActionDatas().size() == 0 && this.errorDatas.m117829c() == 0;
    }

    public ActionDatas getActionDatas() {
        return this.actionDatas;
    }

    public int getCellInfoCollect() {
        return this.cellInfoCollect != null ? 1 : 0;
    }

    public int getDataCount() {
        return this.actionDatas.count() + this.errorDatas.m117829c() + this.socketdatas.m119215c();
    }

    public C29286g getErrorDatas() {
        return this.errorDatas;
    }

    public C29287h getHijackData() {
        return this.hijackData;
    }

    public C29648q getSocketdatas() {
        return this.socketdatas;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        this.errorDatas.m117824a();
        this.actionDatas.clear();
        this.socketdatas.m119211a();
        this.hijackData.m117831a();
    }

    public void setCellInfoCollect(C29566a c29566a) {
        this.cellInfoCollect = c29566a;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return Constant.NETWORK_KEY + asJsonObject().toString() + "\n";
    }

    public String formatInfoNoCheck() {
        return Constant.NETWORK_KEY + asJsonObject().toString() + "\n";
    }
}
