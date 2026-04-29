package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ResponseCareUserBean implements Parcelable {
    public static final Parcelable.Creator<ResponseCareUserBean> CREATOR = new C24148a();
    private String fans;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.ResponseCareUserBean$a */
    public class C24148a implements Parcelable.Creator<ResponseCareUserBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseCareUserBean createFromParcel(Parcel in2) {
            return new ResponseCareUserBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseCareUserBean[] newArray(int size) {
            return new ResponseCareUserBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFans() {
        return this.fans;
    }

    public void setFans(String fans) {
        this.fans = fans;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fans);
    }

    public ResponseCareUserBean(Parcel in2) {
        this.fans = in2.readString();
    }
}
