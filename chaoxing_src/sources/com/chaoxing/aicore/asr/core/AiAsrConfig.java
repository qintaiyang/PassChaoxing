package com.chaoxing.aicore.asr.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAsrConfig implements Parcelable {
    public static final Parcelable.Creator<AiAsrConfig> CREATOR = new C5675a();
    public int audio_fs;
    public int chunk_interval;
    public int[] chunk_size;
    public boolean is_speaking;
    public String mode;
    public String wav_format;
    public String wav_name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.core.AiAsrConfig$a */
    public class C5675a implements Parcelable.Creator<AiAsrConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAsrConfig createFromParcel(Parcel in2) {
            return new AiAsrConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAsrConfig[] newArray(int size) {
            return new AiAsrConfig[size];
        }
    }

    public AiAsrConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAsrConfig(Parcel in2) {
        this.mode = in2.readString();
        this.chunk_size = in2.createIntArray();
        this.chunk_interval = in2.readInt();
        this.wav_name = in2.readString();
        this.wav_format = in2.readString();
        this.audio_fs = in2.readInt();
        this.is_speaking = in2.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mode);
        parcel.writeIntArray(this.chunk_size);
        parcel.writeInt(this.chunk_interval);
        parcel.writeString(this.wav_name);
        parcel.writeString(this.wav_format);
        parcel.writeInt(this.audio_fs);
        parcel.writeByte(this.is_speaking ? (byte) 1 : (byte) 0);
    }
}
