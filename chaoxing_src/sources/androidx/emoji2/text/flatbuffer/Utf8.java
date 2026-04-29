package androidx.emoji2.text.flatbuffer;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.nio.ByteBuffer;
import okio.C38219j1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Utf8 {
    private static Utf8 DEFAULT;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DecodeUtil {
        public static void handleOneByte(byte b11, char[] cArr, int i11) {
            cArr[i11] = (char) b11;
        }

        public static void handleTwoBytes(byte b11, byte b12, char[] cArr, int i11) throws IllegalArgumentException {
            if (b11 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (isNotTrailingByte(b12)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i11] = (char) (((b11 & 31) << 6) | trailingByteValue(b12));
        }

        private static char highSurrogate(int i11) {
            return (char) ((i11 >>> 10) + C38219j1.f141063d);
        }

        private static boolean isNotTrailingByte(byte b11) {
            return b11 > -65;
        }

        public static boolean isOneByte(byte b11) {
            return b11 >= 0;
        }

        public static boolean isThreeBytes(byte b11) {
            return b11 < -16;
        }

        public static boolean isTwoBytes(byte b11) {
            return b11 < -32;
        }

        private static char lowSurrogate(int i11) {
            return (char) ((i11 & 1023) + C38219j1.f141064e);
        }

        private static int trailingByteValue(byte b11) {
            return b11 & 63;
        }

        public static void handleFourBytes(byte b11, byte b12, byte b13, byte b14, char[] cArr, int i11) throws IllegalArgumentException {
            if (!isNotTrailingByte(b12) && (((b11 << 28) + (b12 + ISO7816.INS_MANAGE_CHANNEL)) >> 30) == 0 && !isNotTrailingByte(b13) && !isNotTrailingByte(b14)) {
                int iTrailingByteValue = ((b11 & 7) << 18) | (trailingByteValue(b12) << 12) | (trailingByteValue(b13) << 6) | trailingByteValue(b14);
                cArr[i11] = highSurrogate(iTrailingByteValue);
                cArr[i11 + 1] = lowSurrogate(iTrailingByteValue);
                return;
            }
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        public static void handleThreeBytes(byte b11, byte b12, byte b13, char[] cArr, int i11) throws IllegalArgumentException {
            if (!isNotTrailingByte(b12) && ((b11 != -32 || b12 >= -96) && ((b11 != -19 || b12 < -96) && !isNotTrailingByte(b13)))) {
                cArr[i11] = (char) (((b11 & 15) << 12) | (trailingByteValue(b12) << 6) | trailingByteValue(b13));
                return;
            }
            throw new IllegalArgumentException("Invalid UTF-8");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i11, int i12) {
            super("Unpaired surrogate at index " + i11 + " of " + i12);
        }
    }

    public abstract String decodeUtf8(ByteBuffer byteBuffer, int i11, int i12);

    public abstract void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int encodedLength(CharSequence charSequence);

    public static Utf8 getDefault() {
        if (DEFAULT == null) {
            DEFAULT = new Utf8Safe();
        }
        return DEFAULT;
    }

    public static void setDefault(Utf8 utf8) {
        DEFAULT = utf8;
    }
}
