package org.joda.time.format;

import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.connection.RealConnection;
import org.easydarwin.util.C38398C;
import org.joda.time.Chronology;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeUtils;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;
import org.joda.time.ReadablePartial;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.PreciseDateTimeField;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DateTimeFormatterBuilder {
    private ArrayList<Object> iElementPairs = new ArrayList<>();
    private Object iFormatter;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CharacterLiteral implements InternalPrinter, InternalParser {
        private final char iValue;

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return 1;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return 1;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }

        public CharacterLiteral(char c11) {
            this.iValue = c11;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            char upperCase;
            char upperCase2;
            if (i11 >= charSequence.length()) {
                return ~i11;
            }
            char cCharAt = charSequence.charAt(i11);
            char c11 = this.iValue;
            if (cCharAt != c11 && (upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(c11)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return ~i11;
            }
            return i11 + 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Composite implements InternalPrinter, InternalParser {
        private final int iParsedLengthEstimate;
        private final InternalParser[] iParsers;
        private final int iPrintedLengthEstimate;
        private final InternalPrinter[] iPrinters;

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            InternalPrinter[] internalPrinterArr = this.iPrinters;
            if (internalPrinterArr == null) {
                throw new UnsupportedOperationException();
            }
            Locale locale2 = locale == null ? Locale.getDefault() : locale;
            for (InternalPrinter internalPrinter : internalPrinterArr) {
                internalPrinter.printTo(appendable, j11, chronology, i11, dateTimeZone, locale2);
            }
        }

        private void addArrayToList(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iParsedLengthEstimate;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iPrintedLengthEstimate;
        }

        public boolean isParser() {
            return this.iParsers != null;
        }

        public boolean isPrinter() {
            return this.iPrinters != null;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            InternalParser[] internalParserArr = this.iParsers;
            if (internalParserArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = internalParserArr.length;
            for (int i12 = 0; i12 < length && i11 >= 0; i12++) {
                i11 = internalParserArr[i12].parseInto(dateTimeParserBucket, charSequence, i11);
            }
            return i11;
        }

        public Composite(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            decompose(list, arrayList, arrayList2);
            if (!arrayList.contains(null) && !arrayList.isEmpty()) {
                int size = arrayList.size();
                this.iPrinters = new InternalPrinter[size];
                int iEstimatePrintedLength = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    InternalPrinter internalPrinter = (InternalPrinter) arrayList.get(i11);
                    iEstimatePrintedLength += internalPrinter.estimatePrintedLength();
                    this.iPrinters[i11] = internalPrinter;
                }
                this.iPrintedLengthEstimate = iEstimatePrintedLength;
            } else {
                this.iPrinters = null;
                this.iPrintedLengthEstimate = 0;
            }
            if (!arrayList2.contains(null) && !arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                this.iParsers = new InternalParser[size2];
                int iEstimateParsedLength = 0;
                for (int i12 = 0; i12 < size2; i12++) {
                    InternalParser internalParser = (InternalParser) arrayList2.get(i12);
                    iEstimateParsedLength += internalParser.estimateParsedLength();
                    this.iParsers[i12] = internalParser;
                }
                this.iParsedLengthEstimate = iEstimateParsedLength;
                return;
            }
            this.iParsers = null;
            this.iParsedLengthEstimate = 0;
        }

        private void decompose(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11 += 2) {
                Object obj = list.get(i11);
                if (obj instanceof Composite) {
                    addArrayToList(list2, ((Composite) obj).iPrinters);
                } else {
                    list2.add(obj);
                }
                Object obj2 = list.get(i11 + 1);
                if (obj2 instanceof Composite) {
                    addArrayToList(list3, ((Composite) obj2).iParsers);
                } else {
                    list3.add(obj2);
                }
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            InternalPrinter[] internalPrinterArr = this.iPrinters;
            if (internalPrinterArr != null) {
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                for (InternalPrinter internalPrinter : internalPrinterArr) {
                    internalPrinter.printTo(appendable, readablePartial, locale);
                }
                return;
            }
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Fraction implements InternalPrinter, InternalParser {
        private final DateTimeFieldType iFieldType;
        protected int iMaxDigits;
        protected int iMinDigits;

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            printTo(appendable, j11, chronology);
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iMaxDigits;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iMaxDigits;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            DateTimeField field = this.iFieldType.getField(dateTimeParserBucket.getChronology());
            int iMin = Math.min(this.iMaxDigits, charSequence.length() - i11);
            long unitMillis = field.getDurationField().getUnitMillis() * 10;
            long j11 = 0;
            int i12 = 0;
            while (i12 < iMin) {
                char cCharAt = charSequence.charAt(i11 + i12);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i12++;
                unitMillis /= 10;
                j11 += (cCharAt - '0') * unitMillis;
            }
            long j12 = j11 / 10;
            if (i12 == 0) {
                return ~i11;
            }
            if (j12 > 2147483647L) {
                return ~i11;
            }
            dateTimeParserBucket.saveField(new PreciseDateTimeField(DateTimeFieldType.millisOfSecond(), MillisDurationField.INSTANCE, field.getDurationField()), (int) j12);
            return i11 + i12;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            printTo(appendable, readablePartial.getChronology().set(readablePartial, 0L), readablePartial.getChronology());
        }

        public Fraction(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
            this.iFieldType = dateTimeFieldType;
            i12 = i12 > 18 ? 18 : i12;
            this.iMinDigits = i11;
            this.iMaxDigits = i12;
        }

        private long[] getFractionData(long j11, DateTimeField dateTimeField) {
            long j12;
            long unitMillis = dateTimeField.getDurationField().getUnitMillis();
            int i11 = this.iMaxDigits;
            while (true) {
                switch (i11) {
                    case 1:
                        j12 = 10;
                        break;
                    case 2:
                        j12 = 100;
                        break;
                    case 3:
                        j12 = 1000;
                        break;
                    case 4:
                        j12 = 10000;
                        break;
                    case 5:
                        j12 = 100000;
                        break;
                    case 6:
                        j12 = 1000000;
                        break;
                    case 7:
                        j12 = 10000000;
                        break;
                    case 8:
                        j12 = 100000000;
                        break;
                    case 9:
                        j12 = C38398C.NANOS_PER_SECOND;
                        break;
                    case 10:
                        j12 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
                        break;
                    case 11:
                        j12 = 100000000000L;
                        break;
                    case 12:
                        j12 = 1000000000000L;
                        break;
                    case 13:
                        j12 = 10000000000000L;
                        break;
                    case 14:
                        j12 = 100000000000000L;
                        break;
                    case 15:
                        j12 = 1000000000000000L;
                        break;
                    case 16:
                        j12 = 10000000000000000L;
                        break;
                    case 17:
                        j12 = 100000000000000000L;
                        break;
                    case 18:
                        j12 = 1000000000000000000L;
                        break;
                    default:
                        j12 = 1;
                        break;
                }
                if ((unitMillis * j12) / j12 == unitMillis) {
                    return new long[]{(j11 * j12) / unitMillis, i11};
                }
                i11--;
            }
        }

        public void printTo(Appendable appendable, long j11, Chronology chronology) throws IOException {
            String string;
            DateTimeField field = this.iFieldType.getField(chronology);
            int i11 = this.iMinDigits;
            try {
                long jRemainder = field.remainder(j11);
                if (jRemainder != 0) {
                    long[] fractionData = getFractionData(jRemainder, field);
                    long j12 = fractionData[0];
                    int i12 = (int) fractionData[1];
                    if ((2147483647L & j12) == j12) {
                        string = Integer.toString((int) j12);
                    } else {
                        string = Long.toString(j12);
                    }
                    int length = string.length();
                    while (length < i12) {
                        appendable.append('0');
                        i11--;
                        i12--;
                    }
                    if (i11 < i12) {
                        while (i11 < i12 && length > 1 && string.charAt(length - 1) == '0') {
                            i12--;
                            length--;
                        }
                        if (length < string.length()) {
                            for (int i13 = 0; i13 < length; i13++) {
                                appendable.append(string.charAt(i13));
                            }
                            return;
                        }
                    }
                    appendable.append(string);
                    return;
                }
                while (true) {
                    i11--;
                    if (i11 < 0) {
                        return;
                    } else {
                        appendable.append('0');
                    }
                }
            } catch (RuntimeException unused) {
                DateTimeFormatterBuilder.appendUnknownString(appendable, i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MatchingParser implements InternalParser {
        private final int iParsedLengthEstimate;
        private final InternalParser[] iParsers;

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iParsedLengthEstimate;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        
            if (r6 > r12) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
        
            if (r6 != r12) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
        
            if (r3 == false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
        
            return ~r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
        
            if (r4 == null) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
        
            r10.restoreState(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x004f, code lost:
        
            return r6;
         */
        @Override // org.joda.time.format.InternalParser
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            int into;
            int i12;
            int i13;
            InternalParser[] internalParserArr = this.iParsers;
            int length = internalParserArr.length;
            Object objSaveState = dateTimeParserBucket.saveState();
            boolean z11 = false;
            Object objSaveState2 = null;
            int i14 = i11;
            int i15 = i14;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                InternalParser internalParser = internalParserArr[i16];
                if (internalParser != null) {
                    into = internalParser.parseInto(dateTimeParserBucket, charSequence, i11);
                    if (into >= i11) {
                        if (into <= i14) {
                            continue;
                        } else {
                            if (into >= charSequence.length() || (i13 = i16 + 1) >= length || internalParserArr[i13] == null) {
                                break;
                            }
                            objSaveState2 = dateTimeParserBucket.saveState();
                            i14 = into;
                        }
                    } else if (into < 0 && (i12 = ~into) > i15) {
                        i15 = i12;
                    }
                    dateTimeParserBucket.restoreState(objSaveState);
                    i16++;
                } else {
                    if (i14 <= i11) {
                        return i11;
                    }
                    z11 = true;
                }
            }
            return into;
        }

        public MatchingParser(InternalParser[] internalParserArr) {
            int iEstimateParsedLength;
            this.iParsers = internalParserArr;
            int length = internalParserArr.length;
            int i11 = 0;
            while (true) {
                length--;
                if (length >= 0) {
                    InternalParser internalParser = internalParserArr[length];
                    if (internalParser != null && (iEstimateParsedLength = internalParser.estimateParsedLength()) > i11) {
                        i11 = iEstimateParsedLength;
                    }
                } else {
                    this.iParsedLengthEstimate = i11;
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class NumberFormatter implements InternalPrinter, InternalParser {
        protected final DateTimeFieldType iFieldType;
        protected final int iMaxParsedDigits;
        protected final boolean iSigned;

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iMaxParsedDigits;
        }

        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) throws NumberFormatException {
            int i12;
            int i13;
            char cCharAt;
            int iMin = Math.min(this.iMaxParsedDigits, charSequence.length() - i11);
            int i14 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (i14 < iMin) {
                int i15 = i11 + i14;
                char cCharAt2 = charSequence.charAt(i15);
                if (i14 == 0 && ((cCharAt2 == '-' || cCharAt2 == '+') && this.iSigned)) {
                    boolean z13 = cCharAt2 == '-';
                    boolean z14 = cCharAt2 == '+';
                    int i16 = i14 + 1;
                    if (i16 >= iMin || (cCharAt = charSequence.charAt(i15 + 1)) < '0' || cCharAt > '9') {
                        boolean z15 = z13;
                        z12 = z14;
                        z11 = z15;
                        break;
                    }
                    iMin = Math.min(iMin + 1, charSequence.length() - i11);
                    boolean z16 = z13;
                    z12 = z14;
                    z11 = z16;
                    i14 = i16;
                } else {
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    i14++;
                }
            }
            if (i14 == 0) {
                return ~i11;
            }
            if (i14 < 9) {
                int i17 = (z11 || z12) ? i11 + 1 : i11;
                int i18 = i17 + 1;
                try {
                    int iCharAt = charSequence.charAt(i17) - '0';
                    i12 = i11 + i14;
                    while (i18 < i12) {
                        int i19 = (iCharAt << 3) + (iCharAt << 1);
                        int i21 = i18 + 1;
                        int iCharAt2 = (i19 + charSequence.charAt(i18)) - 48;
                        i18 = i21;
                        iCharAt = iCharAt2;
                    }
                    i13 = z11 ? -iCharAt : iCharAt;
                } catch (StringIndexOutOfBoundsException unused) {
                    return ~i11;
                }
            } else if (z12) {
                i12 = i11 + i14;
                i13 = Integer.parseInt(charSequence.subSequence(i11 + 1, i12).toString());
            } else {
                int i22 = i11 + i14;
                i13 = Integer.parseInt(charSequence.subSequence(i11, i22).toString());
                i12 = i22;
            }
            dateTimeParserBucket.saveField(this.iFieldType, i13);
            return i12;
        }

        public NumberFormatter(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            this.iFieldType = dateTimeFieldType;
            this.iMaxParsedDigits = i11;
            this.iSigned = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PaddedNumber extends NumberFormatter {
        protected final int iMinPrintedDigits;

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                FormatUtils.appendPaddedInteger(appendable, this.iFieldType.getField(chronology).get(j11), this.iMinPrintedDigits);
            } catch (RuntimeException unused) {
                DateTimeFormatterBuilder.appendUnknownString(appendable, this.iMinPrintedDigits);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iMaxParsedDigits;
        }

        public PaddedNumber(DateTimeFieldType dateTimeFieldType, int i11, boolean z11, int i12) {
            super(dateTimeFieldType, i11, z11);
            this.iMinPrintedDigits = i12;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            if (readablePartial.isSupported(this.iFieldType)) {
                try {
                    FormatUtils.appendPaddedInteger(appendable, readablePartial.get(this.iFieldType), this.iMinPrintedDigits);
                    return;
                } catch (RuntimeException unused) {
                    DateTimeFormatterBuilder.appendUnknownString(appendable, this.iMinPrintedDigits);
                    return;
                }
            }
            DateTimeFormatterBuilder.appendUnknownString(appendable, this.iMinPrintedDigits);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class StringLiteral implements InternalPrinter, InternalParser {
        private final String iValue;

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iValue.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iValue.length();
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            return DateTimeFormatterBuilder.csStartsWithIgnoreCase(charSequence, i11, this.iValue) ? i11 + this.iValue.length() : ~i11;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }

        public StringLiteral(String str) {
            this.iValue = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TextField implements InternalPrinter, InternalParser {
        private static Map<Locale, Map<DateTimeFieldType, Object[]>> cParseCache = new ConcurrentHashMap();
        private final DateTimeFieldType iFieldType;
        private final boolean iShort;

        private String print(long j11, Chronology chronology, Locale locale) {
            DateTimeField field = this.iFieldType.getField(chronology);
            return this.iShort ? field.getAsShortText(j11, locale) : field.getAsText(j11, locale);
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                appendable.append(print(j11, chronology, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iShort ? 6 : 20;
        }

        public TextField(DateTimeFieldType dateTimeFieldType, boolean z11) {
            this.iFieldType = dateTimeFieldType;
            this.iShort = z11;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            int iIntValue;
            Map concurrentHashMap;
            Locale locale = dateTimeParserBucket.getLocale();
            Map<DateTimeFieldType, Object[]> concurrentHashMap2 = cParseCache.get(locale);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap<>();
                cParseCache.put(locale, concurrentHashMap2);
            }
            Object[] objArr = concurrentHashMap2.get(this.iFieldType);
            if (objArr == null) {
                concurrentHashMap = new ConcurrentHashMap(32);
                MutableDateTime.Property property = new MutableDateTime(0L, DateTimeZone.UTC).property(this.iFieldType);
                int minimumValueOverall = property.getMinimumValueOverall();
                int maximumValueOverall = property.getMaximumValueOverall();
                if (maximumValueOverall - minimumValueOverall > 32) {
                    return ~i11;
                }
                iIntValue = property.getMaximumTextLength(locale);
                while (minimumValueOverall <= maximumValueOverall) {
                    property.set(minimumValueOverall);
                    String asShortText = property.getAsShortText(locale);
                    Boolean bool = Boolean.TRUE;
                    concurrentHashMap.put(asShortText, bool);
                    concurrentHashMap.put(property.getAsShortText(locale).toLowerCase(locale), bool);
                    concurrentHashMap.put(property.getAsShortText(locale).toUpperCase(locale), bool);
                    concurrentHashMap.put(property.getAsText(locale), bool);
                    concurrentHashMap.put(property.getAsText(locale).toLowerCase(locale), bool);
                    concurrentHashMap.put(property.getAsText(locale).toUpperCase(locale), bool);
                    minimumValueOverall++;
                }
                if (SocializeProtocolConstants.PROTOCOL_KEY_EN.equals(locale.getLanguage()) && this.iFieldType == DateTimeFieldType.era()) {
                    Boolean bool2 = Boolean.TRUE;
                    concurrentHashMap.put("BCE", bool2);
                    concurrentHashMap.put("bce", bool2);
                    concurrentHashMap.put("CE", bool2);
                    concurrentHashMap.put("ce", bool2);
                    iIntValue = 3;
                }
                concurrentHashMap2.put(this.iFieldType, new Object[]{concurrentHashMap, Integer.valueOf(iIntValue)});
            } else {
                Map map = (Map) objArr[0];
                iIntValue = ((Integer) objArr[1]).intValue();
                concurrentHashMap = map;
            }
            for (int iMin = Math.min(charSequence.length(), iIntValue + i11); iMin > i11; iMin--) {
                String string = charSequence.subSequence(i11, iMin).toString();
                if (concurrentHashMap.containsKey(string)) {
                    dateTimeParserBucket.saveField(this.iFieldType, string, locale);
                    return iMin;
                }
            }
            return ~i11;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            try {
                appendable.append(print(readablePartial, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        private String print(ReadablePartial readablePartial, Locale locale) {
            if (readablePartial.isSupported(this.iFieldType)) {
                DateTimeField field = this.iFieldType.getField(readablePartial.getChronology());
                if (this.iShort) {
                    return field.getAsShortText(readablePartial, locale);
                }
                return field.getAsText(readablePartial, locale);
            }
            return "�";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TimeZoneId implements InternalPrinter, InternalParser {
        INSTANCE;

        private static final List<String> ALL_IDS;
        private static final List<String> BASE_GROUPED_IDS = new ArrayList();
        private static final Map<String, List<String>> GROUPED_IDS;
        static final int MAX_LENGTH;
        static final int MAX_PREFIX_LENGTH;

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
        }

        static {
            ArrayList<String> arrayList = new ArrayList(DateTimeZone.getAvailableIDs());
            ALL_IDS = arrayList;
            Collections.sort(arrayList);
            GROUPED_IDS = new HashMap();
            int iMax = 0;
            int iMax2 = 0;
            for (String str : arrayList) {
                int iIndexOf = str.indexOf(47);
                if (iIndexOf >= 0) {
                    iIndexOf = iIndexOf < str.length() ? iIndexOf + 1 : iIndexOf;
                    iMax2 = Math.max(iMax2, iIndexOf);
                    String strSubstring = str.substring(0, iIndexOf + 1);
                    String strSubstring2 = str.substring(iIndexOf);
                    Map<String, List<String>> map = GROUPED_IDS;
                    if (!map.containsKey(strSubstring)) {
                        map.put(strSubstring, new ArrayList());
                    }
                    map.get(strSubstring).add(strSubstring2);
                } else {
                    BASE_GROUPED_IDS.add(str);
                }
                iMax = Math.max(iMax, str.length());
            }
            MAX_LENGTH = iMax;
            MAX_PREFIX_LENGTH = iMax2;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            String string;
            int length;
            List<String> list = BASE_GROUPED_IDS;
            int length2 = charSequence.length();
            int iMin = Math.min(length2, MAX_PREFIX_LENGTH + i11);
            int i12 = i11;
            while (true) {
                if (i12 >= iMin) {
                    string = "";
                    length = i11;
                    break;
                }
                if (charSequence.charAt(i12) == '/') {
                    int i13 = i12 + 1;
                    string = charSequence.subSequence(i11, i13).toString();
                    length = string.length() + i11;
                    list = GROUPED_IDS.get(i12 < length2 - 1 ? string + charSequence.charAt(i13) : string);
                    if (list == null) {
                        return ~i11;
                    }
                } else {
                    i12++;
                }
            }
            String str = null;
            for (int i14 = 0; i14 < list.size(); i14++) {
                String str2 = list.get(i14);
                if (DateTimeFormatterBuilder.csStartsWith(charSequence, length, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i11;
            }
            dateTimeParserBucket.setZone(DateTimeZone.forID(string + str));
            return length + str.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(dateTimeZone != null ? dateTimeZone.getID() : "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TimeZoneName implements InternalPrinter, InternalParser {
        static final int LONG_NAME = 0;
        static final int SHORT_NAME = 1;
        private final Map<String, DateTimeZone> iParseLookup;
        private final int iType;

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
        }

        private String print(long j11, DateTimeZone dateTimeZone, Locale locale) {
            if (dateTimeZone == null) {
                return "";
            }
            int i11 = this.iType;
            return i11 != 0 ? i11 != 1 ? "" : dateTimeZone.getShortName(j11, locale) : dateTimeZone.getName(j11, locale);
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iType == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iType == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            Map<String, DateTimeZone> defaultTimeZoneNames = this.iParseLookup;
            if (defaultTimeZoneNames == null) {
                defaultTimeZoneNames = DateTimeUtils.getDefaultTimeZoneNames();
            }
            String str = null;
            for (String str2 : defaultTimeZoneNames.keySet()) {
                if (DateTimeFormatterBuilder.csStartsWith(charSequence, i11, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i11;
            }
            dateTimeParserBucket.setZone(defaultTimeZoneNames.get(str));
            return i11 + str.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(print(j11 - i11, dateTimeZone, locale));
        }

        public TimeZoneName(int i11, Map<String, DateTimeZone> map) {
            this.iType = i11;
            this.iParseLookup = map;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TimeZoneOffset implements InternalPrinter, InternalParser {
        private final int iMaxFields;
        private final int iMinFields;
        private final boolean iShowSeparators;
        private final String iZeroOffsetParseText;
        private final String iZeroOffsetPrintText;

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) {
            boolean z11;
            char cCharAt;
            boolean z12 = false;
            int length = charSequence.length() - i11;
            String str = this.iZeroOffsetParseText;
            if (str != null) {
                if (str.length() == 0) {
                    if (length <= 0 || ((cCharAt = charSequence.charAt(i11)) != '-' && cCharAt != '+')) {
                        dateTimeParserBucket.setOffset((Integer) 0);
                        return i11;
                    }
                } else if (DateTimeFormatterBuilder.csStartsWithIgnoreCase(charSequence, i11, this.iZeroOffsetParseText)) {
                    dateTimeParserBucket.setOffset((Integer) 0);
                    return i11 + this.iZeroOffsetParseText.length();
                }
            }
            if (length <= 1) {
                return ~i11;
            }
            char cCharAt2 = charSequence.charAt(i11);
            if (cCharAt2 == '-') {
                z11 = true;
            } else {
                if (cCharAt2 != '+') {
                    return ~i11;
                }
                z11 = false;
            }
            int i12 = i11 + 1;
            if (digitCount(charSequence, i12, 2) < 2) {
                return ~i12;
            }
            int twoDigits = FormatUtils.parseTwoDigits(charSequence, i12);
            if (twoDigits > 23) {
                return ~i12;
            }
            int iCharAt = twoDigits * DateTimeConstants.MILLIS_PER_HOUR;
            int i13 = length - 3;
            int i14 = i11 + 3;
            if (i13 > 0) {
                char cCharAt3 = charSequence.charAt(i14);
                if (cCharAt3 == ':') {
                    i13 = length - 4;
                    i14 = i11 + 4;
                    z12 = true;
                } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                }
                int iDigitCount = digitCount(charSequence, i14, 2);
                if (iDigitCount != 0 || z12) {
                    if (iDigitCount < 2) {
                        return ~i14;
                    }
                    int twoDigits2 = FormatUtils.parseTwoDigits(charSequence, i14);
                    if (twoDigits2 > 59) {
                        return ~i14;
                    }
                    iCharAt += twoDigits2 * 60000;
                    int i15 = i13 - 2;
                    int i16 = i14 + 2;
                    if (i15 > 0) {
                        if (z12) {
                            if (charSequence.charAt(i16) == ':') {
                                i15 = i13 - 3;
                                i14 += 3;
                            }
                            i14 = i16;
                        } else {
                            i14 = i16;
                        }
                        int iDigitCount2 = digitCount(charSequence, i14, 2);
                        if (iDigitCount2 != 0 || z12) {
                            if (iDigitCount2 < 2) {
                                return ~i14;
                            }
                            int twoDigits3 = FormatUtils.parseTwoDigits(charSequence, i14);
                            if (twoDigits3 > 59) {
                                return ~i14;
                            }
                            iCharAt += twoDigits3 * 1000;
                            int i17 = i14 + 2;
                            if (i15 - 2 > 0) {
                                if (z12) {
                                    if (charSequence.charAt(i17) == '.' || charSequence.charAt(i17) == ',') {
                                        i14 += 3;
                                    }
                                    i14 = i17;
                                } else {
                                    i14 = i17;
                                }
                                int iDigitCount3 = digitCount(charSequence, i14, 3);
                                if (iDigitCount3 != 0 || z12) {
                                    if (iDigitCount3 < 1) {
                                        return ~i14;
                                    }
                                    int i18 = i14 + 1;
                                    iCharAt += (charSequence.charAt(i14) - '0') * 100;
                                    if (iDigitCount3 > 1) {
                                        int i19 = i14 + 2;
                                        iCharAt += (charSequence.charAt(i18) - '0') * 10;
                                        if (iDigitCount3 > 2) {
                                            i14 += 3;
                                            iCharAt += charSequence.charAt(i19) - '0';
                                        } else {
                                            i14 = i19;
                                        }
                                    } else {
                                        i14 = i18;
                                    }
                                }
                            } else {
                                i14 = i17;
                            }
                        }
                    } else {
                        i14 = i16;
                    }
                }
            }
            if (z11) {
                iCharAt = -iCharAt;
            }
            dateTimeParserBucket.setOffset(Integer.valueOf(iCharAt));
            return i14;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            int i11 = this.iMinFields;
            int i12 = (i11 + 1) << 1;
            if (this.iShowSeparators) {
                i12 += i11 - 1;
            }
            String str = this.iZeroOffsetPrintText;
            return (str == null || str.length() <= i12) ? i12 : this.iZeroOffsetPrintText.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            String str;
            if (dateTimeZone == null) {
                return;
            }
            if (i11 == 0 && (str = this.iZeroOffsetPrintText) != null) {
                appendable.append(str);
                return;
            }
            if (i11 >= 0) {
                appendable.append('+');
            } else {
                appendable.append('-');
                i11 = -i11;
            }
            int i12 = i11 / DateTimeConstants.MILLIS_PER_HOUR;
            FormatUtils.appendPaddedInteger(appendable, i12, 2);
            if (this.iMaxFields == 1) {
                return;
            }
            int i13 = i11 - (i12 * DateTimeConstants.MILLIS_PER_HOUR);
            if (i13 != 0 || this.iMinFields > 1) {
                int i14 = i13 / 60000;
                if (this.iShowSeparators) {
                    appendable.append(':');
                }
                FormatUtils.appendPaddedInteger(appendable, i14, 2);
                if (this.iMaxFields == 2) {
                    return;
                }
                int i15 = i13 - (i14 * 60000);
                if (i15 != 0 || this.iMinFields > 2) {
                    int i16 = i15 / 1000;
                    if (this.iShowSeparators) {
                        appendable.append(':');
                    }
                    FormatUtils.appendPaddedInteger(appendable, i16, 2);
                    if (this.iMaxFields == 3) {
                        return;
                    }
                    int i17 = i15 - (i16 * 1000);
                    if (i17 != 0 || this.iMinFields > 3) {
                        if (this.iShowSeparators) {
                            appendable.append('.');
                        }
                        FormatUtils.appendPaddedInteger(appendable, i17, 3);
                    }
                }
            }
        }

        public TimeZoneOffset(String str, String str2, boolean z11, int i11, int i12) {
            this.iZeroOffsetPrintText = str;
            this.iZeroOffsetParseText = str2;
            this.iShowSeparators = z11;
            if (i11 > 0 && i12 >= i11) {
                if (i11 > 4) {
                    i11 = 4;
                    i12 = 4;
                }
                this.iMinFields = i11;
                this.iMaxFields = i12;
                return;
            }
            throw new IllegalArgumentException();
        }

        private int digitCount(CharSequence charSequence, int i11, int i12) {
            int i13 = 0;
            for (int iMin = Math.min(charSequence.length() - i11, i12); iMin > 0; iMin--) {
                char cCharAt = charSequence.charAt(i11 + i13);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i13++;
            }
            return i13;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return estimatePrintedLength();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TwoDigitYear implements InternalPrinter, InternalParser {
        private final boolean iLenientParse;
        private final int iPivot;
        private final DateTimeFieldType iType;

        private int getTwoDigitYear(long j11, Chronology chronology) {
            try {
                int i11 = this.iType.getField(chronology).get(j11);
                if (i11 < 0) {
                    i11 = -i11;
                }
                return i11 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return 2;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            int twoDigitYear = getTwoDigitYear(j11, chronology);
            if (twoDigitYear >= 0) {
                FormatUtils.appendPaddedInteger(appendable, twoDigitYear, 2);
            } else {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iLenientParse ? 4 : 2;
        }

        public TwoDigitYear(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            this.iType = dateTimeFieldType;
            this.iPivot = i11;
            this.iLenientParse = z11;
        }

        private int getTwoDigitYear(ReadablePartial readablePartial) {
            if (!readablePartial.isSupported(this.iType)) {
                return -1;
            }
            try {
                int i11 = readablePartial.get(this.iType);
                if (i11 < 0) {
                    i11 = -i11;
                }
                return i11 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) throws NumberFormatException {
            int i12;
            int i13;
            int i14;
            int i15;
            int length = charSequence.length() - i11;
            int i16 = 0;
            if (!this.iLenientParse) {
                if (Math.min(2, length) < 2) {
                    return ~i11;
                }
            } else {
                int i17 = 0;
                boolean z11 = false;
                boolean z12 = false;
                while (i17 < length) {
                    char cCharAt = charSequence.charAt(i11 + i17);
                    if (i17 == 0 && (cCharAt == '-' || cCharAt == '+')) {
                        if (cCharAt == '-') {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            i17++;
                        } else {
                            i11++;
                            length--;
                        }
                        z11 = true;
                    } else {
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                        i17++;
                    }
                }
                if (i17 == 0) {
                    return ~i11;
                }
                if (z11 || i17 != 2) {
                    if (i17 >= 9) {
                        i13 = i17 + i11;
                        i14 = Integer.parseInt(charSequence.subSequence(i11, i13).toString());
                    } else {
                        if (z12) {
                            i12 = i11 + 1;
                        } else {
                            i12 = i11;
                        }
                        int i18 = i12 + 1;
                        try {
                            int iCharAt = charSequence.charAt(i12) - '0';
                            i13 = i17 + i11;
                            while (i18 < i13) {
                                int iCharAt2 = (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i18)) - 48;
                                i18++;
                                iCharAt = iCharAt2;
                            }
                            if (z12) {
                                i14 = -iCharAt;
                            } else {
                                i14 = iCharAt;
                            }
                        } catch (StringIndexOutOfBoundsException unused) {
                            return ~i11;
                        }
                    }
                    dateTimeParserBucket.saveField(this.iType, i14);
                    return i13;
                }
            }
            char cCharAt2 = charSequence.charAt(i11);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                int i19 = cCharAt2 - '0';
                char cCharAt3 = charSequence.charAt(i11 + 1);
                if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                    int i21 = (((i19 << 3) + (i19 << 1)) + cCharAt3) - 48;
                    int iIntValue = this.iPivot;
                    if (dateTimeParserBucket.getPivotYear() != null) {
                        iIntValue = dateTimeParserBucket.getPivotYear().intValue();
                    }
                    int i22 = iIntValue - 50;
                    if (i22 >= 0) {
                        i15 = i22 % 100;
                    } else {
                        i15 = ((iIntValue - 49) % 100) + 99;
                    }
                    if (i21 < i15) {
                        i16 = 100;
                    }
                    dateTimeParserBucket.saveField(this.iType, i21 + ((i22 + i16) - i15));
                    return i11 + 2;
                }
                return ~i11;
            }
            return ~i11;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            int twoDigitYear = getTwoDigitYear(readablePartial);
            if (twoDigitYear < 0) {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            } else {
                FormatUtils.appendPaddedInteger(appendable, twoDigitYear, 2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UnpaddedNumber extends NumberFormatter {
        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                FormatUtils.appendUnpaddedInteger(appendable, this.iFieldType.getField(chronology).get(j11));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iMaxParsedDigits;
        }

        public UnpaddedNumber(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            super(dateTimeFieldType, i11, z11);
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            if (readablePartial.isSupported(this.iFieldType)) {
                try {
                    FormatUtils.appendUnpaddedInteger(appendable, readablePartial.get(this.iFieldType));
                    return;
                } catch (RuntimeException unused) {
                    appendable.append((char) 65533);
                    return;
                }
            }
            appendable.append((char) 65533);
        }
    }

    private DateTimeFormatterBuilder append0(Object obj) {
        this.iFormatter = null;
        this.iElementPairs.add(obj);
        this.iElementPairs.add(obj);
        return this;
    }

    public DateTimeFormatterBuilder append(DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter != null) {
            return append0(dateTimeFormatter.getPrinter0(), dateTimeFormatter.getParser0());
        }
        throw new IllegalArgumentException("No formatter supplied");
    }

    public DateTimeFormatterBuilder appendLiteral(char c11) {
        return append0(new CharacterLiteral(c11));
    }

    public DateTimeFormatterBuilder appendTimeZoneName() {
        return append0(new TimeZoneName(0, null), null);
    }

    public DateTimeFormatterBuilder appendTimeZoneOffset(String str, boolean z11, int i11, int i12) {
        return append0(new TimeZoneOffset(str, str, z11, i11, i12));
    }

    public DateTimeFormatterBuilder appendTimeZoneShortName() {
        return append0(new TimeZoneName(1, null), null);
    }

    public DateTimeFormatterBuilder appendTwoDigitWeekyear(int i11) {
        return appendTwoDigitWeekyear(i11, false);
    }

    public DateTimeFormatterBuilder appendTwoDigitYear(int i11) {
        return appendTwoDigitYear(i11, false);
    }

    public void clear() {
        this.iFormatter = null;
        this.iElementPairs.clear();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FixedNumber extends PaddedNumber {
        public FixedNumber(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            super(dateTimeFieldType, i11, z11, i11);
        }

        @Override // org.joda.time.format.DateTimeFormatterBuilder.NumberFormatter, org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i11) throws NumberFormatException {
            int i12;
            char cCharAt;
            int into = super.parseInto(dateTimeParserBucket, charSequence, i11);
            if (into >= 0 && into != (i12 = this.iMaxParsedDigits + i11)) {
                if (this.iSigned && ((cCharAt = charSequence.charAt(i11)) == '-' || cCharAt == '+')) {
                    i12++;
                }
                if (into > i12) {
                    return ~(i12 + 1);
                }
                if (into < i12) {
                    return ~into;
                }
                return into;
            }
            return into;
        }
    }

    public static void appendUnknownString(Appendable appendable, int i11) throws IOException {
        while (true) {
            i11--;
            if (i11 < 0) {
                return;
            } else {
                appendable.append((char) 65533);
            }
        }
    }

    private void checkParser(DateTimeParser dateTimeParser) {
        if (dateTimeParser == null) {
            throw new IllegalArgumentException("No parser supplied");
        }
    }

    private void checkPrinter(DateTimePrinter dateTimePrinter) {
        if (dateTimePrinter == null) {
            throw new IllegalArgumentException("No printer supplied");
        }
    }

    private Object getFormatter() {
        Object composite = this.iFormatter;
        if (composite == null) {
            if (this.iElementPairs.size() == 2) {
                Object obj = this.iElementPairs.get(0);
                Object obj2 = this.iElementPairs.get(1);
                if (obj == null) {
                    composite = obj2;
                } else if (obj == obj2 || obj2 == null) {
                    composite = obj;
                }
            }
            if (composite == null) {
                composite = new Composite(this.iElementPairs);
            }
            this.iFormatter = composite;
        }
        return composite;
    }

    private boolean isParser(Object obj) {
        if (!(obj instanceof InternalParser)) {
            return false;
        }
        if (obj instanceof Composite) {
            return ((Composite) obj).isParser();
        }
        return true;
    }

    private boolean isPrinter(Object obj) {
        if (!(obj instanceof InternalPrinter)) {
            return false;
        }
        if (obj instanceof Composite) {
            return ((Composite) obj).isPrinter();
        }
        return true;
    }

    public DateTimeFormatterBuilder appendDecimal(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i12 < i11) {
            i12 = i11;
        }
        if (i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        return i11 <= 1 ? append0(new UnpaddedNumber(dateTimeFieldType, i12, false)) : append0(new PaddedNumber(dateTimeFieldType, i12, false, i11));
    }

    public DateTimeFormatterBuilder appendFixedDecimal(DateTimeFieldType dateTimeFieldType, int i11) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i11 > 0) {
            return append0(new FixedNumber(dateTimeFieldType, i11, false));
        }
        throw new IllegalArgumentException("Illegal number of digits: " + i11);
    }

    public DateTimeFormatterBuilder appendFixedSignedDecimal(DateTimeFieldType dateTimeFieldType, int i11) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i11 > 0) {
            return append0(new FixedNumber(dateTimeFieldType, i11, true));
        }
        throw new IllegalArgumentException("Illegal number of digits: " + i11);
    }

    public DateTimeFormatterBuilder appendFraction(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i12 < i11) {
            i12 = i11;
        }
        if (i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        return append0(new Fraction(dateTimeFieldType, i11, i12));
    }

    public DateTimeFormatterBuilder appendLiteral(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        int length = str.length();
        return length != 0 ? length != 1 ? append0(new StringLiteral(str)) : append0(new CharacterLiteral(str.charAt(0))) : this;
    }

    public DateTimeFormatterBuilder appendShortText(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return append0(new TextField(dateTimeFieldType, true));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public DateTimeFormatterBuilder appendSignedDecimal(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i12 < i11) {
            i12 = i11;
        }
        if (i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        return i11 <= 1 ? append0(new UnpaddedNumber(dateTimeFieldType, i12, true)) : append0(new PaddedNumber(dateTimeFieldType, i12, true, i11));
    }

    public DateTimeFormatterBuilder appendText(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return append0(new TextField(dateTimeFieldType, false));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public DateTimeFormatterBuilder appendTimeZoneId() {
        TimeZoneId timeZoneId = TimeZoneId.INSTANCE;
        return append0(timeZoneId, timeZoneId);
    }

    public DateTimeFormatterBuilder appendTimeZoneName(Map<String, DateTimeZone> map) {
        TimeZoneName timeZoneName = new TimeZoneName(0, map);
        return append0(timeZoneName, timeZoneName);
    }

    public DateTimeFormatterBuilder appendTimeZoneOffset(String str, String str2, boolean z11, int i11, int i12) {
        return append0(new TimeZoneOffset(str, str2, z11, i11, i12));
    }

    public DateTimeFormatterBuilder appendTimeZoneShortName(Map<String, DateTimeZone> map) {
        TimeZoneName timeZoneName = new TimeZoneName(1, map);
        return append0(timeZoneName, timeZoneName);
    }

    public DateTimeFormatterBuilder appendTwoDigitWeekyear(int i11, boolean z11) {
        return append0(new TwoDigitYear(DateTimeFieldType.weekyear(), i11, z11));
    }

    public DateTimeFormatterBuilder appendTwoDigitYear(int i11, boolean z11) {
        return append0(new TwoDigitYear(DateTimeFieldType.year(), i11, z11));
    }

    public static boolean csStartsWith(CharSequence charSequence, int i11, String str) {
        int length = str.length();
        if (charSequence.length() - i11 < length) {
            return false;
        }
        for (int i12 = 0; i12 < length; i12++) {
            if (charSequence.charAt(i11 + i12) != str.charAt(i12)) {
                return false;
            }
        }
        return true;
    }

    public static boolean csStartsWithIgnoreCase(CharSequence charSequence, int i11, String str) {
        char upperCase;
        char upperCase2;
        int length = str.length();
        if (charSequence.length() - i11 < length) {
            return false;
        }
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = charSequence.charAt(i11 + i12);
            char cCharAt2 = str.charAt(i12);
            if (cCharAt != cCharAt2 && (upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    private boolean isFormatter(Object obj) {
        if (!isPrinter(obj) && !isParser(obj)) {
            return false;
        }
        return true;
    }

    public DateTimeFormatterBuilder append(DateTimePrinter dateTimePrinter) {
        checkPrinter(dateTimePrinter);
        return append0(DateTimePrinterInternalPrinter.m158121of(dateTimePrinter), null);
    }

    public DateTimeFormatterBuilder appendCenturyOfEra(int i11, int i12) {
        return appendSignedDecimal(DateTimeFieldType.centuryOfEra(), i11, i12);
    }

    public DateTimeFormatterBuilder appendClockhourOfDay(int i11) {
        return appendDecimal(DateTimeFieldType.clockhourOfDay(), i11, 2);
    }

    public DateTimeFormatterBuilder appendClockhourOfHalfday(int i11) {
        return appendDecimal(DateTimeFieldType.clockhourOfHalfday(), i11, 2);
    }

    public DateTimeFormatterBuilder appendDayOfMonth(int i11) {
        return appendDecimal(DateTimeFieldType.dayOfMonth(), i11, 2);
    }

    public DateTimeFormatterBuilder appendDayOfWeek(int i11) {
        return appendDecimal(DateTimeFieldType.dayOfWeek(), i11, 1);
    }

    public DateTimeFormatterBuilder appendDayOfWeekShortText() {
        return appendShortText(DateTimeFieldType.dayOfWeek());
    }

    public DateTimeFormatterBuilder appendDayOfWeekText() {
        return appendText(DateTimeFieldType.dayOfWeek());
    }

    public DateTimeFormatterBuilder appendDayOfYear(int i11) {
        return appendDecimal(DateTimeFieldType.dayOfYear(), i11, 3);
    }

    public DateTimeFormatterBuilder appendEraText() {
        return appendText(DateTimeFieldType.era());
    }

    public DateTimeFormatterBuilder appendFractionOfDay(int i11, int i12) {
        return appendFraction(DateTimeFieldType.dayOfYear(), i11, i12);
    }

    public DateTimeFormatterBuilder appendFractionOfHour(int i11, int i12) {
        return appendFraction(DateTimeFieldType.hourOfDay(), i11, i12);
    }

    public DateTimeFormatterBuilder appendFractionOfMinute(int i11, int i12) {
        return appendFraction(DateTimeFieldType.minuteOfDay(), i11, i12);
    }

    public DateTimeFormatterBuilder appendFractionOfSecond(int i11, int i12) {
        return appendFraction(DateTimeFieldType.secondOfDay(), i11, i12);
    }

    public DateTimeFormatterBuilder appendHalfdayOfDayText() {
        return appendText(DateTimeFieldType.halfdayOfDay());
    }

    public DateTimeFormatterBuilder appendHourOfDay(int i11) {
        return appendDecimal(DateTimeFieldType.hourOfDay(), i11, 2);
    }

    public DateTimeFormatterBuilder appendHourOfHalfday(int i11) {
        return appendDecimal(DateTimeFieldType.hourOfHalfday(), i11, 2);
    }

    public DateTimeFormatterBuilder appendMillisOfDay(int i11) {
        return appendDecimal(DateTimeFieldType.millisOfDay(), i11, 8);
    }

    public DateTimeFormatterBuilder appendMillisOfSecond(int i11) {
        return appendDecimal(DateTimeFieldType.millisOfSecond(), i11, 3);
    }

    public DateTimeFormatterBuilder appendMinuteOfDay(int i11) {
        return appendDecimal(DateTimeFieldType.minuteOfDay(), i11, 4);
    }

    public DateTimeFormatterBuilder appendMinuteOfHour(int i11) {
        return appendDecimal(DateTimeFieldType.minuteOfHour(), i11, 2);
    }

    public DateTimeFormatterBuilder appendMonthOfYear(int i11) {
        return appendDecimal(DateTimeFieldType.monthOfYear(), i11, 2);
    }

    public DateTimeFormatterBuilder appendMonthOfYearShortText() {
        return appendShortText(DateTimeFieldType.monthOfYear());
    }

    public DateTimeFormatterBuilder appendMonthOfYearText() {
        return appendText(DateTimeFieldType.monthOfYear());
    }

    public DateTimeFormatterBuilder appendOptional(DateTimeParser dateTimeParser) {
        checkParser(dateTimeParser);
        return append0(null, new MatchingParser(new InternalParser[]{DateTimeParserInternalParser.m158120of(dateTimeParser), null}));
    }

    public DateTimeFormatterBuilder appendPattern(String str) {
        DateTimeFormat.appendPatternTo(this, str);
        return this;
    }

    public DateTimeFormatterBuilder appendSecondOfDay(int i11) {
        return appendDecimal(DateTimeFieldType.secondOfDay(), i11, 5);
    }

    public DateTimeFormatterBuilder appendSecondOfMinute(int i11) {
        return appendDecimal(DateTimeFieldType.secondOfMinute(), i11, 2);
    }

    public DateTimeFormatterBuilder appendWeekOfWeekyear(int i11) {
        return appendDecimal(DateTimeFieldType.weekOfWeekyear(), i11, 2);
    }

    public DateTimeFormatterBuilder appendWeekyear(int i11, int i12) {
        return appendSignedDecimal(DateTimeFieldType.weekyear(), i11, i12);
    }

    public DateTimeFormatterBuilder appendYear(int i11, int i12) {
        return appendSignedDecimal(DateTimeFieldType.year(), i11, i12);
    }

    public DateTimeFormatterBuilder appendYearOfCentury(int i11, int i12) {
        return appendDecimal(DateTimeFieldType.yearOfCentury(), i11, i12);
    }

    public DateTimeFormatterBuilder appendYearOfEra(int i11, int i12) {
        return appendDecimal(DateTimeFieldType.yearOfEra(), i11, i12);
    }

    public boolean canBuildFormatter() {
        return isFormatter(getFormatter());
    }

    public boolean canBuildParser() {
        return isParser(getFormatter());
    }

    public boolean canBuildPrinter() {
        return isPrinter(getFormatter());
    }

    public DateTimeFormatter toFormatter() {
        InternalPrinter internalPrinter;
        Object formatter = getFormatter();
        InternalParser internalParser = null;
        if (isPrinter(formatter)) {
            internalPrinter = (InternalPrinter) formatter;
        } else {
            internalPrinter = null;
        }
        if (isParser(formatter)) {
            internalParser = (InternalParser) formatter;
        }
        if (internalPrinter == null && internalParser == null) {
            throw new UnsupportedOperationException("Both printing and parsing not supported");
        }
        return new DateTimeFormatter(internalPrinter, internalParser);
    }

    public DateTimeParser toParser() {
        Object formatter = getFormatter();
        if (isParser(formatter)) {
            return InternalParserDateTimeParser.m158122of((InternalParser) formatter);
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public DateTimePrinter toPrinter() {
        Object formatter = getFormatter();
        if (isPrinter(formatter)) {
            return InternalPrinterDateTimePrinter.m158123of((InternalPrinter) formatter);
        }
        throw new UnsupportedOperationException("Printing is not supported");
    }

    private DateTimeFormatterBuilder append0(InternalPrinter internalPrinter, InternalParser internalParser) {
        this.iFormatter = null;
        this.iElementPairs.add(internalPrinter);
        this.iElementPairs.add(internalParser);
        return this;
    }

    public DateTimeFormatterBuilder append(DateTimeParser dateTimeParser) {
        checkParser(dateTimeParser);
        return append0(null, DateTimeParserInternalParser.m158120of(dateTimeParser));
    }

    public DateTimeFormatterBuilder append(DateTimePrinter dateTimePrinter, DateTimeParser dateTimeParser) {
        checkPrinter(dateTimePrinter);
        checkParser(dateTimeParser);
        return append0(DateTimePrinterInternalPrinter.m158121of(dateTimePrinter), DateTimeParserInternalParser.m158120of(dateTimeParser));
    }

    public DateTimeFormatterBuilder append(DateTimePrinter dateTimePrinter, DateTimeParser[] dateTimeParserArr) {
        if (dateTimePrinter != null) {
            checkPrinter(dateTimePrinter);
        }
        if (dateTimeParserArr != null) {
            int length = dateTimeParserArr.length;
            int i11 = 0;
            if (length == 1) {
                if (dateTimeParserArr[0] != null) {
                    return append0(DateTimePrinterInternalPrinter.m158121of(dateTimePrinter), DateTimeParserInternalParser.m158120of(dateTimeParserArr[0]));
                }
                throw new IllegalArgumentException("No parser supplied");
            }
            InternalParser[] internalParserArr = new InternalParser[length];
            while (i11 < length - 1) {
                InternalParser internalParserM158120of = DateTimeParserInternalParser.m158120of(dateTimeParserArr[i11]);
                internalParserArr[i11] = internalParserM158120of;
                if (internalParserM158120of == null) {
                    throw new IllegalArgumentException("Incomplete parser array");
                }
                i11++;
            }
            internalParserArr[i11] = DateTimeParserInternalParser.m158120of(dateTimeParserArr[i11]);
            return append0(DateTimePrinterInternalPrinter.m158121of(dateTimePrinter), new MatchingParser(internalParserArr));
        }
        throw new IllegalArgumentException("No parsers supplied");
    }
}
