package p1057wo;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.text.C36673i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41220a {

    /* renamed from: a */
    public static final byte[] f149653a = C36673i.f136455a.getBytes(StandardCharsets.US_ASCII);

    @NonNull
    /* renamed from: a */
    public static String m166641a(@NonNull byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            byte[] bArr3 = f149653a;
            bArr2[i12] = bArr3[(b11 & 255) >>> 4];
            bArr2[i12 + 1] = bArr3[b11 & 15];
        }
        return new String(bArr2, StandardCharsets.UTF_8);
    }

    /* renamed from: d */
    public static C41221b m166644d(@NonNull InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[262144];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    return new C41221b(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i11);
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: e */
    public static C41221b m166645e(@NonNull String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return new C41221b(messageDigest.digest());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: f */
    public static C41221b m166646f(@NonNull byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return new C41221b(messageDigest.digest());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: b */
    public static int m166642b(char c11) {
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
    public static byte[] m166643c(@NonNull String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            char cCharAt = str.charAt(i12);
            char cCharAt2 = str.charAt(i12 + 1);
            bArr[i11] = (byte) (m166642b(cCharAt2) | (m166642b(cCharAt) << 4));
        }
        return bArr;
    }
}
