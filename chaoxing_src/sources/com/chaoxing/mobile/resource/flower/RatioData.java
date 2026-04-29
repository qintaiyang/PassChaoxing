package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RatioData implements Parcelable {
    public static final Parcelable.Creator<RatioData> CREATOR = new C21101a();
    private float ratio;
    private float ratio_18;
    private float ratio_9;
    private int stage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.RatioData$a */
    public class C21101a implements Parcelable.Creator<RatioData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatioData createFromParcel(Parcel in2) {
            return new RatioData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RatioData[] newArray(int size) {
            return new RatioData[size];
        }
    }

    public RatioData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RatioData(int stage, float ratio) {
        this.stage = stage;
        this.ratio = ratio;
    }

    public float getRatio() {
        return this.ratio;
    }

    public float getRatio_18() {
        return this.ratio_18;
    }

    public float getRatio_9() {
        return this.ratio_9;
    }

    public int getStage() {
        return this.stage;
    }

    public void setRatio(float ratio) {
        this.ratio = ratio;
    }

    public void setRatio_18(float ratio_18) {
        this.ratio_18 = ratio_18;
    }

    public void setRatio_9(float ratio_9) {
        this.ratio_9 = ratio_9;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.stage);
        dest.writeFloat(this.ratio);
        dest.writeFloat(this.ratio_9);
        dest.writeFloat(this.ratio_18);
    }

    public RatioData(Parcel in2) {
        this.stage = in2.readInt();
        this.ratio = in2.readFloat();
        this.ratio_9 = in2.readFloat();
        this.ratio_18 = in2.readFloat();
    }
}
