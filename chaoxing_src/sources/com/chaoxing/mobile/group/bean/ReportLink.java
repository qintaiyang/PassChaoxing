package com.chaoxing.mobile.group.bean;

import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReportLink implements Serializable {
    public String contextAddr;
    public String fromAddr;

    /* renamed from: id */
    public String f46951id;
    public int pageType;
    public HashMap<String, String> param;

    public ReportLink() {
    }

    public ReportLink(String contextAddr, HashMap<String, String> param, String id2, int pageType, String fromAddr) {
        this.contextAddr = contextAddr;
        this.param = param;
        this.f46951id = id2;
        this.pageType = pageType;
        this.fromAddr = fromAddr;
    }

    public String getContextAddr() {
        return this.contextAddr;
    }

    public String getFromAddr() {
        return this.fromAddr;
    }

    public String getId() {
        return this.f46951id;
    }

    public int getPageType() {
        return this.pageType;
    }

    public HashMap<String, String> getParam() {
        return this.param;
    }

    public void setContextAddr(String contextAddr) {
        this.contextAddr = contextAddr;
    }

    public void setFromAddr(String fromAddr) {
        this.fromAddr = fromAddr;
    }

    public void setId(String id2) {
        this.f46951id = id2;
    }

    public void setPageType(int pageType) {
        this.pageType = pageType;
    }

    public void setParam(HashMap<String, String> param) {
        this.param = param;
    }
}
