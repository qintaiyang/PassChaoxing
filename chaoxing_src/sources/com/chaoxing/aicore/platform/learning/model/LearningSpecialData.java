package com.chaoxing.aicore.platform.learning.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSpecialData implements Serializable {
    private List<String> clazzIds;
    private HashMap<String, List<String>> clazzWorkRelationIds;
    private String dataSourceType;
    private String startTime;
    private String title;
    private String workLibraryId;
    private String workRelationId;

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            LearningSpecialData learningSpecialData = (LearningSpecialData) o11;
            if (TextUtils.equals(this.workLibraryId, learningSpecialData.workLibraryId) && TextUtils.equals(this.workRelationId, learningSpecialData.workRelationId)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getClazzIds() {
        return this.clazzIds;
    }

    public HashMap<String, List<String>> getClazzWorkRelationIds() {
        return this.clazzWorkRelationIds;
    }

    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getTitle() {
        return this.title;
    }

    public String getWorkLibraryId() {
        return this.workLibraryId;
    }

    public String getWorkRelationId() {
        return this.workRelationId;
    }

    public void setClazzIds(List<String> clazzIds) {
        this.clazzIds = clazzIds;
    }

    public void setClazzWorkRelationIds(HashMap<String, List<String>> clazzWorkRelationIds) {
        this.clazzWorkRelationIds = clazzWorkRelationIds;
    }

    public void setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setWorkLibraryId(String workLibraryId) {
        this.workLibraryId = workLibraryId;
    }

    public void setWorkRelationId(String workRelationId) {
        this.workRelationId = workRelationId;
    }
}
