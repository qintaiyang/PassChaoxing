package com.chaoxing.xingyun.apm.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ApmNetData implements Serializable {
    private List<List<Object>> actions;
    private List<Object> dev;
    private List<Object> metrics;
    private String type;

    public List<List<Object>> getActions() {
        return this.actions;
    }

    public List<Object> getDev() {
        return this.dev;
    }

    public List<Object> getMetrics() {
        return this.metrics;
    }

    public String getType() {
        return this.type;
    }

    public void setActions(List<List<Object>> actions) {
        this.actions = actions;
    }

    public void setDev(List<Object> dev) {
        this.dev = dev;
    }

    public void setMetrics(List<Object> metrics) {
        this.metrics = metrics;
    }

    public void setType(String type) {
        this.type = type;
    }
}
