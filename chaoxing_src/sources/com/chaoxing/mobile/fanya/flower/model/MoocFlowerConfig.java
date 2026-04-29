package com.chaoxing.mobile.fanya.flower.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.flower.PetalStandardValueItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MoocFlowerConfig implements Parcelable {
    public static final Parcelable.Creator<MoocFlowerConfig> CREATOR = new C12268a();
    private int loadResult;
    private List<PetalStandardValueItem> scoreStatus;
    private String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.flower.model.MoocFlowerConfig$a */
    public class C12268a implements Parcelable.Creator<MoocFlowerConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocFlowerConfig createFromParcel(Parcel in2) {
            return new MoocFlowerConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocFlowerConfig[] newArray(int size) {
            return new MoocFlowerConfig[size];
        }
    }

    public MoocFlowerConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MoocFlowerConfig(Parcel in2) {
        this.scoreStatus = in2.createTypedArrayList(PetalStandardValueItem.CREATOR);
        this.loadResult = in2.readInt();
        this.version = in2.readString();
    }

    public int getLoadResult() {
        return this.loadResult;
    }

    public List<PetalStandardValueItem> getScoreStatus() {
        return this.scoreStatus;
    }

    public String getVersion() {
        return this.version;
    }

    public void setLoadResult(int loadResult) {
        this.loadResult = loadResult;
    }

    public void setScoreStatus(List<PetalStandardValueItem> scoreStatus) {
        this.scoreStatus = scoreStatus;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.scoreStatus);
        dest.writeInt(this.loadResult);
        dest.writeString(this.version);
    }
}
