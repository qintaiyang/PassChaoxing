package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SnapShotImage implements Parcelable {
    public static final Parcelable.Creator<SnapShotImage> CREATOR = new C11268a();
    private String channel;
    private String checkUuid;
    private String filePath;
    private int height;
    private String imgUrl;
    private int uid;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.SnapShotImage$a */
    public class C11268a implements Parcelable.Creator<SnapShotImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SnapShotImage createFromParcel(Parcel in2) {
            return new SnapShotImage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SnapShotImage[] newArray(int size) {
            return new SnapShotImage[size];
        }
    }

    public SnapShotImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SnapShotImage(String channel, int uid, String filePath, int width, int height, String checkUuid) {
        this.channel = channel;
        this.uid = uid;
        this.filePath = filePath;
        this.width = width;
        this.height = height;
        this.checkUuid = checkUuid;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getCheckUuid() {
        return this.checkUuid;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getHeight() {
        return this.height;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getUid() {
        return this.uid;
    }

    public int getWidth() {
        return this.width;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setCheckUuid(String checkUuid) {
        this.checkUuid = checkUuid;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.channel);
        dest.writeInt(this.uid);
        dest.writeString(this.filePath);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.imgUrl);
        dest.writeString(this.checkUuid);
    }

    public SnapShotImage(Parcel in2) {
        this.channel = in2.readString();
        this.uid = in2.readInt();
        this.filePath = in2.readString();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.imgUrl = in2.readString();
        this.checkUuid = in2.readString();
    }
}
