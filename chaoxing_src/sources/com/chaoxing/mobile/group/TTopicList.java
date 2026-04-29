package com.chaoxing.mobile.group;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TTopicList<T> implements Serializable {
    private int allCount;
    private GroupPraise circle;
    private List<TopicFolder> folder_list;
    private long lastGetMsgListTime;
    private int lastPage;
    private long lastValue;
    private List<T> list;
    private int page;
    private int pageCount;
    private int pageSize;
    private long update_time;
    private UserAuth userAuth;

    public int getAllCount() {
        return this.allCount;
    }

    public GroupPraise getCircle() {
        return this.circle;
    }

    public List<TopicFolder> getFolder_list() {
        return this.folder_list;
    }

    public long getLastGetMsgListTime() {
        return this.lastGetMsgListTime;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<T> getList() {
        return this.list;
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

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setCircle(GroupPraise circle) {
        this.circle = circle;
    }

    public void setFolder_list(List<TopicFolder> folder_list) {
        this.folder_list = folder_list;
    }

    public void setLastGetMsgListTime(long pLastGetMsgListTime) {
        this.lastGetMsgListTime = pLastGetMsgListTime;
    }

    public void setLastPage(int pLastPage) {
        this.lastPage = pLastPage;
    }

    public void setLastValue(long pLastValue) {
        this.lastValue = pLastValue;
    }

    public void setList(List<T> list) {
        this.list = list;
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

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }
}
