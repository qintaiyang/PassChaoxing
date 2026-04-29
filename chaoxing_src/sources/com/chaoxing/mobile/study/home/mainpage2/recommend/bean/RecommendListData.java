package com.chaoxing.mobile.study.home.mainpage2.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendListData implements Parcelable {
    public static final Parcelable.Creator<RecommendListData> CREATOR = new C22470a();
    private int lastPage;
    private String lastValue;
    private List<Resource> list;
    private int pageSize;
    private int wCardNumber;
    private int wContributorNumber;
    private int zCardNumber;
    private int zContributorNumber;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendListData$a */
    public class C22470a implements Parcelable.Creator<RecommendListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendListData createFromParcel(Parcel in2) {
            return new RecommendListData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendListData[] newArray(int size) {
            return new RecommendListData[size];
        }
    }

    public RecommendListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendListData(Parcel in2) {
        this.lastValue = in2.readString();
        this.lastPage = in2.readInt();
        this.pageSize = in2.readInt();
        this.list = in2.createTypedArrayList(Resource.CREATOR);
        this.wCardNumber = in2.readInt();
        this.wContributorNumber = in2.readInt();
        this.zCardNumber = in2.readInt();
        this.zContributorNumber = in2.readInt();
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public List<Resource> getList() {
        return this.list;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getwCardNumber() {
        return this.wCardNumber;
    }

    public int getwContributorNumber() {
        return this.wContributorNumber;
    }

    public int getzCardNumber() {
        return this.zCardNumber;
    }

    public int getzContributorNumber() {
        return this.zContributorNumber;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<Resource> list) {
        this.list = list;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setwCardNumber(int wCardNumber) {
        this.wCardNumber = wCardNumber;
    }

    public void setwContributorNumber(int wContributorNumber) {
        this.wContributorNumber = wContributorNumber;
    }

    public void setzCardNumber(int zCardNumber) {
        this.zCardNumber = zCardNumber;
    }

    public void setzContributorNumber(int zContributorNumber) {
        this.zContributorNumber = zContributorNumber;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.lastValue);
        dest.writeInt(this.lastPage);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.list);
        dest.writeInt(this.wCardNumber);
        dest.writeInt(this.wContributorNumber);
        dest.writeInt(this.zCardNumber);
        dest.writeInt(this.zContributorNumber);
    }
}
