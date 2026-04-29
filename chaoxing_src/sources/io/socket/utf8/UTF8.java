package io.socket.utf8;

import java.util.ArrayList;
import java.util.List;
import p501d1.C32365n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UTF8 {
    private static final String INVALID_CONTINUATION_BYTE = "Invalid continuation byte";
    private static int[] byteArray;
    private static int byteCount;
    private static int byteIndex;

    private static char[] createByte(int i11, int i12) {
        return Character.toChars(((i11 >> i12) & 63) | 128);
    }

    private static int decodeSymbol() throws UTF8Exception {
        int i11 = byteIndex;
        int i12 = byteCount;
        if (i11 > i12) {
            throw new UTF8Exception("Invalid byte index");
        }
        if (i11 == i12) {
            return -1;
        }
        int i13 = byteArray[i11];
        int i14 = i13 & 255;
        byteIndex = i11 + 1;
        if ((i13 & 128) == 0) {
            return i14;
        }
        if ((i13 & 224) == 192) {
            int continuationByte = readContinuationByte() | ((i13 & 31) << 6);
            if (continuationByte >= 128) {
                return continuationByte;
            }
            throw new UTF8Exception(INVALID_CONTINUATION_BYTE);
        }
        if ((i13 & 240) == 224) {
            int continuationByte2 = (readContinuationByte() << 6) | ((i13 & 15) << 12) | readContinuationByte();
            if (continuationByte2 < 2048) {
                throw new UTF8Exception(INVALID_CONTINUATION_BYTE);
            }
            checkScalarValue(continuationByte2);
            return continuationByte2;
        }
        if ((i13 & C32365n.f125066m) == 240) {
            int continuationByte3 = readContinuationByte();
            int i15 = continuationByte3 << 12;
            int continuationByte4 = i15 | ((i13 & 15) << 18) | (readContinuationByte() << 6) | readContinuationByte();
            if (continuationByte4 >= 65536 && continuationByte4 <= 1114111) {
                return continuationByte4;
            }
        }
        throw new UTF8Exception(INVALID_CONTINUATION_BYTE);
    }

    private static String encodeCodePoint(int i11) throws UTF8Exception {
        StringBuilder sb2 = new StringBuilder();
        if ((i11 & (-128)) == 0) {
            sb2.append(Character.toChars(i11));
            return sb2.toString();
        }
        if ((i11 & (-2048)) == 0) {
            sb2.append(Character.toChars(((i11 >> 6) & 31) | 192));
        } else if (((-65536) & i11) == 0) {
            checkScalarValue(i11);
            sb2.append(Character.toChars(((i11 >> 12) & 15) | 224));
            sb2.append(createByte(i11, 6));
        } else if (((-2097152) & i11) == 0) {
            sb2.append(Character.toChars(((i11 >> 18) & 7) | 240));
            sb2.append(createByte(i11, 12));
            sb2.append(createByte(i11, 6));
        }
        sb2.append(Character.toChars((i11 & 63) | 128));
        return sb2.toString();
    }

    private static int readContinuationByte() throws UTF8Exception {
        int i11 = byteIndex;
        if (i11 >= byteCount) {
            throw new UTF8Exception("Invalid byte index");
        }
        int i12 = byteArray[i11];
        byteIndex = i11 + 1;
        if ((i12 & 192) == 128) {
            return i12 & 63;
        }
        throw new UTF8Exception(INVALID_CONTINUATION_BYTE);
    }

    private static String ucs2encode(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 : iArr) {
            sb2.appendCodePoint(i11);
        }
        return sb2.toString();
    }

    private UTF8() {
    }

    private static void checkScalarValue(int i11) throws UTF8Exception {
        if (i11 >= 55296 && i11 <= 57343) {
            throw new UTF8Exception("Lone surrogate U+" + Integer.toHexString(i11).toUpperCase() + " is not a scalar value");
        }
    }

    public static String decode(String str) throws UTF8Exception {
        int[] iArrUcs2decode = ucs2decode(str);
        byteArray = iArrUcs2decode;
        byteCount = iArrUcs2decode.length;
        byteIndex = 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iDecodeSymbol = decodeSymbol();
            if (iDecodeSymbol != -1) {
                arrayList.add(Integer.valueOf(iDecodeSymbol));
            } else {
                return ucs2encode(listToArray(arrayList));
            }
        }
    }

    public static String encode(String str) throws UTF8Exception {
        int[] iArrUcs2decode = ucs2decode(str);
        int length = iArrUcs2decode.length;
        StringBuilder sb2 = new StringBuilder();
        int i11 = -1;
        while (true) {
            i11++;
            if (i11 < length) {
                sb2.append(encodeCodePoint(iArrUcs2decode[i11]));
            } else {
                return sb2.toString();
            }
        }
    }

    private static int[] listToArray(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = list.get(i11).intValue();
        }
        return iArr;
    }

    private static int[] ucs2decode(String str) {
        int length = str.length();
        int iCharCount = 0;
        int[] iArr = new int[str.codePointCount(0, length)];
        int i11 = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            iArr[i11] = iCodePointAt;
            iCharCount += Character.charCount(iCodePointAt);
            i11++;
        }
        return iArr;
    }
}
