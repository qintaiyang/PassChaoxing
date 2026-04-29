package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ForwardCourse implements Parcelable {
    public static final Parcelable.Creator<ForwardCourse> CREATOR = new C8291a();
    private String fid;

    /* renamed from: id */
    private String f27084id;
    private String imageurl;
    private int isMirror;
    private String name;
    private String teacherfactor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.ForwardCourse$a */
    public class C8291a implements Parcelable.Creator<ForwardCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardCourse createFromParcel(Parcel parcel) {
            return new ForwardCourse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardCourse[] newArray(int i11) {
            return new ForwardCourse[i11];
        }
    }

    public ForwardCourse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardCourse(Parcel parcel) {
        this.f27084id = parcel.readString();
        this.imageurl = parcel.readString();
        this.name = parcel.readString();
        this.teacherfactor = parcel.readString();
        this.fid = parcel.readString();
        this.isMirror = parcel.readInt();
    }

    public String getFid() {
        return this.fid;
    }

    public String getId() {
        return this.f27084id;
    }

    public String getImageurl() {
        return this.imageurl;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getName() {
        return this.name;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setId(String str) {
        this.f27084id = str;
    }

    public void setImageurl(String str) {
        this.imageurl = str;
    }

    public void setIsMirror(int i11) {
        this.isMirror = i11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTeacherfactor(String str) {
        this.teacherfactor = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f27084id);
        parcel.writeString(this.imageurl);
        parcel.writeString(this.name);
        parcel.writeString(this.teacherfactor);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
    }
}
