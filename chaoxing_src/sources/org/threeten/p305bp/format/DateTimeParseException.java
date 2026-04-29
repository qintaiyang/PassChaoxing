package org.threeten.p305bp.format;

import org.threeten.p305bp.DateTimeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DateTimeParseException extends DateTimeException {
    private static final long serialVersionUID = 4304633501674722597L;
    private final int errorIndex;
    private final String parsedString;

    public DateTimeParseException(String str, CharSequence charSequence, int i9) {
        super(str);
        this.parsedString = charSequence.toString();
        this.errorIndex = i9;
    }

    public int getErrorIndex() {
        return this.errorIndex;
    }

    public String getParsedString() {
        return this.parsedString;
    }

    public DateTimeParseException(String str, CharSequence charSequence, int i9, Throwable th) {
        super(str, th);
        this.parsedString = charSequence.toString();
        this.errorIndex = i9;
    }
}
