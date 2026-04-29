package com.chaoxing.mobile.note;

import com.chaoxing.mobile.group.UserAuth;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TListData<T> implements Serializable {
    private int allCount;
    private List<T> list;
    private String msg;
    private int otherReadersCount;
    private int page;
    private int pageCount;
    private int pageSize;
    private boolean result;
    private long update_time;
    private UserAuth userAuth;

    public int getAllCount() {
        return this.allCount;
    }

    public List<T> getList() {
        return this.list;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getOtherReadersCount() {
        return this.otherReadersCount;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }

    public boolean isResult() {
        return this.result;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setOtherReadersCount(int otherReadersCount) {
        this.otherReadersCount = otherReadersCount;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }
}
