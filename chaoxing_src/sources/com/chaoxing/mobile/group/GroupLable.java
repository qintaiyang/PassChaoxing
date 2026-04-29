package com.chaoxing.mobile.group;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupLable implements Serializable {
    private int circleCount;
    private int flag;

    /* renamed from: id */
    private int f46501id;
    private String markName;
    private int markType;
    private int parentId;

    public int getCircleCount() {
        return this.circleCount;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getId() {
        return this.f46501id;
    }

    public String getMarkName() {
        return this.markName;
    }

    public int getMarkType() {
        return this.markType;
    }

    public int getParentId() {
        return this.parentId;
    }

    public void setCircleCount(int circleCount) {
        this.circleCount = circleCount;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public void setId(int id2) {
        this.f46501id = id2;
    }

    public void setMarkName(String markName) {
        this.markName = markName;
    }

    public void setMarkType(int markType) {
        this.markType = markType;
    }

    public void setParentId(int parentId) {
        this.parentId = parentId;
    }
}
