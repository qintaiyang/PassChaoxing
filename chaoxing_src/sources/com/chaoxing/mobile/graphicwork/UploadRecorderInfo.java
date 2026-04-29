package com.chaoxing.mobile.graphicwork;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UploadRecorderInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<UploadRecorderInfo> CREATOR = new C13489a();
    private long audioLegth;
    private String audioName;
    private String audioPath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.UploadRecorderInfo$a */
    public class C13489a implements Parcelable.Creator<UploadRecorderInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadRecorderInfo createFromParcel(Parcel in2) {
            return new UploadRecorderInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadRecorderInfo[] newArray(int size) {
            return new UploadRecorderInfo[size];
        }
    }

    public UploadRecorderInfo(Parcel in2) {
        this.audioName = in2.readString();
        this.audioPath = in2.readString();
        this.audioLegth = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAudioLegth() {
        return this.audioLegth;
    }

    public String getAudioName() {
        return this.audioName;
    }

    public String getAudioPath() {
        return this.audioPath;
    }

    public void setAudioLegth(long audioLegth) {
        this.audioLegth = audioLegth;
    }

    public void setAudioName(String audioName) {
        this.audioName = audioName;
    }

    public void setAudioPath(String audioPath) {
        this.audioPath = audioPath;
    }

    public String toString() {
        return "UploadGraphicWorkInfo{audioLegth=" + this.audioLegth + ", audioName='" + this.audioName + "', audioPath='" + this.audioPath + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.audioName);
        dest.writeString(this.audioPath);
        dest.writeLong(this.audioLegth);
    }

    public UploadRecorderInfo() {
    }
}
