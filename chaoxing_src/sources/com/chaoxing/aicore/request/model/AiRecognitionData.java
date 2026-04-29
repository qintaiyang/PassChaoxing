package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiRecognitionData implements Parcelable {
    public static final Parcelable.Creator<AiRecognitionData> CREATOR = new C5920a();
    private int code;
    private String intent;
    private String message;
    private String slots;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.AiRecognitionData$a */
    public class C5920a implements Parcelable.Creator<AiRecognitionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiRecognitionData createFromParcel(Parcel in2) {
            return new AiRecognitionData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiRecognitionData[] newArray(int size) {
            return new AiRecognitionData[size];
        }
    }

    public AiRecognitionData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiRecognitionData(Parcel in2) {
        this.code = in2.readInt();
        this.intent = in2.readString();
        this.slots = in2.readString();
        this.message = in2.readString();
    }

    public int getCode() {
        return this.code;
    }

    public String getIntent() {
        return this.intent;
    }

    public String getMessage() {
        return this.message;
    }

    public String getSlots() {
        return this.slots;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSlots(String slots) {
        this.slots = slots;
    }

    public String toString() {
        return "AiRecognitionData{code=" + this.code + ", intent='" + this.intent + "', slots='" + this.slots + "', message='" + this.message + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.code);
        dest.writeString(this.intent);
        dest.writeString(this.slots);
        dest.writeString(this.message);
    }
}
