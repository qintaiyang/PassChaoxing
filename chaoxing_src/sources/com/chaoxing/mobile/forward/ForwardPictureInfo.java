package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardPictureInfo implements Parcelable {
    public static final Parcelable.Creator<ForwardPictureInfo> CREATOR = new C13413a();
    private String imgUrl;
    private String localPath;
    private int needForward;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardPictureInfo$a */
    public class C13413a implements Parcelable.Creator<ForwardPictureInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardPictureInfo createFromParcel(Parcel in2) {
            return new ForwardPictureInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardPictureInfo[] newArray(int size) {
            return new ForwardPictureInfo[size];
        }
    }

    public ForwardPictureInfo() {
        this.needForward = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public int getNeedForward() {
        return this.needForward;
    }

    public void setImgUrl(String webPath) {
        this.imgUrl = webPath;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public void setNeedForward(int needForward) {
        this.needForward = needForward;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.localPath);
        dest.writeString(this.imgUrl);
        dest.writeInt(this.needForward);
    }

    public ForwardPictureInfo(Parcel in2) {
        this.needForward = 1;
        this.localPath = in2.readString();
        this.imgUrl = in2.readString();
        this.needForward = in2.readInt();
    }
}
