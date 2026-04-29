package com.chaoxing.mobile.exam.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LiveControlConfig implements Parcelable {
    public static final Parcelable.Creator<LiveControlConfig> CREATOR = new C12156a();
    private int enable;
    private String liveId;
    private boolean switchCamera;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.bean.LiveControlConfig$a */
    public class C12156a implements Parcelable.Creator<LiveControlConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveControlConfig createFromParcel(Parcel source) {
            return new LiveControlConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveControlConfig[] newArray(int size) {
            return new LiveControlConfig[size];
        }
    }

    public LiveControlConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveControlConfig(Parcel in2) {
        this.liveId = in2.readString();
        this.switchCamera = in2.readInt() == 1;
        this.enable = in2.readInt();
    }

    public int getEnable() {
        return this.enable;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public boolean isSwitchCamera() {
        return this.switchCamera;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.liveId);
        parcel.writeInt(this.switchCamera ? 1 : 0);
        parcel.writeInt(this.enable);
    }
}
