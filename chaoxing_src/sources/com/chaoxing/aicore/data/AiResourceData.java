package com.chaoxing.aicore.data;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiResourceData implements Serializable {
    private List<AiLocalResource> aidataList;
    private String answer;
    private String answerType;
    private int sourceType = 0;

    public String getAnswer() {
        return this.answer;
    }

    public String getAnswerType() {
        return this.answerType;
    }

    public String getAuthor(int position) {
        List<AiLocalResource> list = this.aidataList;
        return (list == null || position < 0 || position >= list.size()) ? "" : this.aidataList.get(position).getResource().getAuthor();
    }

    public List<AiLocalResource> getDataList() {
        return this.aidataList;
    }

    public String getLogo(int position) {
        List<AiLocalResource> list = this.aidataList;
        if (list == null || position < 0 || position >= list.size()) {
            return null;
        }
        return this.aidataList.get(position).getResource().getLogo();
    }

    public String getResourceType(int position) {
        List<AiLocalResource> list = this.aidataList;
        return (list == null || position < 0 || position >= list.size()) ? "" : this.aidataList.get(position).getResource().getResourceType();
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getSubTitle(int position) {
        List<AiLocalResource> list = this.aidataList;
        return (list == null || position < 0 || position >= list.size()) ? "" : this.aidataList.get(position).getResource().getSubtitle();
    }

    public String getTitle(int position) {
        List<AiLocalResource> list = this.aidataList;
        return (list == null || position < 0 || position >= list.size()) ? "" : this.aidataList.get(position).getResource().getTitle();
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

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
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
