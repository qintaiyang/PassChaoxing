package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.notify.NoticeInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ClientSearchResultBean implements Parcelable {
    public static final Parcelable.Creator<ClientSearchResultBean> CREATOR = new C22880a();
    private int lastPage;
    private List<NoticeInfo> noticeList;
    private int pageCount;
    private int pageSize;
    private String searchWords;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.ClientSearchResultBean$a */
    public class C22880a implements Parcelable.Creator<ClientSearchResultBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClientSearchResultBean createFromParcel(Parcel in2) {
            return new ClientSearchResultBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClientSearchResultBean[] newArray(int size) {
            return new ClientSearchResultBean[size];
        }
    }

    public ClientSearchResultBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClientSearchResultBean(Parcel in2) {
        this.lastPage = in2.readInt();
        this.pageCount = in2.readInt();
        this.pageSize = in2.readInt();
        this.searchWords = in2.readString();
        this.type = in2.readInt();
        this.noticeList = in2.createTypedArrayList(NoticeInfo.CREATOR);
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public List<NoticeInfo> getNoticeList() {
        return this.noticeList;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public String getSearchWords() {
        return this.searchWords;
    }

    public int getType() {
        return this.type;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setNoticeList(List<NoticeInfo> noticeList) {
        this.noticeList = noticeList;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setSearchWords(String searchWords) {
        this.searchWords = searchWords;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.lastPage);
        parcel.writeInt(this.pageCount);
        parcel.writeInt(this.pageSize);
        parcel.writeString(this.searchWords);
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.noticeList);
    }
}
