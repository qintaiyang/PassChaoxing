package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReserveList implements Parcelable {
    public static final Parcelable.Creator<ReserveList> CREATOR = new C23990a();
    private List<ReserveInfo> finishedApm;
    private List<ReserveInfo> unFinishApm;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.ReserveList$a */
    public class C23990a implements Parcelable.Creator<ReserveList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReserveList createFromParcel(Parcel parcel) {
            return new ReserveList(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReserveList[] newArray(int i11) {
            return new ReserveList[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ReserveInfo> getFinishedApm() {
        return this.finishedApm;
    }

    public List<ReserveInfo> getUnFinishApm() {
        return this.unFinishApm;
    }

    public void setFinishedApm(List<ReserveInfo> list) {
        this.finishedApm = list;
    }

    public void setUnFinishApm(List<ReserveInfo> list) {
        this.unFinishApm = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.unFinishApm);
        parcel.writeTypedList(this.finishedApm);
    }

    public ReserveList(Parcel parcel) {
        Parcelable.Creator<ReserveInfo> creator = ReserveInfo.CREATOR;
        this.unFinishApm = parcel.createTypedArrayList(creator);
        this.finishedApm = parcel.createTypedArrayList(creator);
    }
}
