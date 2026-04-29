package org.joda.time.field;

import java.util.Locale;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.ReadablePartial;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BaseDateTimeField extends DateTimeField {
    private final DateTimeFieldType iType;

    @Override // org.joda.time.DateTimeField
    public long add(long j11, int i11) {
        return getDurationField().add(j11, i11);
    }

    @Override // org.joda.time.DateTimeField
    public long addWrapField(long j11, int i11) {
        return set(j11, FieldUtils.getWrappedValue(get(j11), i11, getMinimumValue(j11), getMaximumValue(j11)));
    }

    @Override // org.joda.time.DateTimeField
    public abstract int get(long j11);

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(long j11, Locale locale) {
        return getAsShortText(get(j11), locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(long j11, Locale locale) {
        return getAsText(get(j11), locale);
    }

    @Override // org.joda.time.DateTimeField
    public abstract DurationField getDurationField();

    @Override // org.joda.time.DateTimeField
    public int getLeapAmount(long j11) {
        return 0;
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getLeapDurationField() {
        return null;
    }

    @Override // org.joda.time.DateTimeField
    public abstract int getMaximumValue();

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(long j11) {
        return getMaximumValue();
    }

    @Override // org.joda.time.DateTimeField
    public abstract int getMinimumValue();

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(long j11) {
        return getMinimumValue();
    }

    @Override // org.joda.time.DateTimeField
    public abstract DurationField getRangeDurationField();

    @Override // org.joda.time.DateTimeField
    public boolean isLeap(long j11) {
        return false;
    }

    @Override // org.joda.time.DateTimeField
    public final boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.DateTimeField
    public abstract long roundFloor(long j11);

    @Override // org.joda.time.DateTimeField
    public abstract long set(long j11, int i11);

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        FieldUtils.verifyValueBounds(this, i12, getMinimumValue(readablePartial, iArr), getMaximumValue(readablePartial, iArr));
        iArr[i11] = i12;
        while (true) {
            i11++;
            if (i11 >= readablePartial.size()) {
                return iArr;
            }
            DateTimeField field = readablePartial.getField(i11);
            if (iArr[i11] > field.getMaximumValue(readablePartial, iArr)) {
                iArr[i11] = field.getMaximumValue(readablePartial, iArr);
            }
            if (iArr[i11] < field.getMinimumValue(readablePartial, iArr)) {
                iArr[i11] = field.getMinimumValue(readablePartial, iArr);
            }
        }
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j11, long j12) {
        return getDurationField().add(j11, j12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r13 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        r2 = getMinimumValue(r10, r12);
        r3 = r12[r11];
        r4 = r3 + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r4 < r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        r12[r11] = (int) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (r11 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        r13 = r13 - ((r2 - 1) - r3);
        r12[r11] = getMaximumValue(r10, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        r0 = r10.getField(r11 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (getRangeDurationField().getType() != r0.getDurationField().getType()) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        throw new java.lang.IllegalArgumentException("Fields invalid for add");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        r13 = r13 - ((r2 - 1) - r12[r11]);
        r12 = r0.addWrapPartial(r10, r11 - 1, r12, -1);
        r12[r11] = getMaximumValue(r10, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b9, code lost:
    
        return set(r10, r11, r12, r12[r11]);
     */
    @Override // org.joda.time.DateTimeField
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] addWrapPartial(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        if (i12 != 0) {
            DateTimeField field = null;
            while (true) {
                if (i12 <= 0) {
                    break;
                }
                int maximumValue = getMaximumValue(readablePartial, iArr);
                int i13 = iArr[i11];
                long j11 = i13 + i12;
                if (j11 <= maximumValue) {
                    iArr[i11] = (int) j11;
                    break;
                }
                if (field == null) {
                    if (i11 == 0) {
                        i12 -= (maximumValue + 1) - i13;
                        iArr[i11] = getMinimumValue(readablePartial, iArr);
                    } else {
                        field = readablePartial.getField(i11 - 1);
                        if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                            throw new IllegalArgumentException("Fields invalid for add");
                        }
                    }
                }
                i12 -= (maximumValue + 1) - iArr[i11];
                iArr = field.addWrapPartial(readablePartial, i11 - 1, iArr, 1);
                iArr[i11] = getMinimumValue(readablePartial, iArr);
            }
        } else {
            return iArr;
        }
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsShortText(long j11) {
        return getAsShortText(j11, (Locale) null);
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsText(long j11) {
        return getAsText(j11, (Locale) null);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial) {
        return getMaximumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial) {
        return getMinimumValue();
    }

    @Override // org.joda.time.DateTimeField
    public final String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.DateTimeField
    public final DateTimeFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.DateTimeField
    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }

    public BaseDateTimeField(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            this.iType = dateTimeFieldType;
            return;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r13 >= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r3 = getMinimumValue(r10, r12);
        r4 = r12[r11] + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r4 < r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        r12[r11] = (int) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r0 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r11 == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        r0 = r10.getField(r11 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (getRangeDurationField().getType() != r0.getDurationField().getType()) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        throw new java.lang.IllegalArgumentException("Fields invalid for add");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        throw new java.lang.IllegalArgumentException("Maximum value exceeded for add");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
    
        r13 = r13 - ((r3 - 1) - r12[r11]);
        r12 = r0.add(r10, r11 - 1, r12, -1);
        r12[r11] = getMaximumValue(r10, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        return set(r10, r11, r12, r12[r11]);
     */
    @Override // org.joda.time.DateTimeField
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] add(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        if (i12 != 0) {
            DateTimeField field = null;
            while (true) {
                if (i12 <= 0) {
                    break;
                }
                int maximumValue = getMaximumValue(readablePartial, iArr);
                long j11 = iArr[i11] + i12;
                if (j11 <= maximumValue) {
                    iArr[i11] = (int) j11;
                    break;
                }
                if (field == null) {
                    if (i11 != 0) {
                        field = readablePartial.getField(i11 - 1);
                        if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                            throw new IllegalArgumentException("Fields invalid for add");
                        }
                    } else {
                        throw new IllegalArgumentException("Maximum value exceeded for add");
                    }
                }
                i12 -= (maximumValue + 1) - iArr[i11];
                iArr = field.add(readablePartial, i11 - 1, iArr, 1);
                iArr[i11] = getMinimumValue(readablePartial, iArr);
            }
        } else {
            return iArr;
        }
    }

    public int convertText(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(getType(), str);
        }
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(ReadablePartial readablePartial, int i11, Locale locale) {
        return getAsShortText(i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(ReadablePartial readablePartial, int i11, Locale locale) {
        return getAsText(i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getDifference(long j11, long j12) {
        return getDurationField().getDifference(j11, j12);
    }

    @Override // org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j11, long j12) {
        return getDurationField().getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumShortTextLength(Locale locale) {
        return getMaximumTextLength(locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumTextLength(Locale locale) {
        int maximumValue = getMaximumValue();
        if (maximumValue >= 0) {
            if (maximumValue < 10) {
                return 1;
            }
            if (maximumValue < 100) {
                return 2;
            }
            if (maximumValue < 1000) {
                return 3;
            }
        }
        return Integer.toString(maximumValue).length();
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        return getMaximumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        return getMinimumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public long remainder(long j11) {
        return j11 - roundFloor(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long roundCeiling(long j11) {
        long jRoundFloor = roundFloor(j11);
        if (jRoundFloor != j11) {
            return add(jRoundFloor, 1);
        }
        return j11;
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfCeiling(long j11) {
        long jRoundFloor = roundFloor(j11);
        long jRoundCeiling = roundCeiling(j11);
        if (jRoundCeiling - j11 <= j11 - jRoundFloor) {
            return jRoundCeiling;
        }
        return jRoundFloor;
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfEven(long j11) {
        long jRoundFloor = roundFloor(j11);
        long jRoundCeiling = roundCeiling(j11);
        long j12 = j11 - jRoundFloor;
        long j13 = jRoundCeiling - j11;
        if (j12 >= j13 && (j13 < j12 || (get(jRoundCeiling) & 1) == 0)) {
            return jRoundCeiling;
        }
        return jRoundFloor;
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfFloor(long j11) {
        long jRoundFloor = roundFloor(j11);
        long jRoundCeiling = roundCeiling(j11);
        if (j11 - jRoundFloor <= jRoundCeiling - j11) {
            return jRoundFloor;
        }
        return jRoundCeiling;
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapField(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        return set(readablePartial, i11, iArr, FieldUtils.getWrappedValue(iArr[i11], i12, getMinimumValue(readablePartial), getMaximumValue(readablePartial)));
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        return getAsShortText(readablePartial, readablePartial.get(getType()), locale);
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsText(ReadablePartial readablePartial, Locale locale) {
        return getAsText(readablePartial, readablePartial.get(getType()), locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(int i11, Locale locale) {
        return getAsText(i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(int i11, Locale locale) {
        return Integer.toString(i11);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j11, String str, Locale locale) {
        return set(j11, convertText(str, locale));
    }

    @Override // org.joda.time.DateTimeField
    public final long set(long j11, String str) {
        return set(j11, str, null);
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i11, int[] iArr, String str, Locale locale) {
        return set(readablePartial, i11, iArr, convertText(str, locale));
    }
}
