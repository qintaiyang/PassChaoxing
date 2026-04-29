package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.joda.time.Chronology;
import org.joda.time.DateTimeZone;
import org.joda.time.ReadablePartial;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface DateTimePrinter {
    int estimatePrintedLength();

    void printTo(Writer writer, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException;

    void printTo(Writer writer, ReadablePartial readablePartial, Locale locale) throws IOException;

    void printTo(StringBuffer stringBuffer, long j11, Chronology chronology, int i11, DateTimeZone dateTimeZone, Locale locale);

    void printTo(StringBuffer stringBuffer, ReadablePartial readablePartial, Locale locale);
}
