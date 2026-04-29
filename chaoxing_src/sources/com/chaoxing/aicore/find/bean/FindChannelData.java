package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FindChannelData implements Parcelable {
    public static final Parcelable.Creator<FindChannelData> CREATOR = new C5757a();
    private List<FindChannel> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.FindChannelData$a */
    public class C5757a implements Parcelable.Creator<FindChannelData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FindChannelData createFromParcel(Parcel in2) {
            return new FindChannelData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FindChannelData[] newArray(int size) {
            return new FindChannelData[size];
        }
    }

    public FindChannelData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FindChannelData(Parcel in2) {
        this.list = in2.createTypedArrayList(FindChannel.CREATOR);
    }

    public List<FindChannel> getList() {
        return this.list;
    }

    public void setList(List<FindChannel> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
