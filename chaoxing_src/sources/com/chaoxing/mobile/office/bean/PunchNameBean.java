package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchNameBean implements Parcelable {
    public static final Parcelable.Creator<PunchNameBean> CREATOR = new C19966a();
    private String endName;
    private String startName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchNameBean$a */
    public class C19966a implements Parcelable.Creator<PunchNameBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchNameBean createFromParcel(Parcel in2) {
            return new PunchNameBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchNameBean[] newArray(int size) {
            return new PunchNameBean[size];
        }
    }

    public PunchNameBean(String startName, String endName) {
        this.startName = startName;
        this.endName = endName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getEndName() {
        return this.endName;
    }

    public String getStartName() {
        return this.startName;
    }

    public void setEndName(String endName) {
        this.endName = endName;
    }

    public void setStartName(String startName) {
        this.startName = startName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.startName);
        parcel.writeString(this.endName);
    }

    public PunchNameBean(Parcel in2) {
        this.startName = in2.readString();
        this.endName = in2.readString();
    }
}
