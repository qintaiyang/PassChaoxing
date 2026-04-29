package com.chaoxing.android.crypto;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Plaintext implements Parcelable {
    public static final Parcelable.Creator<Plaintext> CREATOR = new C6156a();
    private byte[] bytes;
    private String bytesString;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.crypto.Plaintext$a */
    public class C6156a implements Parcelable.Creator<Plaintext> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Plaintext createFromParcel(Parcel in2) {
            return new Plaintext(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Plaintext[] newArray(int size) {
            return new Plaintext[size];
        }
    }

    public Plaintext(@NonNull byte[] bytes) {
        this.bytes = bytes;
        this.bytesString = new String(bytes, StandardCharsets.UTF_8);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    public String getBytesString() {
        return this.bytesString;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(this.bytes);
        dest.writeString(this.bytesString);
    }

    public Plaintext(@NonNull String bytesString) {
        this.bytesString = bytesString;
        this.bytes = bytesString.getBytes(StandardCharsets.UTF_8);
    }

    public Plaintext(Parcel in2) {
        this.bytes = in2.createByteArray();
        this.bytesString = in2.readString();
    }
}
