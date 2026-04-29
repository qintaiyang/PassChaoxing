package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class LiveBeautyRatio implements Parcelable {
    public static final Parcelable.Creator<LiveBeautyRatio> CREATOR = new C16399a();
    public float grindRatio;
    public float ruddyRatio;
    public float specialEffectRatio;
    public float whiteRatio;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveBeautyRatio$a */
    public class C16399a implements Parcelable.Creator<LiveBeautyRatio> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveBeautyRatio createFromParcel(Parcel in2) {
            return new LiveBeautyRatio(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveBeautyRatio[] newArray(int size) {
            return new LiveBeautyRatio[size];
        }
    }

    public LiveBeautyRatio() {
        this.grindRatio = 0.5f;
        this.whiteRatio = 0.5f;
        this.ruddyRatio = 0.0f;
        this.specialEffectRatio = 0.5f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeFloat(this.grindRatio);
        dest.writeFloat(this.whiteRatio);
        dest.writeFloat(this.ruddyRatio);
        dest.writeFloat(this.specialEffectRatio);
    }

    public LiveBeautyRatio(Parcel in2) {
        this.grindRatio = 0.5f;
        this.whiteRatio = 0.5f;
        this.ruddyRatio = 0.0f;
        this.specialEffectRatio = 0.5f;
        this.grindRatio = in2.readFloat();
        this.whiteRatio = in2.readFloat();
        this.ruddyRatio = in2.readFloat();
        this.specialEffectRatio = in2.readFloat();
    }
}
