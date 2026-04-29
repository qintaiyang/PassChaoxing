package com.chaoxing.aicore.asr.core;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAsrResult implements Parcelable {
    public static final String ASR_MODE_OFFLINE = "2pass-offline";
    public static final String ASR_MODE_ONLINE = "2pass-online";
    public static final Parcelable.Creator<AiAsrResult> CREATOR = new C5676a();
    private boolean is_final;
    private String mode;
    private String text;
    private String wav_name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.core.AiAsrResult$a */
    public class C5676a implements Parcelable.Creator<AiAsrResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAsrResult createFromParcel(Parcel in2) {
            return new AiAsrResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAsrResult[] newArray(int size) {
            return new AiAsrResult[size];
        }
    }

    public AiAsrResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAsrResult(Parcel in2) {
        this.is_final = in2.readByte() != 0;
        this.mode = in2.readString();
        this.text = in2.readString();
        this.wav_name = in2.readString();
    }

    public String getMode() {
        return this.mode;
    }

    public String getText() {
        return this.text;
    }

    public String getWav_name() {
        return this.wav_name;
    }

    public boolean isIs_final() {
        return this.is_final;
    }

    public void setIs_final(boolean is_final) {
        this.is_final = is_final;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setWav_name(String wav_name) {
        this.wav_name = wav_name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeByte(this.is_final ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mode);
        parcel.writeString(this.text);
        parcel.writeString(this.wav_name);
    }
}
