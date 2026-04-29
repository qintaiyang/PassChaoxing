package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Soundex implements StringEncoder {
    private int maxLength;
    private final char[] soundexMapping;
    public static final String US_ENGLISH_MAPPING_STRING = "01230120022455012623010202";
    private static final char[] US_ENGLISH_MAPPING = US_ENGLISH_MAPPING_STRING.toCharArray();
    public static final Soundex US_ENGLISH = new Soundex();

    public Soundex() {
        this.maxLength = 4;
        this.soundexMapping = US_ENGLISH_MAPPING;
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return soundex((String) obj);
        }
        throw new EncoderException("Parameter supplied to Soundex encode is not of type java.lang.String");
    }

    private char[] getSoundexMapping() {
        return this.soundexMapping;
    }

    private char map(char c11) {
        int i11 = c11 - 'A';
        if (i11 >= 0 && i11 < getSoundexMapping().length) {
            return getSoundexMapping()[i11];
        }
        throw new IllegalArgumentException("The character is not mapped: " + c11);
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setMaxLength(int i11) {
        this.maxLength = i11;
    }

    public String soundex(String str) {
        if (str == null) {
            return null;
        }
        String strClean = SoundexUtils.clean(str);
        if (strClean.length() == 0) {
            return strClean;
        }
        int i11 = 1;
        char[] cArr = {'0', '0', '0', '0'};
        cArr[0] = strClean.charAt(0);
        char mappingCode = getMappingCode(strClean, 0);
        int i12 = 1;
        while (i11 < strClean.length() && i12 < 4) {
            int i13 = i11 + 1;
            char mappingCode2 = getMappingCode(strClean, i11);
            if (mappingCode2 != 0) {
                if (mappingCode2 != '0' && mappingCode2 != mappingCode) {
                    cArr[i12] = mappingCode2;
                    i12++;
                }
                mappingCode = mappingCode2;
            }
            i11 = i13;
        }
        return new String(cArr);
    }

    private char getMappingCode(String str, int i11) {
        char cCharAt;
        char map = map(str.charAt(i11));
        if (i11 > 1 && map != '0' && ('H' == (cCharAt = str.charAt(i11 - 1)) || 'W' == cCharAt)) {
            char cCharAt2 = str.charAt(i11 - 2);
            if (map(cCharAt2) == map || 'H' == cCharAt2 || 'W' == cCharAt2) {
                return (char) 0;
            }
        }
        return map;
    }

    public int difference(String str, String str2) throws EncoderException {
        return SoundexUtils.difference(this, str, str2);
    }

    public Soundex(char[] cArr) {
        this.maxLength = 4;
        char[] cArr2 = new char[cArr.length];
        this.soundexMapping = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return soundex(str);
    }

    public Soundex(String str) {
        this.maxLength = 4;
        this.soundexMapping = str.toCharArray();
    }
}
