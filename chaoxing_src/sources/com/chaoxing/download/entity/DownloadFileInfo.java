package com.chaoxing.download.entity;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DownloadFileInfo implements Serializable {
    private static final long serialVersionUID = -6952579281910078393L;
    private long existLen;

    /* renamed from: id */
    private String f21506id;
    private String path;
    private long totalLen;
    private String url;

    public long getExistLen() {
        return this.existLen;
    }

    public String getId() {
        return this.f21506id;
    }

    public String getPath() {
        return this.path;
    }

    public long getTotalLen() {
        return this.totalLen;
    }

    public String getUrl() {
        return this.url;
    }

    public void setExistLen(long existLen) {
        this.existLen = existLen;
    }

    public void setId(String id2) {
        this.f21506id = id2;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setTotalLen(long totalLen) {
        this.totalLen = totalLen;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
