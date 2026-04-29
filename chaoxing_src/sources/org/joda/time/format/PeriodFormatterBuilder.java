package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import org.joda.time.DurationFieldType;
import org.joda.time.PeriodType;
import org.joda.time.ReadWritablePeriod;
import org.joda.time.ReadablePeriod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PeriodFormatterBuilder {
    private static final int DAYS = 3;
    private static final int HOURS = 4;
    private static final int MAX_FIELD = 9;
    private static final int MILLIS = 7;
    private static final int MINUTES = 5;
    private static final int MONTHS = 1;
    private static final ConcurrentMap<String, Pattern> PATTERNS = new ConcurrentHashMap();
    private static final int PRINT_ZERO_ALWAYS = 4;
    private static final int PRINT_ZERO_IF_SUPPORTED = 3;
    private static final int PRINT_ZERO_NEVER = 5;
    private static final int PRINT_ZERO_RARELY_FIRST = 1;
    private static final int PRINT_ZERO_RARELY_LAST = 2;
    private static final int SECONDS = 6;
    private static final int SECONDS_MILLIS = 8;
    private static final int SECONDS_OPTIONAL_MILLIS = 9;
    private static final int WEEKS = 2;
    private static final int YEARS = 0;
    private List<Object> iElementPairs;
    private FieldFormatter[] iFieldFormatters;
    private int iMaxParsedDigits;
    private int iMinPrintedDigits;
    private boolean iNotParser;
    private boolean iNotPrinter;
    private PeriodFieldAffix iPrefix;
    private int iPrintZeroSetting;
    private boolean iRejectSignedValues;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Composite implements PeriodPrinter, PeriodParser {
        private final PeriodParser[] iParsers;
        private final PeriodPrinter[] iPrinters;

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            for (PeriodPrinter periodPrinter : this.iPrinters) {
                periodPrinter.printTo(stringBuffer, readablePeriod, locale);
            }
        }

        private void addArrayToList(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            PeriodPrinter[] periodPrinterArr = this.iPrinters;
            int length = periodPrinterArr.length;
            int iCalculatePrintedLength = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return iCalculatePrintedLength;
                }
                iCalculatePrintedLength += periodPrinterArr[length].calculatePrintedLength(readablePeriod, locale);
            }
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i11, Locale locale) {
            PeriodPrinter[] periodPrinterArr = this.iPrinters;
            int length = periodPrinterArr.length;
            int iCountFieldsToPrint = 0;
            while (iCountFieldsToPrint < i11) {
                length--;
                if (length < 0) {
                    break;
                }
                iCountFieldsToPrint += periodPrinterArr[length].countFieldsToPrint(readablePeriod, Integer.MAX_VALUE, locale);
            }
            return iCountFieldsToPrint;
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i11, Locale locale) {
            PeriodParser[] periodParserArr = this.iParsers;
            if (periodParserArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = periodParserArr.length;
            for (int i12 = 0; i12 < length && i11 >= 0; i12++) {
                i11 = periodParserArr[i12].parseInto(readWritablePeriod, str, i11, locale);
            }
            return i11;
        }

        public Composite(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            decompose(list, arrayList, arrayList2);
            if (arrayList.size() <= 0) {
                this.iPrinters = null;
            } else {
                this.iPrinters = (PeriodPrinter[]) arrayList.toArray(new PeriodPrinter[arrayList.size()]);
            }
            if (arrayList2.size() <= 0) {
                this.iParsers = null;
            } else {
                this.iParsers = (PeriodParser[]) arrayList2.toArray(new PeriodParser[arrayList2.size()]);
            }
        }

        private void decompose(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11 += 2) {
                Object obj = list.get(i11);
                if (obj instanceof PeriodPrinter) {
                    if (obj instanceof Composite) {
                        addArrayToList(list2, ((Composite) obj).iPrinters);
                    } else {
                        list2.add(obj);
                    }
                }
                Object obj2 = list.get(i11 + 1);
                if (obj2 instanceof PeriodParser) {
                    if (obj2 instanceof Composite) {
                        addArrayToList(list3, ((Composite) obj2).iParsers);
                    } else {
                        list3.add(obj2);
                    }
                }
            }
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            for (PeriodPrinter periodPrinter : this.iPrinters) {
                periodPrinter.printTo(writer, readablePeriod, locale);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CompositeAffix extends IgnorableAffix {
        private final PeriodFieldAffix iLeft;
        private final String[] iLeftRightCombinations;
        private final PeriodFieldAffix iRight;

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i11) {
            this.iLeft.printTo(stringBuffer, i11);
            this.iRight.printTo(stringBuffer, i11);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i11) {
            return this.iLeft.calculatePrintedLength(i11) + this.iRight.calculatePrintedLength(i11);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return (String[]) this.iLeftRightCombinations.clone();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i11) {
            int i12 = this.iLeft.parse(str, i11);
            return (i12 < 0 || (i12 = this.iRight.parse(str, i12)) < 0 || !matchesOtherAffix(parse(str, i12) - i12, str, i11)) ? i12 : ~i11;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i11) {
            int iScan;
            int iScan2 = this.iLeft.scan(str, i11);
            return (iScan2 < 0 || ((iScan = this.iRight.scan(str, this.iLeft.parse(str, iScan2))) >= 0 && matchesOtherAffix(this.iRight.parse(str, iScan) - iScan2, str, i11))) ? ~i11 : iScan2 > 0 ? iScan2 : iScan;
        }

        public CompositeAffix(PeriodFieldAffix periodFieldAffix, PeriodFieldAffix periodFieldAffix2) {
            this.iLeft = periodFieldAffix;
            this.iRight = periodFieldAffix2;
            HashSet hashSet = new HashSet();
            for (String str : periodFieldAffix.getAffixes()) {
                for (String str2 : this.iRight.getAffixes()) {
                    hashSet.add(str + str2);
                }
            }
            this.iLeftRightCombinations = (String[]) hashSet.toArray(new String[hashSet.size()]);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i11) throws IOException {
            this.iLeft.printTo(writer, i11);
            this.iRight.printTo(writer, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FieldFormatter implements PeriodPrinter, PeriodParser {
        private final FieldFormatter[] iFieldFormatters;
        private final int iFieldType;
        private final int iMaxParsedDigits;
        private final int iMinPrintedDigits;
        private final PeriodFieldAffix iPrefix;
        private final int iPrintZeroSetting;
        private final boolean iRejectSignedValues;
        private final PeriodFieldAffix iSuffix;

        public FieldFormatter(int i11, int i12, int i13, boolean z11, int i14, FieldFormatter[] fieldFormatterArr, PeriodFieldAffix periodFieldAffix, PeriodFieldAffix periodFieldAffix2) {
            this.iMinPrintedDigits = i11;
            this.iPrintZeroSetting = i12;
            this.iMaxParsedDigits = i13;
            this.iRejectSignedValues = z11;
            this.iFieldType = i14;
            this.iFieldFormatters = fieldFormatterArr;
            this.iPrefix = periodFieldAffix;
            this.iSuffix = periodFieldAffix2;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i11, Locale locale) {
            if (i11 <= 0) {
                return 0;
            }
            return (this.iPrintZeroSetting == 4 || getFieldValue(readablePeriod) != Long.MAX_VALUE) ? 1 : 0;
        }

        public boolean isSupported(PeriodType periodType, int i11) {
            switch (i11) {
                case 8:
                case 9:
                    if (periodType.isSupported(DurationFieldType.seconds()) || periodType.isSupported(DurationFieldType.millis())) {
                    }
                    break;
            }
            return false;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            long fieldValue = getFieldValue(readablePeriod);
            if (fieldValue == Long.MAX_VALUE) {
                return;
            }
            int i11 = (int) fieldValue;
            if (this.iFieldType >= 8) {
                i11 = (int) (fieldValue / 1000);
            }
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                periodFieldAffix.printTo(stringBuffer, i11);
            }
            int length = stringBuffer.length();
            int i12 = this.iMinPrintedDigits;
            if (i12 <= 1) {
                FormatUtils.appendUnpaddedInteger(stringBuffer, i11);
            } else {
                FormatUtils.appendPaddedInteger(stringBuffer, i11, i12);
            }
            if (this.iFieldType >= 8) {
                int iAbs = (int) (Math.abs(fieldValue) % 1000);
                if (this.iFieldType == 8 || iAbs > 0) {
                    if (fieldValue < 0 && fieldValue > -1000) {
                        stringBuffer.insert(length, '-');
                    }
                    stringBuffer.append('.');
                    FormatUtils.appendPaddedInteger(stringBuffer, iAbs, 3);
                }
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix2.printTo(stringBuffer, i11);
            }
        }

        private int parseInt(String str, int i11, int i12) {
            if (i12 >= 10) {
                return Integer.parseInt(str.substring(i11, i12 + i11));
            }
            boolean z11 = false;
            if (i12 <= 0) {
                return 0;
            }
            int i13 = i11 + 1;
            char cCharAt = str.charAt(i11);
            int i14 = i12 - 1;
            if (cCharAt == '-') {
                i14 = i12 - 2;
                if (i14 < 0) {
                    return 0;
                }
                cCharAt = str.charAt(i13);
                z11 = true;
                i13 = i11 + 2;
            }
            int i15 = cCharAt - '0';
            while (true) {
                int i16 = i14 - 1;
                if (i14 <= 0) {
                    break;
                }
                int iCharAt = (((i15 << 3) + (i15 << 1)) + str.charAt(i13)) - 48;
                i14 = i16;
                i13++;
                i15 = iCharAt;
            }
            return z11 ? -i15 : i15;
        }

        public void finish(FieldFormatter[] fieldFormatterArr) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (FieldFormatter fieldFormatter : fieldFormatterArr) {
                if (fieldFormatter != null && !equals(fieldFormatter)) {
                    hashSet.add(fieldFormatter.iPrefix);
                    hashSet2.add(fieldFormatter.iSuffix);
                }
            }
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                periodFieldAffix.finish(hashSet);
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix2.finish(hashSet2);
            }
        }

        public int getFieldType() {
            return this.iFieldType;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long getFieldValue(ReadablePeriod readablePeriod) {
            int i11;
            long j11;
            PeriodType periodType = this.iPrintZeroSetting == 4 ? null : readablePeriod.getPeriodType();
            if (periodType != null && !isSupported(periodType, this.iFieldType)) {
                return Long.MAX_VALUE;
            }
            switch (this.iFieldType) {
                case 0:
                    i11 = readablePeriod.get(DurationFieldType.years());
                    j11 = i11;
                    if (j11 == 0) {
                        int i12 = this.iPrintZeroSetting;
                        if (i12 == 1) {
                            if (isZero(readablePeriod)) {
                                FieldFormatter[] fieldFormatterArr = this.iFieldFormatters;
                                int i13 = this.iFieldType;
                                if (fieldFormatterArr[i13] == this) {
                                    int iMin = Math.min(i13, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin < 0) {
                                            break;
                                        } else if (isSupported(periodType, iMin) && this.iFieldFormatters[iMin] != null) {
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (i12 == 2) {
                            if (isZero(readablePeriod)) {
                                FieldFormatter[] fieldFormatterArr2 = this.iFieldFormatters;
                                int i14 = this.iFieldType;
                                if (fieldFormatterArr2[i14] == this) {
                                    for (int i15 = i14 + 1; i15 <= 9; i15++) {
                                        if (isSupported(periodType, i15) && this.iFieldFormatters[i15] != null) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                            }
                        } else if (i12 != 5) {
                        }
                    }
                    break;
                case 1:
                    i11 = readablePeriod.get(DurationFieldType.months());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 2:
                    i11 = readablePeriod.get(DurationFieldType.weeks());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 3:
                    i11 = readablePeriod.get(DurationFieldType.days());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 4:
                    i11 = readablePeriod.get(DurationFieldType.hours());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 5:
                    i11 = readablePeriod.get(DurationFieldType.minutes());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 6:
                    i11 = readablePeriod.get(DurationFieldType.seconds());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 7:
                    i11 = readablePeriod.get(DurationFieldType.millis());
                    j11 = i11;
                    if (j11 == 0) {
                    }
                    break;
                case 8:
                case 9:
                    j11 = (readablePeriod.get(DurationFieldType.seconds()) * 1000) + readablePeriod.get(DurationFieldType.millis());
                    if (j11 == 0) {
                    }
                    break;
            }
            return Long.MAX_VALUE;
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i11, Locale locale) {
            int iScan;
            PeriodFieldAffix periodFieldAffix;
            int i12;
            char cCharAt;
            int i13 = i11;
            boolean z11 = this.iPrintZeroSetting == 4;
            if (i13 >= str.length()) {
                return z11 ? ~i13 : i13;
            }
            PeriodFieldAffix periodFieldAffix2 = this.iPrefix;
            if (periodFieldAffix2 != null) {
                i13 = periodFieldAffix2.parse(str, i13);
                if (i13 < 0) {
                    return !z11 ? ~i13 : i13;
                }
                z11 = true;
            }
            PeriodFieldAffix periodFieldAffix3 = this.iSuffix;
            int i14 = -1;
            if (periodFieldAffix3 == null || z11) {
                iScan = -1;
            } else {
                iScan = periodFieldAffix3.scan(str, i13);
                if (iScan < 0) {
                    return !z11 ? ~iScan : iScan;
                }
                z11 = true;
            }
            if (!z11 && !isSupported(readWritablePeriod.getPeriodType(), this.iFieldType)) {
                return i13;
            }
            int iMin = iScan > 0 ? Math.min(this.iMaxParsedDigits, iScan - i13) : Math.min(this.iMaxParsedDigits, str.length() - i13);
            int i15 = 0;
            boolean z12 = false;
            boolean z13 = false;
            while (i15 < iMin) {
                int i16 = i13 + i15;
                char cCharAt2 = str.charAt(i16);
                if (i15 != 0 || (!(cCharAt2 == '-' || cCharAt2 == '+') || this.iRejectSignedValues)) {
                    if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                        z12 = true;
                    } else {
                        if ((cCharAt2 != '.' && cCharAt2 != ',') || (((i12 = this.iFieldType) != 8 && i12 != 9) || i14 >= 0)) {
                            break;
                        }
                        iMin = Math.min(iMin + 1, str.length() - i13);
                        i14 = i16 + 1;
                    }
                    i15++;
                } else {
                    z13 = cCharAt2 == '-';
                    int i17 = i15 + 1;
                    if (i17 >= iMin || (cCharAt = str.charAt(i16 + 1)) < '0' || cCharAt > '9') {
                        break;
                    }
                    if (z13) {
                        i15 = i17;
                    } else {
                        i13++;
                    }
                    iMin = Math.min(iMin + 1, str.length() - i13);
                }
            }
            if (!z12) {
                return ~i13;
            }
            if (iScan >= 0 && i13 + i15 != iScan) {
                return i13;
            }
            int i18 = this.iFieldType;
            if (i18 != 8 && i18 != 9) {
                setFieldValue(readWritablePeriod, i18, parseInt(str, i13, i15));
            } else if (i14 < 0) {
                setFieldValue(readWritablePeriod, 6, parseInt(str, i13, i15));
                setFieldValue(readWritablePeriod, 7, 0);
            } else {
                int i19 = 0;
                int i21 = parseInt(str, i13, (i14 - i13) - 1);
                setFieldValue(readWritablePeriod, 6, i21);
                int i22 = (i13 + i15) - i14;
                if (i22 > 0) {
                    if (i22 >= 3) {
                        i19 = parseInt(str, i14, 3);
                    } else {
                        int i23 = parseInt(str, i14, i22);
                        i19 = i22 == 1 ? i23 * 100 : i23 * 10;
                    }
                    if (z13 || i21 < 0) {
                        i19 = -i19;
                    }
                }
                setFieldValue(readWritablePeriod, 7, i19);
            }
            int i24 = i13 + i15;
            return (i24 < 0 || (periodFieldAffix = this.iSuffix) == null) ? i24 : periodFieldAffix.parse(str, i24);
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            int i11;
            long fieldValue = getFieldValue(readablePeriod);
            if (fieldValue == Long.MAX_VALUE) {
                return 0;
            }
            int iMax = Math.max(FormatUtils.calculateDigitCount(fieldValue), this.iMinPrintedDigits);
            if (this.iFieldType >= 8) {
                if (fieldValue < 0) {
                    i11 = 5;
                } else {
                    i11 = 4;
                }
                int iMax2 = Math.max(iMax, i11);
                int i12 = iMax2 + 1;
                if (this.iFieldType == 9 && Math.abs(fieldValue) % 1000 == 0) {
                    iMax = iMax2 - 3;
                } else {
                    iMax = i12;
                }
                fieldValue /= 1000;
            }
            int i13 = (int) fieldValue;
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                iMax += periodFieldAffix.calculatePrintedLength(i13);
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                return iMax + periodFieldAffix2.calculatePrintedLength(i13);
            }
            return iMax;
        }

        public boolean isZero(ReadablePeriod readablePeriod) {
            int size = readablePeriod.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (readablePeriod.getValue(i11) != 0) {
                    return false;
                }
            }
            return true;
        }

        public void setFieldValue(ReadWritablePeriod readWritablePeriod, int i11, int i12) {
            switch (i11) {
                case 0:
                    readWritablePeriod.setYears(i12);
                    break;
                case 1:
                    readWritablePeriod.setMonths(i12);
                    break;
                case 2:
                    readWritablePeriod.setWeeks(i12);
                    break;
                case 3:
                    readWritablePeriod.setDays(i12);
                    break;
                case 4:
                    readWritablePeriod.setHours(i12);
                    break;
                case 5:
                    readWritablePeriod.setMinutes(i12);
                    break;
                case 6:
                    readWritablePeriod.setSeconds(i12);
                    break;
                case 7:
                    readWritablePeriod.setMillis(i12);
                    break;
            }
        }

        public FieldFormatter(FieldFormatter fieldFormatter, PeriodFieldAffix periodFieldAffix) {
            this.iMinPrintedDigits = fieldFormatter.iMinPrintedDigits;
            this.iPrintZeroSetting = fieldFormatter.iPrintZeroSetting;
            this.iMaxParsedDigits = fieldFormatter.iMaxParsedDigits;
            this.iRejectSignedValues = fieldFormatter.iRejectSignedValues;
            this.iFieldType = fieldFormatter.iFieldType;
            this.iFieldFormatters = fieldFormatter.iFieldFormatters;
            this.iPrefix = fieldFormatter.iPrefix;
            PeriodFieldAffix periodFieldAffix2 = fieldFormatter.iSuffix;
            this.iSuffix = periodFieldAffix2 != null ? new CompositeAffix(periodFieldAffix2, periodFieldAffix) : periodFieldAffix;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            long fieldValue = getFieldValue(readablePeriod);
            if (fieldValue == Long.MAX_VALUE) {
                return;
            }
            int i11 = (int) fieldValue;
            if (this.iFieldType >= 8) {
                i11 = (int) (fieldValue / 1000);
            }
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                periodFieldAffix.printTo(writer, i11);
            }
            int i12 = this.iMinPrintedDigits;
            if (i12 <= 1) {
                FormatUtils.writeUnpaddedInteger(writer, i11);
            } else {
                FormatUtils.writePaddedInteger(writer, i11, i12);
            }
            if (this.iFieldType >= 8) {
                int iAbs = (int) (Math.abs(fieldValue) % 1000);
                if (this.iFieldType == 8 || iAbs > 0) {
                    writer.write(46);
                    FormatUtils.writePaddedInteger(writer, iAbs, 3);
                }
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix2.printTo(writer, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class IgnorableAffix implements PeriodFieldAffix {
        private volatile String[] iOtherAffixes;

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void finish(Set<PeriodFieldAffix> set) {
            if (this.iOtherAffixes == null) {
                int length = Integer.MAX_VALUE;
                String str = null;
                for (String str2 : getAffixes()) {
                    if (str2.length() < length) {
                        length = str2.length();
                        str = str2;
                    }
                }
                HashSet hashSet = new HashSet();
                for (PeriodFieldAffix periodFieldAffix : set) {
                    if (periodFieldAffix != null) {
                        for (String str3 : periodFieldAffix.getAffixes()) {
                            if (str3.length() > length || (str3.equalsIgnoreCase(str) && !str3.equals(str))) {
                                hashSet.add(str3);
                            }
                        }
                    }
                }
                this.iOtherAffixes = (String[]) hashSet.toArray(new String[hashSet.size()]);
            }
        }

        public boolean matchesOtherAffix(int i11, String str, int i12) {
            String str2;
            int i13;
            if (this.iOtherAffixes != null) {
                String[] strArr = this.iOtherAffixes;
                int length = strArr.length;
                int i14 = 0;
                while (i14 < length) {
                    String str3 = strArr[i14];
                    int length2 = str3.length();
                    if (i11 < length2) {
                        str2 = str;
                        i13 = i12;
                        if (str2.regionMatches(true, i13, str3, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                        i13 = i12;
                    }
                    if (i11 == length2 && str2.regionMatches(false, i13, str3, 0, length2)) {
                        return true;
                    }
                    i14++;
                    str = str2;
                    i12 = i13;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Literal implements PeriodPrinter, PeriodParser {
        static final Literal EMPTY = new Literal("");
        private final String iText;

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i11, Locale locale) {
            return 0;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            stringBuffer.append(this.iText);
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            return this.iText.length();
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i11, Locale locale) {
            String str2 = this.iText;
            return str.regionMatches(true, i11, str2, 0, str2.length()) ? i11 + this.iText.length() : ~i11;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            writer.write(this.iText);
        }

        public Literal(String str) {
            this.iText = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PeriodFieldAffix {
        int calculatePrintedLength(int i11);

        void finish(Set<PeriodFieldAffix> set);

        String[] getAffixes();

        int parse(String str, int i11);

        void printTo(Writer writer, int i11) throws IOException;

        void printTo(StringBuffer stringBuffer, int i11);

        int scan(String str, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PluralAffix extends IgnorableAffix {
        private final String iPluralText;
        private final String iSingularText;

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i11) {
            return (i11 == 1 ? this.iSingularText : this.iPluralText).length();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i11) {
            stringBuffer.append(i11 == 1 ? this.iSingularText : this.iPluralText);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return new String[]{this.iSingularText, this.iPluralText};
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i11) {
            String str2;
            String str3;
            int length;
            String str4 = this.iPluralText;
            String str5 = this.iSingularText;
            if (str4.length() < str5.length()) {
                str3 = str4;
                str2 = str5;
            } else {
                str2 = str4;
                str3 = str5;
            }
            if (str.regionMatches(true, i11, str2, 0, str2.length()) && !matchesOtherAffix(str2.length(), str, i11)) {
                length = str2.length();
            } else {
                if (!str.regionMatches(true, i11, str3, 0, str3.length()) || matchesOtherAffix(str3.length(), str, i11)) {
                    return ~i11;
                }
                length = str3.length();
            }
            return i11 + length;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i11) throws IOException {
            writer.write(i11 == 1 ? this.iSingularText : this.iPluralText);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i11) {
            String str2;
            String str3;
            String str4 = this.iPluralText;
            String str5 = this.iSingularText;
            if (str4.length() < str5.length()) {
                str3 = str4;
                str2 = str5;
            } else {
                str2 = str4;
                str3 = str5;
            }
            int length = str2.length();
            int length2 = str3.length();
            int length3 = str.length();
            int i12 = i11;
            while (i12 < length3) {
                String str6 = str;
                if (!str6.regionMatches(true, i12, str2, 0, length) || matchesOtherAffix(str2.length(), str6, i12)) {
                    int i13 = length2;
                    if (!str6.regionMatches(true, i12, str3, 0, i13) || matchesOtherAffix(str3.length(), str6, i12)) {
                        i12++;
                        str = str6;
                        length2 = i13;
                    }
                }
                return i12;
            }
            return ~i11;
        }

        public PluralAffix(String str, String str2) {
            this.iSingularText = str;
            this.iPluralText = str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RegExAffix extends IgnorableAffix {
        private static final Comparator<String> LENGTH_DESC_COMPARATOR = new Comparator<String>() { // from class: org.joda.time.format.PeriodFormatterBuilder.RegExAffix.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return str2.length() - str.length();
            }
        };
        private final Pattern[] iPatterns;
        private final String[] iSuffixes;
        private final String[] iSuffixesSortedDescByLength;

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i11) {
            stringBuffer.append(this.iSuffixes[selectSuffixIndex(i11)]);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i11) {
            return this.iSuffixes[selectSuffixIndex(i11)].length();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return (String[]) this.iSuffixes.clone();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i11) {
            String[] strArr = this.iSuffixesSortedDescByLength;
            int length = strArr.length;
            int i12 = 0;
            while (i12 < length) {
                String str2 = strArr[i12];
                String str3 = str;
                int i13 = i11;
                if (str3.regionMatches(true, i13, str2, 0, str2.length()) && !matchesOtherAffix(str2.length(), str3, i13)) {
                    return i13 + str2.length();
                }
                i12++;
                str = str3;
                i11 = i13;
            }
            return ~i11;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i11) throws IOException {
            writer.write(this.iSuffixes[selectSuffixIndex(i11)]);
        }

        public RegExAffix(String[] strArr, String[] strArr2) {
            this.iSuffixes = (String[]) strArr2.clone();
            this.iPatterns = new Pattern[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                Pattern patternCompile = (Pattern) PeriodFormatterBuilder.PATTERNS.get(strArr[i11]);
                if (patternCompile == null) {
                    patternCompile = Pattern.compile(strArr[i11]);
                    PeriodFormatterBuilder.PATTERNS.putIfAbsent(strArr[i11], patternCompile);
                }
                this.iPatterns[i11] = patternCompile;
            }
            String[] strArr3 = (String[]) this.iSuffixes.clone();
            this.iSuffixesSortedDescByLength = strArr3;
            Arrays.sort(strArr3, LENGTH_DESC_COMPARATOR);
        }

        private int selectSuffixIndex(int i11) {
            String strValueOf = String.valueOf(i11);
            int i12 = 0;
            while (true) {
                Pattern[] patternArr = this.iPatterns;
                if (i12 < patternArr.length) {
                    if (patternArr[i12].matcher(strValueOf).matches()) {
                        return i12;
                    }
                    i12++;
                } else {
                    return patternArr.length - 1;
                }
            }
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i11) {
            int length = str.length();
            for (int i12 = i11; i12 < length; i12++) {
                String[] strArr = this.iSuffixesSortedDescByLength;
                int length2 = strArr.length;
                int i13 = 0;
                while (i13 < length2) {
                    String str2 = strArr[i13];
                    String str3 = str;
                    if (str3.regionMatches(true, i12, str2, 0, str2.length()) && !matchesOtherAffix(str2.length(), str3, i12)) {
                        return i12;
                    }
                    i13++;
                    str = str3;
                }
            }
            return ~i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Separator implements PeriodPrinter, PeriodParser {
        private volatile PeriodParser iAfterParser;
        private volatile PeriodPrinter iAfterPrinter;
        private final PeriodParser iBeforeParser;
        private final PeriodPrinter iBeforePrinter;
        private final String iFinalText;
        private final String[] iParsedForms;
        private final String iText;
        private final boolean iUseAfter;
        private final boolean iUseBefore;

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            PeriodPrinter periodPrinter = this.iBeforePrinter;
            PeriodPrinter periodPrinter2 = this.iAfterPrinter;
            periodPrinter.printTo(stringBuffer, readablePeriod, locale);
            if (this.iUseBefore) {
                if (periodPrinter.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                    if (this.iUseAfter) {
                        int iCountFieldsToPrint = periodPrinter2.countFieldsToPrint(readablePeriod, 2, locale);
                        if (iCountFieldsToPrint > 0) {
                            stringBuffer.append(iCountFieldsToPrint > 1 ? this.iText : this.iFinalText);
                        }
                    } else {
                        stringBuffer.append(this.iText);
                    }
                }
            } else if (this.iUseAfter && periodPrinter2.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                stringBuffer.append(this.iText);
            }
            periodPrinter2.printTo(stringBuffer, readablePeriod, locale);
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            int length;
            PeriodPrinter periodPrinter = this.iBeforePrinter;
            PeriodPrinter periodPrinter2 = this.iAfterPrinter;
            int iCalculatePrintedLength = periodPrinter.calculatePrintedLength(readablePeriod, locale) + periodPrinter2.calculatePrintedLength(readablePeriod, locale);
            if (!this.iUseBefore) {
                if (this.iUseAfter && periodPrinter2.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                    length = this.iText.length();
                    return iCalculatePrintedLength + length;
                }
                return iCalculatePrintedLength;
            }
            if (periodPrinter.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                if (this.iUseAfter) {
                    int iCountFieldsToPrint = periodPrinter2.countFieldsToPrint(readablePeriod, 2, locale);
                    if (iCountFieldsToPrint > 0) {
                        length = (iCountFieldsToPrint > 1 ? this.iText : this.iFinalText).length();
                    }
                } else {
                    length = this.iText.length();
                }
                return iCalculatePrintedLength + length;
            }
            return iCalculatePrintedLength;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i11, Locale locale) {
            int iCountFieldsToPrint = this.iBeforePrinter.countFieldsToPrint(readablePeriod, i11, locale);
            return iCountFieldsToPrint < i11 ? iCountFieldsToPrint + this.iAfterPrinter.countFieldsToPrint(readablePeriod, i11, locale) : iCountFieldsToPrint;
        }

        public Separator finish(PeriodPrinter periodPrinter, PeriodParser periodParser) {
            this.iAfterPrinter = periodPrinter;
            this.iAfterParser = periodParser;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
        @Override // org.joda.time.format.PeriodParser
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i11, Locale locale) {
            String str2;
            int i12;
            int into = this.iBeforeParser.parseInto(readWritablePeriod, str, i11, locale);
            if (into < 0) {
                return into;
            }
            if (into > i11) {
                String[] strArr = this.iParsedForms;
                int length = strArr.length;
                int i13 = 0;
                while (i13 < length) {
                    String str3 = strArr[i13];
                    if (str3 == null || str3.length() == 0) {
                        str2 = str;
                        length = str3 != null ? str3.length() : 0;
                        into += length;
                        i12 = length;
                        length = 1;
                    } else {
                        str2 = str;
                        if (str2.regionMatches(true, into, str3, 0, str3.length())) {
                            if (str3 != null) {
                            }
                            into += length;
                            i12 = length;
                            length = 1;
                        } else {
                            i13++;
                            str = str2;
                        }
                    }
                }
                str2 = str;
                i12 = -1;
            } else {
                str2 = str;
                i12 = -1;
            }
            int into2 = this.iAfterParser.parseInto(readWritablePeriod, str2, into, locale);
            return into2 < 0 ? into2 : (length == 0 || into2 != into || i12 <= 0) ? (into2 <= into || length != 0 || this.iUseBefore) ? into2 : ~into : ~into;
        }

        public Separator(String str, String str2, String[] strArr, PeriodPrinter periodPrinter, PeriodParser periodParser, boolean z11, boolean z12) {
            this.iText = str;
            this.iFinalText = str2;
            if ((str2 != null && !str.equals(str2)) || (strArr != null && strArr.length != 0)) {
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                treeSet.add(str);
                treeSet.add(str2);
                if (strArr != null) {
                    int length = strArr.length;
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        } else {
                            treeSet.add(strArr[length]);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(treeSet);
                Collections.reverse(arrayList);
                this.iParsedForms = (String[]) arrayList.toArray(new String[arrayList.size()]);
            } else {
                this.iParsedForms = new String[]{str};
            }
            this.iBeforePrinter = periodPrinter;
            this.iBeforeParser = periodParser;
            this.iUseBefore = z11;
            this.iUseAfter = z12;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            PeriodPrinter periodPrinter = this.iBeforePrinter;
            PeriodPrinter periodPrinter2 = this.iAfterPrinter;
            periodPrinter.printTo(writer, readablePeriod, locale);
            if (this.iUseBefore) {
                if (periodPrinter.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                    if (this.iUseAfter) {
                        int iCountFieldsToPrint = periodPrinter2.countFieldsToPrint(readablePeriod, 2, locale);
                        if (iCountFieldsToPrint > 0) {
                            writer.write(iCountFieldsToPrint > 1 ? this.iText : this.iFinalText);
                        }
                    } else {
                        writer.write(this.iText);
                    }
                }
            } else if (this.iUseAfter && periodPrinter2.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                writer.write(this.iText);
            }
            periodPrinter2.printTo(writer, readablePeriod, locale);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SimpleAffix extends IgnorableAffix {
        private final String iText;

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i11) {
            stringBuffer.append(this.iText);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i11) {
            return this.iText.length();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return new String[]{this.iText};
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i11) {
            String str2 = this.iText;
            int length = str2.length();
            return (!str.regionMatches(true, i11, str2, 0, length) || matchesOtherAffix(length, str, i11)) ? ~i11 : i11 + length;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i11) throws IOException {
            writer.write(this.iText);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i11) {
            String str2 = this.iText;
            int length = str2.length();
            int length2 = str.length();
            int i12 = i11;
            while (i12 < length2) {
                String str3 = str;
                if (str3.regionMatches(true, i12, str2, 0, length) && !matchesOtherAffix(length, str3, i12)) {
                    return i12;
                }
                switch (str3.charAt(i12)) {
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        i12++;
                        str = str3;
                }
                return ~i11;
            }
            return ~i11;
        }

        public SimpleAffix(String str) {
            this.iText = str;
        }
    }

    private void appendField(int i11) {
        appendField(i11, this.iMinPrintedDigits);
    }

    public PeriodFormatterBuilder append(PeriodFormatter periodFormatter) throws IllegalStateException {
        if (periodFormatter == null) {
            throw new IllegalArgumentException("No formatter supplied");
        }
        clearPrefix();
        append0(periodFormatter.getPrinter(), periodFormatter.getParser());
        return this;
    }

    public PeriodFormatterBuilder appendDays() {
        appendField(3);
        return this;
    }

    public PeriodFormatterBuilder appendHours() {
        appendField(4);
        return this;
    }

    public PeriodFormatterBuilder appendMillis() {
        appendField(7);
        return this;
    }

    public PeriodFormatterBuilder appendMillis3Digit() {
        appendField(7, 3);
        return this;
    }

    public PeriodFormatterBuilder appendMinutes() {
        appendField(5);
        return this;
    }

    public PeriodFormatterBuilder appendMonths() {
        appendField(1);
        return this;
    }

    public PeriodFormatterBuilder appendPrefix(String str) {
        if (str != null) {
            return appendPrefix(new SimpleAffix(str));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendSeconds() {
        appendField(6);
        return this;
    }

    public PeriodFormatterBuilder appendSeparator(String str) {
        return appendSeparator(str, str, null, true, true);
    }

    public PeriodFormatterBuilder appendSeparatorIfFieldsAfter(String str) {
        return appendSeparator(str, str, null, false, true);
    }

    public PeriodFormatterBuilder appendSeparatorIfFieldsBefore(String str) {
        return appendSeparator(str, str, null, true, false);
    }

    public PeriodFormatterBuilder appendSuffix(String str) {
        if (str != null) {
            return appendSuffix(new SimpleAffix(str));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendWeeks() {
        appendField(2);
        return this;
    }

    public PeriodFormatterBuilder appendYears() {
        appendField(0);
        return this;
    }

    public void clear() {
        this.iMinPrintedDigits = 1;
        this.iPrintZeroSetting = 2;
        this.iMaxParsedDigits = 10;
        this.iRejectSignedValues = false;
        this.iPrefix = null;
        List<Object> list = this.iElementPairs;
        if (list == null) {
            this.iElementPairs = new ArrayList();
        } else {
            list.clear();
        }
        this.iNotPrinter = false;
        this.iNotParser = false;
        this.iFieldFormatters = new FieldFormatter[10];
    }

    public PeriodFormatterBuilder printZeroAlways() {
        this.iPrintZeroSetting = 4;
        return this;
    }

    public PeriodFormatterBuilder printZeroIfSupported() {
        this.iPrintZeroSetting = 3;
        return this;
    }

    public PeriodFormatterBuilder printZeroNever() {
        this.iPrintZeroSetting = 5;
        return this;
    }

    public PeriodFormatterBuilder printZeroRarelyFirst() {
        this.iPrintZeroSetting = 1;
        return this;
    }

    public PeriodFormatterBuilder printZeroRarelyLast() {
        this.iPrintZeroSetting = 2;
        return this;
    }

    public PeriodFormatter toFormatter() {
        PeriodFormatter formatter = toFormatter(this.iElementPairs, this.iNotPrinter, this.iNotParser);
        for (FieldFormatter fieldFormatter : this.iFieldFormatters) {
            if (fieldFormatter != null) {
                fieldFormatter.finish(this.iFieldFormatters);
            }
        }
        this.iFieldFormatters = (FieldFormatter[]) this.iFieldFormatters.clone();
        return formatter;
    }

    private PeriodFormatterBuilder append0(PeriodPrinter periodPrinter, PeriodParser periodParser) {
        this.iElementPairs.add(periodPrinter);
        this.iElementPairs.add(periodParser);
        this.iNotPrinter = (periodPrinter == null) | this.iNotPrinter;
        this.iNotParser |= periodParser == null;
        return this;
    }

    private void appendField(int i11, int i12) {
        FieldFormatter fieldFormatter = new FieldFormatter(i12, this.iPrintZeroSetting, this.iMaxParsedDigits, this.iRejectSignedValues, i11, this.iFieldFormatters, this.iPrefix, null);
        append0(fieldFormatter, fieldFormatter);
        this.iFieldFormatters[i11] = fieldFormatter;
        this.iPrefix = null;
    }

    private void clearPrefix() throws IllegalStateException {
        if (this.iPrefix != null) {
            throw new IllegalStateException("Prefix not followed by field");
        }
        this.iPrefix = null;
    }

    public PeriodFormatterBuilder appendLiteral(String str) throws IllegalStateException {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        clearPrefix();
        Literal literal = new Literal(str);
        append0(literal, literal);
        return this;
    }

    public PeriodFormatterBuilder appendSecondsWithMillis() {
        appendField(8);
        return this;
    }

    public PeriodFormatterBuilder appendSecondsWithOptionalMillis() {
        appendField(9);
        return this;
    }

    public PeriodFormatterBuilder appendSeparator(String str, String str2) {
        return appendSeparator(str, str2, null, true, true);
    }

    public PeriodFormatterBuilder maximumParsedDigits(int i11) {
        this.iMaxParsedDigits = i11;
        return this;
    }

    public PeriodFormatterBuilder minimumPrintedDigits(int i11) {
        this.iMinPrintedDigits = i11;
        return this;
    }

    public PeriodFormatterBuilder rejectSignedValues(boolean z11) {
        this.iRejectSignedValues = z11;
        return this;
    }

    public PeriodParser toParser() {
        if (this.iNotParser) {
            return null;
        }
        return toFormatter().getParser();
    }

    public PeriodPrinter toPrinter() {
        if (this.iNotPrinter) {
            return null;
        }
        return toFormatter().getPrinter();
    }

    public PeriodFormatterBuilder() {
        clear();
    }

    private static Object[] createComposite(List<Object> list) {
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                Composite composite = new Composite(list);
                return new Object[]{composite, composite};
            }
            return new Object[]{list.get(0), list.get(1)};
        }
        Literal literal = Literal.EMPTY;
        return new Object[]{literal, literal};
    }

    public PeriodFormatterBuilder appendPrefix(String str, String str2) {
        if (str != null && str2 != null) {
            return appendPrefix(new PluralAffix(str, str2));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendSeparator(String str, String str2, String[] strArr) {
        return appendSeparator(str, str2, strArr, true, true);
    }

    public PeriodFormatterBuilder appendSuffix(String str, String str2) {
        if (str != null && str2 != null) {
            return appendSuffix(new PluralAffix(str, str2));
        }
        throw new IllegalArgumentException();
    }

    private PeriodFormatterBuilder appendSeparator(String str, String str2, String[] strArr, boolean z11, boolean z12) throws IllegalStateException {
        Separator separator;
        if (str != null && str2 != null) {
            clearPrefix();
            List<Object> listSubList = this.iElementPairs;
            if (listSubList.size() == 0) {
                if (z12 && !z11) {
                    Literal literal = Literal.EMPTY;
                    Separator separator2 = new Separator(str, str2, strArr, literal, literal, z11, z12);
                    append0(separator2, separator2);
                }
                return this;
            }
            int size = listSubList.size();
            while (true) {
                int i11 = size - 1;
                if (i11 < 0) {
                    separator = null;
                    break;
                }
                if (listSubList.get(i11) instanceof Separator) {
                    separator = (Separator) listSubList.get(i11);
                    listSubList = listSubList.subList(size, listSubList.size());
                    break;
                }
                size -= 2;
            }
            if (separator != null && listSubList.size() == 0) {
                throw new IllegalStateException("Cannot have two adjacent separators");
            }
            Object[] objArrCreateComposite = createComposite(listSubList);
            listSubList.clear();
            Separator separator3 = new Separator(str, str2, strArr, (PeriodPrinter) objArrCreateComposite[0], (PeriodParser) objArrCreateComposite[1], z11, z12);
            listSubList.add(separator3);
            listSubList.add(separator3);
            return this;
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder append(PeriodPrinter periodPrinter, PeriodParser periodParser) throws IllegalStateException {
        if (periodPrinter == null && periodParser == null) {
            throw new IllegalArgumentException("No printer or parser supplied");
        }
        clearPrefix();
        append0(periodPrinter, periodParser);
        return this;
    }

    private static PeriodFormatter toFormatter(List<Object> list, boolean z11, boolean z12) {
        if (z11 && z12) {
            throw new IllegalStateException("Builder has created neither a printer nor a parser");
        }
        int size = list.size();
        if (size >= 2 && (list.get(0) instanceof Separator)) {
            Separator separator = (Separator) list.get(0);
            if (separator.iAfterParser == null && separator.iAfterPrinter == null) {
                PeriodFormatter formatter = toFormatter(list.subList(2, size), z11, z12);
                Separator separatorFinish = separator.finish(formatter.getPrinter(), formatter.getParser());
                return new PeriodFormatter(separatorFinish, separatorFinish);
            }
        }
        Object[] objArrCreateComposite = createComposite(list);
        if (z11) {
            return new PeriodFormatter(null, (PeriodParser) objArrCreateComposite[1]);
        }
        if (z12) {
            return new PeriodFormatter((PeriodPrinter) objArrCreateComposite[0], null);
        }
        return new PeriodFormatter((PeriodPrinter) objArrCreateComposite[0], (PeriodParser) objArrCreateComposite[1]);
    }

    public PeriodFormatterBuilder appendPrefix(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length >= 1 && strArr.length == strArr2.length) {
            return appendPrefix(new RegExAffix(strArr, strArr2));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendSuffix(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length >= 1 && strArr.length == strArr2.length) {
            return appendSuffix(new RegExAffix(strArr, strArr2));
        }
        throw new IllegalArgumentException();
    }

    private PeriodFormatterBuilder appendPrefix(PeriodFieldAffix periodFieldAffix) {
        if (periodFieldAffix != null) {
            PeriodFieldAffix periodFieldAffix2 = this.iPrefix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix = new CompositeAffix(periodFieldAffix2, periodFieldAffix);
            }
            this.iPrefix = periodFieldAffix;
            return this;
        }
        throw new IllegalArgumentException();
    }

    private PeriodFormatterBuilder appendSuffix(PeriodFieldAffix periodFieldAffix) throws IllegalStateException {
        Object obj;
        Object obj2;
        if (this.iElementPairs.size() > 0) {
            obj = this.iElementPairs.get(r0.size() - 2);
            obj2 = this.iElementPairs.get(r1.size() - 1);
        } else {
            obj = null;
            obj2 = null;
        }
        if (obj != null && obj2 != null && obj == obj2 && (obj instanceof FieldFormatter)) {
            clearPrefix();
            FieldFormatter fieldFormatter = new FieldFormatter((FieldFormatter) obj, periodFieldAffix);
            this.iElementPairs.set(r4.size() - 2, fieldFormatter);
            this.iElementPairs.set(r4.size() - 1, fieldFormatter);
            this.iFieldFormatters[fieldFormatter.getFieldType()] = fieldFormatter;
            return this;
        }
        throw new IllegalStateException("No field to apply suffix to");
    }
}
