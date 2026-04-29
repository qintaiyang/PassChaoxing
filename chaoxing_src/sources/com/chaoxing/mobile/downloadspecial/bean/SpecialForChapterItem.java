package com.chaoxing.mobile.downloadspecial.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SpecialForChapterItem implements Parcelable {
    public static final Parcelable.Creator<SpecialForChapterItem> CREATOR = new C12077a();
    private int chapterCount;
    private String downloadUrl;
    private String puid;
    private String specialId;
    private int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.bean.SpecialForChapterItem$a */
    public class C12077a implements Parcelable.Creator<SpecialForChapterItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpecialForChapterItem createFromParcel(Parcel in2) {
            return new SpecialForChapterItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpecialForChapterItem[] newArray(int size) {
            return new SpecialForChapterItem[size];
        }
    }

    public SpecialForChapterItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SpecialForChapterItem(Parcel in2) {
        this.puid = in2.readString();
        this.specialId = in2.readString();
        this.downloadUrl = in2.readString();
        this.chapterCount = in2.readInt();
        this.status = in2.readInt();
    }

    public int getChapterCount() {
        return this.chapterCount;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSpecialId() {
        return this.specialId;
    }

    public int getStatus() {
        return this.status;
    }

    public void setChapterCount(int chapterCount) {
        this.chapterCount = chapterCount;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSpecialId(String specialId) {
        this.specialId = specialId;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeString(this.specialId);
        dest.writeString(this.downloadUrl);
        dest.writeInt(this.chapterCount);
        dest.writeInt(this.status);
    }
}
