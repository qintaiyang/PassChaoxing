package com.chaoxing.study.screencast.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScreenCastStatusResponseResult extends BaseResponseResult {
    public static final Parcelable.Creator<ScreenCastStatusResponseResult> CREATOR = new C24747a();
    private int data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.bean.ScreenCastStatusResponseResult$a */
    public class C24747a implements Parcelable.Creator<ScreenCastStatusResponseResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScreenCastStatusResponseResult createFromParcel(Parcel parcel) {
            return new ScreenCastStatusResponseResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScreenCastStatusResponseResult[] newArray(int i11) {
            return new ScreenCastStatusResponseResult[i11];
        }
    }

    public ScreenCastStatusResponseResult() {
    }

    @Override // com.chaoxing.study.screencast.bean.BaseResponseResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ScreenCastStatusResponseResult(Parcel parcel) {
        super(parcel);
        this.data = parcel.readInt();
    }

    public int getData() {
        return this.data;
    }

    public void setData(int i11) {
        this.data = i11;
    }

    @Override // com.chaoxing.study.screencast.bean.BaseResponseResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.data);
    }
}
