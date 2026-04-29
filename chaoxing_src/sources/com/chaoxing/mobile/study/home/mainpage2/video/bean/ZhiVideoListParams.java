package com.chaoxing.mobile.study.home.mainpage2.video.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoListParams implements Parcelable {
    public static final Parcelable.Creator<ZhiVideoListParams> CREATOR = new C22506a();
    private String bbsId;
    private int from;
    private String labelUuid;
    private String otherPuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.bean.ZhiVideoListParams$a */
    public class C22506a implements Parcelable.Creator<ZhiVideoListParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ZhiVideoListParams createFromParcel(Parcel in2) {
            return new ZhiVideoListParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZhiVideoListParams[] newArray(int size) {
            return new ZhiVideoListParams[size];
        }
    }

    private ZhiVideoListParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ZhiVideoListParams(Parcel in2) {
        this.from = in2.readInt();
        this.bbsId = in2.readString();
        this.labelUuid = in2.readString();
        this.otherPuid = in2.readString();
    }

    public static ZhiVideoListParams create4Main(String bbsId, String labelUuid) {
        ZhiVideoListParams zhiVideoListParams = new ZhiVideoListParams();
        zhiVideoListParams.from = 1;
        zhiVideoListParams.bbsId = bbsId;
        zhiVideoListParams.labelUuid = labelUuid;
        return zhiVideoListParams;
    }

    public static ZhiVideoListParams create4PersonInfo(String otherPuid) {
        ZhiVideoListParams zhiVideoListParams = new ZhiVideoListParams();
        zhiVideoListParams.from = 2;
        zhiVideoListParams.otherPuid = otherPuid;
        return zhiVideoListParams;
    }

    public static ZhiVideoListParams createInvalid() {
        return new ZhiVideoListParams();
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public String getLabelUuid() {
        return this.labelUuid;
    }

    public String getOtherPuid() {
        return this.otherPuid;
    }

    public boolean isFromMain() {
        return this.from == 1;
    }

    public boolean isFromPersonInfo() {
        return this.from == 2;
    }

    public void setBbsId(String bbsId) {
        this.bbsId = bbsId;
    }

    public void setLabelUuid(String labelUuid) {
        this.labelUuid = labelUuid;
    }

    public void setOtherPuid(String otherPuid) {
        this.otherPuid = otherPuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.from);
        dest.writeString(this.bbsId);
        dest.writeString(this.labelUuid);
        dest.writeString(this.otherPuid);
    }
}
