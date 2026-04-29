package com.chaoxing.mobile.resource.p246ui;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class SortResult implements Parcelable {
    public static final Parcelable.Creator<SortResult> CREATOR = new C21550a();
    private List<SortResource> successList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SortResult$a */
    public class C21550a implements Parcelable.Creator<SortResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SortResult createFromParcel(Parcel in2) {
            return new SortResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SortResult[] newArray(int size) {
            return new SortResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<SortResource> getSuccessList() {
        return this.successList;
    }

    public void setSuccessList(List<SortResource> successList) {
        this.successList = successList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.successList);
    }

    public SortResult(Parcel in2) {
        this.successList = in2.createTypedArrayList(SortResource.CREATOR);
    }
}
