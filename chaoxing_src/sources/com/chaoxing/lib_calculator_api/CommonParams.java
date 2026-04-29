package com.chaoxing.lib_calculator_api;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CommonParams implements Parcelable {
    public static final Parcelable.Creator<CommonParams> CREATOR = new C7660a();
    private String inputBoxLabel;
    private String type;
    private String value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator_api.CommonParams$a */
    public class C7660a implements Parcelable.Creator<CommonParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommonParams createFromParcel(Parcel parcel) {
            return new CommonParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommonParams[] newArray(int i11) {
            return new CommonParams[i11];
        }
    }

    public CommonParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommonParams(Parcel parcel) {
        this.type = parcel.readString();
        this.inputBoxLabel = parcel.readString();
        this.value = parcel.readString();
    }

    public String getInputBoxLabel() {
        return this.inputBoxLabel;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public void setInputBoxLabel(String str) {
        this.inputBoxLabel = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.type);
        parcel.writeString(this.inputBoxLabel);
        parcel.writeString(this.value);
    }
}
