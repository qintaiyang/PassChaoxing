package com.networkbench.agent.impl.harvest;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SystemInfo extends HarvestableObject {
    private static InterfaceC29242e log = C29243f.m117462a();
    private int cpuUtilizationRateSystem;
    private int cpuUtilizationRateTotal;
    private int cpuUtilizationRateUser;
    private float memory;
    private double sessionDurationInSec;
    private long sessionRequestCount;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("mem", new JsonPrimitive((Number) Float.valueOf(this.memory)));
        jsonObject.add("cpu_sys", new JsonPrimitive((Number) Integer.valueOf(this.cpuUtilizationRateSystem)));
        jsonObject.add("cpu_user", new JsonPrimitive((Number) Integer.valueOf(this.cpuUtilizationRateUser)));
        jsonObject.add(C30777bt.f118049w, new JsonPrimitive((Number) Integer.valueOf(this.cpuUtilizationRateTotal)));
        if (C29705p.f112227p) {
            jsonObject.add("sd", new JsonPrimitive((Number) Double.valueOf((C29705p.f112224m - C29705p.f112223l) / 1.0E9d)));
            this.sessionRequestCount = C29705p.f112222k;
            jsonObject.add(HiAnalyticsConstant.Direction.REQUEST, new JsonPrimitive((Number) Long.valueOf(this.sessionRequestCount)));
            C29705p.f112222k = 0;
        }
        return jsonObject;
    }

    public int getCpuUtilizationRateSystem() {
        return this.cpuUtilizationRateSystem;
    }

    public int getCpuUtilizationRateTotal() {
        return this.cpuUtilizationRateTotal;
    }

    public int getCpuUtilizationRateUser() {
        return this.cpuUtilizationRateUser;
    }

    public float getMemory() {
        return this.memory;
    }

    public double getSessionDurationInSec() {
        return this.sessionDurationInSec;
    }

    public long getSessionRequestCount() {
        return this.sessionRequestCount;
    }

    public void setCpuUtilizationRateSystem(int i11) {
        this.cpuUtilizationRateSystem = i11;
    }

    public void setCpuUtilizationRateTotal(int i11) {
        this.cpuUtilizationRateTotal = i11;
    }

    public void setCpuUtilizationRateUser(int i11) {
        this.cpuUtilizationRateUser = i11;
    }

    public void setMemory(float f11) {
        this.memory = f11;
    }

    public void setSessionDurationInSec(double d11) {
        this.sessionDurationInSec = d11;
    }

    public void setSessionRequestCount(long j11) {
        this.sessionRequestCount = j11;
    }
}
