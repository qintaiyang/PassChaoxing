package com.chaoxing.mobile.clouddisk;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudVideoObject implements Parcelable {
    public static final Parcelable.Creator<CloudVideoObject> CREATOR = new C10280a();
    private String download;

    /* renamed from: hd */
    private String f34915hd;

    /* renamed from: md */
    private String f34916md;
    private boolean origin;

    /* renamed from: sd */
    private String f34917sd;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.CloudVideoObject$a */
    public class C10280a implements Parcelable.Creator<CloudVideoObject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudVideoObject createFromParcel(Parcel source) {
            return new CloudVideoObject(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudVideoObject[] newArray(int size) {
            return new CloudVideoObject[size];
        }
    }

    public CloudVideoObject() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudVideoObject(Parcel in2) {
        this.f34915hd = in2.readString();
        this.download = in2.readString();
        this.f34916md = in2.readString();
        this.origin = in2.readByte() != 0;
        this.f34917sd = in2.readString();
    }

    public String getDownload() {
        return this.download;
    }

    public String getHd() {
        return this.f34915hd;
    }

    public String getMd() {
        return this.f34916md;
    }

    public String getSd() {
        return this.f34917sd;
    }

    public boolean isOrigin() {
        return this.origin;
    }

    public void setDownload(String download) {
        this.download = download;
    }

    public void setHd(String hd2) {
        this.f34915hd = hd2;
    }

    public void setMd(String md2) {
        this.f34916md = md2;
    }

    public void setOrigin(boolean origin) {
        this.origin = origin;
    }

    public void setSd(String sd2) {
        this.f34917sd = sd2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f34915hd);
        parcel.writeString(this.download);
        parcel.writeString(this.f34916md);
        parcel.writeByte(this.origin ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f34917sd);
    }
}
