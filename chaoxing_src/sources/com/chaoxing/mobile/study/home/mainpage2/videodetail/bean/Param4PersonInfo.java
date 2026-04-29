package com.chaoxing.mobile.study.home.mainpage2.videodetail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Param4PersonInfo implements Parcelable {
    public static final Parcelable.Creator<Param4PersonInfo> CREATOR = new C22534a();
    private String otherPuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.Param4PersonInfo$a */
    public class C22534a implements Parcelable.Creator<Param4PersonInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Param4PersonInfo createFromParcel(Parcel in2) {
            return new Param4PersonInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Param4PersonInfo[] newArray(int size) {
            return new Param4PersonInfo[size];
        }
    }

    public Param4PersonInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Param4PersonInfo(Parcel in2) {
        this.otherPuid = in2.readString();
    }

    public String getOtherPuid() {
        return this.otherPuid;
    }

    public void setOtherPuid(String otherPuid) {
        this.otherPuid = otherPuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.otherPuid);
    }
}
