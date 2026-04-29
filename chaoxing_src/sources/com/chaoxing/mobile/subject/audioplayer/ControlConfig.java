package com.chaoxing.mobile.subject.audioplayer;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ControlConfig implements Parcelable {
    public static final Parcelable.Creator<ControlConfig> CREATOR = new C22688a();
    private int loopMode;
    private int playState;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.audioplayer.ControlConfig$a */
    public class C22688a implements Parcelable.Creator<ControlConfig> {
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
        this.playState = -1;
        this.loopMode = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLoopMode() {
        return this.loopMode;
    }

    public int getPlayState() {
        return this.playState;
    }

    public void setLoopMode(int loopMode) {
        this.loopMode = loopMode;
    }

    public void setPlayState(int playState) {
        this.playState = playState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.playState);
        dest.writeInt(this.loopMode);
    }

    public ControlConfig(Parcel in2) {
        this.playState = -1;
        this.loopMode = -1;
        this.playState = in2.readInt();
        this.loopMode = in2.readInt();
    }
}
