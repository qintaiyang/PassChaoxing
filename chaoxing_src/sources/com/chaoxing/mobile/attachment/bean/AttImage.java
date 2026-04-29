package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttImage implements Parcelable {
    public static final Parcelable.Creator<AttImage> CREATOR = new C8285a();
    private int imageId;
    private String localUrl;
    private int position;
    private int reminderId;
    private String romoteUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.AttImage$a */
    public class C8285a implements Parcelable.Creator<AttImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttImage createFromParcel(Parcel parcel) {
            return new AttImage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttImage[] newArray(int i11) {
            return new AttImage[i11];
        }
    }

    public AttImage(int i11, int i12, int i13, String str, String str2) {
        this.imageId = i11;
        this.reminderId = i12;
        this.position = i13;
        this.localUrl = str;
        this.romoteUrl = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.imageId;
    }

    public String getLocalUrl() {
        return this.localUrl;
    }

    public int getPosition() {
        return this.position;
    }

    public int getReminderId() {
        return this.reminderId;
    }

    public String getRomoteUrl() {
        return this.romoteUrl;
    }

    public void setId(int i11) {
        this.imageId = i11;
    }

    public void setLocalUrl(String str) {
        this.localUrl = str;
    }

    public void setPosition(int i11) {
        this.position = i11;
    }

    public void setReminderId(int i11) {
        this.reminderId = i11;
    }

    public void setRomoteUrl(String str) {
        this.romoteUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.imageId);
        parcel.writeInt(this.reminderId);
        parcel.writeInt(this.position);
        parcel.writeString(this.localUrl);
        parcel.writeString(this.romoteUrl);
    }

    public AttImage(Parcel parcel) {
        this.imageId = parcel.readInt();
        this.reminderId = parcel.readInt();
        this.position = parcel.readInt();
        this.localUrl = parcel.readString();
        this.romoteUrl = parcel.readString();
    }
}
