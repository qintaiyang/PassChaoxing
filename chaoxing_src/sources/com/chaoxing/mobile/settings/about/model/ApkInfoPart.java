package com.chaoxing.mobile.settings.about.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ApkInfoPart implements Parcelable {
    public static final Parcelable.Creator<ApkInfoPart> CREATOR = new C21973a();
    private long havePart;
    private long partLimitNum;
    private long partNum;
    private String partdownloadurl;
    private String partmessage;
    private String partversion;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.about.model.ApkInfoPart$a */
    public class C21973a implements Parcelable.Creator<ApkInfoPart> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApkInfoPart createFromParcel(Parcel in2) {
            return new ApkInfoPart(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApkInfoPart[] newArray(int size) {
            return new ApkInfoPart[size];
        }
    }

    public ApkInfoPart() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApkInfoPart(Parcel in2) {
        this.partLimitNum = in2.readLong();
        this.partmessage = in2.readString();
        this.partdownloadurl = in2.readString();
        this.havePart = in2.readLong();
        this.partversion = in2.readString();
        this.partNum = in2.readLong();
    }

    public long getHavePart() {
        return this.havePart;
    }

    public long getPartLimitNum() {
        return this.partLimitNum;
    }

    public long getPartNum() {
        return this.partNum;
    }

    public String getPartdownloadurl() {
        return this.partdownloadurl;
    }

    public String getPartmessage() {
        return this.partmessage;
    }

    public String getPartversion() {
        return this.partversion;
    }

    public void setHavePart(long havePart) {
        this.havePart = havePart;
    }

    public void setPartLimitNum(long partLimitNum) {
        this.partLimitNum = partLimitNum;
    }

    public void setPartNum(long partNum) {
        this.partNum = partNum;
    }

    public void setPartdownloadurl(String partdownloadurl) {
        this.partdownloadurl = partdownloadurl;
    }

    public void setPartmessage(String partmessage) {
        this.partmessage = partmessage;
    }

    public void setPartversion(String partversion) {
        this.partversion = partversion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.partLimitNum);
        dest.writeString(this.partmessage);
        dest.writeString(this.partdownloadurl);
        dest.writeLong(this.havePart);
        dest.writeString(this.partversion);
        dest.writeLong(this.partNum);
    }
}
