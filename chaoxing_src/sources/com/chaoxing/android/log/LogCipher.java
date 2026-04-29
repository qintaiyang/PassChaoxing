package com.chaoxing.android.log;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.text.C36700v0;
import p563f2.C32947a;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LogCipher {

    /* renamed from: a */
    public static final char[] f19469a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'A', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '`', '!', '@', '#', '$', '%', '^', C36700v0.f136560d, '*', '(', ')', '-', C32947a.f126952h, '[', ']', '.', '/', '~', '{', '}', '|', ':', C36700v0.f136561e, C36700v0.f136562f, '?'};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Ciphertext implements Parcelable {
        public static final Parcelable.Creator<Ciphertext> CREATOR = new C6323a();
        private byte[] bytes;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.log.LogCipher$Ciphertext$a */
        public class C6323a implements Parcelable.Creator<Ciphertext> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Ciphertext createFromParcel(Parcel parcel) {
                return new Ciphertext(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Ciphertext[] newArray(int i11) {
                return new Ciphertext[i11];
            }
        }

        public Ciphertext(@NonNull byte[] bArr) {
            this.bytes = bArr;
        }

        @NonNull
        public static Ciphertext create_base64(@NonNull String str) {
            return create_base64(str, 0);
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
        public static Ciphertext create_Hex(@NonNull String str) {
            return new Ciphertext(C6326b.m22901c(str));
        }

        @NonNull
        public static Ciphertext create_base64(@NonNull String str, int i11) {
            return new Ciphertext(Base64.decode(str, i11));
        }

        @NonNull
        @RequiresApi(api = 26)
        public static Ciphertext create_base64_java(@NonNull String str) {
            return new Ciphertext(java.util.Base64.getDecoder().decode(str));
        }

        @NonNull
        public byte[] getBytes() {
            return this.bytes;
        }

        @NonNull
        public String getBytes_Base64(int i11) {
            return Base64.encodeToString(this.bytes, i11);
        }

        @NonNull
        public String getBytes_Hex() {
            return C6326b.m22899a(this.bytes);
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
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeByteArray(this.bytes);
        }

        public Ciphertext(Parcel parcel) {
            this.bytes = parcel.createByteArray();
        }

        @NonNull
        @RequiresApi(api = 26)
        public String getBytes_Base64_java() {
            return java.util.Base64.getEncoder().encodeToString(this.bytes);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Plaintext implements Parcelable {
        public static final Parcelable.Creator<Plaintext> CREATOR = new C6324a();
        private byte[] bytes;
        private String bytesString;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.log.LogCipher$Plaintext$a */
        public class C6324a implements Parcelable.Creator<Plaintext> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Plaintext createFromParcel(Parcel parcel) {
                return new Plaintext(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Plaintext[] newArray(int i11) {
                return new Plaintext[i11];
            }
        }

        public Plaintext(@NonNull byte[] bArr) {
            this.bytes = bArr;
            this.bytesString = new String(bArr, StandardCharsets.UTF_8);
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
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeByteArray(this.bytes);
            parcel.writeString(this.bytesString);
        }

        public Plaintext(@NonNull String str) {
            this.bytesString = str;
            this.bytes = str.getBytes(StandardCharsets.UTF_8);
        }

        public Plaintext(Parcel parcel) {
            this.bytes = parcel.createByteArray();
            this.bytesString = parcel.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.LogCipher$a */
    public interface InterfaceC6325a {
        @NonNull
        /* renamed from: a */
        Ciphertext mo22898a(@NonNull Plaintext plaintext) throws Exception;
    }

    /* renamed from: c */
    public static PublicKey m22893c(@NonNull String str) {
        try {
            return KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e11) {
            e11.printStackTrace();
            throw new RuntimeException(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.LogCipher$b */
    public static class C6326b {

        /* renamed from: a */
        public static final byte[] f19470a = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

        @NonNull
        /* renamed from: a */
        public static String m22899a(@NonNull byte[] bArr) {
            byte[] bArr2 = new byte[bArr.length * 2];
            for (int i11 = 0; i11 < bArr.length; i11++) {
                byte b11 = bArr[i11];
                int i12 = i11 * 2;
                byte[] bArr3 = f19470a;
                bArr2[i12] = bArr3[(b11 & 255) >>> 4];
                bArr2[i12 + 1] = bArr3[b11 & 15];
            }
            return new String(bArr2, StandardCharsets.UTF_8);
        }

        /* renamed from: b */
        public static int m22900b(char c11) {
            switch (c11) {
                case '1':
                    return 1;
                case '2':
                    return 2;
                case '3':
                    return 3;
                case '4':
                    return 4;
                case '5':
                    return 5;
                case '6':
                    return 6;
                case '7':
                    return 7;
                case '8':
                    return 8;
                case '9':
                    return 9;
                default:
                    switch (c11) {
                        case 'A':
                            return 10;
                        case 'B':
                            return 11;
                        case 'C':
                            return 12;
                        case 'D':
                            return 13;
                        case 'E':
                            return 14;
                        case 'F':
                            return 15;
                        default:
                            switch (c11) {
                                case 'a':
                                    return 10;
                                case 'b':
                                    return 11;
                                case 'c':
                                    return 12;
                                case 'd':
                                    return 13;
                                case 'e':
                                    return 14;
                                case 'f':
                                    return 15;
                                default:
                                    return 0;
                            }
                    }
            }
        }

        @NonNull
        /* renamed from: c */
        public static byte[] m22901c(@NonNull String str) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 2;
                char cCharAt = str.charAt(i12);
                char cCharAt2 = str.charAt(i12 + 1);
                bArr[i11] = (byte) (m22900b(cCharAt2) | (m22900b(cCharAt) << 4));
            }
            return bArr;
        }
    }

    /* renamed from: a */
    public static InterfaceC6325a m22891a(@NonNull String str) {
        return new C6343l(str.getBytes(StandardCharsets.UTF_8));
    }

    /* renamed from: b */
    public static String m22892b(int i11) {
        StringBuilder sb2 = new StringBuilder();
        Random random = new Random();
        for (int i12 = 0; i12 < i11; i12++) {
            char[] cArr = f19469a;
            sb2.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb2.toString();
    }
}
