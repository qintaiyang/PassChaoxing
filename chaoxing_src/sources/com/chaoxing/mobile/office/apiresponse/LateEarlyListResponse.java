package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.LateEarlyListEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LateEarlyListResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<LateEarlyListResponse> CREATOR = new C19843a();
    private LateEarlyListEntity data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.LateEarlyListResponse$a */
    public class C19843a implements Parcelable.Creator<LateEarlyListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LateEarlyListResponse createFromParcel(Parcel in2) {
            return new LateEarlyListResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LateEarlyListResponse[] newArray(int size) {
            return new LateEarlyListResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LateEarlyListEntity getData() {
        return this.data;
    }

    public void setData(LateEarlyListEntity data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public LateEarlyListResponse(Parcel in2) {
        this.data = (LateEarlyListEntity) in2.readParcelable(LateEarlyListEntity.class.getClassLoader());
    }
}
