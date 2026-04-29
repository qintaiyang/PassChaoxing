package com.chaoxing.mobile.group;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupPraiseResult implements Serializable {
    private int count;
    private int relationId;
    private int type;

    public int getCount() {
        return this.count;
    }

    public int getRelationId() {
        return this.relationId;
    }

    public int getType() {
        return this.type;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setRelationId(int relationId) {
        this.relationId = relationId;
    }

    public void setType(int type) {
        this.type = type;
    }
}
