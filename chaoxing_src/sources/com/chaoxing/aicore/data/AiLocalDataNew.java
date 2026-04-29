package com.chaoxing.aicore.data;

import com.chaoxing.aicore.data.AiData;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiLocalDataNew implements Serializable {
    private List<AiLocalResource> aidataList;
    private String answer;
    private String answerType;
    private boolean newData = false;
    private List<AiData.MenuItem> onLineDataList;

    public String getAnswer() {
        return this.answer;
    }

    public String getAnswerType() {
        return this.answerType;
    }

    public List<AiLocalResource> getDataList() {
        return this.aidataList;
    }

    public List<AiData.MenuItem> getOnLineDataList() {
        return this.onLineDataList;
    }

    public boolean isNewData() {
        return this.newData;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setAnswerType(String answerType) {
        this.answerType = answerType;
    }

    public void setDataList(List<AiLocalResource> dataList) {
        this.aidataList = dataList;
    }

    public void setNewData(boolean newData) {
        this.newData = newData;
    }

    public void setOnLineDataList(List<AiData.MenuItem> onLineDataList) {
        this.onLineDataList = onLineDataList;
    }

    public static boolean contains(List<AiResource> dataList, AiResource compareObject) {
        Iterator<AiResource> it = dataList.iterator();
        while (it.hasNext()) {
            if (Objects.equals(compareObject.getKey(), it.next().getKey())) {
                return true;
            }
        }
        return false;
    }
}
