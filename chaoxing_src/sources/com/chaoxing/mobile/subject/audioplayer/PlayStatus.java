package com.chaoxing.mobile.subject.audioplayer;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PlayStatus implements Parcelable {
    public static final Parcelable.Creator<PlayStatus> CREATOR = new C22689a();
    private ControlConfig controlConfig;
    private String mediaId;
    private int sourceType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.audioplayer.PlayStatus$a */
    public class C22689a implements Parcelable.Creator<PlayStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlayStatus createFromParcel(Parcel in2) {
            return new PlayStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlayStatus[] newArray(int size) {
            return new PlayStatus[size];
        }
    }

    public PlayStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlayStatus(Parcel in2) {
        this.sourceType = in2.readInt();
        this.mediaId = in2.readString();
        this.controlConfig = (ControlConfig) in2.readParcelable(ControlConfig.class.getClassLoader());
    }

    public ControlConfig getControlConfig() {
        return this.controlConfig;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setControlConfig(ControlConfig controlConfig) {
        this.controlConfig = controlConfig;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.sourceType);
        dest.writeString(this.mediaId);
        dest.writeParcelable(this.controlConfig, flags);
    }
}
