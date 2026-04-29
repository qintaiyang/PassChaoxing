package com.chaoxing.mobile.study.home.mainpage2.videodetail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Param4Main implements Parcelable {
    public static final Parcelable.Creator<Param4Main> CREATOR = new C22533a();
    private String bbsId;
    private String labelUuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.Param4Main$a */
    public class C22533a implements Parcelable.Creator<Param4Main> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Param4Main createFromParcel(Parcel in2) {
            return new Param4Main(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Param4Main[] newArray(int size) {
            return new Param4Main[size];
        }
    }

    public Param4Main() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Param4Main(Parcel in2) {
        this.bbsId = in2.readString();
        this.labelUuid = in2.readString();
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public String getLabelUuid() {
        return this.labelUuid;
    }

    public void setBbsId(String bbsId) {
        this.bbsId = bbsId;
    }

    public void setLabelUuid(String labelUuid) {
        this.labelUuid = labelUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsId);
        dest.writeString(this.labelUuid);
    }
}
