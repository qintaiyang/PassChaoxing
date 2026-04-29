package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ValudateBean implements Parcelable {
    public static final Parcelable.Creator<ValudateBean> CREATOR = new C13728a();
    private int allCount;
    private List<CateBean> cataList;
    private List<CommentValudateBean> list;
    private int newFollowMsgCount;
    private int page;
    private int pageCount;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.ValudateBean$a */
    public class C13728a implements Parcelable.Creator<ValudateBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ValudateBean createFromParcel(Parcel in2) {
            return new ValudateBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ValudateBean[] newArray(int size) {
            return new ValudateBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAllCount() {
        return this.allCount;
    }

    public List<CateBean> getCataList() {
        return this.cataList;
    }

    public List<CommentValudateBean> getList() {
        return this.list;
    }

    public int getNewFollowMsgCount() {
        return this.newFollowMsgCount;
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

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setCataList(List<CateBean> cataList) {
        this.cataList = cataList;
    }

    public void setList(List<CommentValudateBean> list) {
        this.list = list;
    }

    public void setNewFollowMsgCount(int newFollowMsgCount) {
        this.newFollowMsgCount = newFollowMsgCount;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.allCount);
        dest.writeInt(this.page);
        dest.writeInt(this.pageCount);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.cataList);
        dest.writeTypedList(this.list);
        dest.writeInt(this.newFollowMsgCount);
    }

    public ValudateBean(Parcel in2) {
        this.allCount = in2.readInt();
        this.page = in2.readInt();
        this.pageCount = in2.readInt();
        this.pageSize = in2.readInt();
        this.cataList = in2.createTypedArrayList(CateBean.CREATOR);
        this.list = in2.createTypedArrayList(CommentValudateBean.CREATOR);
        this.newFollowMsgCount = in2.readInt();
    }
}
