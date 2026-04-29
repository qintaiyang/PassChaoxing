package com.chaoxing.mobile.live.voicelive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ControlConfig implements Parcelable {
    public static final Parcelable.Creator<ControlConfig> CREATOR = new C16712a();
    public static final int VOICE_PLAY_TYPE = 2;
    public static final int VOICE_REPLAY_TYPE = 3;
    public static final int VOICE_STREAM_TYPE = 1;
    private int audioLiveType;
    private int controlCode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CCEnum {
        PAUSE,
        PLAY,
        RELEASE,
        MUTE,
        NOTE_MUTE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.ControlConfig$a */
    public class C16712a implements Parcelable.Creator<ControlConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ControlConfig createFromParcel(Parcel in2) {
            return new ControlConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ControlConfig[] newArray(int size) {
            return new ControlConfig[size];
        }
    }

    public ControlConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ControlConfig(Parcel in2) {
        this.controlCode = in2.readInt();
        this.audioLiveType = in2.readInt();
    }

    public int getAudioLiveType() {
        return this.audioLiveType;
    }

    public int getControlCode() {
        return this.controlCode;
    }

    public void setAudioLiveType(int audioLiveType) {
        this.audioLiveType = audioLiveType;
    }

    public void setControlCode(int controlCode) {
        this.controlCode = controlCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.controlCode);
        dest.writeInt(this.audioLiveType);
    }
}
