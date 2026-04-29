package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendResponse4Note implements Parcelable {
    public static final Parcelable.Creator<RecommendResponse4Note> CREATOR = new C22248a();
    private int code;
    private long cpage;
    private RecommendData4Note data;
    private String msg;
    private boolean status;
    private long totalCount;
    private long totalPage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse4Note$a */
    public class C22248a implements Parcelable.Creator<RecommendResponse4Note> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendResponse4Note createFromParcel(Parcel in2) {
            return new RecommendResponse4Note(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendResponse4Note[] newArray(int size) {
            return new RecommendResponse4Note[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.code;
    }

    public long getCpage() {
        return this.cpage;
    }

    public RecommendData4Note getData() {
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

    public void setData(RecommendData4Note data) {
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
        parcel.writeParcelable(this.data, i11);
        parcel.writeString(this.msg);
        parcel.writeInt(this.code);
    }

    public RecommendResponse4Note(Parcel in2) {
        boolean z11;
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.status = z11;
        this.totalCount = in2.readLong();
        this.totalPage = in2.readLong();
        this.cpage = in2.readLong();
        this.data = (RecommendData4Note) in2.readParcelable(RecommendData4Note.class.getClassLoader());
        this.msg = in2.readString();
        this.code = in2.readInt();
    }
}
