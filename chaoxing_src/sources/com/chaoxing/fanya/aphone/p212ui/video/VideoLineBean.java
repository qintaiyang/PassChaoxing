package com.chaoxing.fanya.aphone.p212ui.video;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoLineBean implements Serializable {
    private static final long serialVersionUID = -2785348703280024924L;
    private String line;
    private String lineName;
    private String lineUrl;
    private int networkType;

    /* renamed from: px */
    private String f23480px;
    private int resolution;
    private int sourcetype;

    public String getLine() {
        return this.line;
    }

    public String getLineName() {
        return this.lineName;
    }

    public String getLineUrl() {
        return this.lineUrl;
    }

    public int getNetworkType() {
        return this.networkType;
    }

    public String getPx() {
        return this.f23480px;
    }

    public int getResolution() {
        return this.resolution;
    }

    public int getSourcetype() {
        return this.sourcetype;
    }

    public void setLine(String line) {
        this.line = line;
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }

    public void setLineUrl(String lineUrl) {
        if (lineUrl != null) {
            lineUrl = lineUrl.replaceAll("'", "");
        }
        this.lineUrl = lineUrl;
    }

    public void setNetworkType(int networkType) {
        this.networkType = networkType;
    }

    public void setPx(String px2) {
        this.f23480px = px2;
    }

    public void setResolution(int resolution) {
        this.resolution = resolution;
    }

    public void setSourcetype(int sourcetype) {
        this.sourcetype = sourcetype;
    }
}
