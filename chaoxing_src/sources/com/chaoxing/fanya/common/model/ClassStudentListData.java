package com.chaoxing.fanya.common.model;

import com.fanzhou.loader.ListData;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClassStudentListData<T> extends ListData<T> implements Serializable {
    private String lastClazzPersonId;

    public String getLastClazzPersonId() {
        return this.lastClazzPersonId;
    }

    public void setLastClazzPersonId(String lastClazzPersonId) {
        this.lastClazzPersonId = lastClazzPersonId;
    }
}
