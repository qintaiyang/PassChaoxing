package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import junit.framework.C35212b;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FormatUtils {
    private static final double LOG_10 = Math.log(10.0d);

    public static void appendPaddedInteger(StringBuffer stringBuffer, int i11, int i12) {
        try {
            appendPaddedInteger((Appendable) stringBuffer, i11, i12);
        } catch (IOException unused) {
        }
    }

    public static void appendUnpaddedInteger(StringBuffer stringBuffer, int i11) {
        try {
            appendUnpaddedInteger((Appendable) stringBuffer, i11);
        } catch (IOException unused) {
        }
    }

    public static void writePaddedInteger(Writer writer, int i11, int i12) throws IOException {
        if (i11 < 0) {
            writer.write(45);
            if (i11 == Integer.MIN_VALUE) {
                while (i12 > 10) {
                    writer.write(48);
                    i12--;
                }
                writer.write("2147483648");
                return;
            }
            i11 = -i11;
        }
        if (i11 < 10) {
            while (i12 > 1) {
                writer.write(48);
                i12--;
            }
            writer.write(i11 + 48);
            return;
        }
        if (i11 >= 100) {
            int iLog = i11 < 1000 ? 3 : i11 < 10000 ? 4 : ((int) (Math.log(i11) / LOG_10)) + 1;
            while (i12 > iLog) {
                writer.write(48);
                i12--;
            }
            writer.write(Integer.toString(i11));
            return;
        }
        while (i12 > 2) {
            writer.write(48);
            i12--;
        }
        int i13 = ((i11 + 1) * 13421772) >> 27;
        writer.write(i13 + 48);
        writer.write(((i11 - (i13 << 3)) - (i13 << 1)) + 48);
    }

    public static void writeUnpaddedInteger(Writer writer, int i11) throws IOException {
        if (i11 < 0) {
            writer.write(45);
            if (i11 == Integer.MIN_VALUE) {
                writer.write("2147483648");
                return;
            }
            i11 = -i11;
        }
        if (i11 < 10) {
            writer.write(i11 + 48);
        } else {
            if (i11 >= 100) {
                writer.write(Integer.toString(i11));
                return;
            }
            int i12 = ((i11 + 1) * 13421772) >> 27;
            writer.write(i12 + 48);
            writer.write(((i11 - (i12 << 3)) - (i12 << 1)) + 48);
        }
    }

    public static void appendPaddedInteger(Appendable appendable, int i11, int i12) throws IOException {
        if (i11 < 0) {
            appendable.append('-');
            if (i11 == Integer.MIN_VALUE) {
                while (i12 > 10) {
                    appendable.append('0');
                    i12--;
                }
                appendable.append("2147483648");
                return;
            }
            i11 = -i11;
        }
        if (i11 < 10) {
            while (i12 > 1) {
                appendable.append('0');
                i12--;
            }
            appendable.append((char) (i11 + 48));
            return;
        }
        if (i11 >= 100) {
            int iLog = i11 < 1000 ? 3 : i11 < 10000 ? 4 : ((int) (Math.log(i11) / LOG_10)) + 1;
            while (i12 > iLog) {
                appendable.append('0');
                i12--;
            }
            appendable.append(Integer.toString(i11));
            return;
        }
        while (i12 > 2) {
            appendable.append('0');
            i12--;
        }
        int i13 = ((i11 + 1) * 13421772) >> 27;
        appendable.append((char) (i13 + 48));
        appendable.append((char) (((i11 - (i13 << 3)) - (i13 << 1)) + 48));
    }

    public static void appendUnpaddedInteger(Appendable appendable, int i11) throws IOException {
        if (i11 < 0) {
            appendable.append('-');
            if (i11 == Integer.MIN_VALUE) {
                appendable.append("2147483648");
                return;
            }
            i11 = -i11;
        }
        if (i11 < 10) {
            appendable.append((char) (i11 + 48));
        } else {
            if (i11 >= 100) {
                appendable.append(Integer.toString(i11));
                return;
            }
            int i12 = ((i11 + 1) * 13421772) >> 27;
            appendable.append((char) (i12 + 48));
            appendable.append((char) (((i11 - (i12 << 3)) - (i12 << 1)) + 48));
        }
    }

    public static int calculateDigitCount(long j11) {
        int iLog;
        if (j11 < 0) {
            if (j11 == Long.MIN_VALUE) {
                return 20;
            }
            iLog = calculateDigitCount(-j11);
        } else {
            if (j11 < 10) {
                return 1;
            }
            if (j11 < 100) {
                return 2;
            }
            if (j11 < 1000) {
                return 3;
            }
            if (j11 < 10000) {
                return 4;
            }
            iLog = (int) (Math.log(j11) / LOG_10);
        }
        return iLog + 1;
    }

    public static String createErrorMessage(String str, int i11) {
        String strConcat = str.length() <= i11 + 35 ? str : str.substring(0, i11 + 32).concat(C35212b.f133044f);
        if (i11 <= 0) {
            return "Invalid format: \"" + strConcat + C36700v0.f136558b;
        }
        if (i11 >= str.length()) {
            return "Invalid format: \"" + strConcat + "\" is too short";
        }
        return "Invalid format: \"" + strConcat + "\" is malformed at \"" + strConcat.substring(i11) + C36700v0.f136558b;
    }

    private FormatUtils() {
    }

    public static int parseTwoDigits(CharSequence charSequence, int i11) {
        int iCharAt = charSequence.charAt(i11) - '0';
        return (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i11 + 1)) - 48;
    }

    public static void writeUnpaddedInteger(Writer writer, long j11) throws IOException {
        int i11 = (int) j11;
        if (i11 == j11) {
            writeUnpaddedInteger(writer, i11);
        } else {
            writer.write(Long.toString(j11));
        }
    }

    public static void appendUnpaddedInteger(StringBuffer stringBuffer, long j11) {
        try {
            appendUnpaddedInteger((Appendable) stringBuffer, j11);
        } catch (IOException unused) {
        }
    }

    public static void appendUnpaddedInteger(Appendable appendable, long j11) throws IOException {
        int i11 = (int) j11;
        if (i11 == j11) {
            appendUnpaddedInteger(appendable, i11);
        } else {
            appendable.append(Long.toString(j11));
        }
    }

    public static void writePaddedInteger(Writer writer, long j11, int i11) throws IOException {
        int i12 = (int) j11;
        if (i12 == j11) {
            writePaddedInteger(writer, i12, i11);
            return;
        }
        if (i11 <= 19) {
            writer.write(Long.toString(j11));
            return;
        }
        if (j11 < 0) {
            writer.write(45);
            if (j11 == Long.MIN_VALUE) {
                while (i11 > 19) {
                    writer.write(48);
                    i11--;
                }
                writer.write("9223372036854775808");
                return;
            }
            j11 = -j11;
        }
        int iLog = ((int) (Math.log(j11) / LOG_10)) + 1;
        while (i11 > iLog) {
            writer.write(48);
            i11--;
        }
        writer.write(Long.toString(j11));
    }

    public static void appendPaddedInteger(StringBuffer stringBuffer, long j11, int i11) {
        try {
            appendPaddedInteger((Appendable) stringBuffer, j11, i11);
        } catch (IOException unused) {
        }
    }

    public static void appendPaddedInteger(Appendable appendable, long j11, int i11) throws IOException {
        int i12 = (int) j11;
        if (i12 == j11) {
            appendPaddedInteger(appendable, i12, i11);
            return;
        }
        if (i11 <= 19) {
            appendable.append(Long.toString(j11));
            return;
        }
        if (j11 < 0) {
            appendable.append('-');
            if (j11 == Long.MIN_VALUE) {
                while (i11 > 19) {
                    appendable.append('0');
                    i11--;
                }
                appendable.append("9223372036854775808");
                return;
            }
            j11 = -j11;
        }
        int iLog = ((int) (Math.log(j11) / LOG_10)) + 1;
        while (i11 > iLog) {
            appendable.append('0');
            i11--;
        }
        appendable.append(Long.toString(j11));
    }
}
