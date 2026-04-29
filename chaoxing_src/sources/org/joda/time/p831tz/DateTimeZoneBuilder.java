package org.joda.time.p831tz;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import kotlinx.coroutines.internal.C37080y;
import org.joda.time.Chronology;
import org.joda.time.DateTime;
import org.joda.time.DateTimeUtils;
import org.joda.time.DateTimeZone;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DateTimeZoneBuilder {
    private final ArrayList<RuleSet> iRuleSets = new ArrayList<>(10);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DSTZone extends DateTimeZone {
        private static final long serialVersionUID = 6941492635554961361L;
        final Recurrence iEndRecurrence;
        final int iStandardOffset;
        final Recurrence iStartRecurrence;

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DSTZone) {
                DSTZone dSTZone = (DSTZone) obj;
                if (getID().equals(dSTZone.getID()) && this.iStandardOffset == dSTZone.iStandardOffset && this.iStartRecurrence.equals(dSTZone.iStartRecurrence) && this.iEndRecurrence.equals(dSTZone.iEndRecurrence)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        private Recurrence findMatchingRecurrence(long j11) {
            long next;
            int i11 = this.iStandardOffset;
            Recurrence recurrence = this.iStartRecurrence;
            Recurrence recurrence2 = this.iEndRecurrence;
            try {
                next = recurrence.next(j11, i11, recurrence2.getSaveMillis());
            } catch (ArithmeticException | IllegalArgumentException unused) {
                next = j11;
            }
            try {
                j11 = recurrence2.next(j11, i11, recurrence.getSaveMillis());
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return next > j11 ? recurrence : recurrence2;
        }

        public static DSTZone readFrom(DataInput dataInput, String str) throws IOException {
            return new DSTZone(str, (int) DateTimeZoneBuilder.readMillis(dataInput), Recurrence.readFrom(dataInput), Recurrence.readFrom(dataInput));
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j11) {
            return this.iStandardOffset + findMatchingRecurrence(j11).getSaveMillis();
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j11) {
            return this.iStandardOffset;
        }

        @Override // org.joda.time.DateTimeZone
        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.iStandardOffset), this.iStartRecurrence, this.iEndRecurrence});
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j11) {
            long next;
            int i11 = this.iStandardOffset;
            Recurrence recurrence = this.iStartRecurrence;
            Recurrence recurrence2 = this.iEndRecurrence;
            try {
                next = recurrence.next(j11, i11, recurrence2.getSaveMillis());
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            if (j11 > 0 && next < 0) {
                next = j11;
            }
            try {
                long next2 = recurrence2.next(j11, i11, recurrence.getSaveMillis());
                if (j11 <= 0 || next2 >= 0) {
                    j11 = next2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return next > j11 ? j11 : next;
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j11) {
            long jPrevious;
            long j12 = j11 + 1;
            int i11 = this.iStandardOffset;
            Recurrence recurrence = this.iStartRecurrence;
            Recurrence recurrence2 = this.iEndRecurrence;
            try {
                jPrevious = recurrence.previous(j12, i11, recurrence2.getSaveMillis());
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            if (j12 < 0 && jPrevious > 0) {
                jPrevious = j12;
            }
            try {
                long jPrevious2 = recurrence2.previous(j12, i11, recurrence.getSaveMillis());
                if (j12 >= 0 || jPrevious2 <= 0) {
                    j12 = jPrevious2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            if (jPrevious <= j12) {
                jPrevious = j12;
            }
            return jPrevious - 1;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            DateTimeZoneBuilder.writeMillis(dataOutput, this.iStandardOffset);
            this.iStartRecurrence.writeTo(dataOutput);
            this.iEndRecurrence.writeTo(dataOutput);
        }

        public DSTZone(String str, int i11, Recurrence recurrence, Recurrence recurrence2) {
            super(str);
            this.iStandardOffset = i11;
            this.iStartRecurrence = recurrence;
            this.iEndRecurrence = recurrence2;
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j11) {
            return findMatchingRecurrence(j11).getNameKey();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OfYear {
        final boolean iAdvance;
        final int iDayOfMonth;
        final int iDayOfWeek;
        final int iMillisOfDay;
        final char iMode;
        final int iMonthOfYear;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OfYear) {
                OfYear ofYear = (OfYear) obj;
                if (this.iMode == ofYear.iMode && this.iMonthOfYear == ofYear.iMonthOfYear && this.iDayOfMonth == ofYear.iDayOfMonth && this.iDayOfWeek == ofYear.iDayOfWeek && this.iAdvance == ofYear.iAdvance && this.iMillisOfDay == ofYear.iMillisOfDay) {
                    return true;
                }
            }
            return false;
        }

        public static OfYear readFrom(DataInput dataInput) throws IOException {
            return new OfYear((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) DateTimeZoneBuilder.readMillis(dataInput));
        }

        private long setDayOfMonth(Chronology chronology, long j11) {
            if (this.iDayOfMonth >= 0) {
                return chronology.dayOfMonth().set(j11, this.iDayOfMonth);
            }
            return chronology.dayOfMonth().add(chronology.monthOfYear().add(chronology.dayOfMonth().set(j11, 1), 1), this.iDayOfMonth);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Character.valueOf(this.iMode), Integer.valueOf(this.iMonthOfYear), Integer.valueOf(this.iDayOfMonth), Integer.valueOf(this.iDayOfWeek), Boolean.valueOf(this.iAdvance), Integer.valueOf(this.iMillisOfDay)});
        }

        public long next(long j11, int i11, int i12) {
            char c11 = this.iMode;
            if (c11 == 'w') {
                i11 += i12;
            } else if (c11 != 's') {
                i11 = 0;
            }
            long j12 = i11;
            long j13 = j11 + j12;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long dayOfMonthNext = setDayOfMonthNext(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j13, this.iMonthOfYear), 0), Math.min(this.iMillisOfDay, 86399999)));
            if (this.iDayOfWeek != 0) {
                dayOfMonthNext = setDayOfWeek(instanceUTC, dayOfMonthNext);
                if (dayOfMonthNext <= j13) {
                    dayOfMonthNext = setDayOfWeek(instanceUTC, setDayOfMonthNext(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(dayOfMonthNext, 1), this.iMonthOfYear)));
                }
            } else if (dayOfMonthNext <= j13) {
                dayOfMonthNext = setDayOfMonthNext(instanceUTC, instanceUTC.year().add(dayOfMonthNext, 1));
            }
            return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(dayOfMonthNext, 0), this.iMillisOfDay) - j12;
        }

        public long previous(long j11, int i11, int i12) {
            char c11 = this.iMode;
            if (c11 == 'w') {
                i11 += i12;
            } else if (c11 != 's') {
                i11 = 0;
            }
            long j12 = i11;
            long j13 = j11 + j12;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long dayOfMonthPrevious = setDayOfMonthPrevious(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j13, this.iMonthOfYear), 0), this.iMillisOfDay));
            if (this.iDayOfWeek != 0) {
                dayOfMonthPrevious = setDayOfWeek(instanceUTC, dayOfMonthPrevious);
                if (dayOfMonthPrevious >= j13) {
                    dayOfMonthPrevious = setDayOfWeek(instanceUTC, setDayOfMonthPrevious(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(dayOfMonthPrevious, -1), this.iMonthOfYear)));
                }
            } else if (dayOfMonthPrevious >= j13) {
                dayOfMonthPrevious = setDayOfMonthPrevious(instanceUTC, instanceUTC.year().add(dayOfMonthPrevious, -1));
            }
            return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(dayOfMonthPrevious, 0), this.iMillisOfDay) - j12;
        }

        public long setInstant(int i11, int i12, int i13) {
            char c11 = this.iMode;
            if (c11 == 'w') {
                i12 += i13;
            } else if (c11 != 's') {
                i12 = 0;
            }
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long dayOfMonth = setDayOfMonth(instanceUTC, instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(instanceUTC.year().set(0L, i11), this.iMonthOfYear), this.iMillisOfDay));
            if (this.iDayOfWeek != 0) {
                dayOfMonth = setDayOfWeek(instanceUTC, dayOfMonth);
            }
            return dayOfMonth - i12;
        }

        public String toString() {
            return "[OfYear]\nMode: " + this.iMode + "\nMonthOfYear: " + this.iMonthOfYear + "\nDayOfMonth: " + this.iDayOfMonth + "\nDayOfWeek: " + this.iDayOfWeek + "\nAdvanceDayOfWeek: " + this.iAdvance + "\nMillisOfDay: " + this.iMillisOfDay + '\n';
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            dataOutput.writeByte(this.iMode);
            dataOutput.writeByte(this.iMonthOfYear);
            dataOutput.writeByte(this.iDayOfMonth);
            dataOutput.writeByte(this.iDayOfWeek);
            dataOutput.writeBoolean(this.iAdvance);
            DateTimeZoneBuilder.writeMillis(dataOutput, this.iMillisOfDay);
        }

        public OfYear(char c11, int i11, int i12, int i13, boolean z11, int i14) {
            if (c11 != 'u' && c11 != 'w' && c11 != 's') {
                throw new IllegalArgumentException("Unknown mode: " + c11);
            }
            this.iMode = c11;
            this.iMonthOfYear = i11;
            this.iDayOfMonth = i12;
            this.iDayOfWeek = i13;
            this.iAdvance = z11;
            this.iMillisOfDay = i14;
        }

        private long setDayOfMonthNext(Chronology chronology, long j11) {
            try {
                return setDayOfMonth(chronology, j11);
            } catch (IllegalArgumentException e11) {
                if (this.iMonthOfYear == 2 && this.iDayOfMonth == 29) {
                    while (!chronology.year().isLeap(j11)) {
                        j11 = chronology.year().add(j11, 1);
                    }
                    return setDayOfMonth(chronology, j11);
                }
                throw e11;
            }
        }

        private long setDayOfMonthPrevious(Chronology chronology, long j11) {
            try {
                return setDayOfMonth(chronology, j11);
            } catch (IllegalArgumentException e11) {
                if (this.iMonthOfYear == 2 && this.iDayOfMonth == 29) {
                    while (!chronology.year().isLeap(j11)) {
                        j11 = chronology.year().add(j11, -1);
                    }
                    return setDayOfMonth(chronology, j11);
                }
                throw e11;
            }
        }

        private long setDayOfWeek(Chronology chronology, long j11) {
            int i11 = this.iDayOfWeek - chronology.dayOfWeek().get(j11);
            if (i11 != 0) {
                if (this.iAdvance) {
                    if (i11 < 0) {
                        i11 += 7;
                    }
                } else if (i11 > 0) {
                    i11 -= 7;
                }
                return chronology.dayOfWeek().add(j11, i11);
            }
            return j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PrecalculatedZone extends DateTimeZone {
        private static final long serialVersionUID = 7811976468055766265L;
        private final String[] iNameKeys;
        private final int[] iStandardOffsets;
        private final DSTZone iTailZone;
        private final long[] iTransitions;
        private final int[] iWallOffsets;

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PrecalculatedZone) {
                PrecalculatedZone precalculatedZone = (PrecalculatedZone) obj;
                if (getID().equals(precalculatedZone.getID()) && Arrays.equals(this.iTransitions, precalculatedZone.iTransitions) && Arrays.equals(this.iNameKeys, precalculatedZone.iNameKeys) && Arrays.equals(this.iWallOffsets, precalculatedZone.iWallOffsets) && Arrays.equals(this.iStandardOffsets, precalculatedZone.iStandardOffsets)) {
                    DSTZone dSTZone = this.iTailZone;
                    DSTZone dSTZone2 = precalculatedZone.iTailZone;
                    if (dSTZone != null ? dSTZone.equals(dSTZone2) : dSTZone2 == null) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        public static PrecalculatedZone create(String str, boolean z11, ArrayList<Transition> arrayList, DSTZone dSTZone) {
            DSTZone dSTZone2;
            int[] iArr;
            int[] iArr2;
            String[] strArr;
            int i11;
            int size = arrayList.size();
            if (size == 0) {
                throw new IllegalArgumentException();
            }
            long[] jArr = new long[size];
            int[] iArr3 = new int[size];
            int[] iArr4 = new int[size];
            String[] strArr2 = new String[size];
            int i12 = 0;
            Transition transition = null;
            int i13 = 0;
            while (i13 < size) {
                Transition transition2 = arrayList.get(i13);
                if (!transition2.isTransitionFrom(transition)) {
                    throw new IllegalArgumentException(str);
                }
                jArr[i13] = transition2.getMillis();
                iArr3[i13] = transition2.getWallOffset();
                iArr4[i13] = transition2.getStandardOffset();
                strArr2[i13] = transition2.getNameKey();
                i13++;
                transition = transition2;
            }
            String[] strArr3 = new String[5];
            for (String[] strArr4 : new DateFormatSymbols(Locale.ENGLISH).getZoneStrings()) {
                if (strArr4 != null && strArr4.length == 5 && str.equals(strArr4[0])) {
                    strArr3 = strArr4;
                }
            }
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            while (i12 < size - 1) {
                String str2 = strArr2[i12];
                int i14 = i12 + 1;
                String str3 = strArr2[i14];
                long j11 = iArr3[i12];
                int i15 = size;
                int i16 = i12;
                long j12 = iArr3[i14];
                long j13 = iArr4[i16];
                long j14 = iArr4[i14];
                Period period = new Period(jArr[i16], jArr[i14], PeriodType.yearMonthDay(), instanceUTC);
                ISOChronology iSOChronology = instanceUTC;
                if (j11 != j12 && j13 == j14 && str2.equals(str3) && period.getYears() == 0 && period.getMonths() > 4 && period.getMonths() < 8 && str2.equals(strArr3[2]) && str2.equals(strArr3[4])) {
                    if (ZoneInfoLogger.verbose()) {
                        System.out.println("Fixing duplicate name key - " + str3);
                        PrintStream printStream = System.out;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("     - ");
                        iArr = iArr3;
                        iArr2 = iArr4;
                        sb2.append(new DateTime(jArr[i16], iSOChronology));
                        sb2.append(" - ");
                        strArr = strArr2;
                        sb2.append(new DateTime(jArr[i14], iSOChronology));
                        printStream.println(sb2.toString());
                    } else {
                        iArr = iArr3;
                        iArr2 = iArr4;
                        strArr = strArr2;
                    }
                    if (j11 > j12) {
                        strArr[i16] = (str2 + "-Summer").intern();
                    } else {
                        strArr[i14] = (str3 + "-Summer").intern();
                        i11 = i14;
                        i12 = i11 + 1;
                        instanceUTC = iSOChronology;
                        strArr2 = strArr;
                        iArr3 = iArr;
                        iArr4 = iArr2;
                        size = i15;
                    }
                } else {
                    iArr = iArr3;
                    iArr2 = iArr4;
                    strArr = strArr2;
                }
                i11 = i16;
                i12 = i11 + 1;
                instanceUTC = iSOChronology;
                strArr2 = strArr;
                iArr3 = iArr;
                iArr4 = iArr2;
                size = i15;
            }
            int[] iArr5 = iArr3;
            int[] iArr6 = iArr4;
            String[] strArr5 = strArr2;
            if (dSTZone == null || !dSTZone.iStartRecurrence.getNameKey().equals(dSTZone.iEndRecurrence.getNameKey())) {
                dSTZone2 = dSTZone;
            } else {
                if (ZoneInfoLogger.verbose()) {
                    System.out.println("Fixing duplicate recurrent name key - " + dSTZone.iStartRecurrence.getNameKey());
                }
                dSTZone2 = dSTZone.iStartRecurrence.getSaveMillis() > 0 ? new DSTZone(dSTZone.getID(), dSTZone.iStandardOffset, dSTZone.iStartRecurrence.renameAppend("-Summer"), dSTZone.iEndRecurrence) : new DSTZone(dSTZone.getID(), dSTZone.iStandardOffset, dSTZone.iStartRecurrence, dSTZone.iEndRecurrence.renameAppend("-Summer"));
            }
            return new PrecalculatedZone(z11 ? str : "", jArr, iArr5, iArr6, strArr5, dSTZone2);
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return this.iNameKeys[iBinarySearch];
            }
            int i11 = ~iBinarySearch;
            if (i11 < jArr.length) {
                return i11 > 0 ? this.iNameKeys[i11 - 1] : C41784a.f151568a;
            }
            DSTZone dSTZone = this.iTailZone;
            return dSTZone == null ? this.iNameKeys[i11 - 1] : dSTZone.getNameKey(j11);
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return this.iWallOffsets[iBinarySearch];
            }
            int i11 = ~iBinarySearch;
            if (i11 >= jArr.length) {
                DSTZone dSTZone = this.iTailZone;
                return dSTZone == null ? this.iWallOffsets[i11 - 1] : dSTZone.getOffset(j11);
            }
            if (i11 > 0) {
                return this.iWallOffsets[i11 - 1];
            }
            return 0;
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch >= 0) {
                return this.iStandardOffsets[iBinarySearch];
            }
            int i11 = ~iBinarySearch;
            if (i11 >= jArr.length) {
                DSTZone dSTZone = this.iTailZone;
                return dSTZone == null ? this.iStandardOffsets[i11 - 1] : dSTZone.getStandardOffset(j11);
            }
            if (i11 > 0) {
                return this.iStandardOffsets[i11 - 1];
            }
            return 0;
        }

        public boolean isCachable() {
            if (this.iTailZone != null) {
                return true;
            }
            long[] jArr = this.iTransitions;
            if (jArr.length <= 1) {
                return false;
            }
            double d11 = 0.0d;
            int i11 = 0;
            for (int i12 = 1; i12 < jArr.length; i12++) {
                long j11 = jArr[i12] - jArr[i12 - 1];
                if (j11 < 63158400000L) {
                    d11 += j11;
                    i11++;
                }
            }
            return i11 > 0 && (d11 / ((double) i11)) / 8.64E7d >= 25.0d;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            int i11 = iBinarySearch >= 0 ? iBinarySearch + 1 : ~iBinarySearch;
            if (i11 < jArr.length) {
                return jArr[i11];
            }
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone == null) {
                return j11;
            }
            long j12 = jArr[jArr.length - 1];
            if (j11 < j12) {
                j11 = j12;
            }
            return dSTZone.nextTransition(j11);
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j11) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j11);
            if (iBinarySearch < 0) {
                int i11 = ~iBinarySearch;
                if (i11 >= jArr.length) {
                    DSTZone dSTZone = this.iTailZone;
                    if (dSTZone != null) {
                        long jPreviousTransition = dSTZone.previousTransition(j11);
                        if (jPreviousTransition < j11) {
                            return jPreviousTransition;
                        }
                    }
                    long j12 = jArr[i11 - 1];
                    if (j12 > Long.MIN_VALUE) {
                        return j12 - 1;
                    }
                } else if (i11 > 0) {
                    long j13 = jArr[i11 - 1];
                    if (j13 > Long.MIN_VALUE) {
                        return j13 - 1;
                    }
                }
            } else if (j11 > Long.MIN_VALUE) {
                return j11 - 1;
            }
            return j11;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            int length = this.iTransitions.length;
            HashSet hashSet = new HashSet();
            for (int i11 = 0; i11 < length; i11++) {
                hashSet.add(this.iNameKeys[i11]);
            }
            int size = hashSet.size();
            if (size > 65535) {
                throw new UnsupportedOperationException("String pool is too large");
            }
            String[] strArr = new String[size];
            Iterator it = hashSet.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                strArr[i12] = (String) it.next();
                i12++;
            }
            dataOutput.writeShort(size);
            for (int i13 = 0; i13 < size; i13++) {
                dataOutput.writeUTF(strArr[i13]);
            }
            dataOutput.writeInt(length);
            for (int i14 = 0; i14 < length; i14++) {
                DateTimeZoneBuilder.writeMillis(dataOutput, this.iTransitions[i14]);
                DateTimeZoneBuilder.writeMillis(dataOutput, this.iWallOffsets[i14]);
                DateTimeZoneBuilder.writeMillis(dataOutput, this.iStandardOffsets[i14]);
                String str = this.iNameKeys[i14];
                int i15 = 0;
                while (true) {
                    if (i15 >= size) {
                        break;
                    }
                    if (!strArr[i15].equals(str)) {
                        i15++;
                    } else if (size < 256) {
                        dataOutput.writeByte(i15);
                    } else {
                        dataOutput.writeShort(i15);
                    }
                }
            }
            dataOutput.writeBoolean(this.iTailZone != null);
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone != null) {
                dSTZone.writeTo(dataOutput);
            }
        }

        private PrecalculatedZone(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, DSTZone dSTZone) {
            super(str);
            this.iTransitions = jArr;
            this.iWallOffsets = iArr;
            this.iStandardOffsets = iArr2;
            this.iNameKeys = strArr;
            this.iTailZone = dSTZone;
        }

        public static PrecalculatedZone readFrom(DataInput dataInput, String str) throws IOException {
            DSTZone from;
            int unsignedByte;
            int unsignedShort = dataInput.readUnsignedShort();
            String[] strArr = new String[unsignedShort];
            for (int i11 = 0; i11 < unsignedShort; i11++) {
                strArr[i11] = dataInput.readUTF();
            }
            int i12 = dataInput.readInt();
            long[] jArr = new long[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            String[] strArr2 = new String[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                jArr[i13] = DateTimeZoneBuilder.readMillis(dataInput);
                iArr[i13] = (int) DateTimeZoneBuilder.readMillis(dataInput);
                iArr2[i13] = (int) DateTimeZoneBuilder.readMillis(dataInput);
                if (unsignedShort < 256) {
                    try {
                        unsignedByte = dataInput.readUnsignedByte();
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw new IOException("Invalid encoding");
                    }
                } else {
                    unsignedByte = dataInput.readUnsignedShort();
                }
                strArr2[i13] = strArr[unsignedByte];
            }
            if (dataInput.readBoolean()) {
                from = DSTZone.readFrom(dataInput, str);
            } else {
                from = null;
            }
            return new PrecalculatedZone(str, jArr, iArr, iArr2, strArr2, from);
        }

        @Override // org.joda.time.DateTimeZone
        public int hashCode() {
            return getID().hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Recurrence {
        final String iNameKey;
        final OfYear iOfYear;
        final int iSaveMillis;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Recurrence) {
                Recurrence recurrence = (Recurrence) obj;
                if (this.iSaveMillis == recurrence.iSaveMillis && this.iNameKey.equals(recurrence.iNameKey) && this.iOfYear.equals(recurrence.iOfYear)) {
                    return true;
                }
            }
            return false;
        }

        public static Recurrence readFrom(DataInput dataInput) throws IOException {
            return new Recurrence(OfYear.readFrom(dataInput), dataInput.readUTF(), (int) DateTimeZoneBuilder.readMillis(dataInput));
        }

        public String getNameKey() {
            return this.iNameKey;
        }

        public OfYear getOfYear() {
            return this.iOfYear;
        }

        public int getSaveMillis() {
            return this.iSaveMillis;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.iSaveMillis), this.iNameKey, this.iOfYear});
        }

        public long next(long j11, int i11, int i12) {
            return this.iOfYear.next(j11, i11, i12);
        }

        public long previous(long j11, int i11, int i12) {
            return this.iOfYear.previous(j11, i11, i12);
        }

        public Recurrence rename(String str) {
            return new Recurrence(this.iOfYear, str, this.iSaveMillis);
        }

        public Recurrence renameAppend(String str) {
            return rename((this.iNameKey + str).intern());
        }

        public String toString() {
            return this.iOfYear + " named " + this.iNameKey + " at " + this.iSaveMillis;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            this.iOfYear.writeTo(dataOutput);
            dataOutput.writeUTF(this.iNameKey);
            DateTimeZoneBuilder.writeMillis(dataOutput, this.iSaveMillis);
        }

        public Recurrence(OfYear ofYear, String str, int i11) {
            this.iOfYear = ofYear;
            this.iNameKey = str;
            this.iSaveMillis = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Rule {
        final int iFromYear;
        final Recurrence iRecurrence;
        final int iToYear;

        public int getFromYear() {
            return this.iFromYear;
        }

        public String getNameKey() {
            return this.iRecurrence.getNameKey();
        }

        public OfYear getOfYear() {
            return this.iRecurrence.getOfYear();
        }

        public int getSaveMillis() {
            return this.iRecurrence.getSaveMillis();
        }

        public int getToYear() {
            return this.iToYear;
        }

        public String toString() {
            return this.iFromYear + " to " + this.iToYear + " using " + this.iRecurrence;
        }

        public Rule(Recurrence recurrence, int i11, int i12) {
            this.iRecurrence = recurrence;
            this.iFromYear = i11;
            this.iToYear = i12;
        }

        public long next(long j11, int i11, int i12) {
            int i13;
            long j12;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            int i14 = i11 + i12;
            if (j11 == Long.MIN_VALUE) {
                i13 = Integer.MIN_VALUE;
            } else {
                i13 = instanceUTC.year().get(i14 + j11);
            }
            if (i13 < this.iFromYear) {
                j12 = (instanceUTC.year().set(0L, this.iFromYear) - i14) - 1;
            } else {
                j12 = j11;
            }
            long next = this.iRecurrence.next(j12, i11, i12);
            if (next > j11 && instanceUTC.year().get(i14 + next) > this.iToYear) {
                return j11;
            }
            return next;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RuleSet {
        private static final int YEAR_LIMIT = ISOChronology.getInstanceUTC().year().get(DateTimeUtils.currentTimeMillis()) + 100;
        private String iInitialNameKey;
        private int iInitialSaveMillis;
        private ArrayList<Rule> iRules;
        private int iStandardOffset;
        private OfYear iUpperOfYear;
        private int iUpperYear;

        public RuleSet() {
            this.iRules = new ArrayList<>(10);
            this.iUpperYear = Integer.MAX_VALUE;
        }

        public void addRule(Rule rule) {
            if (this.iRules.contains(rule)) {
                return;
            }
            this.iRules.add(rule);
        }

        public DSTZone buildTailZone(String str) {
            if (this.iRules.size() != 2) {
                return null;
            }
            Rule rule = this.iRules.get(0);
            Rule rule2 = this.iRules.get(1);
            if (rule.getToYear() == Integer.MAX_VALUE && rule2.getToYear() == Integer.MAX_VALUE) {
                return new DSTZone(str, this.iStandardOffset, rule.iRecurrence, rule2.iRecurrence);
            }
            return null;
        }

        public Transition firstTransition(long j11) {
            String str = this.iInitialNameKey;
            if (str != null) {
                int i11 = this.iStandardOffset;
                return new Transition(j11, str, i11 + this.iInitialSaveMillis, i11);
            }
            ArrayList<Rule> arrayList = new ArrayList<>(this.iRules);
            long millis = Long.MIN_VALUE;
            int saveMillis = 0;
            Transition transition = null;
            while (true) {
                Transition transitionNextTransition = nextTransition(millis, saveMillis);
                if (transitionNextTransition == null) {
                    break;
                }
                millis = transitionNextTransition.getMillis();
                if (millis == j11) {
                    transition = new Transition(j11, transitionNextTransition);
                    break;
                }
                if (millis > j11) {
                    if (transition == null) {
                        Iterator<Rule> it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Rule next = it.next();
                            if (next.getSaveMillis() == 0) {
                                transition = new Transition(j11, next, this.iStandardOffset);
                                break;
                            }
                        }
                    }
                    if (transition == null) {
                        String nameKey = transitionNextTransition.getNameKey();
                        int i12 = this.iStandardOffset;
                        transition = new Transition(j11, nameKey, i12, i12);
                    }
                } else {
                    transition = new Transition(j11, transitionNextTransition);
                    saveMillis = transitionNextTransition.getSaveMillis();
                }
            }
            this.iRules = arrayList;
            return transition;
        }

        public int getStandardOffset() {
            return this.iStandardOffset;
        }

        public long getUpperLimit(int i11) {
            int i12 = this.iUpperYear;
            if (i12 == Integer.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            return this.iUpperOfYear.setInstant(i12, this.iStandardOffset, i11);
        }

        public void setFixedSavings(String str, int i11) {
            this.iInitialNameKey = str;
            this.iInitialSaveMillis = i11;
        }

        public void setStandardOffset(int i11) {
            this.iStandardOffset = i11;
        }

        public void setUpperLimit(int i11, OfYear ofYear) {
            this.iUpperYear = i11;
            this.iUpperOfYear = ofYear;
        }

        public String toString() {
            return this.iInitialNameKey + " initial: " + this.iInitialSaveMillis + " std: " + this.iStandardOffset + " upper: " + this.iUpperYear + " " + this.iUpperOfYear + " " + this.iRules;
        }

        public Transition nextTransition(long j11, int i11) {
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            Iterator<Rule> it = this.iRules.iterator();
            long j12 = Long.MAX_VALUE;
            Rule rule = null;
            while (it.hasNext()) {
                Rule next = it.next();
                long next2 = next.next(j11, this.iStandardOffset, i11);
                if (next2 <= j11) {
                    it.remove();
                } else if (next2 <= j12) {
                    rule = next;
                    j12 = next2;
                }
            }
            if (rule == null || instanceUTC.year().get(j12) >= YEAR_LIMIT) {
                return null;
            }
            int i12 = this.iUpperYear;
            if (i12 < Integer.MAX_VALUE && j12 >= this.iUpperOfYear.setInstant(i12, this.iStandardOffset, i11)) {
                return null;
            }
            return new Transition(j12, rule, this.iStandardOffset);
        }

        public RuleSet(RuleSet ruleSet) {
            this.iStandardOffset = ruleSet.iStandardOffset;
            this.iRules = new ArrayList<>(ruleSet.iRules);
            this.iInitialNameKey = ruleSet.iInitialNameKey;
            this.iInitialSaveMillis = ruleSet.iInitialSaveMillis;
            this.iUpperYear = ruleSet.iUpperYear;
            this.iUpperOfYear = ruleSet.iUpperOfYear;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Transition {
        private final long iMillis;
        private final String iNameKey;
        private final int iStandardOffset;
        private final int iWallOffset;

        public Transition(long j11, Transition transition) {
            this.iMillis = j11;
            this.iNameKey = transition.iNameKey;
            this.iWallOffset = transition.iWallOffset;
            this.iStandardOffset = transition.iStandardOffset;
        }

        public boolean isTransitionFrom(Transition transition) {
            if (transition == null) {
                return true;
            }
            if (this.iMillis > transition.iMillis) {
                return (this.iWallOffset == transition.iWallOffset && this.iStandardOffset == transition.iStandardOffset && this.iNameKey.equals(transition.iNameKey)) ? false : true;
            }
            return false;
        }

        public long getMillis() {
            return this.iMillis;
        }

        public String getNameKey() {
            return this.iNameKey;
        }

        public int getSaveMillis() {
            return this.iWallOffset - this.iStandardOffset;
        }

        public int getStandardOffset() {
            return this.iStandardOffset;
        }

        public int getWallOffset() {
            return this.iWallOffset;
        }

        public String toString() {
            return new DateTime(this.iMillis, DateTimeZone.UTC) + " " + this.iStandardOffset + " " + this.iWallOffset;
        }

        public Transition withMillis(long j11) {
            return new Transition(j11, this.iNameKey, this.iWallOffset, this.iStandardOffset);
        }

        public Transition(long j11, Rule rule, int i11) {
            this.iMillis = j11;
            this.iNameKey = rule.getNameKey();
            this.iWallOffset = rule.getSaveMillis() + i11;
            this.iStandardOffset = i11;
        }

        public Transition(long j11, String str, int i11, int i12) {
            this.iMillis = j11;
            this.iNameKey = str;
            this.iWallOffset = i11;
            this.iStandardOffset = i12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DateTimeZone readFrom(InputStream inputStream, String str) throws IOException {
        return inputStream instanceof DataInput ? readFrom((DataInput) inputStream, str) : readFrom((DataInput) new DataInputStream(inputStream), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void writeTo(String str, OutputStream outputStream) throws IOException {
        if (outputStream instanceof DataOutput) {
            writeTo(str, (DataOutput) outputStream);
            return;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        writeTo(str, (DataOutput) dataOutputStream);
        dataOutputStream.flush();
    }

    private static DateTimeZone buildFixedZone(String str, String str2, int i11, int i12) {
        return (C41784a.f151568a.equals(str) && str.equals(str2) && i11 == 0 && i12 == 0) ? DateTimeZone.UTC : new FixedDateTimeZone(str, str2, i11, i12);
    }

    private RuleSet getLastRuleSet() {
        DateTimeZoneBuilder dateTimeZoneBuilder;
        if (this.iRuleSets.size() == 0) {
            dateTimeZoneBuilder = this;
            dateTimeZoneBuilder.addCutover(Integer.MIN_VALUE, 'w', 1, 1, 0, false, 0);
        } else {
            dateTimeZoneBuilder = this;
        }
        return dateTimeZoneBuilder.iRuleSets.get(r0.size() - 1);
    }

    public DateTimeZoneBuilder addCutover(int i11, char c11, int i12, int i13, int i14, boolean z11, int i15) {
        if (this.iRuleSets.size() > 0) {
            this.iRuleSets.get(r10.size() - 1).setUpperLimit(i11, new OfYear(c11, i12, i13, i14, z11, i15));
        }
        this.iRuleSets.add(new RuleSet());
        return this;
    }

    public DateTimeZoneBuilder addRecurringSavings(String str, int i11, int i12, int i13, char c11, int i14, int i15, int i16, boolean z11, int i17) {
        if (i12 <= i13) {
            getLastRuleSet().addRule(new Rule(new Recurrence(new OfYear(c11, i14, i15, i16, z11, i17), str, i11), i12, i13));
        }
        return this;
    }

    public DateTimeZone toDateTimeZone(String str, boolean z11) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        ArrayList<Transition> arrayList = new ArrayList<>();
        int size = this.iRuleSets.size();
        DSTZone dSTZoneBuildTailZone = null;
        long upperLimit = Long.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            RuleSet ruleSet = this.iRuleSets.get(i11);
            Transition transitionFirstTransition = ruleSet.firstTransition(upperLimit);
            if (transitionFirstTransition != null) {
                addTransition(arrayList, transitionFirstTransition);
                long millis = transitionFirstTransition.getMillis();
                int saveMillis = transitionFirstTransition.getSaveMillis();
                RuleSet ruleSet2 = new RuleSet(ruleSet);
                while (true) {
                    Transition transitionNextTransition = ruleSet2.nextTransition(millis, saveMillis);
                    if (transitionNextTransition == null || (addTransition(arrayList, transitionNextTransition) && dSTZoneBuildTailZone != null)) {
                        break;
                    }
                    long millis2 = transitionNextTransition.getMillis();
                    int saveMillis2 = transitionNextTransition.getSaveMillis();
                    if (dSTZoneBuildTailZone == null && i11 == size - 1) {
                        dSTZoneBuildTailZone = ruleSet2.buildTailZone(str);
                    }
                    saveMillis = saveMillis2;
                    millis = millis2;
                }
                upperLimit = ruleSet2.getUpperLimit(saveMillis);
            }
        }
        if (arrayList.size() == 0) {
            return dSTZoneBuildTailZone != null ? dSTZoneBuildTailZone : buildFixedZone(str, C41784a.f151568a, 0, 0);
        }
        if (arrayList.size() == 1 && dSTZoneBuildTailZone == null) {
            Transition transition = arrayList.get(0);
            return buildFixedZone(str, transition.getNameKey(), transition.getWallOffset(), transition.getStandardOffset());
        }
        PrecalculatedZone precalculatedZoneCreate = PrecalculatedZone.create(str, z11, arrayList, dSTZoneBuildTailZone);
        return precalculatedZoneCreate.isCachable() ? CachedDateTimeZone.forZone(precalculatedZoneCreate) : precalculatedZoneCreate;
    }

    private boolean addTransition(ArrayList<Transition> arrayList, Transition transition) {
        int size = arrayList.size();
        if (size == 0) {
            arrayList.add(transition);
            return true;
        }
        int i11 = size - 1;
        Transition transition2 = arrayList.get(i11);
        int wallOffset = 0;
        if (!transition.isTransitionFrom(transition2)) {
            return false;
        }
        if (size >= 2) {
            wallOffset = arrayList.get(size - 2).getWallOffset();
        }
        if (transition.getMillis() + transition2.getWallOffset() != transition2.getMillis() + wallOffset) {
            arrayList.add(transition);
            return true;
        }
        return addTransition(arrayList, transition.withMillis(arrayList.remove(i11).getMillis()));
    }

    public static long readMillis(DataInput dataInput) throws IOException {
        long unsignedByte;
        long j11;
        int unsignedByte2 = dataInput.readUnsignedByte();
        int i11 = unsignedByte2 >> 6;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    unsignedByte = (unsignedByte2 << 26) >> 26;
                    j11 = 1800000;
                } else {
                    return dataInput.readLong();
                }
            } else {
                unsignedByte = ((unsignedByte2 << 58) >> 26) | (dataInput.readUnsignedByte() << 24) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8) | dataInput.readUnsignedByte();
                j11 = 1000;
            }
        } else {
            unsignedByte = dataInput.readUnsignedByte() | ((unsignedByte2 << 26) >> 2) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8);
            j11 = 60000;
        }
        return unsignedByte * j11;
    }

    public static void writeMillis(DataOutput dataOutput, long j11) throws IOException {
        int i11;
        if (j11 % 1800000 == 0) {
            long j12 = j11 / 1800000;
            if (((j12 << 58) >> 58) == j12) {
                dataOutput.writeByte((int) (j12 & 63));
                return;
            }
        }
        if (j11 % 60000 == 0) {
            long j13 = j11 / 60000;
            if (((j13 << 34) >> 34) == j13) {
                dataOutput.writeInt(1073741824 | ((int) (C37080y.f137246l & j13)));
                return;
            }
        }
        if (j11 % 1000 == 0) {
            long j14 = j11 / 1000;
            if (((j14 << 26) >> 26) == j14) {
                dataOutput.writeByte(((int) ((j14 >> 32) & 63)) | 128);
                dataOutput.writeInt((int) j14);
                return;
            }
        }
        if (j11 < 0) {
            i11 = 255;
        } else {
            i11 = 192;
        }
        dataOutput.writeByte(i11);
        dataOutput.writeLong(j11);
    }

    public DateTimeZoneBuilder setFixedSavings(String str, int i11) {
        getLastRuleSet().setFixedSavings(str, i11);
        return this;
    }

    public DateTimeZoneBuilder setStandardOffset(int i11) {
        getLastRuleSet().setStandardOffset(i11);
        return this;
    }

    public static DateTimeZone readFrom(DataInput dataInput, String str) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        if (unsignedByte == 67) {
            return CachedDateTimeZone.forZone(PrecalculatedZone.readFrom(dataInput, str));
        }
        if (unsignedByte != 70) {
            if (unsignedByte == 80) {
                return PrecalculatedZone.readFrom(dataInput, str);
            }
            throw new IOException("Invalid encoding");
        }
        FixedDateTimeZone fixedDateTimeZone = new FixedDateTimeZone(str, dataInput.readUTF(), (int) readMillis(dataInput), (int) readMillis(dataInput));
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return fixedDateTimeZone.equals(dateTimeZone) ? dateTimeZone : fixedDateTimeZone;
    }

    public void writeTo(String str, DataOutput dataOutput) throws IOException {
        DateTimeZone dateTimeZone = toDateTimeZone(str, false);
        if (dateTimeZone instanceof FixedDateTimeZone) {
            dataOutput.writeByte(70);
            dataOutput.writeUTF(dateTimeZone.getNameKey(0L));
            writeMillis(dataOutput, dateTimeZone.getOffset(0L));
            writeMillis(dataOutput, dateTimeZone.getStandardOffset(0L));
            return;
        }
        if (dateTimeZone instanceof CachedDateTimeZone) {
            dataOutput.writeByte(67);
            dateTimeZone = ((CachedDateTimeZone) dateTimeZone).getUncachedZone();
        } else {
            dataOutput.writeByte(80);
        }
        ((PrecalculatedZone) dateTimeZone).writeTo(dataOutput);
    }
}
