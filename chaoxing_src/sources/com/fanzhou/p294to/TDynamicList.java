package com.fanzhou.p294to;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TDynamicList<T> implements Serializable {
    private int allCount;
    private int index_Id;
    private long index_updateTime;
    private int judgeAttention;
    private List<T> list;
    private String msg;
    private int page;
    private int pageCount;
    private List<String> wordSegmentation;

    public int getAllCount() {
        return this.allCount;
    }

    public int getIndex_Id() {
        return this.index_Id;
    }

    public long getIndex_updateTime() {
        return this.index_updateTime;
    }

    public int getJudgeAttention() {
        return this.judgeAttention;
    }

    public List<T> getList() {
        return this.list;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public List<String> getWordSegmentation() {
        return this.wordSegmentation;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setIndex_Id(int index_Id) {
        this.index_Id = index_Id;
    }

    public void setIndex_updateTime(long index_updateTime) {
        this.index_updateTime = index_updateTime;
    }

    public void setJudgeAttention(int judgeAttention) {
        this.judgeAttention = judgeAttention;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setWordSegmentation(List<String> wordSegmentation) {
        this.wordSegmentation = wordSegmentation;
    }
}
