package com.chaoxing.mobile.note.bean;

import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.fanzhou.p294to.TDynamicList;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TDataDynamicList<T> implements Serializable {
    private TDynamicList<T> data;
    private String errorMsg;
    private transient boolean isLoadServer;
    private String msg;
    private int page;
    private transient String request_tag;
    private int result;
    private transient TDynamicRecommendData<DynamicRecommend> tDynamicRecommendData;

    public TDynamicList<T> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getPage() {
        return this.page;
    }

    public String getRequest_tag() {
        return this.request_tag;
    }

    public int getResult() {
        return this.result;
    }

    public TDynamicRecommendData<DynamicRecommend> gettDynamicRecommendData() {
        return this.tDynamicRecommendData;
    }

    public boolean isLoadServer() {
        return this.isLoadServer;
    }

    public void setData(TDynamicList<T> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setLoadServer(boolean loadServer) {
        this.isLoadServer = loadServer;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setRequest_tag(String request_tag) {
        this.request_tag = request_tag;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void settDynamicRecommendData(TDynamicRecommendData<DynamicRecommend> tDynamicRecommendData) {
        this.tDynamicRecommendData = tDynamicRecommendData;
    }
}
