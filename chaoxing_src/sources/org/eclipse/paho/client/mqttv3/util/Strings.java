package org.eclipse.paho.client.mqttv3.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Strings {
    private static final int INDEX_NOT_FOUND = -1;

    public static boolean containsAny(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2 == null) {
            return false;
        }
        return containsAny(charSequence, toCharArray(charSequence2));
    }

    public static boolean equalsAny(CharSequence charSequence, CharSequence[] charSequenceArr) {
        boolean z11 = charSequence == null && charSequenceArr == null;
        if (charSequenceArr == null) {
            return z11;
        }
        for (CharSequence charSequence2 : charSequenceArr) {
            z11 = z11 || charSequence2.equals(charSequence);
        }
        return z11;
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean containsAny(CharSequence charSequence, char[] cArr) {
        if (isEmpty(charSequence) || isEmpty(cArr)) {
            return false;
        }
        int length = charSequence.length();
        int length2 = cArr.length;
        int i11 = length - 1;
        int i12 = length2 - 1;
        for (int i13 = 0; i13 < length; i13++) {
            char cCharAt = charSequence.charAt(i13);
            for (int i14 = 0; i14 < length2; i14++) {
                if (cArr[i14] == cCharAt) {
                    if (!Character.isHighSurrogate(cCharAt) || i14 == i12) {
                        return true;
                    }
                    if (i13 < i11 && cArr[i14 + 1] == charSequence.charAt(i13 + 1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean isEmpty(char[] cArr) {
        return cArr == null || cArr.length == 0;
    }

    private static char[] toCharArray(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return ((String) charSequence).toCharArray();
        }
        int length = charSequence.length();
        char[] cArr = new char[charSequence.length()];
        for (int i11 = 0; i11 < length; i11++) {
            cArr[i11] = charSequence.charAt(i11);
        }
        return cArr;
    }

    private Strings() {
    }

    public static int countMatches(CharSequence charSequence, CharSequence charSequence2) {
        int length = 0;
        if (isEmpty(charSequence) || isEmpty(charSequence2)) {
            return 0;
        }
        int i11 = 0;
        while (true) {
            int iIndexOf = indexOf(charSequence, charSequence2, length);
            if (iIndexOf == -1) {
                return i11;
            }
            i11++;
            length = iIndexOf + charSequence2.length();
        }
    }

    private static int indexOf(CharSequence charSequence, CharSequence charSequence2, int i11) {
        return charSequence.toString().indexOf(charSequence2.toString(), i11);
    }
}
