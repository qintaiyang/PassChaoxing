package com.chaoxing.mobile.group.module;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MemberData<T> implements Parcelable {
    public static final Parcelable.Creator<MemberData> CREATOR = new C14190a();
    private int allCount;
    private String lastId;
    private String lastJoinTime;
    private int lastPage;
    private List<T> list;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.MemberData$a */
    public class C14190a implements Parcelable.Creator<MemberData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MemberData createFromParcel(Parcel in2) {
            return new MemberData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MemberData[] newArray(int size) {
            return new MemberData[size];
        }
    }

    public MemberData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MemberData(Parcel in2) {
        this.allCount = in2.readInt();
        this.lastJoinTime = in2.readString();
        this.lastId = in2.readString();
        this.pageSize = in2.readInt();
        this.lastPage = in2.readInt();
    }

    public int getAllCount() {
        return this.allCount;
    }

    public String getLastId() {
        return this.lastId;
    }

    public String getLastJoinTime() {
        return this.lastJoinTime;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public List<T> getList() {
        return this.list;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setLastId(String lastId) {
        this.lastId = lastId;
    }

    public void setLastJoinTime(String lastJoinTime) {
        this.lastJoinTime = lastJoinTime;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.allCount);
        dest.writeString(this.lastJoinTime);
        dest.writeString(this.lastId);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.lastPage);
    }
}
