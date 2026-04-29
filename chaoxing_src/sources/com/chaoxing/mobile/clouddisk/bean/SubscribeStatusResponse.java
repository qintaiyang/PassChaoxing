package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SubscribeStatusResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<SubscribeStatusResponse> CREATOR = new C10344a();
    private List<SubscribeStatus> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.SubscribeStatusResponse$a */
    public class C10344a implements Parcelable.Creator<SubscribeStatusResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubscribeStatusResponse createFromParcel(Parcel in2) {
            return new SubscribeStatusResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubscribeStatusResponse[] newArray(int size) {
            return new SubscribeStatusResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<SubscribeStatus> getData() {
        return this.data;
    }

    public void setData(List<SubscribeStatus> data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
    }

    public SubscribeStatusResponse(Parcel in2) {
        this.data = in2.createTypedArrayList(SubscribeStatus.CREATOR);
    }
}
