package org.apache.commons.codec.language;

import androidx.exifinterface.media.ExifInterface;
import com.baidu.entity.p132pb.PoiResult;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DoubleMetaphone implements StringEncoder {
    private static final String VOWELS = "AEIOUY";
    private int maxCodeLen = 4;
    private static final String[] SILENT_START = {"GN", "KN", "PN", "WR", "PS"};
    private static final String[] L_R_N_M_B_H_F_V_W_SPACE = {"L", "R", "N", "M", NBSSpanMetricUnit.Byte, "H", "F", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, " "};
    private static final String[] ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};
    private static final String[] L_T_K_S_N_M_B_Z = {"L", ExifInterface.GPS_DIRECTION_TRUE, "K", ExifInterface.LATITUDE_SOUTH, "N", "M", NBSSpanMetricUnit.Byte, "Z"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class DoubleMetaphoneResult {
        private final StringBuffer alternate;
        private final int maxLength;
        private final StringBuffer primary;

        public void append(char c11) {
            appendPrimary(c11);
            appendAlternate(c11);
        }

        public void appendAlternate(char c11) {
            if (this.alternate.length() < this.maxLength) {
                this.alternate.append(c11);
            }
        }

        public void appendPrimary(char c11) {
            if (this.primary.length() < this.maxLength) {
                this.primary.append(c11);
            }
        }

        public DoubleMetaphoneResult(int i11) {
            this.primary = new StringBuffer(DoubleMetaphone.this.getMaxCodeLen());
            this.alternate = new StringBuffer(DoubleMetaphone.this.getMaxCodeLen());
            this.maxLength = i11;
        }

        public String getAlternate() {
            return this.alternate.toString();
        }

        public String getPrimary() {
            return this.primary.toString();
        }

        public boolean isComplete() {
            return this.primary.length() >= this.maxLength && this.alternate.length() >= this.maxLength;
        }

        public void append(char c11, char c12) {
            appendPrimary(c11);
            appendAlternate(c12);
        }

        public void appendAlternate(String str) {
            int length = this.maxLength - this.alternate.length();
            if (str.length() <= length) {
                this.alternate.append(str);
            } else {
                this.alternate.append(str.substring(0, length));
            }
        }

        public void appendPrimary(String str) {
            int length = this.maxLength - this.primary.length();
            if (str.length() <= length) {
                this.primary.append(str);
            } else {
                this.primary.append(str.substring(0, length));
            }
        }

        public void append(String str) {
            appendPrimary(str);
            appendAlternate(str);
        }

        public void append(String str, String str2) {
            appendPrimary(str);
            appendAlternate(str2);
        }
    }

    private String cleanInput(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim.toUpperCase(Locale.ENGLISH);
    }

    private boolean conditionC0(String str, int i11) {
        if (contains(str, i11, 4, "CHIA")) {
            return true;
        }
        if (i11 <= 1) {
            return false;
        }
        int i12 = i11 - 2;
        if (isVowel(charAt(str, i12)) || !contains(str, i11 - 1, 3, "ACH")) {
            return false;
        }
        char cCharAt = charAt(str, i11 + 2);
        return !(cCharAt == 'I' || cCharAt == 'E') || contains(str, i12, 6, "BACHER", "MACHER");
    }

    private boolean conditionCH0(String str, int i11) {
        String str2;
        if (i11 != 0) {
            return false;
        }
        int i12 = i11 + 1;
        if (contains(str, i12, 5, "HARAC", "HARIS")) {
            str2 = str;
        } else {
            str2 = str;
            if (!contains(str2, i12, 3, "HOR", "HYM", "HIA", "HEM")) {
                return false;
            }
        }
        return !contains(str2, 0, 5, "CHORE");
    }

    private static boolean contains(String str, int i11, int i12, String str2) {
        return contains(str, i11, i12, new String[]{str2});
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int handleJ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11, boolean z11) {
        if (contains(str, i11, 4, "JOSE") || contains(str, 0, 4, "SAN ")) {
            if ((i11 == 0 && charAt(str, i11 + 4) == ' ') || str.length() == 4 || contains(str, 0, 4, "SAN ")) {
                doubleMetaphoneResult.append('H');
            } else {
                doubleMetaphoneResult.append('J', 'H');
            }
            return i11 + 1;
        }
        if (i11 != 0 || contains(str, i11, 4, "JOSE")) {
            int i12 = i11 - 1;
            if (isVowel(charAt(str, i12)) && !z11) {
                int i13 = i11 + 1;
                if (charAt(str, i13) == 'A' || charAt(str, i13) == 'O') {
                    doubleMetaphoneResult.append('J', 'H');
                }
            } else if (i11 == str.length() - 1) {
                doubleMetaphoneResult.append('J', C34207e.f129636e);
            } else if (!contains(str, i11 + 1, 1, L_T_K_S_N_M_B_Z) && !contains(str, i12, 1, ExifInterface.LATITUDE_SOUTH, "K", "L")) {
                doubleMetaphoneResult.append('J');
            }
        } else {
            doubleMetaphoneResult.append('J', 'A');
        }
        int i14 = i11 + 1;
        return charAt(str, i14) == 'J' ? i11 + 2 : i14;
    }

    private int handleSC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        int i12 = i11 + 2;
        if (charAt(str, i12) == 'H') {
            int i13 = i11 + 3;
            if (contains(str, i13, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (contains(str, i13, 2, "ER", "EN")) {
                    doubleMetaphoneResult.append("X", "SK");
                } else {
                    doubleMetaphoneResult.append("SK");
                }
            } else if (i11 != 0 || isVowel(charAt(str, 3)) || charAt(str, 3) == 'W') {
                doubleMetaphoneResult.append('X');
            } else {
                doubleMetaphoneResult.append('X', 'S');
            }
        } else if (contains(str, i12, 1, "I", ExifInterface.LONGITUDE_EAST, "Y")) {
            doubleMetaphoneResult.append('S');
        } else {
            doubleMetaphoneResult.append("SK");
        }
        return i11 + 3;
    }

    private int handleX(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (i11 == 0) {
            doubleMetaphoneResult.append('S');
            return i11 + 1;
        }
        if (i11 != str.length() - 1 || (!contains(str, i11 - 3, 3, "IAU", "EAU") && !contains(str, i11 - 2, 2, "AU", C27341e.f103033d))) {
            doubleMetaphoneResult.append("KS");
        }
        int i12 = i11 + 1;
        return contains(str, i12, 1, "C", "X") ? i11 + 2 : i12;
    }

    public String doubleMetaphone(String str) {
        return doubleMetaphone(str, false);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return doubleMetaphone((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2) {
        return isDoubleMetaphoneEqual(str, str2, false);
    }

    private boolean conditionCH1(String str, int i11) {
        if (!contains(str, 0, 4, "VAN ", "VON ") && !contains(str, 0, 3, "SCH") && !contains(str, i11 - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i12 = i11 + 2;
            if (!contains(str, i12, 1, ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LATITUDE_SOUTH) && ((!contains(str, i11 - 1, 1, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, DeviceId.CUIDInfo.I_FIXED, "U", ExifInterface.LONGITUDE_EAST) && i11 != 0) || (!contains(str, i12, 1, L_R_N_M_B_H_F_V_W_SPACE) && i11 + 1 != str.length() - 1))) {
                return false;
            }
        }
        return true;
    }

    private boolean conditionM0(String str, int i11) {
        int i12 = i11 + 1;
        if (charAt(str, i12) == 'M') {
            return true;
        }
        if (contains(str, i11 - 1, 3, "UMB")) {
            return i12 == str.length() - 1 || contains(str, i11 + 2, 2, "ER");
        }
        return false;
    }

    private static boolean contains(String str, int i11, int i12, String str2, String str3) {
        return contains(str, i11, i12, new String[]{str2, str3});
    }

    private int handleAEIOUY(DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (i11 == 0) {
            doubleMetaphoneResult.append('A');
        }
        return i11 + 1;
    }

    private int handleCC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        int i12 = i11 + 2;
        if (!contains(str, i12, 1, "I", ExifInterface.LONGITUDE_EAST, "H") || contains(str, i12, 2, "HU")) {
            doubleMetaphoneResult.append('K');
            return i12;
        }
        if ((i11 == 1 && charAt(str, i11 - 1) == 'A') || contains(str, i11 - 1, 5, "UCCEE", "UCCES")) {
            doubleMetaphoneResult.append("KS");
        } else {
            doubleMetaphoneResult.append('X');
        }
        return i11 + 3;
    }

    private int handleCH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (i11 > 0 && contains(str, i11, 4, "CHAE")) {
            doubleMetaphoneResult.append('K', 'X');
        } else {
            if (!conditionCH0(str, i11) && !conditionCH1(str, i11)) {
                if (i11 <= 0) {
                    doubleMetaphoneResult.append('X');
                } else if (contains(str, 0, 2, "MC")) {
                    doubleMetaphoneResult.append('K');
                } else {
                    doubleMetaphoneResult.append('X', 'K');
                }
                return i11 + 2;
            }
            doubleMetaphoneResult.append('K');
        }
        return i11 + 2;
    }

    private int handleD(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (!contains(str, i11, 2, "DG")) {
            if (contains(str, i11, 2, "DT", "DD")) {
                doubleMetaphoneResult.append('T');
                return i11 + 2;
            }
            doubleMetaphoneResult.append('T');
            return i11 + 1;
        }
        int i12 = i11 + 2;
        if (contains(str, i12, 1, "I", ExifInterface.LONGITUDE_EAST, "Y")) {
            doubleMetaphoneResult.append('J');
            return i11 + 3;
        }
        doubleMetaphoneResult.append("TK");
        return i12;
    }

    private int handleG(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11, boolean z11) {
        int i12 = i11 + 1;
        if (charAt(str, i12) == 'H') {
            return handleGH(str, doubleMetaphoneResult, i11);
        }
        if (charAt(str, i12) == 'N') {
            if (i11 == 1 && isVowel(charAt(str, 0)) && !z11) {
                doubleMetaphoneResult.append("KN", "N");
            } else if (contains(str, i11 + 2, 2, "EY") || charAt(str, i12) == 'Y' || z11) {
                doubleMetaphoneResult.append("KN");
            } else {
                doubleMetaphoneResult.append("N", "KN");
            }
            return i11 + 2;
        }
        if (contains(str, i12, 2, "LI") && !z11) {
            doubleMetaphoneResult.append("KL", "L");
            return i11 + 2;
        }
        if (i11 == 0 && (charAt(str, i12) == 'Y' || contains(str, i12, 2, ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER))) {
            doubleMetaphoneResult.append('K', 'J');
            return i11 + 2;
        }
        if ((contains(str, i12, 2, "ER") || charAt(str, i12) == 'Y') && !contains(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
            int i13 = i11 - 1;
            if (!contains(str, i13, 1, ExifInterface.LONGITUDE_EAST, "I") && !contains(str, i13, 3, "RGY", "OGY")) {
                doubleMetaphoneResult.append('K', 'J');
                return i11 + 2;
            }
        }
        if (!contains(str, i12, 1, ExifInterface.LONGITUDE_EAST, "I", "Y") && !contains(str, i11 - 1, 4, "AGGI", "OGGI")) {
            if (charAt(str, i12) != 'G') {
                doubleMetaphoneResult.append('K');
                return i12;
            }
            int i14 = i11 + 2;
            doubleMetaphoneResult.append('K');
            return i14;
        }
        if (contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH") || contains(str, i12, 2, "ET")) {
            doubleMetaphoneResult.append('K');
        } else if (contains(str, i12, 3, "IER")) {
            doubleMetaphoneResult.append('J');
        } else {
            doubleMetaphoneResult.append('J', 'K');
        }
        return i11 + 2;
    }

    private int handleGH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        String str2;
        if (i11 > 0 && !isVowel(charAt(str, i11 - 1))) {
            doubleMetaphoneResult.append('K');
            return i11 + 2;
        }
        if (i11 == 0) {
            int i12 = i11 + 2;
            if (charAt(str, i12) == 'I') {
                doubleMetaphoneResult.append('J');
            } else {
                doubleMetaphoneResult.append('K');
            }
            return i12;
        }
        if (i11 > 1) {
            str2 = str;
            if (!contains(str2, i11 - 2, 1, NBSSpanMetricUnit.Byte, "H", "D")) {
            }
            return i11 + 2;
        }
        str2 = str;
        if ((i11 <= 2 || !contains(str2, i11 - 3, 1, NBSSpanMetricUnit.Byte, "H", "D")) && (i11 <= 3 || !contains(str2, i11 - 4, 1, NBSSpanMetricUnit.Byte, "H"))) {
            if (i11 > 2 && charAt(str2, i11 - 1) == 'U' && contains(str2, i11 - 3, 1, "C", "G", "L", "R", ExifInterface.GPS_DIRECTION_TRUE)) {
                doubleMetaphoneResult.append('F');
            } else if (i11 > 0 && charAt(str2, i11 - 1) != 'I') {
                doubleMetaphoneResult.append('K');
            }
            return i11 + 2;
        }
        return i11 + 2;
    }

    private int handleH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if ((i11 != 0 && !isVowel(charAt(str, i11 - 1))) || !isVowel(charAt(str, i11 + 1))) {
            return i11 + 1;
        }
        doubleMetaphoneResult.append('H');
        return i11 + 2;
    }

    private int handleL(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        int i12 = i11 + 1;
        if (charAt(str, i12) != 'L') {
            doubleMetaphoneResult.append('L');
            return i12;
        }
        if (conditionL0(str, i11)) {
            doubleMetaphoneResult.appendPrimary('L');
        } else {
            doubleMetaphoneResult.append('L');
        }
        return i11 + 2;
    }

    private int handleP(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        int i12 = i11 + 1;
        if (charAt(str, i12) == 'H') {
            doubleMetaphoneResult.append('F');
            return i11 + 2;
        }
        doubleMetaphoneResult.append('P');
        return contains(str, i12, 1, "P", NBSSpanMetricUnit.Byte) ? i11 + 2 : i12;
    }

    private int handleS(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11, boolean z11) {
        if (contains(str, i11 - 1, 3, "ISL", "YSL")) {
            return i11 + 1;
        }
        if (i11 == 0 && contains(str, i11, 5, "SUGAR")) {
            doubleMetaphoneResult.append('X', 'S');
            return i11 + 1;
        }
        if (contains(str, i11, 2, "SH")) {
            if (contains(str, i11 + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                doubleMetaphoneResult.append('S');
            } else {
                doubleMetaphoneResult.append('X');
            }
            return i11 + 2;
        }
        if (contains(str, i11, 3, "SIO", "SIA") || contains(str, i11, 4, "SIAN")) {
            if (z11) {
                doubleMetaphoneResult.append('S');
            } else {
                doubleMetaphoneResult.append('S', 'X');
            }
            return i11 + 3;
        }
        if (i11 != 0 || !contains(str, i11 + 1, 1, "M", "N", "L", ExifInterface.LONGITUDE_WEST)) {
            int i12 = i11 + 1;
            if (!contains(str, i12, 1, "Z")) {
                if (contains(str, i11, 2, "SC")) {
                    return handleSC(str, doubleMetaphoneResult, i11);
                }
                if (i11 == str.length() - 1 && contains(str, i11 - 2, 2, "AI", "OI")) {
                    doubleMetaphoneResult.appendAlternate('S');
                } else {
                    doubleMetaphoneResult.append('S');
                }
                return contains(str, i12, 1, ExifInterface.LATITUDE_SOUTH, "Z") ? i11 + 2 : i12;
            }
        }
        doubleMetaphoneResult.append('S', 'X');
        int i13 = i11 + 1;
        return contains(str, i13, 1, "Z") ? i11 + 2 : i13;
    }

    private int handleT(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (contains(str, i11, 4, "TION") || contains(str, i11, 3, "TIA", "TCH")) {
            doubleMetaphoneResult.append('X');
            return i11 + 3;
        }
        if (!contains(str, i11, 2, "TH") && !contains(str, i11, 3, "TTH")) {
            doubleMetaphoneResult.append('T');
            int i12 = i11 + 1;
            return contains(str, i12, 1, ExifInterface.GPS_DIRECTION_TRUE, "D") ? i11 + 2 : i12;
        }
        int i13 = i11 + 2;
        if (contains(str, i13, 2, "OM", "AM") || contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.append('T');
        } else {
            doubleMetaphoneResult.append('0', 'T');
        }
        return i13;
    }

    private int handleW(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (contains(str, i11, 2, "WR")) {
            doubleMetaphoneResult.append('R');
            return i11 + 2;
        }
        if (i11 == 0) {
            int i12 = i11 + 1;
            if (isVowel(charAt(str, i12)) || contains(str, i11, 2, "WH")) {
                if (isVowel(charAt(str, i12))) {
                    doubleMetaphoneResult.append('A', 'F');
                } else {
                    doubleMetaphoneResult.append('A');
                }
                return i12;
            }
        }
        if ((i11 == str.length() - 1 && isVowel(charAt(str, i11 - 1))) || contains(str, i11 - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.appendAlternate('F');
            return i11 + 1;
        }
        if (!contains(str, i11, 4, "WICZ", "WITZ")) {
            return i11 + 1;
        }
        doubleMetaphoneResult.append("TS", "FX");
        return i11 + 4;
    }

    private int handleZ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11, boolean z11) {
        int i12 = i11 + 1;
        if (charAt(str, i12) == 'H') {
            doubleMetaphoneResult.append('J');
            return i11 + 2;
        }
        if (contains(str, i12, 2, "ZO", "ZI", "ZA") || (z11 && i11 > 0 && charAt(str, i11 - 1) != 'T')) {
            doubleMetaphoneResult.append(ExifInterface.LATITUDE_SOUTH, "TS");
        } else {
            doubleMetaphoneResult.append('S');
        }
        return charAt(str, i12) == 'Z' ? i11 + 2 : i12;
    }

    private boolean isSilentStart(String str) {
        for (String str2 : SILENT_START) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSlavoGermanic(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    private boolean isVowel(char c11) {
        return VOWELS.indexOf(c11) != -1;
    }

    public char charAt(String str, int i11) {
        if (i11 < 0 || i11 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.apache.commons.codec.language.DoubleMetaphone] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    public String doubleMetaphone(String str, boolean z11) {
        int i11;
        ?? CleanInput = cleanInput(str);
        if (CleanInput == 0) {
            return null;
        }
        boolean zIsSlavoGermanic = isSlavoGermanic(CleanInput);
        ?? IsSilentStart = isSilentStart(CleanInput);
        DoubleMetaphoneResult doubleMetaphoneResult = new DoubleMetaphoneResult(getMaxCodeLen());
        while (!doubleMetaphoneResult.isComplete() && IsSilentStart <= CleanInput.length() - 1) {
            char cCharAt = CleanInput.charAt(IsSilentStart);
            if (cCharAt == 199) {
                doubleMetaphoneResult.append('S');
            } else if (cCharAt != 209) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                    case 'Y':
                        IsSilentStart = handleAEIOUY(doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'B':
                        doubleMetaphoneResult.append('P');
                        i11 = IsSilentStart + 1;
                        if (charAt(CleanInput, i11) != 'B') {
                            IsSilentStart = i11;
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case 'C':
                        IsSilentStart = handleC(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'D':
                        IsSilentStart = handleD(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'F':
                        doubleMetaphoneResult.append('F');
                        i11 = IsSilentStart + 1;
                        if (charAt(CleanInput, i11) != 'F') {
                            IsSilentStart = i11;
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case 'G':
                        IsSilentStart = handleG(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'H':
                        IsSilentStart = handleH(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'J':
                        IsSilentStart = handleJ(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'K':
                        doubleMetaphoneResult.append('K');
                        i11 = IsSilentStart + 1;
                        if (charAt(CleanInput, i11) != 'K') {
                            IsSilentStart = i11;
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case 'L':
                        IsSilentStart = handleL(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'M':
                        doubleMetaphoneResult.append('M');
                        if (!conditionM0(CleanInput, IsSilentStart)) {
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                        doubleMetaphoneResult.append('N');
                        i11 = IsSilentStart + 1;
                        if (charAt(CleanInput, i11) != 'N') {
                            IsSilentStart = i11;
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case 'P':
                        IsSilentStart = handleP(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'Q':
                        doubleMetaphoneResult.append('K');
                        i11 = IsSilentStart + 1;
                        if (charAt(CleanInput, i11) != 'Q') {
                            IsSilentStart = i11;
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case 'R':
                        IsSilentStart = handleR(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'S':
                        IsSilentStart = handleS(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'T':
                        IsSilentStart = handleT(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'V':
                        doubleMetaphoneResult.append('F');
                        i11 = IsSilentStart + 1;
                        if (charAt(CleanInput, i11) != 'V') {
                            IsSilentStart = i11;
                            break;
                        } else {
                            IsSilentStart += 2;
                            break;
                        }
                    case 'W':
                        IsSilentStart = handleW(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'X':
                        IsSilentStart = handleX(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'Z':
                        IsSilentStart = handleZ(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                }
            } else {
                doubleMetaphoneResult.append('N');
            }
            IsSilentStart++;
        }
        return z11 ? doubleMetaphoneResult.getAlternate() : doubleMetaphoneResult.getPrimary();
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2, boolean z11) {
        return doubleMetaphone(str, z11).equals(doubleMetaphone(str2, z11));
    }

    public void setMaxCodeLen(int i11) {
        this.maxCodeLen = i11;
    }

    private boolean conditionL0(String str, int i11) {
        String str2;
        if (i11 == str.length() - 3) {
            str2 = str;
            if (contains(str2, i11 - 1, 4, "ILLO", "ILLA", "ALLE")) {
                return true;
            }
        } else {
            str2 = str;
        }
        if ((contains(str2, str2.length() - 2, 2, "AS", "OS") || contains(str2, str2.length() - 1, 1, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, DeviceId.CUIDInfo.I_FIXED)) && contains(str2, i11 - 1, 4, "ALLE")) {
            return true;
        }
        return false;
    }

    private static boolean contains(String str, int i11, int i12, String str2, String str3, String str4) {
        return contains(str, i11, i12, new String[]{str2, str3, str4});
    }

    private int handleC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11) {
        if (conditionC0(str, i11)) {
            doubleMetaphoneResult.append('K');
            return i11 + 2;
        }
        if (i11 == 0 && contains(str, i11, 6, "CAESAR")) {
            doubleMetaphoneResult.append('S');
            return i11 + 2;
        }
        if (contains(str, i11, 2, "CH")) {
            return handleCH(str, doubleMetaphoneResult, i11);
        }
        if (contains(str, i11, 2, "CZ") && !contains(str, i11 - 2, 4, "WICZ")) {
            doubleMetaphoneResult.append('S', 'X');
            return i11 + 2;
        }
        int i12 = i11 + 1;
        if (contains(str, i12, 3, "CIA")) {
            doubleMetaphoneResult.append('X');
            return i11 + 3;
        }
        if (contains(str, i11, 2, "CC") && (i11 != 1 || charAt(str, 0) != 'M')) {
            return handleCC(str, doubleMetaphoneResult, i11);
        }
        if (contains(str, i11, 2, "CK", "CG", "CQ")) {
            doubleMetaphoneResult.append('K');
            return i11 + 2;
        }
        if (contains(str, i11, 2, "CI", "CE", "CY")) {
            if (contains(str, i11, 3, "CIO", "CIE", "CIA")) {
                doubleMetaphoneResult.append('S', 'X');
            } else {
                doubleMetaphoneResult.append('S');
            }
            return i11 + 2;
        }
        doubleMetaphoneResult.append('K');
        if (contains(str, i12, 2, " C", " Q", " G")) {
            return i11 + 3;
        }
        if (!contains(str, i12, 1, "C", "K", "Q") || contains(str, i12, 2, "CE", "CI")) {
            return i12;
        }
        return i11 + 2;
    }

    private int handleR(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i11, boolean z11) {
        if (i11 == str.length() - 1 && !z11 && contains(str, i11 - 2, 2, "IE") && !contains(str, i11 - 4, 2, "ME", "MA")) {
            doubleMetaphoneResult.appendAlternate('R');
        } else {
            doubleMetaphoneResult.append('R');
        }
        int i12 = i11 + 1;
        if (charAt(str, i12) == 'R') {
            return i11 + 2;
        }
        return i12;
    }

    private static boolean contains(String str, int i11, int i12, String str2, String str3, String str4, String str5) {
        return contains(str, i11, i12, new String[]{str2, str3, str4, str5});
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return doubleMetaphone(str);
    }

    private static boolean contains(String str, int i11, int i12, String str2, String str3, String str4, String str5, String str6) {
        return contains(str, i11, i12, new String[]{str2, str3, str4, str5, str6});
    }

    private static boolean contains(String str, int i11, int i12, String str2, String str3, String str4, String str5, String str6, String str7) {
        return contains(str, i11, i12, new String[]{str2, str3, str4, str5, str6, str7});
    }

    public static boolean contains(String str, int i11, int i12, String[] strArr) {
        int i13;
        if (i11 >= 0 && (i13 = i12 + i11) <= str.length()) {
            String strSubstring = str.substring(i11, i13);
            for (String str2 : strArr) {
                if (strSubstring.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
