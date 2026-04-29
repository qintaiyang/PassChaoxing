package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScreenCastStatusResponseResult extends BaseResponseResult {
    public static final Parcelable.Creator<ScreenCastStatusResponseResult> CREATOR = new C10339a();
    private int data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.ScreenCastStatusResponseResult$a */
    public class C10339a implements Parcelable.Creator<ScreenCastStatusResponseResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScreenCastStatusResponseResult createFromParcel(Parcel source) {
            return new ScreenCastStatusResponseResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScreenCastStatusResponseResult[] newArray(int size) {
            return new ScreenCastStatusResponseResult[size];
        }
    }

    public ScreenCastStatusResponseResult() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.BaseResponseResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ScreenCastStatusResponseResult(Parcel in2) {
        super(in2);
        this.data = in2.readInt();
    }

    public int getData() {
        return this.data;
    }

    public void setData(int data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.BaseResponseResult, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.data);
    }
}
