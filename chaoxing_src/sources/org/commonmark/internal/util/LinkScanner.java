package org.commonmark.internal.util;

import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LinkScanner {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int scanLinkDestinationWithBalancedParens(CharSequence charSequence, int i11) {
        int i12 = 0;
        int i13 = i11;
        while (i13 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt == 0 || cCharAt == ' ') {
                if (i13 != i11) {
                    return i13;
                }
                return -1;
            }
            if (cCharAt == '\\') {
                int i14 = i13 + 1;
                if (Parsing.isEscapable(charSequence, i14)) {
                    i13 = i14;
                }
            } else if (cCharAt == '(') {
                i12++;
                if (i12 > 32) {
                    return -1;
                }
            } else if (cCharAt != ')') {
                if (Character.isISOControl(cCharAt)) {
                    if (i13 == i11) {
                        return -1;
                    }
                }
            } else {
                if (i12 == 0) {
                    return i13;
                }
                i12--;
            }
            i13++;
        }
        return charSequence.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0038, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int scanLinkDestination(CharSequence charSequence, int i11) {
        char cCharAt;
        if (i11 >= charSequence.length()) {
            return -1;
        }
        if (charSequence.charAt(i11) != '<') {
            return scanLinkDestinationWithBalancedParens(charSequence, i11);
        }
        while (true) {
            i11++;
            if (i11 >= charSequence.length() || (cCharAt = charSequence.charAt(i11)) == '\n' || cCharAt == '<') {
                break;
            }
            if (cCharAt != '>') {
                if (cCharAt == '\\') {
                    int i12 = i11 + 1;
                    if (Parsing.isEscapable(charSequence, i12)) {
                        i11 = i12;
                    }
                }
            } else {
                return i11 + 1;
            }
        }
    }

    public static int scanLinkLabelContent(CharSequence charSequence, int i11) {
        while (i11 < charSequence.length()) {
            switch (charSequence.charAt(i11)) {
                case '[':
                    return -1;
                case '\\':
                    int i12 = i11 + 1;
                    if (!Parsing.isEscapable(charSequence, i12)) {
                        break;
                    } else {
                        i11 = i12;
                        break;
                    }
                case ']':
                    return i11;
            }
            i11++;
        }
        return charSequence.length();
    }

    public static int scanLinkTitle(CharSequence charSequence, int i11) {
        if (i11 >= charSequence.length()) {
            return -1;
        }
        char cCharAt = charSequence.charAt(i11);
        char c11 = C36700v0.f136558b;
        if (cCharAt != '\"') {
            c11 = '\'';
            if (cCharAt != '\'') {
                if (cCharAt != '(') {
                    return -1;
                }
                c11 = ')';
            }
        }
        int iScanLinkTitleContent = scanLinkTitleContent(charSequence, i11 + 1, c11);
        if (iScanLinkTitleContent == -1 || iScanLinkTitleContent >= charSequence.length() || charSequence.charAt(iScanLinkTitleContent) != c11) {
            return -1;
        }
        return iScanLinkTitleContent + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int scanLinkTitleContent(CharSequence charSequence, int i11, char c11) {
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '\\') {
                int i12 = i11 + 1;
                if (Parsing.isEscapable(charSequence, i12)) {
                    i11 = i12;
                } else {
                    if (cCharAt == c11) {
                        return i11;
                    }
                    if (c11 == ')' && cCharAt == '(') {
                        return -1;
                    }
                }
            }
            i11++;
        }
        return charSequence.length();
    }
}
