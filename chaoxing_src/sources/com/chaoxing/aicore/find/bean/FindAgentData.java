package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FindAgentData implements Parcelable {
    public static final Parcelable.Creator<FindAgentData> CREATOR = new C5755a();
    private List<FindAgent> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.FindAgentData$a */
    public class C5755a implements Parcelable.Creator<FindAgentData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FindAgentData createFromParcel(Parcel in2) {
            return new FindAgentData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FindAgentData[] newArray(int size) {
            return new FindAgentData[size];
        }
    }

    public FindAgentData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FindAgentData(Parcel in2) {
        this.list = in2.createTypedArrayList(FindAgent.CREATOR);
    }

    public List<FindAgent> getList() {
        return this.list;
    }

    public void setList(List<FindAgent> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
