package com.chaoxing.mobile.group;

import com.fanzhou.loader.DataParser;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TDynamicRecommendList<T> implements Serializable {
    private List<T> list;
    private List<DynamicDataInfo> listTag;
    private int page;
    private int pageCount;

    public static Type getType(Class clazz) {
        return DataParser.type(TDynamicRecommendList.class, clazz);
    }

    public List<T> getList() {
        return this.list;
    }

    public List<DynamicDataInfo> getListTag() {
        return this.listTag;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setListTag(List<DynamicDataInfo> listTag) {
        this.listTag = listTag;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }
}
