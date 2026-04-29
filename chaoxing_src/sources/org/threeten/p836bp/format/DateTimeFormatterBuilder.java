package org.threeten.p836bp.format;

import com.huawei.hms.framework.common.ExceptionCode;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import org.threeten.p836bp.DateTimeException;
import org.threeten.p836bp.Instant;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.LocalDateTime;
import org.threeten.p836bp.ZoneId;
import org.threeten.p836bp.ZoneOffset;
import org.threeten.p836bp.chrono.ChronoLocalDate;
import org.threeten.p836bp.chrono.Chronology;
import org.threeten.p836bp.format.SimpleDateTimeTextProvider;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.IsoFields;
import org.threeten.p836bp.temporal.TemporalAccessor;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalQueries;
import org.threeten.p836bp.temporal.TemporalQuery;
import org.threeten.p836bp.temporal.ValueRange;
import org.threeten.p836bp.temporal.WeekFields;
import org.threeten.p836bp.zone.ZoneRulesProvider;
import p1136yw.C41784a;
import p670j1.C35011a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class DateTimeFormatterBuilder {
    private static final Map<Character, TemporalField> FIELD_MAP;
    static final Comparator<String> LENGTH_SORT;
    private static final TemporalQuery<ZoneId> QUERY_REGION_ONLY = new TemporalQuery<ZoneId>() { // from class: org.threeten.bp.format.DateTimeFormatterBuilder.1
        @Override // org.threeten.p836bp.temporal.TemporalQuery
        public ZoneId queryFrom(TemporalAccessor temporalAccessor) {
            ZoneId zoneId = (ZoneId) temporalAccessor.query(TemporalQueries.zoneId());
            if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                return null;
            }
            return zoneId;
        }
    };
    private DateTimeFormatterBuilder active;
    private final boolean optional;
    private char padNextChar;
    private int padNextWidth;
    private final DateTimeFormatterBuilder parent;
    private final List<DateTimePrinterParser> printerParsers;
    private int valueParserIndex;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CharLiteralPrinterParser implements DateTimePrinterParser {
        private final char literal;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            sb2.append(this.literal);
            return true;
        }

        public String toString() {
            if (this.literal == '\'') {
                return "''";
            }
            return "'" + this.literal + "'";
        }

        public CharLiteralPrinterParser(char c11) {
            this.literal = c11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            if (i11 == charSequence.length()) {
                return ~i11;
            }
            if (!dateTimeParseContext.charEquals(this.literal, charSequence.charAt(i11))) {
                return ~i11;
            }
            return i11 + 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ChronoPrinterParser implements DateTimePrinterParser {
        private final TextStyle textStyle;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            DateTimeParseContext dateTimeParseContext2;
            CharSequence charSequence2;
            int i12;
            if (i11 < 0 || i11 > charSequence.length()) {
                throw new IndexOutOfBoundsException();
            }
            Chronology chronology = null;
            int i13 = -1;
            for (Chronology chronology2 : Chronology.getAvailableChronologies()) {
                String id2 = chronology2.getId();
                int length = id2.length();
                if (length > i13) {
                    dateTimeParseContext2 = dateTimeParseContext;
                    charSequence2 = charSequence;
                    i12 = i11;
                    if (dateTimeParseContext2.subSequenceEquals(charSequence2, i12, id2, 0, length)) {
                        chronology = chronology2;
                        i13 = length;
                    }
                } else {
                    dateTimeParseContext2 = dateTimeParseContext;
                    charSequence2 = charSequence;
                    i12 = i11;
                }
                dateTimeParseContext = dateTimeParseContext2;
                charSequence = charSequence2;
                i11 = i12;
            }
            DateTimeParseContext dateTimeParseContext3 = dateTimeParseContext;
            int i14 = i11;
            if (chronology == null) {
                return ~i14;
            }
            dateTimeParseContext3.setParsed(chronology);
            return i14 + i13;
        }

        public ChronoPrinterParser(TextStyle textStyle) {
            this.textStyle = textStyle;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Chronology chronology = (Chronology) dateTimePrintContext.getValue(TemporalQueries.chronology());
            if (chronology == null) {
                return false;
            }
            if (this.textStyle == null) {
                sb2.append(chronology.getId());
                return true;
            }
            try {
                sb2.append(ResourceBundle.getBundle("org.threeten.bp.format.ChronologyText", dateTimePrintContext.getLocale(), DateTimeFormatterBuilder.class.getClassLoader()).getString(chronology.getId()));
                return true;
            } catch (MissingResourceException unused) {
                sb2.append(chronology.getId());
                return true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CompositePrinterParser implements DateTimePrinterParser {
        private final boolean optional;
        private final DateTimePrinterParser[] printerParsers;

        public CompositePrinterParser(List<DateTimePrinterParser> list, boolean z11) {
            this((DateTimePrinterParser[]) list.toArray(new DateTimePrinterParser[list.size()]), z11);
        }

        public CompositePrinterParser(DateTimePrinterParser[] dateTimePrinterParserArr, boolean z11) {
            this.printerParsers = dateTimePrinterParserArr;
            this.optional = z11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            if (!this.optional) {
                for (DateTimePrinterParser dateTimePrinterParser : this.printerParsers) {
                    i11 = dateTimePrinterParser.parse(dateTimeParseContext, charSequence, i11);
                    if (i11 < 0) {
                        return i11;
                    }
                }
                return i11;
            }
            dateTimeParseContext.startOptional();
            int i12 = i11;
            for (DateTimePrinterParser dateTimePrinterParser2 : this.printerParsers) {
                i12 = dateTimePrinterParser2.parse(dateTimeParseContext, charSequence, i12);
                if (i12 < 0) {
                    dateTimeParseContext.endOptional(false);
                    return i11;
                }
            }
            dateTimeParseContext.endOptional(true);
            return i12;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.printerParsers != null) {
                sb2.append(this.optional ? "[" : "(");
                for (DateTimePrinterParser dateTimePrinterParser : this.printerParsers) {
                    sb2.append(dateTimePrinterParser);
                }
                sb2.append(this.optional ? "]" : ")");
            }
            return sb2.toString();
        }

        public CompositePrinterParser withOptional(boolean z11) {
            return z11 == this.optional ? this : new CompositePrinterParser(this.printerParsers, z11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            int length = sb2.length();
            if (this.optional) {
                dateTimePrintContext.startOptional();
            }
            try {
                for (DateTimePrinterParser dateTimePrinterParser : this.printerParsers) {
                    if (!dateTimePrinterParser.print(dateTimePrintContext, sb2)) {
                        sb2.setLength(length);
                        return true;
                    }
                }
                if (this.optional) {
                    dateTimePrintContext.endOptional();
                }
                return true;
            } finally {
                if (this.optional) {
                    dateTimePrintContext.endOptional();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DateTimePrinterParser {
        int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11);

        boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultingParser implements DateTimePrinterParser {
        private final TemporalField field;
        private final long value;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            return true;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            if (dateTimeParseContext.getParsed(this.field) != null) {
                return i11;
            }
            dateTimeParseContext.setParsedField(this.field, this.value, i11, i11);
            return i11;
        }

        public DefaultingParser(TemporalField temporalField, long j11) {
            this.field = temporalField;
            this.value = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FractionPrinterParser implements DateTimePrinterParser {
        private final boolean decimalPoint;
        private final TemporalField field;
        private final int maxWidth;
        private final int minWidth;

        private long convertFromFraction(BigDecimal bigDecimal) {
            ValueRange valueRangeRange = this.field.range();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
            return bigDecimal.multiply(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact();
        }

        private BigDecimal convertToFraction(long j11) {
            ValueRange valueRangeRange = this.field.range();
            valueRangeRange.checkValidValue(j11, this.field);
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
            BigDecimal bigDecimalDivide = BigDecimal.valueOf(j11).subtract(bigDecimalValueOf).divide(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE), 9, RoundingMode.FLOOR);
            BigDecimal bigDecimal = BigDecimal.ZERO;
            return bigDecimalDivide.compareTo(bigDecimal) == 0 ? bigDecimal : C35011a.m139024a(bigDecimalDivide);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Long value = dateTimePrintContext.getValue(this.field);
            if (value == null) {
                return false;
            }
            DecimalStyle symbols = dateTimePrintContext.getSymbols();
            BigDecimal bigDecimalConvertToFraction = convertToFraction(value.longValue());
            if (bigDecimalConvertToFraction.scale() != 0) {
                String strConvertNumberToI18N = symbols.convertNumberToI18N(bigDecimalConvertToFraction.setScale(Math.min(Math.max(bigDecimalConvertToFraction.scale(), this.minWidth), this.maxWidth), RoundingMode.FLOOR).toPlainString().substring(2));
                if (this.decimalPoint) {
                    sb2.append(symbols.getDecimalSeparator());
                }
                sb2.append(strConvertNumberToI18N);
                return true;
            }
            if (this.minWidth <= 0) {
                return true;
            }
            if (this.decimalPoint) {
                sb2.append(symbols.getDecimalSeparator());
            }
            for (int i11 = 0; i11 < this.minWidth; i11++) {
                sb2.append(symbols.getZeroDigit());
            }
            return true;
        }

        public String toString() {
            return "Fraction(" + this.field + "," + this.minWidth + "," + this.maxWidth + (this.decimalPoint ? ",DecimalPoint" : "") + ")";
        }

        public FractionPrinterParser(TemporalField temporalField, int i11, int i12, boolean z11) {
            Jdk8Methods.requireNonNull(temporalField, "field");
            if (temporalField.range().isFixed()) {
                if (i11 >= 0 && i11 <= 9) {
                    if (i12 >= 1 && i12 <= 9) {
                        if (i12 >= i11) {
                            this.field = temporalField;
                            this.minWidth = i11;
                            this.maxWidth = i12;
                            this.decimalPoint = z11;
                            return;
                        }
                        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
                    }
                    throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i12);
                }
                throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i11);
            }
            throw new IllegalArgumentException("Field must have a fixed set of values: " + temporalField);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            int i12;
            int i13;
            int i14 = 0;
            if (dateTimeParseContext.isStrict()) {
                i12 = this.minWidth;
            } else {
                i12 = 0;
            }
            if (dateTimeParseContext.isStrict()) {
                i13 = this.maxWidth;
            } else {
                i13 = 9;
            }
            int length = charSequence.length();
            if (i11 == length) {
                if (i12 > 0) {
                    return ~i11;
                }
            } else {
                if (this.decimalPoint) {
                    if (charSequence.charAt(i11) != dateTimeParseContext.getSymbols().getDecimalSeparator()) {
                        if (i12 > 0) {
                            return ~i11;
                        }
                    } else {
                        i11++;
                    }
                }
                int i15 = i11;
                int i16 = i12 + i15;
                if (i16 > length) {
                    return ~i15;
                }
                int iMin = Math.min(i13 + i15, length);
                int i17 = i15;
                while (true) {
                    if (i17 >= iMin) {
                        break;
                    }
                    int i18 = i17 + 1;
                    int iConvertToDigit = dateTimeParseContext.getSymbols().convertToDigit(charSequence.charAt(i17));
                    if (iConvertToDigit < 0) {
                        if (i18 < i16) {
                            return ~i15;
                        }
                    } else {
                        i14 = (i14 * 10) + iConvertToDigit;
                        i17 = i18;
                    }
                }
                return dateTimeParseContext.setParsedField(this.field, convertFromFraction(new BigDecimal(i14).movePointLeft(i17 - i15)), i15, i17);
            }
            return i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InstantPrinterParser implements DateTimePrinterParser {
        private static final long SECONDS_0000_TO_1970 = 62167219200L;
        private static final long SECONDS_PER_10000_YEARS = 315569520000L;
        private final int fractionalDigits;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            int i12;
            int i13;
            DateTimeParseContext dateTimeParseContextCopy = dateTimeParseContext.copy();
            int i14 = this.fractionalDigits;
            int i15 = 0;
            int i16 = i14 < 0 ? 0 : i14;
            if (i14 < 0) {
                i14 = 9;
            }
            DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral = new DateTimeFormatterBuilder().append(DateTimeFormatter.ISO_LOCAL_DATE).appendLiteral('T');
            ChronoField chronoField = ChronoField.HOUR_OF_DAY;
            DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral2 = dateTimeFormatterBuilderAppendLiteral.appendValue(chronoField, 2).appendLiteral(':');
            ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
            DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral3 = dateTimeFormatterBuilderAppendLiteral2.appendValue(chronoField2, 2).appendLiteral(':');
            ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
            DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue = dateTimeFormatterBuilderAppendLiteral3.appendValue(chronoField3, 2);
            ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
            int i17 = dateTimeFormatterBuilderAppendValue.appendFraction(chronoField4, i16, i14, true).appendLiteral('Z').toFormatter().toPrinterParser(false).parse(dateTimeParseContextCopy, charSequence, i11);
            if (i17 < 0) {
                return i17;
            }
            long jLongValue = dateTimeParseContextCopy.getParsed(ChronoField.YEAR).longValue();
            int iIntValue = dateTimeParseContextCopy.getParsed(ChronoField.MONTH_OF_YEAR).intValue();
            int iIntValue2 = dateTimeParseContextCopy.getParsed(ChronoField.DAY_OF_MONTH).intValue();
            int iIntValue3 = dateTimeParseContextCopy.getParsed(chronoField).intValue();
            int iIntValue4 = dateTimeParseContextCopy.getParsed(chronoField2).intValue();
            Long parsed = dateTimeParseContextCopy.getParsed(chronoField3);
            Long parsed2 = dateTimeParseContextCopy.getParsed(chronoField4);
            int iIntValue5 = parsed != null ? parsed.intValue() : 0;
            int iIntValue6 = parsed2 != null ? parsed2.intValue() : 0;
            int i18 = ((int) jLongValue) % 10000;
            if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
                i13 = iIntValue5;
                i15 = 1;
                i12 = 0;
            } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
                dateTimeParseContext.setParsedLeapSecond();
                i12 = iIntValue3;
                i13 = 59;
            } else {
                i12 = iIntValue3;
                i13 = iIntValue5;
            }
            try {
                return dateTimeParseContext.setParsedField(chronoField4, iIntValue6, i11, dateTimeParseContext.setParsedField(ChronoField.INSTANT_SECONDS, Jdk8Methods.safeMultiply(jLongValue / 10000, SECONDS_PER_10000_YEARS) + LocalDateTime.m158326of(i18, iIntValue, iIntValue2, i12, iIntValue4, i13, 0).plusDays(i15).toEpochSecond(ZoneOffset.UTC), i11, i17));
            } catch (RuntimeException unused) {
                return ~i11;
            }
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Long value = dateTimePrintContext.getValue(ChronoField.INSTANT_SECONDS);
            TemporalAccessor temporal = dateTimePrintContext.getTemporal();
            ChronoField chronoField = ChronoField.NANO_OF_SECOND;
            Long lValueOf = temporal.isSupported(chronoField) ? Long.valueOf(dateTimePrintContext.getTemporal().getLong(chronoField)) : 0L;
            int i11 = 0;
            if (value == null) {
                return false;
            }
            long jLongValue = value.longValue();
            int iCheckValidIntValue = chronoField.checkValidIntValue(lValueOf.longValue());
            if (jLongValue >= -62167219200L) {
                long j11 = jLongValue - 253402300800L;
                long jFloorDiv = Jdk8Methods.floorDiv(j11, SECONDS_PER_10000_YEARS) + 1;
                LocalDateTime localDateTimeOfEpochSecond = LocalDateTime.ofEpochSecond(Jdk8Methods.floorMod(j11, SECONDS_PER_10000_YEARS) - SECONDS_0000_TO_1970, 0, ZoneOffset.UTC);
                if (jFloorDiv > 0) {
                    sb2.append('+');
                    sb2.append(jFloorDiv);
                }
                sb2.append(localDateTimeOfEpochSecond);
                if (localDateTimeOfEpochSecond.getSecond() == 0) {
                    sb2.append(":00");
                }
            } else {
                long j12 = jLongValue + SECONDS_0000_TO_1970;
                long j13 = j12 / SECONDS_PER_10000_YEARS;
                long j14 = j12 % SECONDS_PER_10000_YEARS;
                LocalDateTime localDateTimeOfEpochSecond2 = LocalDateTime.ofEpochSecond(j14 - SECONDS_0000_TO_1970, 0, ZoneOffset.UTC);
                int length = sb2.length();
                sb2.append(localDateTimeOfEpochSecond2);
                if (localDateTimeOfEpochSecond2.getSecond() == 0) {
                    sb2.append(":00");
                }
                if (j13 < 0) {
                    if (localDateTimeOfEpochSecond2.getYear() == -10000) {
                        sb2.replace(length, length + 2, Long.toString(j13 - 1));
                    } else if (j14 == 0) {
                        sb2.insert(length, j13);
                    } else {
                        sb2.insert(length + 1, Math.abs(j13));
                    }
                }
            }
            int i12 = this.fractionalDigits;
            if (i12 == -2) {
                if (iCheckValidIntValue != 0) {
                    sb2.append('.');
                    if (iCheckValidIntValue % 1000000 == 0) {
                        sb2.append(Integer.toString((iCheckValidIntValue / 1000000) + 1000).substring(1));
                    } else if (iCheckValidIntValue % 1000 == 0) {
                        sb2.append(Integer.toString((iCheckValidIntValue / 1000) + 1000000).substring(1));
                    } else {
                        sb2.append(Integer.toString(iCheckValidIntValue + 1000000000).substring(1));
                    }
                }
            } else if (i12 > 0 || (i12 == -1 && iCheckValidIntValue > 0)) {
                sb2.append('.');
                int i13 = 100000000;
                while (true) {
                    int i14 = this.fractionalDigits;
                    if ((i14 != -1 || iCheckValidIntValue <= 0) && i11 >= i14) {
                        break;
                    }
                    int i15 = iCheckValidIntValue / i13;
                    sb2.append((char) (i15 + 48));
                    iCheckValidIntValue -= i15 * i13;
                    i13 /= 10;
                    i11++;
                }
            }
            sb2.append('Z');
            return true;
        }

        public String toString() {
            return "Instant()";
        }

        public InstantPrinterParser(int i11) {
            this.fractionalDigits = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LocalizedOffsetPrinterParser implements DateTimePrinterParser {
        private final TextStyle style;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            char cCharAt;
            if (!dateTimeParseContext.subSequenceEquals(charSequence, i11, "GMT", 0, 3)) {
                return ~i11;
            }
            int i12 = i11 + 3;
            if (this.style == TextStyle.FULL) {
                return new OffsetIdPrinterParser("", "+HH:MM:ss").parse(dateTimeParseContext, charSequence, i12);
            }
            int length = charSequence.length();
            if (i12 == length) {
                return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, 0L, i12, i12);
            }
            char cCharAt2 = charSequence.charAt(i12);
            if (cCharAt2 != '+' && cCharAt2 != '-') {
                return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, 0L, i12, i12);
            }
            int i13 = cCharAt2 == '-' ? -1 : 1;
            if (i12 == length) {
                return ~i12;
            }
            int i14 = i11 + 4;
            char cCharAt3 = charSequence.charAt(i14);
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                return ~i14;
            }
            int i15 = i11 + 5;
            int i16 = cCharAt3 - '0';
            if (i15 != length && (cCharAt = charSequence.charAt(i15)) >= '0' && cCharAt <= '9') {
                i16 = (i16 * 10) + (cCharAt - '0');
                if (i16 > 23) {
                    return ~i15;
                }
                i15 = i11 + 6;
            }
            if (i15 == length || charSequence.charAt(i15) != ':') {
                return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, i13 * 3600 * i16, i15, i15);
            }
            int i17 = i15 + 1;
            int i18 = length - 2;
            if (i17 > i18) {
                return ~i17;
            }
            char cCharAt4 = charSequence.charAt(i17);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                return ~i17;
            }
            int i19 = i15 + 2;
            int i21 = cCharAt4 - '0';
            char cCharAt5 = charSequence.charAt(i19);
            if (cCharAt5 < '0' || cCharAt5 > '9') {
                return ~i19;
            }
            int i22 = i15 + 3;
            if ((i21 * 10) + (cCharAt5 - '0') > 59) {
                return ~i22;
            }
            if (i22 == length || charSequence.charAt(i22) != ':') {
                return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, i13 * ((i16 * 3600) + (r8 * 60)), i22, i22);
            }
            int i23 = i15 + 4;
            if (i23 > i18) {
                return ~i23;
            }
            char cCharAt6 = charSequence.charAt(i23);
            if (cCharAt6 < '0' || cCharAt6 > '9') {
                return ~i23;
            }
            int i24 = i15 + 5;
            int i25 = cCharAt6 - '0';
            char cCharAt7 = charSequence.charAt(i24);
            if (cCharAt7 < '0' || cCharAt7 > '9') {
                return ~i24;
            }
            int i26 = i15 + 6;
            return (i25 * 10) + (cCharAt7 - '0') > 59 ? ~i26 : dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, i13 * ((i16 * 3600) + (r8 * 60) + r4), i26, i26);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Long value = dateTimePrintContext.getValue(ChronoField.OFFSET_SECONDS);
            if (value == null) {
                return false;
            }
            sb2.append("GMT");
            if (this.style == TextStyle.FULL) {
                return new OffsetIdPrinterParser("", "+HH:MM:ss").print(dateTimePrintContext, sb2);
            }
            int iSafeToInt = Jdk8Methods.safeToInt(value.longValue());
            if (iSafeToInt == 0) {
                return true;
            }
            int iAbs = Math.abs((iSafeToInt / 3600) % 100);
            int iAbs2 = Math.abs((iSafeToInt / 60) % 60);
            int iAbs3 = Math.abs(iSafeToInt % 60);
            sb2.append(iSafeToInt < 0 ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : "+");
            sb2.append(iAbs);
            if (iAbs2 <= 0 && iAbs3 <= 0) {
                return true;
            }
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append((char) ((iAbs2 / 10) + 48));
            sb2.append((char) ((iAbs2 % 10) + 48));
            if (iAbs3 <= 0) {
                return true;
            }
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append((char) ((iAbs3 / 10) + 48));
            sb2.append((char) ((iAbs3 % 10) + 48));
            return true;
        }

        public LocalizedOffsetPrinterParser(TextStyle textStyle) {
            this.style = textStyle;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LocalizedPrinterParser implements DateTimePrinterParser {
        private final FormatStyle dateStyle;
        private final FormatStyle timeStyle;

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Localized(");
            Object obj = this.dateStyle;
            if (obj == null) {
                obj = "";
            }
            sb2.append(obj);
            sb2.append(",");
            FormatStyle formatStyle = this.timeStyle;
            sb2.append(formatStyle != null ? formatStyle : "");
            sb2.append(")");
            return sb2.toString();
        }

        public LocalizedPrinterParser(FormatStyle formatStyle, FormatStyle formatStyle2) {
            this.dateStyle = formatStyle;
            this.timeStyle = formatStyle2;
        }

        private DateTimeFormatter formatter(Locale locale, Chronology chronology) {
            return DateTimeFormatStyleProvider.getInstance().getFormatter(this.dateStyle, this.timeStyle, chronology, locale);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            return formatter(dateTimeParseContext.getLocale(), dateTimeParseContext.getEffectiveChronology()).toPrinterParser(false).parse(dateTimeParseContext, charSequence, i11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            return formatter(dateTimePrintContext.getLocale(), Chronology.from(dateTimePrintContext.getTemporal())).toPrinterParser(false).print(dateTimePrintContext, sb2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NumberPrinterParser implements DateTimePrinterParser {
        static final int[] EXCEED_POINTS = {0, 10, 100, 1000, 10000, 100000, 1000000, ExceptionCode.CRASH_EXCEPTION, 100000000, 1000000000};
        final TemporalField field;
        final int maxWidth;
        final int minWidth;
        final SignStyle signStyle;
        final int subsequentWidth;

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0149, code lost:
        
            if (r3 == false) goto L105;
         */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x014d, code lost:
        
            if (r1 > r22.minWidth) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x0152, code lost:
        
            return ~(r4 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x0155, code lost:
        
            if (r1 <= r22.minWidth) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x0158, code lost:
        
            return ~r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x0159, code lost:
        
            if (r13 == null) goto L115;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x0161, code lost:
        
            if (r13.bitLength() <= 63) goto L113;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x0163, code lost:
        
            r13 = r13.divide(java.math.BigInteger.TEN);
            r5 = r5 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x0175, code lost:
        
            return setValue(r23, r13.longValue(), r4, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x017c, code lost:
        
            return setValue(r23, r2, r4, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x0106, code lost:
        
            r5 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x010f, code lost:
        
            if (r1 == false) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0111, code lost:
        
            if (r13 == null) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0119, code lost:
        
            if (r13.equals(java.math.BigInteger.ZERO) == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x011f, code lost:
        
            if (r23.isStrict() == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0124, code lost:
        
            return ~(r4 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0125, code lost:
        
            r13 = r13.negate();
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0129, code lost:
        
            r2 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x012d, code lost:
        
            if (r14 != r18) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0133, code lost:
        
            if (r23.isStrict() == false) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0138, code lost:
        
            return ~(r4 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0139, code lost:
        
            r14 = -r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x013f, code lost:
        
            if (r22.signStyle != org.threeten.p836bp.format.SignStyle.EXCEEDS_PAD) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x0145, code lost:
        
            if (r23.isStrict() == false) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x0147, code lost:
        
            r1 = r5 - r4;
         */
        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            int i12;
            boolean z11;
            boolean z12;
            long j11;
            long j12;
            int length = charSequence.length();
            if (i11 != length) {
                char cCharAt = charSequence.charAt(i11);
                int i13 = 0;
                if (cCharAt == dateTimeParseContext.getSymbols().getPositiveSign()) {
                    if (!this.signStyle.parse(true, dateTimeParseContext.isStrict(), this.minWidth == this.maxWidth)) {
                        return ~i11;
                    }
                    i12 = i11 + 1;
                    z11 = false;
                    z12 = true;
                } else {
                    if (cCharAt == dateTimeParseContext.getSymbols().getNegativeSign()) {
                        if (!this.signStyle.parse(false, dateTimeParseContext.isStrict(), this.minWidth == this.maxWidth)) {
                            return ~i11;
                        }
                        i12 = i11 + 1;
                        z11 = true;
                    } else {
                        if (this.signStyle == SignStyle.ALWAYS && dateTimeParseContext.isStrict()) {
                            return ~i11;
                        }
                        i12 = i11;
                        z11 = false;
                    }
                    z12 = false;
                }
                int i14 = (dateTimeParseContext.isStrict() || isFixedWidth(dateTimeParseContext)) ? this.minWidth : 1;
                int i15 = i12 + i14;
                if (i15 <= length) {
                    int iMax = ((dateTimeParseContext.isStrict() || isFixedWidth(dateTimeParseContext)) ? this.maxWidth : 9) + Math.max(this.subsequentWidth, 0);
                    while (true) {
                        BigInteger bigIntegerDivide = null;
                        if (i13 >= 2) {
                            j11 = 0;
                            int i16 = i12;
                            j12 = 0;
                            break;
                        }
                        int iMin = Math.min(iMax + i12, length);
                        int i17 = i12;
                        j12 = 0;
                        while (true) {
                            if (i17 >= iMin) {
                                j11 = 0;
                                break;
                            }
                            int i18 = i17 + 1;
                            j11 = 0;
                            int iConvertToDigit = dateTimeParseContext.getSymbols().convertToDigit(charSequence.charAt(i17));
                            if (iConvertToDigit >= 0) {
                                if (i18 - i12 > 18) {
                                    if (bigIntegerDivide == null) {
                                        bigIntegerDivide = BigInteger.valueOf(j12);
                                    }
                                    bigIntegerDivide = bigIntegerDivide.multiply(BigInteger.TEN).add(BigInteger.valueOf(iConvertToDigit));
                                } else {
                                    j12 = (j12 * 10) + iConvertToDigit;
                                }
                                i17 = i18;
                            } else if (i17 < i15) {
                                return ~i12;
                            }
                        }
                        int i19 = this.subsequentWidth;
                        if (i19 <= 0 || i13 != 0) {
                            break;
                        }
                        iMax = Math.max(i14, (i17 - i12) - i19);
                        i13++;
                    }
                } else {
                    return ~i12;
                }
            } else {
                return ~i11;
            }
        }

        public NumberPrinterParser(TemporalField temporalField, int i11, int i12, SignStyle signStyle) {
            this.field = temporalField;
            this.minWidth = i11;
            this.maxWidth = i12;
            this.signStyle = signStyle;
            this.subsequentWidth = 0;
        }

        public boolean isFixedWidth(DateTimeParseContext dateTimeParseContext) {
            int i11 = this.subsequentWidth;
            if (i11 != -1) {
                return i11 > 0 && this.minWidth == this.maxWidth && this.signStyle == SignStyle.NOT_NEGATIVE;
            }
            return true;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Long value = dateTimePrintContext.getValue(this.field);
            if (value == null) {
                return false;
            }
            long value2 = getValue(dateTimePrintContext, value.longValue());
            DecimalStyle symbols = dateTimePrintContext.getSymbols();
            String string = value2 == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(value2));
            if (string.length() > this.maxWidth) {
                throw new DateTimeException("Field " + this.field + " cannot be printed as the value " + value2 + " exceeds the maximum print width of " + this.maxWidth);
            }
            String strConvertNumberToI18N = symbols.convertNumberToI18N(string);
            if (value2 >= 0) {
                int i11 = C387054.$SwitchMap$org$threeten$bp$format$SignStyle[this.signStyle.ordinal()];
                if (i11 == 1) {
                    if (this.minWidth < 19 && value2 >= EXCEED_POINTS[r4]) {
                        sb2.append(symbols.getPositiveSign());
                    }
                } else if (i11 == 2) {
                    sb2.append(symbols.getPositiveSign());
                }
            } else {
                int i12 = C387054.$SwitchMap$org$threeten$bp$format$SignStyle[this.signStyle.ordinal()];
                if (i12 == 1 || i12 == 2 || i12 == 3) {
                    sb2.append(symbols.getNegativeSign());
                } else if (i12 == 4) {
                    throw new DateTimeException("Field " + this.field + " cannot be printed as the value " + value2 + " cannot be negative according to the SignStyle");
                }
            }
            for (int i13 = 0; i13 < this.minWidth - strConvertNumberToI18N.length(); i13++) {
                sb2.append(symbols.getZeroDigit());
            }
            sb2.append(strConvertNumberToI18N);
            return true;
        }

        public int setValue(DateTimeParseContext dateTimeParseContext, long j11, int i11, int i12) {
            return dateTimeParseContext.setParsedField(this.field, j11, i11, i12);
        }

        public String toString() {
            int i11 = this.minWidth;
            if (i11 == 1 && this.maxWidth == 19 && this.signStyle == SignStyle.NORMAL) {
                return "Value(" + this.field + ")";
            }
            if (i11 == this.maxWidth && this.signStyle == SignStyle.NOT_NEGATIVE) {
                return "Value(" + this.field + "," + this.minWidth + ")";
            }
            return "Value(" + this.field + "," + this.minWidth + "," + this.maxWidth + "," + this.signStyle + ")";
        }

        public NumberPrinterParser withFixedWidth() {
            return this.subsequentWidth == -1 ? this : new NumberPrinterParser(this.field, this.minWidth, this.maxWidth, this.signStyle, -1);
        }

        public NumberPrinterParser withSubsequentWidth(int i11) {
            return new NumberPrinterParser(this.field, this.minWidth, this.maxWidth, this.signStyle, this.subsequentWidth + i11);
        }

        private NumberPrinterParser(TemporalField temporalField, int i11, int i12, SignStyle signStyle, int i13) {
            this.field = temporalField;
            this.minWidth = i11;
            this.maxWidth = i12;
            this.signStyle = signStyle;
            this.subsequentWidth = i13;
        }

        public long getValue(DateTimePrintContext dateTimePrintContext, long j11) {
            return j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OffsetIdPrinterParser implements DateTimePrinterParser {
        private final String noOffsetText;
        private final int type;
        static final String[] PATTERNS = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS"};
        static final OffsetIdPrinterParser INSTANCE_ID = new OffsetIdPrinterParser("Z", "+HH:MM:ss");
        static final OffsetIdPrinterParser INSTANCE_ID_ZERO = new OffsetIdPrinterParser("0", "+HH:MM:ss");

        private int checkPattern(String str) {
            int i11 = 0;
            while (true) {
                String[] strArr = PATTERNS;
                if (i11 >= strArr.length) {
                    throw new IllegalArgumentException("Invalid zone offset pattern: " + str);
                }
                if (strArr[i11].equals(str)) {
                    return i11;
                }
                i11++;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean parseNumber(int[] iArr, int i11, CharSequence charSequence, boolean z11) {
            int i12;
            int i13 = this.type;
            if ((i13 + 3) / 2 < i11) {
                return false;
            }
            int i14 = iArr[0];
            if (i13 % 2 == 0 && i11 > 1) {
                int i15 = i14 + 1;
                if (i15 <= charSequence.length() && charSequence.charAt(i14) == ':') {
                    i14 = i15;
                    if (i14 + 2 <= charSequence.length()) {
                    }
                }
            } else if (i14 + 2 <= charSequence.length()) {
                int i16 = i14 + 1;
                char cCharAt = charSequence.charAt(i14);
                int i17 = i14 + 2;
                char cCharAt2 = charSequence.charAt(i16);
                if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && (i12 = ((cCharAt - '0') * 10) + (cCharAt2 - '0')) >= 0 && i12 <= 59) {
                    iArr[i11] = i12;
                    iArr[0] = i17;
                    return false;
                }
            }
            return z11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            CharSequence charSequence2;
            int length = charSequence.length();
            int length2 = this.noOffsetText.length();
            if (length2 == 0) {
                if (i11 == length) {
                    return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, 0L, i11, i11);
                }
                charSequence2 = charSequence;
            } else {
                if (i11 == length) {
                    return ~i11;
                }
                charSequence2 = charSequence;
                if (dateTimeParseContext.subSequenceEquals(charSequence2, i11, this.noOffsetText, 0, length2)) {
                    return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, 0L, i11, i11 + length2);
                }
            }
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '+' || cCharAt == '-') {
                int i12 = cCharAt == '-' ? -1 : 1;
                int[] iArr = new int[4];
                iArr[0] = i11 + 1;
                if (!parseNumber(iArr, 1, charSequence2, true)) {
                    if (!parseNumber(iArr, 2, charSequence2, this.type >= 3) && !parseNumber(iArr, 3, charSequence2, false)) {
                        return dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, i12 * ((iArr[1] * 3600) + (iArr[2] * 60) + iArr[3]), i11, iArr[0]);
                    }
                }
            }
            return length2 == 0 ? dateTimeParseContext.setParsedField(ChronoField.OFFSET_SECONDS, 0L, i11, i11 + length2) : ~i11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Long value = dateTimePrintContext.getValue(ChronoField.OFFSET_SECONDS);
            if (value == null) {
                return false;
            }
            int iSafeToInt = Jdk8Methods.safeToInt(value.longValue());
            if (iSafeToInt == 0) {
                sb2.append(this.noOffsetText);
            } else {
                int iAbs = Math.abs((iSafeToInt / 3600) % 100);
                int iAbs2 = Math.abs((iSafeToInt / 60) % 60);
                int iAbs3 = Math.abs(iSafeToInt % 60);
                int length = sb2.length();
                sb2.append(iSafeToInt < 0 ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : "+");
                sb2.append((char) ((iAbs / 10) + 48));
                sb2.append((char) ((iAbs % 10) + 48));
                int i11 = this.type;
                if (i11 >= 3 || (i11 >= 1 && iAbs2 > 0)) {
                    sb2.append(i11 % 2 == 0 ? Constants.COLON_SEPARATOR : "");
                    sb2.append((char) ((iAbs2 / 10) + 48));
                    sb2.append((char) ((iAbs2 % 10) + 48));
                    iAbs += iAbs2;
                    int i12 = this.type;
                    if (i12 >= 7 || (i12 >= 5 && iAbs3 > 0)) {
                        sb2.append(i12 % 2 == 0 ? Constants.COLON_SEPARATOR : "");
                        sb2.append((char) ((iAbs3 / 10) + 48));
                        sb2.append((char) ((iAbs3 % 10) + 48));
                        iAbs += iAbs3;
                    }
                }
                if (iAbs == 0) {
                    sb2.setLength(length);
                    sb2.append(this.noOffsetText);
                }
            }
            return true;
        }

        public String toString() {
            return "Offset(" + PATTERNS[this.type] + ",'" + this.noOffsetText.replace("'", "''") + "')";
        }

        public OffsetIdPrinterParser(String str, String str2) {
            Jdk8Methods.requireNonNull(str, "noOffsetText");
            Jdk8Methods.requireNonNull(str2, "pattern");
            this.noOffsetText = str;
            this.type = checkPattern(str2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PadPrinterParserDecorator implements DateTimePrinterParser {
        private final char padChar;
        private final int padWidth;
        private final DateTimePrinterParser printerParser;

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Pad(");
            sb2.append(this.printerParser);
            sb2.append(",");
            sb2.append(this.padWidth);
            if (this.padChar == ' ') {
                str = ")";
            } else {
                str = ",'" + this.padChar + "')";
            }
            sb2.append(str);
            return sb2.toString();
        }

        public PadPrinterParserDecorator(DateTimePrinterParser dateTimePrinterParser, int i11, char c11) {
            this.printerParser = dateTimePrinterParser;
            this.padWidth = i11;
            this.padChar = c11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            boolean zIsStrict = dateTimeParseContext.isStrict();
            boolean zIsCaseSensitive = dateTimeParseContext.isCaseSensitive();
            if (i11 <= charSequence.length()) {
                if (i11 == charSequence.length()) {
                    return ~i11;
                }
                int length = this.padWidth + i11;
                if (length > charSequence.length()) {
                    if (zIsStrict) {
                        return ~i11;
                    }
                    length = charSequence.length();
                }
                int i12 = i11;
                while (i12 < length) {
                    if (zIsCaseSensitive) {
                        if (charSequence.charAt(i12) != this.padChar) {
                            break;
                        }
                        i12++;
                    } else {
                        if (!dateTimeParseContext.charEquals(charSequence.charAt(i12), this.padChar)) {
                            break;
                        }
                        i12++;
                    }
                }
                int i13 = this.printerParser.parse(dateTimeParseContext, charSequence.subSequence(0, length), i12);
                if (i13 != length && zIsStrict) {
                    return ~(i11 + i12);
                }
                return i13;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            int length = sb2.length();
            if (!this.printerParser.print(dateTimePrintContext, sb2)) {
                return false;
            }
            int length2 = sb2.length() - length;
            if (length2 <= this.padWidth) {
                for (int i11 = 0; i11 < this.padWidth - length2; i11++) {
                    sb2.insert(length, this.padChar);
                }
                return true;
            }
            throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + this.padWidth);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReducedPrinterParser extends NumberPrinterParser {
        static final LocalDate BASE_DATE = LocalDate.m158322of(2000, 1, 1);
        private final ChronoLocalDate baseDate;
        private final int baseValue;

        public ReducedPrinterParser(TemporalField temporalField, int i11, int i12, int i13, ChronoLocalDate chronoLocalDate) {
            super(temporalField, i11, i12, SignStyle.NOT_NEGATIVE);
            if (i11 < 1 || i11 > 10) {
                throw new IllegalArgumentException("The width must be from 1 to 10 inclusive but was " + i11);
            }
            if (i12 < 1 || i12 > 10) {
                throw new IllegalArgumentException("The maxWidth must be from 1 to 10 inclusive but was " + i12);
            }
            if (i12 < i11) {
                throw new IllegalArgumentException("The maxWidth must be greater than the width");
            }
            if (chronoLocalDate == null) {
                long j11 = i13;
                if (!temporalField.range().isValidValue(j11)) {
                    throw new IllegalArgumentException("The base value must be within the range of the field");
                }
                if (j11 + NumberPrinterParser.EXCEED_POINTS[i11] > 2147483647L) {
                    throw new DateTimeException("Unable to add printer-parser as the range exceeds the capacity of an int");
                }
            }
            this.baseValue = i13;
            this.baseDate = chronoLocalDate;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.NumberPrinterParser
        public int setValue(DateTimeParseContext dateTimeParseContext, long j11, int i11, int i12) {
            ReducedPrinterParser reducedPrinterParser;
            DateTimeParseContext dateTimeParseContext2;
            long j12;
            int i13;
            int i14;
            long j13;
            int i15 = this.baseValue;
            if (this.baseDate != null) {
                i15 = dateTimeParseContext.getEffectiveChronology().date(this.baseDate).get(this.field);
                reducedPrinterParser = this;
                dateTimeParseContext2 = dateTimeParseContext;
                j12 = j11;
                i13 = i11;
                i14 = i12;
                dateTimeParseContext2.addChronologyChangedParser(reducedPrinterParser, j12, i13, i14);
            } else {
                reducedPrinterParser = this;
                dateTimeParseContext2 = dateTimeParseContext;
                j12 = j11;
                i13 = i11;
                i14 = i12;
            }
            int i16 = i14 - i13;
            int i17 = reducedPrinterParser.minWidth;
            if (i16 != i17 || j12 < 0) {
                j13 = j12;
            } else {
                long j14 = NumberPrinterParser.EXCEED_POINTS[i17];
                long j15 = i15;
                long j16 = j15 - (j15 % j14);
                long j17 = i15 > 0 ? j16 + j12 : j16 - j12;
                j13 = j17 < j15 ? j14 + j17 : j17;
            }
            return dateTimeParseContext2.setParsedField(reducedPrinterParser.field, j13, i13, i14);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.NumberPrinterParser
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ReducedValue(");
            sb2.append(this.field);
            sb2.append(",");
            sb2.append(this.minWidth);
            sb2.append(",");
            sb2.append(this.maxWidth);
            sb2.append(",");
            Object objValueOf = this.baseDate;
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.baseValue);
            }
            sb2.append(objValueOf);
            sb2.append(")");
            return sb2.toString();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.NumberPrinterParser
        public NumberPrinterParser withFixedWidth() {
            return this.subsequentWidth == -1 ? this : new ReducedPrinterParser(this.field, this.minWidth, this.maxWidth, this.baseValue, this.baseDate, -1);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.NumberPrinterParser
        public ReducedPrinterParser withSubsequentWidth(int i11) {
            return new ReducedPrinterParser(this.field, this.minWidth, this.maxWidth, this.baseValue, this.baseDate, this.subsequentWidth + i11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.NumberPrinterParser
        public long getValue(DateTimePrintContext dateTimePrintContext, long j11) {
            long jAbs = Math.abs(j11);
            int i11 = this.baseValue;
            if (this.baseDate != null) {
                i11 = Chronology.from(dateTimePrintContext.getTemporal()).date(this.baseDate).get(this.field);
            }
            if (j11 >= i11) {
                int i12 = NumberPrinterParser.EXCEED_POINTS[this.minWidth];
                if (j11 < i11 + i12) {
                    return jAbs % i12;
                }
            }
            return jAbs % NumberPrinterParser.EXCEED_POINTS[this.maxWidth];
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.NumberPrinterParser
        public boolean isFixedWidth(DateTimeParseContext dateTimeParseContext) {
            if (!dateTimeParseContext.isStrict()) {
                return false;
            }
            return super.isFixedWidth(dateTimeParseContext);
        }

        private ReducedPrinterParser(TemporalField temporalField, int i11, int i12, int i13, ChronoLocalDate chronoLocalDate, int i14) {
            super(temporalField, i11, i12, SignStyle.NOT_NEGATIVE, i14);
            this.baseValue = i13;
            this.baseDate = chronoLocalDate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class StringLiteralPrinterParser implements DateTimePrinterParser {
        private final String literal;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            sb2.append(this.literal);
            return true;
        }

        public String toString() {
            return "'" + this.literal.replace("'", "''") + "'";
        }

        public StringLiteralPrinterParser(String str) {
            this.literal = str;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            if (i11 <= charSequence.length() && i11 >= 0) {
                String str = this.literal;
                if (!dateTimeParseContext.subSequenceEquals(charSequence, i11, str, 0, str.length())) {
                    return ~i11;
                }
                return i11 + this.literal.length();
            }
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TextPrinterParser implements DateTimePrinterParser {
        private final TemporalField field;
        private volatile NumberPrinterParser numberPrinterParser;
        private final DateTimeTextProvider provider;
        private final TextStyle textStyle;

        private NumberPrinterParser numberPrinterParser() {
            if (this.numberPrinterParser == null) {
                this.numberPrinterParser = new NumberPrinterParser(this.field, 1, 19, SignStyle.NORMAL);
            }
            return this.numberPrinterParser;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            Long value = dateTimePrintContext.getValue(this.field);
            if (value == null) {
                return false;
            }
            String text = this.provider.getText(this.field, value.longValue(), this.textStyle, dateTimePrintContext.getLocale());
            if (text == null) {
                return numberPrinterParser().print(dateTimePrintContext, sb2);
            }
            sb2.append(text);
            return true;
        }

        public String toString() {
            if (this.textStyle == TextStyle.FULL) {
                return "Text(" + this.field + ")";
            }
            return "Text(" + this.field + "," + this.textStyle + ")";
        }

        public TextPrinterParser(TemporalField temporalField, TextStyle textStyle, DateTimeTextProvider dateTimeTextProvider) {
            this.field = temporalField;
            this.textStyle = textStyle;
            this.provider = dateTimeTextProvider;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            TextStyle textStyle;
            DateTimeParseContext dateTimeParseContext2;
            CharSequence charSequence2;
            int i12;
            int length = charSequence.length();
            if (i11 >= 0 && i11 <= length) {
                if (dateTimeParseContext.isStrict()) {
                    textStyle = this.textStyle;
                } else {
                    textStyle = null;
                }
                Iterator<Map.Entry<String, Long>> textIterator = this.provider.getTextIterator(this.field, textStyle, dateTimeParseContext.getLocale());
                if (textIterator != null) {
                    while (textIterator.hasNext()) {
                        Map.Entry<String, Long> next = textIterator.next();
                        String key = next.getKey();
                        DateTimeParseContext dateTimeParseContext3 = dateTimeParseContext;
                        CharSequence charSequence3 = charSequence;
                        int i13 = i11;
                        if (dateTimeParseContext3.subSequenceEquals(key, 0, charSequence3, i13, key.length())) {
                            return dateTimeParseContext3.setParsedField(this.field, next.getValue().longValue(), i13, i13 + key.length());
                        }
                        dateTimeParseContext = dateTimeParseContext3;
                        charSequence = charSequence3;
                        i11 = i13;
                    }
                    dateTimeParseContext2 = dateTimeParseContext;
                    charSequence2 = charSequence;
                    i12 = i11;
                    if (dateTimeParseContext2.isStrict()) {
                        return ~i12;
                    }
                } else {
                    dateTimeParseContext2 = dateTimeParseContext;
                    charSequence2 = charSequence;
                    i12 = i11;
                }
                return numberPrinterParser().parse(dateTimeParseContext2, charSequence2, i12);
            }
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WeekFieldsPrinterParser implements DateTimePrinterParser {
        private final int count;
        private final char letter;

        private DateTimePrinterParser evaluate(WeekFields weekFields) {
            char c11 = this.letter;
            if (c11 == 'W') {
                return new NumberPrinterParser(weekFields.weekOfMonth(), 1, 2, SignStyle.NOT_NEGATIVE);
            }
            if (c11 == 'Y') {
                if (this.count == 2) {
                    return new ReducedPrinterParser(weekFields.weekBasedYear(), 2, 2, 0, ReducedPrinterParser.BASE_DATE);
                }
                TemporalField temporalFieldWeekBasedYear = weekFields.weekBasedYear();
                int i11 = this.count;
                return new NumberPrinterParser(temporalFieldWeekBasedYear, i11, 19, i11 < 4 ? SignStyle.NORMAL : SignStyle.EXCEEDS_PAD, -1);
            }
            if (c11 == 'c') {
                return new NumberPrinterParser(weekFields.dayOfWeek(), this.count, 2, SignStyle.NOT_NEGATIVE);
            }
            if (c11 == 'e') {
                return new NumberPrinterParser(weekFields.dayOfWeek(), this.count, 2, SignStyle.NOT_NEGATIVE);
            }
            if (c11 != 'w') {
                return null;
            }
            return new NumberPrinterParser(weekFields.weekOfWeekBasedYear(), this.count, 2, SignStyle.NOT_NEGATIVE);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Localized(");
            char c11 = this.letter;
            if (c11 == 'Y') {
                int i11 = this.count;
                if (i11 == 1) {
                    sb2.append("WeekBasedYear");
                } else if (i11 == 2) {
                    sb2.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
                } else {
                    sb2.append("WeekBasedYear,");
                    sb2.append(this.count);
                    sb2.append(",");
                    sb2.append(19);
                    sb2.append(",");
                    sb2.append(this.count < 4 ? SignStyle.NORMAL : SignStyle.EXCEEDS_PAD);
                }
            } else {
                if (c11 == 'c' || c11 == 'e') {
                    sb2.append("DayOfWeek");
                } else if (c11 == 'w') {
                    sb2.append("WeekOfWeekBasedYear");
                } else if (c11 == 'W') {
                    sb2.append("WeekOfMonth");
                }
                sb2.append(",");
                sb2.append(this.count);
            }
            sb2.append(")");
            return sb2.toString();
        }

        public WeekFieldsPrinterParser(char c11, int i11) {
            this.letter = c11;
            this.count = i11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            return evaluate(WeekFields.m158370of(dateTimeParseContext.getLocale())).parse(dateTimeParseContext, charSequence, i11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            return evaluate(WeekFields.m158370of(dateTimePrintContext.getLocale())).print(dateTimePrintContext, sb2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZoneIdPrinterParser implements DateTimePrinterParser {
        private static volatile Map.Entry<Integer, SubstringTree> cachedSubstringTree;
        private final String description;
        private final TemporalQuery<ZoneId> query;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class SubstringTree {
            final int length;
            private final Map<CharSequence, SubstringTree> substringMap;
            private final Map<String, SubstringTree> substringMapCI;

            private SubstringTree(int i11) {
                this.substringMap = new HashMap();
                this.substringMapCI = new HashMap();
                this.length = i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public SubstringTree get(CharSequence charSequence, boolean z11) {
                return z11 ? this.substringMap.get(charSequence) : this.substringMapCI.get(charSequence.toString().toLowerCase(Locale.ENGLISH));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void add(String str) {
                int length = str.length();
                int i11 = this.length;
                if (length == i11) {
                    this.substringMap.put(str, null);
                    this.substringMapCI.put(str.toLowerCase(Locale.ENGLISH), null);
                } else if (length > i11) {
                    String strSubstring = str.substring(0, i11);
                    SubstringTree substringTree = this.substringMap.get(strSubstring);
                    if (substringTree == null) {
                        substringTree = new SubstringTree(length);
                        this.substringMap.put(strSubstring, substringTree);
                        this.substringMapCI.put(strSubstring.toLowerCase(Locale.ENGLISH), substringTree);
                    }
                    substringTree.add(str);
                }
            }
        }

        private ZoneId convertToZone(Set<String> set, String str, boolean z11) {
            if (str == null) {
                return null;
            }
            if (z11) {
                if (set.contains(str)) {
                    return ZoneId.m158346of(str);
                }
                return null;
            }
            for (String str2 : set) {
                if (str2.equalsIgnoreCase(str)) {
                    return ZoneId.m158346of(str2);
                }
            }
            return null;
        }

        private static SubstringTree prepareParser(Set<String> set) {
            ArrayList arrayList = new ArrayList(set);
            Collections.sort(arrayList, DateTimeFormatterBuilder.LENGTH_SORT);
            SubstringTree substringTree = new SubstringTree(((String) arrayList.get(0)).length());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                substringTree.add((String) it.next());
            }
            return substringTree;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            ZoneId zoneId = (ZoneId) dateTimePrintContext.getValue(this.query);
            if (zoneId == null) {
                return false;
            }
            sb2.append(zoneId.getId());
            return true;
        }

        public String toString() {
            return this.description;
        }

        public ZoneIdPrinterParser(TemporalQuery<ZoneId> temporalQuery, String str) {
            this.query = temporalQuery;
            this.description = str;
        }

        private int parsePrefixedOffset(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11, int i12) {
            String upperCase = charSequence.subSequence(i11, i12).toString().toUpperCase();
            DateTimeParseContext dateTimeParseContextCopy = dateTimeParseContext.copy();
            if (i12 < charSequence.length() && dateTimeParseContext.charEquals(charSequence.charAt(i12), 'Z')) {
                dateTimeParseContext.setParsed(ZoneId.ofOffset(upperCase, ZoneOffset.UTC));
                return i12;
            }
            int i13 = OffsetIdPrinterParser.INSTANCE_ID.parse(dateTimeParseContextCopy, charSequence, i12);
            if (i13 < 0) {
                dateTimeParseContext.setParsed(ZoneId.ofOffset(upperCase, ZoneOffset.UTC));
                return i12;
            }
            dateTimeParseContext.setParsed(ZoneId.ofOffset(upperCase, ZoneOffset.ofTotalSeconds((int) dateTimeParseContextCopy.getParsed(ChronoField.OFFSET_SECONDS).longValue())));
            return i13;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            int i12;
            int length = charSequence.length();
            if (i11 <= length) {
                if (i11 == length) {
                    return ~i11;
                }
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt != '+' && cCharAt != '-') {
                    int i13 = i11 + 2;
                    if (length >= i13) {
                        char cCharAt2 = charSequence.charAt(i11 + 1);
                        if (dateTimeParseContext.charEquals(cCharAt, 'U') && dateTimeParseContext.charEquals(cCharAt2, 'T')) {
                            int i14 = i11 + 3;
                            if (length >= i14 && dateTimeParseContext.charEquals(charSequence.charAt(i13), 'C')) {
                                return parsePrefixedOffset(dateTimeParseContext, charSequence, i11, i14);
                            }
                            return parsePrefixedOffset(dateTimeParseContext, charSequence, i11, i13);
                        }
                        if (dateTimeParseContext.charEquals(cCharAt, 'G') && length >= (i12 = i11 + 3) && dateTimeParseContext.charEquals(cCharAt2, 'M') && dateTimeParseContext.charEquals(charSequence.charAt(i13), 'T')) {
                            return parsePrefixedOffset(dateTimeParseContext, charSequence, i11, i12);
                        }
                    }
                    Set<String> availableZoneIds = ZoneRulesProvider.getAvailableZoneIds();
                    int size = availableZoneIds.size();
                    Map.Entry<Integer, SubstringTree> simpleImmutableEntry = cachedSubstringTree;
                    if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                        synchronized (this) {
                            try {
                                simpleImmutableEntry = cachedSubstringTree;
                                if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                                    simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry<>(Integer.valueOf(size), prepareParser(availableZoneIds));
                                    cachedSubstringTree = simpleImmutableEntry;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    SubstringTree value = simpleImmutableEntry.getValue();
                    String str = null;
                    String str2 = null;
                    while (value != null) {
                        int i15 = value.length + i11;
                        if (i15 > length) {
                            break;
                        }
                        String string = charSequence.subSequence(i11, i15).toString();
                        value = value.get(string, dateTimeParseContext.isCaseSensitive());
                        str2 = str;
                        str = string;
                    }
                    ZoneId zoneIdConvertToZone = convertToZone(availableZoneIds, str, dateTimeParseContext.isCaseSensitive());
                    if (zoneIdConvertToZone == null) {
                        zoneIdConvertToZone = convertToZone(availableZoneIds, str2, dateTimeParseContext.isCaseSensitive());
                        if (zoneIdConvertToZone == null) {
                            if (dateTimeParseContext.charEquals(cCharAt, 'Z')) {
                                dateTimeParseContext.setParsed(ZoneOffset.UTC);
                                return i11 + 1;
                            }
                            return ~i11;
                        }
                        str = str2;
                    }
                    dateTimeParseContext.setParsed(zoneIdConvertToZone);
                    return i11 + str.length();
                }
                DateTimeParseContext dateTimeParseContextCopy = dateTimeParseContext.copy();
                int i16 = OffsetIdPrinterParser.INSTANCE_ID.parse(dateTimeParseContextCopy, charSequence, i11);
                if (i16 < 0) {
                    return i16;
                }
                dateTimeParseContext.setParsed(ZoneOffset.ofTotalSeconds((int) dateTimeParseContextCopy.getParsed(ChronoField.OFFSET_SECONDS).longValue()));
                return i16;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZoneTextPrinterParser implements DateTimePrinterParser {
        private static final Comparator<String> LENGTH_COMPARATOR = new Comparator<String>() { // from class: org.threeten.bp.format.DateTimeFormatterBuilder.ZoneTextPrinterParser.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                int length = str2.length() - str.length();
                return length == 0 ? str.compareTo(str2) : length;
            }
        };
        private final TextStyle textStyle;

        public String toString() {
            return "ZoneText(" + this.textStyle + ")";
        }

        public ZoneTextPrinterParser(TextStyle textStyle) {
            this.textStyle = (TextStyle) Jdk8Methods.requireNonNull(textStyle, "textStyle");
        }

        private int parseOffset(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11, String str) {
            int length = str.length();
            int i12 = i11 + length;
            if (i12 >= charSequence.length()) {
                dateTimeParseContext.setParsed(ZoneId.m158346of(str));
                return i12;
            }
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt != '+' && cCharAt != '-') {
                dateTimeParseContext.setParsed(ZoneId.m158346of(str));
                return i12;
            }
            DateTimeParseContext dateTimeParseContextCopy = dateTimeParseContext.copy();
            try {
                int i13 = OffsetIdPrinterParser.INSTANCE_ID_ZERO.parse(dateTimeParseContextCopy, charSequence, i12);
                if (i13 < 0) {
                    dateTimeParseContext.setParsed(ZoneId.m158346of(str));
                    return i12;
                }
                ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds((int) dateTimeParseContextCopy.getParsed(ChronoField.OFFSET_SECONDS).longValue());
                dateTimeParseContext.setParsed(length == 0 ? zoneOffsetOfTotalSeconds : ZoneId.ofOffset(str, zoneOffsetOfTotalSeconds));
                return i13;
            } catch (DateTimeException unused) {
                return ~i11;
            }
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            int i12;
            int length = charSequence.length();
            if (i11 <= length) {
                if (i11 == length) {
                    return ~i11;
                }
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt != '+' && cCharAt != '-') {
                    if (dateTimeParseContext.subSequenceEquals(charSequence, i11, "GMT", 0, 3)) {
                        return parseOffset(dateTimeParseContext, charSequence, i11, "GMT");
                    }
                    if (dateTimeParseContext.subSequenceEquals(charSequence, i11, C41784a.f151568a, 0, 3)) {
                        return parseOffset(dateTimeParseContext, charSequence, i11, C41784a.f151568a);
                    }
                    if (dateTimeParseContext.subSequenceEquals(charSequence, i11, "UT", 0, 2)) {
                        return parseOffset(dateTimeParseContext, charSequence, i11, "UT");
                    }
                    TreeMap treeMap = new TreeMap(LENGTH_COMPARATOR);
                    for (String str : ZoneId.getAvailableZoneIds()) {
                        treeMap.put(str, str);
                        TimeZone timeZone = TimeZone.getTimeZone(str);
                        if (this.textStyle.asNormal() == TextStyle.FULL) {
                            i12 = 1;
                        } else {
                            i12 = 0;
                        }
                        String displayName = timeZone.getDisplayName(false, i12, dateTimeParseContext.getLocale());
                        if (str.startsWith("Etc/") || (!displayName.startsWith("GMT+") && !displayName.startsWith("GMT+"))) {
                            treeMap.put(displayName, str);
                        }
                        String displayName2 = timeZone.getDisplayName(true, i12, dateTimeParseContext.getLocale());
                        if (str.startsWith("Etc/") || (!displayName2.startsWith("GMT+") && !displayName2.startsWith("GMT+"))) {
                            treeMap.put(displayName2, str);
                        }
                    }
                    for (Map.Entry entry : treeMap.entrySet()) {
                        String str2 = (String) entry.getKey();
                        if (dateTimeParseContext.subSequenceEquals(charSequence, i11, str2, 0, str2.length())) {
                            dateTimeParseContext.setParsed(ZoneId.m158346of((String) entry.getValue()));
                            return i11 + str2.length();
                        }
                    }
                    if (cCharAt == 'Z') {
                        dateTimeParseContext.setParsed(ZoneOffset.UTC);
                        return i11 + 1;
                    }
                    return ~i11;
                }
                if (i11 + 6 > length) {
                    return ~i11;
                }
                return parseOffset(dateTimeParseContext, charSequence, i11, "");
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            boolean zIsDaylightSavings;
            ZoneId zoneId = (ZoneId) dateTimePrintContext.getValue(TemporalQueries.zoneId());
            int i11 = 0;
            if (zoneId == null) {
                return false;
            }
            if (zoneId.normalized() instanceof ZoneOffset) {
                sb2.append(zoneId.getId());
                return true;
            }
            TemporalAccessor temporal = dateTimePrintContext.getTemporal();
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            if (temporal.isSupported(chronoField)) {
                zIsDaylightSavings = zoneId.getRules().isDaylightSavings(Instant.ofEpochSecond(temporal.getLong(chronoField)));
            } else {
                zIsDaylightSavings = false;
            }
            TimeZone timeZone = TimeZone.getTimeZone(zoneId.getId());
            if (this.textStyle.asNormal() == TextStyle.FULL) {
                i11 = 1;
            }
            sb2.append(timeZone.getDisplayName(zIsDaylightSavings, i11, dateTimePrintContext.getLocale()));
            return true;
        }
    }

    public DateTimeFormatterBuilder() {
        this.active = this;
        this.printerParsers = new ArrayList();
        this.valueParserIndex = -1;
        this.parent = null;
        this.optional = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void parseField(char c11, int i11, TemporalField temporalField) {
        if (c11 != 'Q') {
            if (c11 == 'S') {
                appendFraction(ChronoField.NANO_OF_SECOND, i11, i11, false);
                return;
            }
            if (c11 == 'a') {
                if (i11 == 1) {
                    appendText(temporalField, TextStyle.SHORT);
                    return;
                }
                throw new IllegalArgumentException("Too many pattern letters: " + c11);
            }
            if (c11 != 'h' && c11 != 'k' && c11 != 'm') {
                if (c11 != 'q') {
                    if (c11 != 's') {
                        if (c11 == 'u' || c11 == 'y') {
                            if (i11 == 2) {
                                appendValueReduced(temporalField, 2, 2, ReducedPrinterParser.BASE_DATE);
                                return;
                            } else if (i11 < 4) {
                                appendValue(temporalField, i11, 19, SignStyle.NORMAL);
                                return;
                            } else {
                                appendValue(temporalField, i11, 19, SignStyle.EXCEEDS_PAD);
                                return;
                            }
                        }
                        switch (c11) {
                            case 'D':
                                if (i11 == 1) {
                                    appendValue(temporalField);
                                    return;
                                } else {
                                    if (i11 <= 3) {
                                        appendValue(temporalField, i11);
                                        return;
                                    }
                                    throw new IllegalArgumentException("Too many pattern letters: " + c11);
                                }
                            case 'E':
                            case 'G':
                                if (i11 == 1 || i11 == 2 || i11 == 3) {
                                    appendText(temporalField, TextStyle.SHORT);
                                    return;
                                }
                                if (i11 == 4) {
                                    appendText(temporalField, TextStyle.FULL);
                                    return;
                                } else {
                                    if (i11 == 5) {
                                        appendText(temporalField, TextStyle.NARROW);
                                        return;
                                    }
                                    throw new IllegalArgumentException("Too many pattern letters: " + c11);
                                }
                            case 'F':
                                if (i11 == 1) {
                                    appendValue(temporalField);
                                    return;
                                }
                                throw new IllegalArgumentException("Too many pattern letters: " + c11);
                            default:
                                switch (c11) {
                                    case 'K':
                                        break;
                                    case 'L':
                                        break;
                                    case 'M':
                                        break;
                                    default:
                                        switch (c11) {
                                            case 'c':
                                                if (i11 == 1) {
                                                    appendInternal(new WeekFieldsPrinterParser('c', i11));
                                                    return;
                                                }
                                                if (i11 == 2) {
                                                    throw new IllegalArgumentException("Invalid number of pattern letters: " + c11);
                                                }
                                                if (i11 == 3) {
                                                    appendText(temporalField, TextStyle.SHORT_STANDALONE);
                                                    return;
                                                }
                                                if (i11 == 4) {
                                                    appendText(temporalField, TextStyle.FULL_STANDALONE);
                                                    return;
                                                } else {
                                                    if (i11 == 5) {
                                                        appendText(temporalField, TextStyle.NARROW_STANDALONE);
                                                        return;
                                                    }
                                                    throw new IllegalArgumentException("Too many pattern letters: " + c11);
                                                }
                                            case 'd':
                                                break;
                                            case 'e':
                                                if (i11 == 1 || i11 == 2) {
                                                    appendInternal(new WeekFieldsPrinterParser('e', i11));
                                                    return;
                                                }
                                                if (i11 == 3) {
                                                    appendText(temporalField, TextStyle.SHORT);
                                                    return;
                                                }
                                                if (i11 == 4) {
                                                    appendText(temporalField, TextStyle.FULL);
                                                    return;
                                                } else {
                                                    if (i11 == 5) {
                                                        appendText(temporalField, TextStyle.NARROW);
                                                        return;
                                                    }
                                                    throw new IllegalArgumentException("Too many pattern letters: " + c11);
                                                }
                                            default:
                                                if (i11 == 1) {
                                                    appendValue(temporalField);
                                                    return;
                                                } else {
                                                    appendValue(temporalField, i11);
                                                    return;
                                                }
                                        }
                                }
                            case 'H':
                                if (i11 != 1) {
                                    appendValue(temporalField);
                                    return;
                                } else {
                                    if (i11 == 2) {
                                        appendValue(temporalField, i11);
                                        return;
                                    }
                                    throw new IllegalArgumentException("Too many pattern letters: " + c11);
                                }
                        }
                    }
                }
                if (i11 == 1) {
                    appendValue(temporalField);
                    return;
                }
                if (i11 == 2) {
                    appendValue(temporalField, 2);
                    return;
                }
                if (i11 == 3) {
                    appendText(temporalField, TextStyle.SHORT_STANDALONE);
                    return;
                }
                if (i11 == 4) {
                    appendText(temporalField, TextStyle.FULL_STANDALONE);
                    return;
                } else {
                    if (i11 == 5) {
                        appendText(temporalField, TextStyle.NARROW_STANDALONE);
                        return;
                    }
                    throw new IllegalArgumentException("Too many pattern letters: " + c11);
                }
            }
            if (i11 != 1) {
            }
        }
        if (i11 == 1) {
            appendValue(temporalField);
            return;
        }
        if (i11 == 2) {
            appendValue(temporalField, 2);
            return;
        }
        if (i11 == 3) {
            appendText(temporalField, TextStyle.SHORT);
            return;
        }
        if (i11 == 4) {
            appendText(temporalField, TextStyle.FULL);
        } else {
            if (i11 == 5) {
                appendText(temporalField, TextStyle.NARROW);
                return;
            }
            throw new IllegalArgumentException("Too many pattern letters: " + c11);
        }
    }

    private void parsePattern(String str) {
        int i11;
        int i12 = 0;
        while (i12 < str.length()) {
            char cCharAt = str.charAt(i12);
            if ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z')) {
                int i13 = i12 + 1;
                while (i13 < str.length() && str.charAt(i13) == cCharAt) {
                    i13++;
                }
                int i14 = i13 - i12;
                if (cCharAt == 'p') {
                    if (i13 >= str.length() || (((cCharAt = str.charAt(i13)) < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z'))) {
                        i11 = i14;
                        i14 = 0;
                    } else {
                        int i15 = i13 + 1;
                        while (i15 < str.length() && str.charAt(i15) == cCharAt) {
                            i15++;
                        }
                        i11 = i15 - i13;
                        i13 = i15;
                    }
                    if (i14 == 0) {
                        throw new IllegalArgumentException("Pad letter 'p' must be followed by valid pad pattern: " + str);
                    }
                    padNext(i14);
                    i14 = i11;
                }
                TemporalField temporalField = FIELD_MAP.get(Character.valueOf(cCharAt));
                if (temporalField != null) {
                    parseField(cCharAt, i14, temporalField);
                } else if (cCharAt == 'z') {
                    if (i14 > 4) {
                        throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                    }
                    if (i14 == 4) {
                        appendZoneText(TextStyle.FULL);
                    } else {
                        appendZoneText(TextStyle.SHORT);
                    }
                } else if (cCharAt != 'V') {
                    String str2 = "+0000";
                    if (cCharAt == 'Z') {
                        if (i14 < 4) {
                            appendOffset("+HHMM", "+0000");
                        } else if (i14 == 4) {
                            appendLocalizedOffset(TextStyle.FULL);
                        } else {
                            if (i14 != 5) {
                                throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                            }
                            appendOffset("+HH:MM:ss", "Z");
                        }
                    } else if (cCharAt == 'O') {
                        if (i14 == 1) {
                            appendLocalizedOffset(TextStyle.SHORT);
                        } else {
                            if (i14 != 4) {
                                throw new IllegalArgumentException("Pattern letter count must be 1 or 4: " + cCharAt);
                            }
                            appendLocalizedOffset(TextStyle.FULL);
                        }
                    } else if (cCharAt == 'X') {
                        if (i14 > 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        appendOffset(OffsetIdPrinterParser.PATTERNS[i14 + (i14 == 1 ? 0 : 1)], "Z");
                    } else if (cCharAt == 'x') {
                        if (i14 > 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        if (i14 == 1) {
                            str2 = "+00";
                        } else if (i14 % 2 != 0) {
                            str2 = "+00:00";
                        }
                        appendOffset(OffsetIdPrinterParser.PATTERNS[i14 + (i14 == 1 ? 0 : 1)], str2);
                    } else if (cCharAt == 'W') {
                        if (i14 > 1) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        appendInternal(new WeekFieldsPrinterParser('W', i14));
                    } else if (cCharAt == 'w') {
                        if (i14 > 2) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        appendInternal(new WeekFieldsPrinterParser('w', i14));
                    } else {
                        if (cCharAt != 'Y') {
                            throw new IllegalArgumentException("Unknown pattern letter: " + cCharAt);
                        }
                        appendInternal(new WeekFieldsPrinterParser('Y', i14));
                    }
                } else {
                    if (i14 != 2) {
                        throw new IllegalArgumentException("Pattern letter count must be 2: " + cCharAt);
                    }
                    appendZoneId();
                }
                i12 = i13 - 1;
            } else if (cCharAt == '\'') {
                int i16 = i12 + 1;
                int i17 = i16;
                while (i17 < str.length()) {
                    if (str.charAt(i17) == '\'') {
                        int i18 = i17 + 1;
                        if (i18 >= str.length() || str.charAt(i18) != '\'') {
                            break;
                        } else {
                            i17 = i18;
                        }
                    }
                    i17++;
                }
                if (i17 >= str.length()) {
                    throw new IllegalArgumentException("Pattern ends with an incomplete string literal: " + str);
                }
                String strSubstring = str.substring(i16, i17);
                if (strSubstring.length() == 0) {
                    appendLiteral('\'');
                } else {
                    appendLiteral(strSubstring.replace("''", "'"));
                }
                i12 = i17;
            } else if (cCharAt == '[') {
                optionalStart();
            } else if (cCharAt == ']') {
                if (this.active.parent == null) {
                    throw new IllegalArgumentException("Pattern invalid as it contains ] without previous [");
                }
                optionalEnd();
            } else {
                if (cCharAt == '{' || cCharAt == '}' || cCharAt == '#') {
                    throw new IllegalArgumentException("Pattern includes reserved character: '" + cCharAt + "'");
                }
                appendLiteral(cCharAt);
            }
            i12++;
        }
    }

    public DateTimeFormatterBuilder appendInstant() {
        appendInternal(new InstantPrinterParser(-2));
        return this;
    }

    public DateTimeFormatterBuilder appendLiteral(char c11) {
        appendInternal(new CharLiteralPrinterParser(c11));
        return this;
    }

    public DateTimeFormatterBuilder appendText(TemporalField temporalField) {
        return appendText(temporalField, TextStyle.FULL);
    }

    public DateTimeFormatterBuilder appendValue(TemporalField temporalField) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        appendValue(new NumberPrinterParser(temporalField, 1, 19, SignStyle.NORMAL));
        return this;
    }

    public DateTimeFormatterBuilder appendValueReduced(TemporalField temporalField, int i11, int i12, int i13) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        appendValue(new ReducedPrinterParser(temporalField, i11, i12, i13, null));
        return this;
    }

    public DateTimeFormatterBuilder appendZoneText(TextStyle textStyle) {
        appendInternal(new ZoneTextPrinterParser(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder padNext(int i11) {
        return padNext(i11, C34207e.f129636e);
    }

    public DateTimeFormatter toFormatter() {
        return toFormatter(Locale.getDefault());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.format.DateTimeFormatterBuilder$4 */
    public static /* synthetic */ class C387054 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$format$SignStyle;

        static {
            int[] iArr = new int[SignStyle.values().length];
            $SwitchMap$org$threeten$bp$format$SignStyle = iArr;
            try {
                iArr[SignStyle.EXCEEDS_PAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$format$SignStyle[SignStyle.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$format$SignStyle[SignStyle.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$format$SignStyle[SignStyle.NOT_NEGATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SettingsParser implements DateTimePrinterParser {
        SENSITIVE,
        INSENSITIVE,
        STRICT,
        LENIENT;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public boolean print(DateTimePrintContext dateTimePrintContext, StringBuilder sb2) {
            return true;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.DateTimePrinterParser
        public int parse(DateTimeParseContext dateTimeParseContext, CharSequence charSequence, int i11) {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            return i11;
                        }
                        dateTimeParseContext.setStrict(false);
                        return i11;
                    }
                    dateTimeParseContext.setStrict(true);
                    return i11;
                }
                dateTimeParseContext.setCaseSensitive(false);
                return i11;
            }
            dateTimeParseContext.setCaseSensitive(true);
            return i11;
        }

        @Override // java.lang.Enum
        public String toString() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            return "ParseStrict(false)";
                        }
                        throw new IllegalStateException("Unreachable");
                    }
                    return "ParseStrict(true)";
                }
                return "ParseCaseSensitive(false)";
            }
            return "ParseCaseSensitive(true)";
        }
    }

    static {
        HashMap map = new HashMap();
        FIELD_MAP = map;
        map.put('G', ChronoField.ERA);
        map.put('y', ChronoField.YEAR_OF_ERA);
        map.put('u', ChronoField.YEAR);
        TemporalField temporalField = IsoFields.QUARTER_OF_YEAR;
        map.put('Q', temporalField);
        map.put('q', temporalField);
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        map.put('M', chronoField);
        map.put('L', chronoField);
        map.put('D', ChronoField.DAY_OF_YEAR);
        map.put('d', ChronoField.DAY_OF_MONTH);
        map.put('F', ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        map.put('E', chronoField2);
        map.put('c', chronoField2);
        map.put('e', chronoField2);
        map.put('a', ChronoField.AMPM_OF_DAY);
        map.put('H', ChronoField.HOUR_OF_DAY);
        map.put('k', ChronoField.CLOCK_HOUR_OF_DAY);
        map.put('K', ChronoField.HOUR_OF_AMPM);
        map.put('h', ChronoField.CLOCK_HOUR_OF_AMPM);
        map.put('m', ChronoField.MINUTE_OF_HOUR);
        map.put('s', ChronoField.SECOND_OF_MINUTE);
        ChronoField chronoField3 = ChronoField.NANO_OF_SECOND;
        map.put('S', chronoField3);
        map.put('A', ChronoField.MILLI_OF_DAY);
        map.put('n', chronoField3);
        map.put('N', ChronoField.NANO_OF_DAY);
        LENGTH_SORT = new Comparator<String>() { // from class: org.threeten.bp.format.DateTimeFormatterBuilder.3
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return str.length() == str2.length() ? str.compareTo(str2) : str.length() - str2.length();
            }
        };
    }

    private int appendInternal(DateTimePrinterParser dateTimePrinterParser) {
        Jdk8Methods.requireNonNull(dateTimePrinterParser, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.active;
        int i11 = dateTimeFormatterBuilder.padNextWidth;
        if (i11 > 0) {
            if (dateTimePrinterParser != null) {
                dateTimePrinterParser = new PadPrinterParserDecorator(dateTimePrinterParser, i11, dateTimeFormatterBuilder.padNextChar);
            }
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.active;
            dateTimeFormatterBuilder2.padNextWidth = 0;
            dateTimeFormatterBuilder2.padNextChar = (char) 0;
        }
        this.active.printerParsers.add(dateTimePrinterParser);
        this.active.valueParserIndex = -1;
        return r4.printerParsers.size() - 1;
    }

    public static String getLocalizedDateTimePattern(FormatStyle formatStyle, FormatStyle formatStyle2, Chronology chronology, Locale locale) {
        Jdk8Methods.requireNonNull(locale, "locale");
        Jdk8Methods.requireNonNull(chronology, "chrono");
        if (formatStyle == null && formatStyle2 == null) {
            throw new IllegalArgumentException("Either dateStyle or timeStyle must be non-null");
        }
        DateFormat dateTimeInstance = formatStyle != null ? formatStyle2 != null ? DateFormat.getDateTimeInstance(formatStyle.ordinal(), formatStyle2.ordinal(), locale) : DateFormat.getDateInstance(formatStyle.ordinal(), locale) : DateFormat.getTimeInstance(formatStyle2.ordinal(), locale);
        if (dateTimeInstance instanceof SimpleDateFormat) {
            return ((SimpleDateFormat) dateTimeInstance).toPattern();
        }
        throw new IllegalArgumentException("Unable to determine pattern");
    }

    public DateTimeFormatterBuilder append(DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        appendInternal(dateTimeFormatter.toPrinterParser(false));
        return this;
    }

    public DateTimeFormatterBuilder appendChronologyId() {
        appendInternal(new ChronoPrinterParser(null));
        return this;
    }

    public DateTimeFormatterBuilder appendChronologyText(TextStyle textStyle) {
        Jdk8Methods.requireNonNull(textStyle, "textStyle");
        appendInternal(new ChronoPrinterParser(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder appendFraction(TemporalField temporalField, int i11, int i12, boolean z11) {
        appendInternal(new FractionPrinterParser(temporalField, i11, i12, z11));
        return this;
    }

    public DateTimeFormatterBuilder appendInstant(int i11) {
        if (i11 >= -1 && i11 <= 9) {
            appendInternal(new InstantPrinterParser(i11));
            return this;
        }
        throw new IllegalArgumentException("Invalid fractional digits: " + i11);
    }

    public DateTimeFormatterBuilder appendLiteral(String str) {
        Jdk8Methods.requireNonNull(str, "literal");
        if (str.length() > 0) {
            if (str.length() == 1) {
                appendInternal(new CharLiteralPrinterParser(str.charAt(0)));
                return this;
            }
            appendInternal(new StringLiteralPrinterParser(str));
        }
        return this;
    }

    public DateTimeFormatterBuilder appendLocalized(FormatStyle formatStyle, FormatStyle formatStyle2) {
        if (formatStyle == null && formatStyle2 == null) {
            throw new IllegalArgumentException("Either the date or time style must be non-null");
        }
        appendInternal(new LocalizedPrinterParser(formatStyle, formatStyle2));
        return this;
    }

    public DateTimeFormatterBuilder appendLocalizedOffset(TextStyle textStyle) {
        Jdk8Methods.requireNonNull(textStyle, "style");
        if (textStyle != TextStyle.FULL && textStyle != TextStyle.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        appendInternal(new LocalizedOffsetPrinterParser(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder appendOffset(String str, String str2) {
        appendInternal(new OffsetIdPrinterParser(str2, str));
        return this;
    }

    public DateTimeFormatterBuilder appendOffsetId() {
        appendInternal(OffsetIdPrinterParser.INSTANCE_ID);
        return this;
    }

    public DateTimeFormatterBuilder appendOptional(DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        appendInternal(dateTimeFormatter.toPrinterParser(true));
        return this;
    }

    public DateTimeFormatterBuilder appendPattern(String str) {
        Jdk8Methods.requireNonNull(str, "pattern");
        parsePattern(str);
        return this;
    }

    public DateTimeFormatterBuilder appendText(TemporalField temporalField, TextStyle textStyle) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        Jdk8Methods.requireNonNull(textStyle, "textStyle");
        appendInternal(new TextPrinterParser(temporalField, textStyle, DateTimeTextProvider.getInstance()));
        return this;
    }

    public DateTimeFormatterBuilder appendZoneId() {
        appendInternal(new ZoneIdPrinterParser(TemporalQueries.zoneId(), "ZoneId()"));
        return this;
    }

    public DateTimeFormatterBuilder appendZoneOrOffsetId() {
        appendInternal(new ZoneIdPrinterParser(TemporalQueries.zone(), "ZoneOrOffsetId()"));
        return this;
    }

    public DateTimeFormatterBuilder appendZoneRegionId() {
        appendInternal(new ZoneIdPrinterParser(QUERY_REGION_ONLY, "ZoneRegionId()"));
        return this;
    }

    public DateTimeFormatterBuilder appendZoneText(TextStyle textStyle, Set<ZoneId> set) {
        Jdk8Methods.requireNonNull(set, "preferredZones");
        appendInternal(new ZoneTextPrinterParser(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder optionalEnd() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.active;
        if (dateTimeFormatterBuilder.parent == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (dateTimeFormatterBuilder.printerParsers.size() <= 0) {
            this.active = this.active.parent;
            return this;
        }
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.active;
        CompositePrinterParser compositePrinterParser = new CompositePrinterParser(dateTimeFormatterBuilder2.printerParsers, dateTimeFormatterBuilder2.optional);
        this.active = this.active.parent;
        appendInternal(compositePrinterParser);
        return this;
    }

    public DateTimeFormatterBuilder optionalStart() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.active;
        dateTimeFormatterBuilder.valueParserIndex = -1;
        this.active = new DateTimeFormatterBuilder(dateTimeFormatterBuilder, true);
        return this;
    }

    public DateTimeFormatterBuilder padNext(int i11, char c11) {
        if (i11 < 1) {
            throw new IllegalArgumentException("The pad width must be at least one but was " + i11);
        }
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.active;
        dateTimeFormatterBuilder.padNextWidth = i11;
        dateTimeFormatterBuilder.padNextChar = c11;
        dateTimeFormatterBuilder.valueParserIndex = -1;
        return this;
    }

    public DateTimeFormatterBuilder parseCaseInsensitive() {
        appendInternal(SettingsParser.INSENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder parseCaseSensitive() {
        appendInternal(SettingsParser.SENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder parseDefaulting(TemporalField temporalField, long j11) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        appendInternal(new DefaultingParser(temporalField, j11));
        return this;
    }

    public DateTimeFormatterBuilder parseLenient() {
        appendInternal(SettingsParser.LENIENT);
        return this;
    }

    public DateTimeFormatterBuilder parseStrict() {
        appendInternal(SettingsParser.STRICT);
        return this;
    }

    public DateTimeFormatter toFormatter(Locale locale) {
        Jdk8Methods.requireNonNull(locale, "locale");
        while (this.active.parent != null) {
            optionalEnd();
        }
        return new DateTimeFormatter(new CompositePrinterParser(this.printerParsers, false), locale, DecimalStyle.STANDARD, ResolverStyle.SMART, null, null, null);
    }

    public DateTimeFormatterBuilder appendValue(TemporalField temporalField, int i11) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        if (i11 >= 1 && i11 <= 19) {
            appendValue(new NumberPrinterParser(temporalField, i11, i11, SignStyle.NOT_NEGATIVE));
            return this;
        }
        throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i11);
    }

    public DateTimeFormatterBuilder appendValueReduced(TemporalField temporalField, int i11, int i12, ChronoLocalDate chronoLocalDate) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        Jdk8Methods.requireNonNull(chronoLocalDate, "baseDate");
        appendValue(new ReducedPrinterParser(temporalField, i11, i12, 0, chronoLocalDate));
        return this;
    }

    public DateTimeFormatterBuilder appendText(TemporalField temporalField, Map<Long, String> map) {
        Jdk8Methods.requireNonNull(temporalField, "field");
        Jdk8Methods.requireNonNull(map, "textLookup");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        TextStyle textStyle = TextStyle.FULL;
        final SimpleDateTimeTextProvider.LocaleStore localeStore = new SimpleDateTimeTextProvider.LocaleStore(Collections.singletonMap(textStyle, linkedHashMap));
        appendInternal(new TextPrinterParser(temporalField, textStyle, new DateTimeTextProvider() { // from class: org.threeten.bp.format.DateTimeFormatterBuilder.2
            @Override // org.threeten.p836bp.format.DateTimeTextProvider
            public String getText(TemporalField temporalField2, long j11, TextStyle textStyle2, Locale locale) {
                return localeStore.getText(j11, textStyle2);
            }

            @Override // org.threeten.p836bp.format.DateTimeTextProvider
            public Iterator<Map.Entry<String, Long>> getTextIterator(TemporalField temporalField2, TextStyle textStyle2, Locale locale) {
                return localeStore.getTextIterator(textStyle2);
            }
        }));
        return this;
    }

    private DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder, boolean z11) {
        this.active = this;
        this.printerParsers = new ArrayList();
        this.valueParserIndex = -1;
        this.parent = dateTimeFormatterBuilder;
        this.optional = z11;
    }

    public DateTimeFormatterBuilder appendValue(TemporalField temporalField, int i11, int i12, SignStyle signStyle) {
        if (i11 == i12 && signStyle == SignStyle.NOT_NEGATIVE) {
            return appendValue(temporalField, i12);
        }
        Jdk8Methods.requireNonNull(temporalField, "field");
        Jdk8Methods.requireNonNull(signStyle, "signStyle");
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i11);
        }
        if (i12 < 1 || i12 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i12);
        }
        if (i12 >= i11) {
            appendValue(new NumberPrinterParser(temporalField, i11, i12, signStyle));
            return this;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
    }

    public DateTimeFormatter toFormatter(ResolverStyle resolverStyle) {
        return toFormatter().withResolverStyle(resolverStyle);
    }

    private DateTimeFormatterBuilder appendValue(NumberPrinterParser numberPrinterParser) {
        NumberPrinterParser numberPrinterParserWithFixedWidth;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.active;
        int i11 = dateTimeFormatterBuilder.valueParserIndex;
        if (i11 >= 0 && (dateTimeFormatterBuilder.printerParsers.get(i11) instanceof NumberPrinterParser)) {
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.active;
            int i12 = dateTimeFormatterBuilder2.valueParserIndex;
            NumberPrinterParser numberPrinterParser2 = (NumberPrinterParser) dateTimeFormatterBuilder2.printerParsers.get(i12);
            int i13 = numberPrinterParser.minWidth;
            int i14 = numberPrinterParser.maxWidth;
            if (i13 == i14 && numberPrinterParser.signStyle == SignStyle.NOT_NEGATIVE) {
                numberPrinterParserWithFixedWidth = numberPrinterParser2.withSubsequentWidth(i14);
                appendInternal(numberPrinterParser.withFixedWidth());
                this.active.valueParserIndex = i12;
            } else {
                numberPrinterParserWithFixedWidth = numberPrinterParser2.withFixedWidth();
                this.active.valueParserIndex = appendInternal(numberPrinterParser);
            }
            this.active.printerParsers.set(i12, numberPrinterParserWithFixedWidth);
            return this;
        }
        this.active.valueParserIndex = appendInternal(numberPrinterParser);
        return this;
    }
}
