package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTextToImageConfig implements Parcelable {
    public static final Parcelable.Creator<AiTextToImageConfig> CREATOR = new C5744a();
    private String hint;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiTextToImageConfig$a */
    public class C5744a implements Parcelable.Creator<AiTextToImageConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiTextToImageConfig createFromParcel(Parcel in2) {
            return new AiTextToImageConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiTextToImageConfig[] newArray(int size) {
            return new AiTextToImageConfig[size];
        }
    }

    public AiTextToImageConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiTextToImageConfig(Parcel in2) {
        this.hint = in2.readString();
    }

    public String getHint() {
        return this.hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.hint);
    }
}
