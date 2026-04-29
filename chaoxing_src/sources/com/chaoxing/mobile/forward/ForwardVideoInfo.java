package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardVideoInfo implements Parcelable {
    public static final Parcelable.Creator<ForwardVideoInfo> CREATOR = new C13418a();
    private String imgUrl;
    private String localPath;
    private String thumbnailUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardVideoInfo$a */
    public class C13418a implements Parcelable.Creator<ForwardVideoInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardVideoInfo createFromParcel(Parcel source) {
            return new ForwardVideoInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardVideoInfo[] newArray(int size) {
            return new ForwardVideoInfo[size];
        }
    }

    public ForwardVideoInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardVideoInfo(Parcel in2) {
        this.localPath = in2.readString();
        this.imgUrl = in2.readString();
        this.thumbnailUrl = in2.readString();
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setImgUrl(String pImgUrl) {
        this.imgUrl = pImgUrl;
    }

    public void setLocalPath(String pLocalPath) {
        this.localPath = pLocalPath;
    }

    public void setThumbnailUrl(String pThumbnailUrl) {
        this.thumbnailUrl = pThumbnailUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.localPath);
        dest.writeString(this.imgUrl);
        dest.writeString(this.thumbnailUrl);
    }
}
