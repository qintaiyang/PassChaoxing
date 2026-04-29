package p011aa;

import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import kotlin.text.C36673i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: aa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0117a {

    /* renamed from: a */
    public static final byte[] f352a = C36673i.f136455a.getBytes(StandardCharsets.US_ASCII);

    @NonNull
    /* renamed from: a */
    public static String m579a(@NonNull byte[] bytes) {
        byte[] bArr = new byte[bytes.length * 2];
        for (int i11 = 0; i11 < bytes.length; i11++) {
            byte b11 = bytes[i11];
            int i12 = i11 * 2;
            byte[] bArr2 = f352a;
            bArr[i12] = bArr2[(b11 & 255) >>> 4];
            bArr[i12 + 1] = bArr2[b11 & 15];
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: d */
    public static boolean m582d(CharSequence sequence) {
        return sequence == null || sequence.toString().trim().isEmpty();
    }

    /* renamed from: e */
    public static boolean m583e(CharSequence sequence) {
        return sequence == null || sequence.length() == 0;
    }

    /* renamed from: b */
    public static int m580b(char ch2) {
        switch (ch2) {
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
                switch (ch2) {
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
                        switch (ch2) {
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
    public static byte[] m581c(@NonNull String hex) {
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            char cCharAt = hex.charAt(i12);
            char cCharAt2 = hex.charAt(i12 + 1);
            bArr[i11] = (byte) (m580b(cCharAt2) | (m580b(cCharAt) << 4));
        }
        return bArr;
    }
}
