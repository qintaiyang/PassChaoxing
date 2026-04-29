package com.fanzhou.common;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageObject implements Parcelable {
    public static final Parcelable.Creator<ImageObject> CREATOR = new C25808a();
    private String fid;
    private int isMirror;
    private int needLoadUrl;
    private String objectId;
    private String previewName;
    private String resId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.common.ImageObject$a */
    public class C25808a implements Parcelable.Creator<ImageObject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageObject createFromParcel(Parcel source) {
            return new ImageObject(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageObject[] newArray(int size) {
            return new ImageObject[size];
        }
    }

    public ImageObject() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageObject(Parcel in2) {
        this.previewName = in2.readString();
        this.needLoadUrl = in2.readInt();
        this.objectId = in2.readString();
        this.resId = in2.readString();
        this.isMirror = in2.readInt();
        this.fid = in2.readString();
    }

    public String getFid() {
        return this.fid;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public int getNeedLoadUrl() {
        return this.needLoadUrl;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getPreviewName() {
        return this.previewName;
    }

    public String getResId() {
        return this.resId;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setNeedLoadUrl(int needLoadUrl) {
        this.needLoadUrl = needLoadUrl;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPreviewName(String previewName) {
        this.previewName = previewName;
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.previewName);
        dest.writeInt(this.needLoadUrl);
        dest.writeString(this.objectId);
        dest.writeString(this.resId);
        dest.writeInt(this.isMirror);
        dest.writeString(this.fid);
    }
}
