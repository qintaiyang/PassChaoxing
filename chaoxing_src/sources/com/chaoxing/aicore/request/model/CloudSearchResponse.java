package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CloudSearchResponse implements Parcelable {
    public static final Parcelable.Creator<CloudSearchResponse> CREATOR = new C5923a();
    public int code;
    public String data;
    public String description;
    public String message;
    public String requestId;
    public int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.CloudSearchResponse$a */
    public class C5923a implements Parcelable.Creator<CloudSearchResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudSearchResponse createFromParcel(Parcel in2) {
            return new CloudSearchResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudSearchResponse[] newArray(int size) {
            return new CloudSearchResponse[size];
        }
    }

    public CloudSearchResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudSearchResponse(Parcel in2) {
        this.code = in2.readInt();
        this.data = in2.readString();
        this.description = in2.readString();
        this.message = in2.readString();
        this.requestId = in2.readString();
        this.status = in2.readInt();
    }

    public int getCode() {
        return this.code;
    }

    public String getData() {
        return this.data;
    }

    public String getDescription() {
        return this.description;
    }

    public String getMessage() {
        return this.message;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public int getStatus() {
        return this.status;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.code);
        dest.writeString(this.data);
        dest.writeString(this.description);
        dest.writeString(this.message);
        dest.writeString(this.requestId);
        dest.writeInt(this.status);
    }
}
