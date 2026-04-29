package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMessageUsage implements Parcelable {
    public static final Parcelable.Creator<CozeMessageUsage> CREATOR = new C5699a();
    private int input_count;
    private int output_count;
    private int token_count;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.CozeMessageUsage$a */
    public class C5699a implements Parcelable.Creator<CozeMessageUsage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeMessageUsage createFromParcel(Parcel in2) {
            return new CozeMessageUsage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeMessageUsage[] newArray(int size) {
            return new CozeMessageUsage[size];
        }
    }

    public CozeMessageUsage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CozeMessageUsage(Parcel in2) {
        this.token_count = in2.readInt();
        this.output_count = in2.readInt();
        this.input_count = in2.readInt();
    }

    public int getInput_count() {
        return this.input_count;
    }

    public int getOutput_count() {
        return this.output_count;
    }

    public int getToken_count() {
        return this.token_count;
    }

    public void setInput_count(int input_count) {
        this.input_count = input_count;
    }

    public void setOutput_count(int output_count) {
        this.output_count = output_count;
    }

    public void setToken_count(int token_count) {
        this.token_count = token_count;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.token_count);
        dest.writeInt(this.output_count);
        dest.writeInt(this.input_count);
    }
}
