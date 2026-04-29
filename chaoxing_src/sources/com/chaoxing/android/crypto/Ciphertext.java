package com.chaoxing.android.crypto;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p011aa.C0117a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Ciphertext implements Parcelable {
    public static final Parcelable.Creator<Ciphertext> CREATOR = new C6155a();
    private byte[] bytes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.crypto.Ciphertext$a */
    public class C6155a implements Parcelable.Creator<Ciphertext> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Ciphertext createFromParcel(Parcel in2) {
            return new Ciphertext(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Ciphertext[] newArray(int size) {
            return new Ciphertext[size];
        }
    }

    public Ciphertext(@NonNull byte[] bytes) {
        this.bytes = bytes;
    }

    @NonNull
    public static Ciphertext create_base64(@NonNull String bytes_base64) {
        return create_base64(bytes_base64, 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String getBytes_Base64() {
        return getBytes_Base64(0);
    }

    @NonNull
    public static Ciphertext create_Hex(@NonNull String bytes_hex) {
        return new Ciphertext(C0117a.m581c(bytes_hex));
    }

    @NonNull
    public static Ciphertext create_base64(@NonNull String bytes_base64, int flags) {
        return new Ciphertext(Base64.decode(bytes_base64, flags));
    }

    @NonNull
    @RequiresApi(api = 26)
    public static Ciphertext create_base64_java(@NonNull String bytes_base64_java) {
        return new Ciphertext(java.util.Base64.getDecoder().decode(bytes_base64_java));
    }

    @NonNull
    public byte[] getBytes() {
        return this.bytes;
    }

    @NonNull
    public String getBytes_Base64(int flags) {
        return Base64.encodeToString(this.bytes, flags);
    }

    @NonNull
    public String getBytes_Hex() {
        return C0117a.m579a(this.bytes);
    }

    @NonNull
    public Ciphertext gunzip() throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.bytes);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[524288];
        while (true) {
            int i11 = gZIPInputStream.read(bArr);
            if (i11 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                gZIPInputStream.close();
                byteArrayInputStream.close();
                return new Ciphertext(byteArray);
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    @NonNull
    public Ciphertext gzip() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(this.bytes);
        gZIPOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return new Ciphertext(byteArray);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(this.bytes);
    }

    public Ciphertext(Parcel in2) {
        this.bytes = in2.createByteArray();
    }

    @NonNull
    @RequiresApi(api = 26)
    public String getBytes_Base64_java() {
        return java.util.Base64.getEncoder().encodeToString(this.bytes);
    }
}
