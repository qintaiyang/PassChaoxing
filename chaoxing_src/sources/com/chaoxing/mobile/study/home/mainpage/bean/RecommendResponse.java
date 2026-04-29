package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendResponse implements Parcelable {
    public static final Parcelable.Creator<RecommendResponse> CREATOR = new C22247a();
    private int code;
    private long cpage;
    private List<RecommendData> data;
    private String msg;
    private boolean status;
    private long totalCount;
    private long totalPage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse$a */
    public class C22247a implements Parcelable.Creator<RecommendResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendResponse createFromParcel(Parcel in2) {
            return new RecommendResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendResponse[] newArray(int size) {
            return new RecommendResponse[size];
        }
    }

    public RecommendResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendResponse(Parcel in2) {
        this.status = in2.readByte() != 0;
        this.totalCount = in2.readLong();
        this.totalPage = in2.readLong();
        this.cpage = in2.readLong();
        this.data = in2.createTypedArrayList(RecommendData.CREATOR);
        this.msg = in2.readString();
        this.code = in2.readInt();
    }

    public int getCode() {
        return this.code;
    }

    public long getCpage() {
        return this.cpage;
    }

    public List<RecommendData> getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public long getTotalCount() {
        return this.totalCount;
    }

    public long getTotalPage() {
        return this.totalPage;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setCpage(long cpage) {
        this.cpage = cpage;
    }

    public void setData(List<RecommendData> data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTotalCount(long totalCount) {
        this.totalCount = totalCount;
    }

    public void setTotalPage(long totalPage) {
        this.totalPage = totalPage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.totalCount);
        parcel.writeLong(this.totalPage);
        parcel.writeLong(this.cpage);
        parcel.writeTypedList(this.data);
        parcel.writeString(this.msg);
        parcel.writeInt(this.code);
    }
}
