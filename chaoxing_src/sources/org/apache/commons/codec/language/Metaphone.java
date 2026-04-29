package org.apache.commons.codec.language;

import com.baidu.entity.p132pb.PoiResult;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    private boolean isLastChar(int i11, int i12) {
        return i12 + 1 == i11;
    }

    private boolean isNextChar(StringBuffer stringBuffer, int i11, char c11) {
        return i11 >= 0 && i11 < stringBuffer.length() - 1 && stringBuffer.charAt(i11 + 1) == c11;
    }

    private boolean isPreviousChar(StringBuffer stringBuffer, int i11, char c11) {
        return i11 > 0 && i11 < stringBuffer.length() && stringBuffer.charAt(i11 - 1) == c11;
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return metaphone((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    private boolean isVowel(StringBuffer stringBuffer, int i11) {
        return VOWELS.indexOf(stringBuffer.charAt(i11)) >= 0;
    }

    private boolean regionMatch(StringBuffer stringBuffer, int i11, String str) {
        if (i11 < 0 || (str.length() + i11) - 1 >= stringBuffer.length()) {
            return false;
        }
        return stringBuffer.substring(i11, str.length() + i11).equals(str);
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String metaphone(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuffer stringBuffer = new StringBuffer(40);
        StringBuffer stringBuffer2 = new StringBuffer(10);
        int i11 = 0;
        char c11 = charArray[0];
        if (c11 != 'A') {
            if (c11 == 'G' || c11 == 'K' || c11 == 'P') {
                if (charArray[1] == 'N') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c11 == 'W') {
                char c12 = charArray[1];
                if (c12 == 'R') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else if (c12 == 'H') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                    stringBuffer.setCharAt(0, 'W');
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c11 != 'X') {
                stringBuffer.append(charArray);
            } else {
                charArray[0] = 'S';
                stringBuffer.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            stringBuffer.append(charArray, 1, charArray.length - 1);
        } else {
            stringBuffer.append(charArray);
        }
        int length = stringBuffer.length();
        while (stringBuffer2.length() < getMaxCodeLen() && i11 < length) {
            char cCharAt = stringBuffer.charAt(i11);
            if (cCharAt == 'C' || !isPreviousChar(stringBuffer, i11, cCharAt)) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                        if (i11 == 0) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case 'B':
                        if (!isPreviousChar(stringBuffer, i11, 'M') || !isLastChar(length, i11)) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case 'C':
                        if (!isPreviousChar(stringBuffer, i11, 'S') || isLastChar(length, i11) || FRONTV.indexOf(stringBuffer.charAt(i11 + 1)) < 0) {
                            if (!regionMatch(stringBuffer, i11, "CIA")) {
                                if (!isLastChar(length, i11) && FRONTV.indexOf(stringBuffer.charAt(i11 + 1)) >= 0) {
                                    stringBuffer2.append('S');
                                    break;
                                } else if ((isPreviousChar(stringBuffer, i11, 'S') && isNextChar(stringBuffer, i11, 'H')) || !isNextChar(stringBuffer, i11, 'H')) {
                                    stringBuffer2.append('K');
                                    break;
                                } else if (i11 != 0 || length < 3 || !isVowel(stringBuffer, 2)) {
                                    stringBuffer2.append('X');
                                    break;
                                } else {
                                    stringBuffer2.append('K');
                                    break;
                                }
                            } else {
                                stringBuffer2.append('X');
                                break;
                            }
                        }
                        break;
                    case 'D':
                        if (isLastChar(length, i11 + 1) || !isNextChar(stringBuffer, i11, 'G')) {
                            stringBuffer2.append('T');
                            break;
                        } else {
                            int i12 = i11 + 2;
                            if (FRONTV.indexOf(stringBuffer.charAt(i12)) >= 0) {
                                stringBuffer2.append('J');
                                i11 = i12;
                                break;
                            }
                        }
                        break;
                    case 'F':
                    case 'J':
                    case 'L':
                    case 'M':
                    case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                    case 'R':
                        stringBuffer2.append(cCharAt);
                        break;
                    case 'G':
                        int i13 = i11 + 1;
                        if ((!isLastChar(length, i13) || !isNextChar(stringBuffer, i11, 'H')) && ((isLastChar(length, i13) || !isNextChar(stringBuffer, i11, 'H') || isVowel(stringBuffer, i11 + 2)) && (i11 <= 0 || (!regionMatch(stringBuffer, i11, "GN") && !regionMatch(stringBuffer, i11, "GNED"))))) {
                            boolean zIsPreviousChar = isPreviousChar(stringBuffer, i11, 'G');
                            if (!isLastChar(length, i11) && FRONTV.indexOf(stringBuffer.charAt(i13)) >= 0 && !zIsPreviousChar) {
                                stringBuffer2.append('J');
                                break;
                            } else {
                                stringBuffer2.append('K');
                                break;
                            }
                        }
                        break;
                    case 'H':
                        if (!isLastChar(length, i11) && ((i11 <= 0 || VARSON.indexOf(stringBuffer.charAt(i11 - 1)) < 0) && isVowel(stringBuffer, i11 + 1))) {
                            stringBuffer2.append('H');
                            break;
                        }
                        break;
                    case 'K':
                        if (i11 <= 0 || !isPreviousChar(stringBuffer, i11, 'C')) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case 'P':
                        if (!isNextChar(stringBuffer, i11, 'H')) {
                            stringBuffer2.append(cCharAt);
                            break;
                        } else {
                            stringBuffer2.append('F');
                            break;
                        }
                    case 'Q':
                        stringBuffer2.append('K');
                        break;
                    case 'S':
                        if (!regionMatch(stringBuffer, i11, "SH") && !regionMatch(stringBuffer, i11, "SIO") && !regionMatch(stringBuffer, i11, "SIA")) {
                            stringBuffer2.append('S');
                            break;
                        } else {
                            stringBuffer2.append('X');
                            break;
                        }
                        break;
                    case 'T':
                        if (!regionMatch(stringBuffer, i11, "TIA") && !regionMatch(stringBuffer, i11, "TIO")) {
                            if (!regionMatch(stringBuffer, i11, "TCH")) {
                                if (!regionMatch(stringBuffer, i11, "TH")) {
                                    stringBuffer2.append('T');
                                    break;
                                } else {
                                    stringBuffer2.append('0');
                                    break;
                                }
                            }
                        } else {
                            stringBuffer2.append('X');
                            break;
                        }
                        break;
                    case 'V':
                        stringBuffer2.append('F');
                        break;
                    case 'W':
                    case 'Y':
                        if (!isLastChar(length, i11) && isVowel(stringBuffer, i11 + 1)) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case 'X':
                        stringBuffer2.append('K');
                        stringBuffer2.append('S');
                        break;
                    case 'Z':
                        stringBuffer2.append('S');
                        break;
                }
                i11++;
            } else {
                i11++;
            }
            if (stringBuffer2.length() > getMaxCodeLen()) {
                stringBuffer2.setLength(getMaxCodeLen());
            }
        }
        return stringBuffer2.toString();
    }

    public void setMaxCodeLen(int i11) {
        this.maxCodeLen = i11;
    }

    public boolean isMetaphoneEqual(String str, String str2) {
        return metaphone(str).equals(metaphone(str2));
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return metaphone(str);
    }
}
