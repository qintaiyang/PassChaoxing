package com.chaoxing.mobile.live.voicelive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VoiceControl implements Parcelable {
    public static final Parcelable.Creator<VoiceControl> CREATOR = new C16715a();
    private ControlConfig controlConfig;
    private String liveId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.VoiceControl$a */
    public class C16715a implements Parcelable.Creator<VoiceControl> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VoiceControl createFromParcel(Parcel source) {
            return new VoiceControl(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VoiceControl[] newArray(int size) {
            return new VoiceControl[size];
        }
    }

    public VoiceControl() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VoiceControl(Parcel in2) {
        this.liveId = in2.readString();
        this.controlConfig = (ControlConfig) in2.readParcelable(ControlConfig.class.getClassLoader());
    }

    public ControlConfig getControlConfig() {
        return this.controlConfig;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public void setControlConfig(ControlConfig controlConfig) {
        this.controlConfig = controlConfig;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.liveId);
        dest.writeParcelable(this.controlConfig, flags);
    }
}
