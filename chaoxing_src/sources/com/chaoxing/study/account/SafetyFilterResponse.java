package com.chaoxing.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SafetyFilterResponse implements Parcelable {
    public static final Parcelable.Creator<SafetyFilterResponse> CREATOR = new C24054a();
    private String error;
    private String error_description;
    private String locked_ip;
    private String unlock_form_path;
    private String unlock_form_ucodename;
    private String verify_png_path;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.SafetyFilterResponse$a */
    public class C24054a implements Parcelable.Creator<SafetyFilterResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SafetyFilterResponse createFromParcel(Parcel parcel) {
            return new SafetyFilterResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SafetyFilterResponse[] newArray(int i11) {
            return new SafetyFilterResponse[i11];
        }
    }

    public SafetyFilterResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SafetyFilterResponse(Parcel parcel) {
        this.error = parcel.readString();
        this.error_description = parcel.readString();
        this.locked_ip = parcel.readString();
        this.unlock_form_path = parcel.readString();
        this.unlock_form_ucodename = parcel.readString();
        this.verify_png_path = parcel.readString();
    }

    public String getError() {
        return this.error;
    }

    public String getError_description() {
        return this.error_description;
    }

    public String getLocked_ip() {
        return this.locked_ip;
    }

    public String getUnlock_form_path() {
        return this.unlock_form_path;
    }

    public String getUnlock_form_ucodename() {
        return this.unlock_form_ucodename;
    }

    public String getVerify_png_path() {
        return this.verify_png_path;
    }

    public void setError(String str) {
        this.error = str;
    }

    public void setError_description(String str) {
        this.error_description = str;
    }

    public void setLocked_ip(String str) {
        this.locked_ip = str;
    }

    public void setUnlock_form_path(String str) {
        this.unlock_form_path = str;
    }

    public void setUnlock_form_ucodename(String str) {
        this.unlock_form_ucodename = str;
    }

    public void setVerify_png_path(String str) {
        this.verify_png_path = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.error);
        parcel.writeString(this.error_description);
        parcel.writeString(this.locked_ip);
        parcel.writeString(this.unlock_form_path);
        parcel.writeString(this.unlock_form_ucodename);
        parcel.writeString(this.verify_png_path);
    }
}
