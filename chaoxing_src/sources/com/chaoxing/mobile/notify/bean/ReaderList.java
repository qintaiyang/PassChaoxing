package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.study.contacts.ContactPersonInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReaderList implements Parcelable {
    public static final Parcelable.Creator<ReaderList> CREATOR = new C19053a();
    private int allCount;
    private int count_noread;
    private int count_read;
    private String lastAuxValue;
    private int lastPage;
    private String lastValue;
    private List<ContactPersonInfo> list;
    private int otherReadersCount;
    private int page;
    private int pageCount;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ReaderList$a */
    public class C19053a implements Parcelable.Creator<ReaderList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReaderList createFromParcel(Parcel source) {
            return new ReaderList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReaderList[] newArray(int size) {
            return new ReaderList[size];
        }
    }

    public ReaderList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReaderList(Parcel in2) {
        this.list = in2.createTypedArrayList(ContactPersonInfo.CREATOR);
        this.allCount = in2.readInt();
        this.page = in2.readInt();
        this.pageCount = in2.readInt();
        this.pageSize = in2.readInt();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readString();
        this.lastAuxValue = in2.readString();
        this.count_noread = in2.readInt();
        this.count_read = in2.readInt();
        this.otherReadersCount = in2.readInt();
    }

    public int getAllCount() {
        return this.allCount;
    }

    public int getCount_noread() {
        return this.count_noread;
    }

    public int getCount_read() {
        return this.count_read;
    }

    public String getLastAuxValue() {
        return this.lastAuxValue;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public List<ContactPersonInfo> getList() {
        return this.list;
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

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setCount_noread(int count_noread) {
        this.count_noread = count_noread;
    }

    public void setCount_read(int count_read) {
        this.count_read = count_read;
    }

    public void setLastAuxValue(String lastAuxValue) {
        this.lastAuxValue = lastAuxValue;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<ContactPersonInfo> list) {
        this.list = list;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        dest.writeInt(this.allCount);
        dest.writeInt(this.page);
        dest.writeInt(this.pageCount);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.lastPage);
        dest.writeString(this.lastValue);
        dest.writeString(this.lastAuxValue);
        dest.writeInt(this.count_noread);
        dest.writeInt(this.count_read);
        dest.writeInt(this.otherReadersCount);
    }
}
