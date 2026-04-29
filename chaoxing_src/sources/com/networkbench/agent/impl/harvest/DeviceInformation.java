package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.crash.C29220b;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.text.MessageFormat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DeviceInformation extends HarvestableArray {
    private String agentName;
    private String agentVersion;
    private String brsAgentMd5;
    private String countryCode;
    private String cpuArch;
    private String cpuModel;
    private String deviceId;
    private String manufacturer;
    private Map<String, Object> misc = new HashMap();
    private String model;
    private String osName;
    private String osVersion;
    private String regionCode;
    private double screenSize;

    public void addMisc(String str, Object obj) {
        this.misc.put(str, obj);
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.screenSize + ""));
        jsonArray.add(new JsonPrimitive(this.manufacturer));
        jsonArray.add(new JsonPrimitive(this.model));
        jsonArray.add(new JsonPrimitive(this.osName));
        jsonArray.add(new JsonPrimitive(this.osVersion));
        jsonArray.add(new JsonPrimitive(this.agentName));
        jsonArray.add(new JsonPrimitive(this.agentVersion));
        Map<String, Object> map = this.misc;
        if (map == null || map.isEmpty()) {
            this.misc = Collections.EMPTY_MAP;
        }
        jsonArray.add(new Gson().toJsonTree(this.misc, this.GSON_STRING_MAP_TYPE));
        DeviceData.userId = C29705p.m119822v().m119974u();
        return jsonArray;
    }

    public JsonArray asSocketJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.screenSize + ""));
        jsonArray.add(new JsonPrimitive(this.manufacturer));
        jsonArray.add(new JsonPrimitive(this.model));
        jsonArray.add(new JsonPrimitive(this.osName));
        jsonArray.add(new JsonPrimitive(this.osVersion));
        Map<String, Object> map = this.misc;
        if (map == null || map.isEmpty()) {
            this.misc = Collections.EMPTY_MAP;
        }
        jsonArray.add(new Gson().toJsonTree(this.misc, this.GSON_STRING_MAP_TYPE));
        DeviceData.userId = C29705p.m119822v().m119974u();
        return jsonArray;
    }

    public String getAgentName() {
        return this.agentName;
    }

    public String getAgentVersion() {
        return this.agentVersion;
    }

    public String getBrsAgentMd5() {
        return this.brsAgentMd5;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getCpuArch() {
        if (C29682ag.m119682r(this.cpuArch)) {
            this.cpuArch = C29220b.m117294a();
        }
        return this.cpuArch;
    }

    public String getCpuModel() {
        if (C29682ag.m119682r(this.cpuModel)) {
            this.cpuModel = C29220b.m117303d();
        }
        return this.cpuModel;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public String getOsName() {
        return this.osName;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getRegionCode() {
        return this.regionCode;
    }

    public double getScreenSize() {
        return this.screenSize;
    }

    public void setAgentName(String str) {
        this.agentName = str;
    }

    public void setAgentVersion(String str) {
        this.agentVersion = str;
    }

    public void setBrsAgentMd5(String str) {
        this.brsAgentMd5 = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setCpuArch(String str) {
        this.cpuArch = str;
    }

    public void setCpuType(String str) {
        this.cpuModel = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setMisc(Map<String, Object> map) {
        this.misc = new HashMap(map);
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOsName(String str) {
        this.osName = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setRegionCode(String str) {
        this.regionCode = str;
    }

    public void setScreenSize(double d11) {
        this.screenSize = d11;
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public String toJsonString() {
        return "DeviceInformation{manufacturer='" + this.manufacturer + "', osName='" + this.osName + "', osVersion='" + this.osVersion + "', model='" + this.model + "', agentName='" + this.agentName + "', agentVersion='" + this.agentVersion + "', deviceId='" + this.deviceId + "', countryCode='" + this.countryCode + "', regionCode='" + this.regionCode + "'}";
    }

    public String initUserHeaderValue() {
        return MessageFormat.format("NBS Newlens Agent/{0} ({1} {2})", NBSAgent.getVersion(), this.osName, this.osVersion);
    }
}
