package com.networkbench.agent.impl.harvest;

import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ConnectInformation extends HarvestableObject {
    private ApplicationInformation applicationInformation;
    private String deviceId;
    private DeviceInformation deviceInformation;
    private final InterfaceC29242e log = C29243f.m117462a();
    public String userAgent;

    private String initUserHeaderValue() {
        return this.deviceInformation.initUserHeaderValue();
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        notNull(this.applicationInformation);
        jsonObject.add("app", this.applicationInformation.asJsonArray());
        notNull(this.deviceInformation);
        jsonObject.add(SpeechConstant.DEV, this.deviceInformation.asJsonArray());
        this.deviceId = NBSAgent.getImpl().m119277o();
        String str = this.deviceId;
        if (str == null) {
            str = "";
        }
        jsonObject.add("did", new JsonPrimitive(str));
        return jsonObject;
    }

    public JsonObject asSocketJsonObject() {
        JsonObject jsonObject = new JsonObject();
        this.deviceId = NBSAgent.getImpl().m119277o();
        String str = this.deviceId;
        if (str == null) {
            str = "";
        }
        jsonObject.add("did", new JsonPrimitive(str));
        notNull(this.deviceInformation);
        jsonObject.add(SpeechConstant.DEV, this.deviceInformation.asSocketJsonArray());
        notNull(this.applicationInformation);
        jsonObject.add("app", this.applicationInformation.asSocketJsonArray());
        return jsonObject;
    }

    public void setApplicationInformation(ApplicationInformation applicationInformation) {
        this.applicationInformation = applicationInformation;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceInformation(DeviceInformation deviceInformation) {
        this.deviceInformation = deviceInformation;
    }

    public ConnectInformation() {
        setApplicationInformation(NBSAgent.getApplicationInformation());
        setDeviceInformation(NBSAgent.getDeviceInformation());
        this.userAgent = initUserHeaderValue();
    }
}
