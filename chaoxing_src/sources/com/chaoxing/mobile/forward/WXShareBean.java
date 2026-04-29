package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class WXShareBean implements Parcelable {
    public static final Parcelable.Creator<WXShareBean> CREATOR = new C13434a();
    private int attachmentType;
    private boolean isFrients;
    private String titleText;
    private String withMedia;
    private String withTargetUrl;
    private String withText;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.WXShareBean$a */
    public class C13434a implements Parcelable.Creator<WXShareBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WXShareBean createFromParcel(Parcel in2) {
            return new WXShareBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WXShareBean[] newArray(int size) {
            return new WXShareBean[size];
        }
    }

    public WXShareBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WXShareBean(Parcel in2) {
        this.isFrients = in2.readByte() != 0;
        this.titleText = in2.readString();
        this.withText = in2.readString();
        this.withTargetUrl = in2.readString();
        this.withMedia = in2.readString();
        this.attachmentType = in2.readInt();
    }

    public int getAttachmentType() {
        return this.attachmentType;
    }

    public String getTitleText() {
        return this.titleText;
    }

    public String getWithMedia() {
        return this.withMedia;
    }

    public String getWithTargetUrl() {
        return this.withTargetUrl;
    }

    public String getWithText() {
        return this.withText;
    }

    public boolean isFrients() {
        return this.isFrients;
    }

    public void setAttachmentType(int attachmentType) {
        this.attachmentType = attachmentType;
    }

    public void setIsFrients(boolean isFrients) {
        this.isFrients = isFrients;
    }

    public void setTitleText(String titleText) {
        this.titleText = titleText;
    }

    public void setWithMedia(String withMedia) {
        this.withMedia = withMedia;
    }

    public void setWithTargetUrl(String withTargetUrl) {
        this.withTargetUrl = withTargetUrl;
    }

    public void setWithText(String withText) {
        this.withText = withText;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isFrients ? (byte) 1 : (byte) 0);
        parcel.writeString(this.titleText);
        parcel.writeString(this.withText);
        parcel.writeString(this.withTargetUrl);
        parcel.writeString(this.withMedia);
        parcel.writeInt(this.attachmentType);
    }
}
