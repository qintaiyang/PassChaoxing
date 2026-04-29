package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.joda.time.Chronology;
import org.joda.time.DateTime;
import org.joda.time.DateTimeUtils;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.joda.time.LocalTime;
import org.joda.time.MutableDateTime;
import org.joda.time.ReadWritableInstant;
import org.joda.time.ReadableInstant;
import org.joda.time.ReadablePartial;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DateTimeFormatter {
    private final Chronology iChrono;
    private final int iDefaultYear;
    private final Locale iLocale;
    private final boolean iOffsetParsed;
    private final InternalParser iParser;
    private final Integer iPivotYear;
    private final InternalPrinter iPrinter;
    private final DateTimeZone iZone;

    public DateTimeFormatter(DateTimePrinter dateTimePrinter, DateTimeParser dateTimeParser) {
        this(DateTimePrinterInternalPrinter.m158121of(dateTimePrinter), DateTimeParserInternalParser.m158120of(dateTimeParser));
    }

    public String print(ReadableInstant readableInstant) {
        StringBuilder sb2 = new StringBuilder(requirePrinter().estimatePrintedLength());
        try {
            printTo((Appendable) sb2, readableInstant);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public void printTo(StringBuffer stringBuffer, ReadableInstant readableInstant) {
        try {
            printTo((Appendable) stringBuffer, readableInstant);
        } catch (IOException unused) {
        }
    }

    public DateTimeFormatter withPivotYear(Integer num) {
        Integer num2 = this.iPivotYear;
        return (num2 == null ? Long.MIN_VALUE : (long) num2.intValue()) == (num != null ? (long) num.intValue() : Long.MIN_VALUE) ? this : new DateTimeFormatter(this.iPrinter, this.iParser, this.iLocale, this.iOffsetParsed, this.iChrono, this.iZone, num, this.iDefaultYear);
    }

    public DateTimeFormatter(InternalPrinter internalPrinter, InternalParser internalParser) {
        this.iPrinter = internalPrinter;
        this.iParser = internalParser;
        this.iLocale = null;
        this.iOffsetParsed = false;
        this.iChrono = null;
        this.iZone = null;
        this.iPivotYear = null;
        this.iDefaultYear = 2000;
    }

    private InternalParser requireParser() {
        InternalParser internalParser = this.iParser;
        if (internalParser != null) {
            return internalParser;
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    private InternalPrinter requirePrinter() {
        InternalPrinter internalPrinter = this.iPrinter;
        if (internalPrinter != null) {
            return internalPrinter;
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    @Deprecated
    public Chronology getChronolgy() {
        return this.iChrono;
    }

    public Chronology getChronology() {
        return this.iChrono;
    }

    public int getDefaultYear() {
        return this.iDefaultYear;
    }

    public Locale getLocale() {
        return this.iLocale;
    }

    public DateTimeParser getParser() {
        return InternalParserDateTimeParser.m158122of(this.iParser);
    }

    public InternalParser getParser0() {
        return this.iParser;
    }

    public Integer getPivotYear() {
        return this.iPivotYear;
    }

    public DateTimePrinter getPrinter() {
        return InternalPrinterDateTimePrinter.m158123of(this.iPrinter);
    }

    public InternalPrinter getPrinter0() {
        return this.iPrinter;
    }

    public DateTimeZone getZone() {
        return this.iZone;
    }

    public boolean isOffsetParsed() {
        return this.iOffsetParsed;
    }

    public boolean isParser() {
        return this.iParser != null;
    }

    public boolean isPrinter() {
        return this.iPrinter != null;
    }

    public void printTo(StringBuilder sb2, ReadableInstant readableInstant) {
        try {
            printTo((Appendable) sb2, readableInstant);
        } catch (IOException unused) {
        }
    }

    public DateTimeFormatter withChronology(Chronology chronology) {
        return this.iChrono == chronology ? this : new DateTimeFormatter(this.iPrinter, this.iParser, this.iLocale, this.iOffsetParsed, chronology, this.iZone, this.iPivotYear, this.iDefaultYear);
    }

    public DateTimeFormatter withDefaultYear(int i11) {
        return new DateTimeFormatter(this.iPrinter, this.iParser, this.iLocale, this.iOffsetParsed, this.iChrono, this.iZone, this.iPivotYear, i11);
    }

    public DateTimeFormatter withOffsetParsed() {
        return this.iOffsetParsed ? this : new DateTimeFormatter(this.iPrinter, this.iParser, this.iLocale, true, this.iChrono, null, this.iPivotYear, this.iDefaultYear);
    }

    public DateTimeFormatter withZone(DateTimeZone dateTimeZone) {
        return this.iZone == dateTimeZone ? this : new DateTimeFormatter(this.iPrinter, this.iParser, this.iLocale, false, this.iChrono, dateTimeZone, this.iPivotYear, this.iDefaultYear);
    }

    public DateTimeFormatter withZoneUTC() {
        return withZone(DateTimeZone.UTC);
    }

    private Chronology selectChronology(Chronology chronology) {
        Chronology chronology2 = DateTimeUtils.getChronology(chronology);
        Chronology chronology3 = this.iChrono;
        if (chronology3 != null) {
            chronology2 = chronology3;
        }
        DateTimeZone dateTimeZone = this.iZone;
        if (dateTimeZone != null) {
            return chronology2.withZone(dateTimeZone);
        }
        return chronology2;
    }

    public DateTime parseDateTime(String str) {
        InternalParser internalParserRequireParser = requireParser();
        Chronology chronologySelectChronology = selectChronology(null);
        DateTimeParserBucket dateTimeParserBucket = new DateTimeParserBucket(0L, chronologySelectChronology, this.iLocale, this.iPivotYear, this.iDefaultYear);
        int into = internalParserRequireParser.parseInto(dateTimeParserBucket, str, 0);
        if (into >= 0) {
            if (into >= str.length()) {
                long jComputeMillis = dateTimeParserBucket.computeMillis(true, str);
                if (this.iOffsetParsed && dateTimeParserBucket.getOffsetInteger() != null) {
                    chronologySelectChronology = chronologySelectChronology.withZone(DateTimeZone.forOffsetMillis(dateTimeParserBucket.getOffsetInteger().intValue()));
                } else if (dateTimeParserBucket.getZone() != null) {
                    chronologySelectChronology = chronologySelectChronology.withZone(dateTimeParserBucket.getZone());
                }
                DateTime dateTime = new DateTime(jComputeMillis, chronologySelectChronology);
                DateTimeZone dateTimeZone = this.iZone;
                if (dateTimeZone != null) {
                    return dateTime.withZone(dateTimeZone);
                }
                return dateTime;
            }
        } else {
            into = ~into;
        }
        throw new IllegalArgumentException(FormatUtils.createErrorMessage(str, into));
    }

    public int parseInto(ReadWritableInstant readWritableInstant, String str, int i11) {
        InternalParser internalParserRequireParser = requireParser();
        if (readWritableInstant != null) {
            long millis = readWritableInstant.getMillis();
            Chronology chronology = readWritableInstant.getChronology();
            int i12 = DateTimeUtils.getChronology(chronology).year().get(millis);
            Chronology chronologySelectChronology = selectChronology(chronology);
            DateTimeParserBucket dateTimeParserBucket = new DateTimeParserBucket(millis + chronology.getZone().getOffset(millis), chronologySelectChronology, this.iLocale, this.iPivotYear, i12);
            int into = internalParserRequireParser.parseInto(dateTimeParserBucket, str, i11);
            readWritableInstant.setMillis(dateTimeParserBucket.computeMillis(false, str));
            if (this.iOffsetParsed && dateTimeParserBucket.getOffsetInteger() != null) {
                chronologySelectChronology = chronologySelectChronology.withZone(DateTimeZone.forOffsetMillis(dateTimeParserBucket.getOffsetInteger().intValue()));
            } else if (dateTimeParserBucket.getZone() != null) {
                chronologySelectChronology = chronologySelectChronology.withZone(dateTimeParserBucket.getZone());
            }
            readWritableInstant.setChronology(chronologySelectChronology);
            DateTimeZone dateTimeZone = this.iZone;
            if (dateTimeZone != null) {
                readWritableInstant.setZone(dateTimeZone);
            }
            return into;
        }
        throw new IllegalArgumentException("Instant must not be null");
    }

    public LocalDate parseLocalDate(String str) {
        return parseLocalDateTime(str).toLocalDate();
    }

    public LocalDateTime parseLocalDateTime(String str) {
        InternalParser internalParserRequireParser = requireParser();
        Chronology chronologyWithUTC = selectChronology(null).withUTC();
        DateTimeParserBucket dateTimeParserBucket = new DateTimeParserBucket(0L, chronologyWithUTC, this.iLocale, this.iPivotYear, this.iDefaultYear);
        int into = internalParserRequireParser.parseInto(dateTimeParserBucket, str, 0);
        if (into >= 0) {
            if (into >= str.length()) {
                long jComputeMillis = dateTimeParserBucket.computeMillis(true, str);
                if (dateTimeParserBucket.getOffsetInteger() != null) {
                    chronologyWithUTC = chronologyWithUTC.withZone(DateTimeZone.forOffsetMillis(dateTimeParserBucket.getOffsetInteger().intValue()));
                } else if (dateTimeParserBucket.getZone() != null) {
                    chronologyWithUTC = chronologyWithUTC.withZone(dateTimeParserBucket.getZone());
                }
                return new LocalDateTime(jComputeMillis, chronologyWithUTC);
            }
        } else {
            into = ~into;
        }
        throw new IllegalArgumentException(FormatUtils.createErrorMessage(str, into));
    }

    public LocalTime parseLocalTime(String str) {
        return parseLocalDateTime(str).toLocalTime();
    }

    public long parseMillis(String str) {
        return new DateTimeParserBucket(0L, selectChronology(this.iChrono), this.iLocale, this.iPivotYear, this.iDefaultYear).doParseMillis(requireParser(), str);
    }

    public MutableDateTime parseMutableDateTime(String str) {
        InternalParser internalParserRequireParser = requireParser();
        Chronology chronologySelectChronology = selectChronology(null);
        DateTimeParserBucket dateTimeParserBucket = new DateTimeParserBucket(0L, chronologySelectChronology, this.iLocale, this.iPivotYear, this.iDefaultYear);
        int into = internalParserRequireParser.parseInto(dateTimeParserBucket, str, 0);
        if (into >= 0) {
            if (into >= str.length()) {
                long jComputeMillis = dateTimeParserBucket.computeMillis(true, str);
                if (this.iOffsetParsed && dateTimeParserBucket.getOffsetInteger() != null) {
                    chronologySelectChronology = chronologySelectChronology.withZone(DateTimeZone.forOffsetMillis(dateTimeParserBucket.getOffsetInteger().intValue()));
                } else if (dateTimeParserBucket.getZone() != null) {
                    chronologySelectChronology = chronologySelectChronology.withZone(dateTimeParserBucket.getZone());
                }
                MutableDateTime mutableDateTime = new MutableDateTime(jComputeMillis, chronologySelectChronology);
                DateTimeZone dateTimeZone = this.iZone;
                if (dateTimeZone != null) {
                    mutableDateTime.setZone(dateTimeZone);
                }
                return mutableDateTime;
            }
        } else {
            into = ~into;
        }
        throw new IllegalArgumentException(FormatUtils.createErrorMessage(str, into));
    }

    public void printTo(Writer writer, ReadableInstant readableInstant) throws IOException {
        printTo((Appendable) writer, readableInstant);
    }

    public DateTimeFormatter withLocale(Locale locale) {
        if (locale != getLocale() && (locale == null || !locale.equals(getLocale()))) {
            return new DateTimeFormatter(this.iPrinter, this.iParser, locale, this.iOffsetParsed, this.iChrono, this.iZone, this.iPivotYear, this.iDefaultYear);
        }
        return this;
    }

    public String print(long j11) {
        StringBuilder sb2 = new StringBuilder(requirePrinter().estimatePrintedLength());
        try {
            printTo((Appendable) sb2, j11);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public void printTo(Appendable appendable, ReadableInstant readableInstant) throws IOException {
        printTo(appendable, DateTimeUtils.getInstantMillis(readableInstant), DateTimeUtils.getInstantChronology(readableInstant));
    }

    public DateTimeFormatter withPivotYear(int i11) {
        return withPivotYear(Integer.valueOf(i11));
    }

    public String print(ReadablePartial readablePartial) {
        StringBuilder sb2 = new StringBuilder(requirePrinter().estimatePrintedLength());
        try {
            printTo((Appendable) sb2, readablePartial);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public void printTo(StringBuffer stringBuffer, long j11) {
        try {
            printTo((Appendable) stringBuffer, j11);
        } catch (IOException unused) {
        }
    }

    public void printTo(StringBuilder sb2, long j11) {
        try {
            printTo((Appendable) sb2, j11);
        } catch (IOException unused) {
        }
    }

    public void printTo(Writer writer, long j11) throws IOException {
        printTo((Appendable) writer, j11);
    }

    public void printTo(Appendable appendable, long j11) throws IOException {
        printTo(appendable, j11, null);
    }

    private DateTimeFormatter(InternalPrinter internalPrinter, InternalParser internalParser, Locale locale, boolean z11, Chronology chronology, DateTimeZone dateTimeZone, Integer num, int i11) {
        this.iPrinter = internalPrinter;
        this.iParser = internalParser;
        this.iLocale = locale;
        this.iOffsetParsed = z11;
        this.iChrono = chronology;
        this.iZone = dateTimeZone;
        this.iPivotYear = num;
        this.iDefaultYear = i11;
    }

    public void printTo(StringBuffer stringBuffer, ReadablePartial readablePartial) {
        try {
            printTo((Appendable) stringBuffer, readablePartial);
        } catch (IOException unused) {
        }
    }

    public void printTo(StringBuilder sb2, ReadablePartial readablePartial) {
        try {
            printTo((Appendable) sb2, readablePartial);
        } catch (IOException unused) {
        }
    }

    public void printTo(Writer writer, ReadablePartial readablePartial) throws IOException {
        printTo((Appendable) writer, readablePartial);
    }

    public void printTo(Appendable appendable, ReadablePartial readablePartial) throws IOException {
        InternalPrinter internalPrinterRequirePrinter = requirePrinter();
        if (readablePartial != null) {
            internalPrinterRequirePrinter.printTo(appendable, readablePartial, this.iLocale);
            return;
        }
        throw new IllegalArgumentException("The partial must not be null");
    }

    private void printTo(Appendable appendable, long j11, Chronology chronology) throws IOException {
        long j12 = j11;
        InternalPrinter internalPrinterRequirePrinter = requirePrinter();
        Chronology chronologySelectChronology = selectChronology(chronology);
        DateTimeZone zone = chronologySelectChronology.getZone();
        int offset = zone.getOffset(j12);
        long j13 = offset;
        long j14 = j12 + j13;
        if ((j12 ^ j14) >= 0 || (j13 ^ j12) < 0) {
            j12 = j14;
        } else {
            zone = DateTimeZone.UTC;
            offset = 0;
        }
        internalPrinterRequirePrinter.printTo(appendable, j12, chronologySelectChronology.withUTC(), offset, zone, this.iLocale);
    }
}
