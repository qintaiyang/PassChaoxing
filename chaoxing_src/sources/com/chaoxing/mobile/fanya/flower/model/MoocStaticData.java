package com.chaoxing.mobile.fanya.flower.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MoocStaticData implements Parcelable {
    public static final Parcelable.Creator<MoocStaticData> CREATOR = new C12271a();
    private List<MoocStaticDataItem> dataItems;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.flower.model.MoocStaticData$a */
    public class C12271a implements Parcelable.Creator<MoocStaticData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocStaticData createFromParcel(Parcel in2) {
            return new MoocStaticData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocStaticData[] newArray(int size) {
            return new MoocStaticData[size];
        }
    }

    public MoocStaticData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MoocStaticData(Parcel in2) {
        this.uid = in2.readString();
        this.dataItems = in2.createTypedArrayList(MoocStaticDataItem.CREATOR);
    }

    public List<MoocStaticDataItem> getDataItems() {
        return this.dataItems;
    }

    public String getUid() {
        return this.uid;
    }

    public void setDataItems(List<MoocStaticDataItem> dataItems) {
        this.dataItems = dataItems;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeTypedList(this.dataItems);
    }
}
