package org.commonmark.internal.util;

import io.noties.markwon.ext.latex.C34207e;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Parsing {
    private static final String ATTRIBUTE = "(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)";
    private static final String ATTRIBUTENAME = "[a-zA-Z_:][a-zA-Z0-9:._-]*";
    private static final String ATTRIBUTEVALUE = "(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\")";
    private static final String ATTRIBUTEVALUESPEC = "(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))";
    public static final String CLOSETAG = "</[A-Za-z][A-Za-z0-9-]*\\s*[>]";
    public static int CODE_BLOCK_INDENT = 4;
    private static final String DOUBLEQUOTEDVALUE = "\"[^\"]*\"";
    public static final String OPENTAG = "<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>";
    private static final String SINGLEQUOTEDVALUE = "'[^']*'";
    private static final String TAGNAME = "[A-Za-z][A-Za-z0-9-]*";
    private static final String UNQUOTEDVALUE = "[^\"'=<>`\\x00-\\x20]+";

    public static boolean isBlank(CharSequence charSequence) {
        return findNonSpace(charSequence, 0) == -1;
    }

    public static int columnsToNextTabStop(int i11) {
        return 4 - (i11 % 4);
    }

    public static int skip(char c11, CharSequence charSequence, int i11, int i12) {
        while (i11 < i12) {
            if (charSequence.charAt(i11) != c11) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    public static int skipBackwards(char c11, CharSequence charSequence, int i11, int i12) {
        while (i11 >= i12) {
            if (charSequence.charAt(i11) != c11) {
                return i11;
            }
            i11--;
        }
        return i12 - 1;
    }

    public static int skipSpaceTab(CharSequence charSequence, int i11, int i12) {
        while (i11 < i12) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    public static int skipSpaceTabBackwards(CharSequence charSequence, int i11, int i12) {
        while (i11 >= i12) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i11;
            }
            i11--;
        }
        return i12 - 1;
    }

    public static int find(char c11, CharSequence charSequence, int i11) {
        int length = charSequence.length();
        while (i11 < length) {
            if (charSequence.charAt(i11) == c11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static int findLineBreak(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != '\n' && cCharAt != '\r') {
                i11++;
            } else {
                return i11;
            }
        }
        return -1;
    }

    private static int findNonSpace(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != ' ') {
                switch (cCharAt) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        return i11;
                }
            }
            i11++;
        }
        return -1;
    }

    public static boolean hasNonSpace(CharSequence charSequence) {
        int length = charSequence.length();
        if (skip(C34207e.f129636e, charSequence, 0, length) == length) {
            return false;
        }
        return true;
    }

    public static boolean isEscapable(CharSequence charSequence, int i11) {
        if (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            switch (cCharAt) {
                case '!':
                case '\"':
                case '#':
                case '$':
                case '%':
                case '&':
                case '\'':
                case '(':
                case ')':
                case '*':
                case '+':
                case ',':
                case '-':
                case '.':
                case '/':
                    return true;
                default:
                    switch (cCharAt) {
                        case ':':
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                        case '?':
                        case '@':
                            return true;
                        default:
                            switch (cCharAt) {
                                case '[':
                                case '\\':
                                case ']':
                                case '^':
                                case '_':
                                case '`':
                                    return true;
                                default:
                                    switch (cCharAt) {
                                        case '{':
                                        case InterfaceC32369r.f125218l0 /* 124 */:
                                        case '}':
                                        case '~':
                                            return true;
                                        default:
                                            return false;
                                    }
                            }
                    }
            }
        }
        return false;
    }

    public static boolean isLetter(CharSequence charSequence, int i11) {
        return Character.isLetter(Character.codePointAt(charSequence, i11));
    }

    public static boolean isSpaceOrTab(CharSequence charSequence, int i11) {
        if (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '\t' || cCharAt == ' ') {
                return true;
            }
            return false;
        }
        return false;
    }

    public static CharSequence prepareLine(CharSequence charSequence) {
        int length = charSequence.length();
        StringBuilder sb2 = null;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != 0) {
                if (sb2 != null) {
                    sb2.append(cCharAt);
                }
            } else {
                if (sb2 == null) {
                    sb2 = new StringBuilder(length);
                    sb2.append(charSequence, 0, i11);
                }
                sb2.append((char) 65533);
            }
        }
        if (sb2 != null) {
            return sb2.toString();
        }
        return charSequence;
    }
}
