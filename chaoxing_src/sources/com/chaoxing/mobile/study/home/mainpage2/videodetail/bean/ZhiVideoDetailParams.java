package com.chaoxing.mobile.study.home.mainpage2.videodetail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoDetailParams implements Parcelable {
    public static final Parcelable.Creator<ZhiVideoDetailParams> CREATOR = new C22535a();
    private float aspectRatio;
    private int lastPage;
    private long lastValue;
    private Param4History param4History;
    private Param4Main param4Main;
    private Param4PersonInfo param4PersonInfo;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.ZhiVideoDetailParams$a */
    public class C22535a implements Parcelable.Creator<ZhiVideoDetailParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ZhiVideoDetailParams createFromParcel(Parcel in2) {
            return new ZhiVideoDetailParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZhiVideoDetailParams[] newArray(int size) {
            return new ZhiVideoDetailParams[size];
        }
    }

    public ZhiVideoDetailParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ZhiVideoDetailParams(Parcel in2) {
        this.uuid = in2.readString();
        this.aspectRatio = in2.readFloat();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readLong();
        this.param4Main = (Param4Main) in2.readParcelable(Param4Main.class.getClassLoader());
        this.param4History = (Param4History) in2.readParcelable(Param4History.class.getClassLoader());
        this.param4PersonInfo = (Param4PersonInfo) in2.readParcelable(Param4PersonInfo.class.getClassLoader());
    }

    public float getAspectRatio() {
        return this.aspectRatio;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public Param4History getParam4History() {
        return this.param4History;
    }

    public Param4Main getParam4Main() {
        return this.param4Main;
    }

    public Param4PersonInfo getParam4PersonInfo() {
        return this.param4PersonInfo;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAspectRatio(float aspectRatio) {
        this.aspectRatio = aspectRatio;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setParam4History(Param4History param4History) {
        this.param4History = param4History;
    }

    public void setParam4Main(Param4Main param4Main) {
        this.param4Main = param4Main;
    }

    public void setParam4PersonInfo(Param4PersonInfo param4PersonInfo) {
        this.param4PersonInfo = param4PersonInfo;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uuid);
        dest.writeFloat(this.aspectRatio);
        dest.writeInt(this.lastPage);
        dest.writeLong(this.lastValue);
        dest.writeParcelable(this.param4Main, flags);
        dest.writeParcelable(this.param4History, flags);
        dest.writeParcelable(this.param4PersonInfo, flags);
    }
}
