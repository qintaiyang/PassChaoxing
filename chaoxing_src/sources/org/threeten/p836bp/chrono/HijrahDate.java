package org.threeten.p836bp.chrono;

import com.alibaba.android.arouter.utils.C3734b;
import com.fanzhou.refresh.PullToRefreshBase;
import com.umeng.socialize.bean.HandlerRequestCode;
import java.io.BufferedReader;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.text.ParseException;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.threeten.p836bp.Clock;
import org.threeten.p836bp.DateTimeException;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.LocalTime;
import org.threeten.p836bp.ZoneId;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalAccessor;
import org.threeten.p836bp.temporal.TemporalAdjuster;
import org.threeten.p836bp.temporal.TemporalAmount;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalUnit;
import org.threeten.p836bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p836bp.temporal.ValueRange;
import p501d1.InterfaceC32369r;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class HijrahDate extends ChronoDateImpl<HijrahDate> implements Serializable {
    private static final Long[] ADJUSTED_CYCLES;
    private static final HashMap<Integer, Integer[]> ADJUSTED_CYCLE_YEARS;
    private static final Integer[] ADJUSTED_LEAST_MAX_VALUES;
    private static final Integer[] ADJUSTED_MAX_VALUES;
    private static final Integer[] ADJUSTED_MIN_VALUES;
    private static final HashMap<Integer, Integer[]> ADJUSTED_MONTH_DAYS;
    private static final HashMap<Integer, Integer[]> ADJUSTED_MONTH_LENGTHS;
    private static final int[] CYCLEYEAR_START_DATE;
    private static final String DEFAULT_CONFIG_FILENAME = "hijrah_deviation.cfg";
    private static final String DEFAULT_CONFIG_PATH;
    private static final Integer[] DEFAULT_CYCLE_YEARS;
    private static final Integer[] DEFAULT_LEAP_MONTH_DAYS;
    private static final Integer[] DEFAULT_LEAP_MONTH_LENGTHS;
    private static final Integer[] DEFAULT_MONTH_DAYS;
    private static final Integer[] DEFAULT_MONTH_LENGTHS;
    private static final char FILE_SEP;
    private static final int HIJRAH_JAN_1_1_GREGORIAN_DAY = -492148;
    private static final int[] LEAP_MONTH_LENGTH;
    private static final int[] LEAP_NUM_DAYS;
    private static final int[] LEAST_MAX_VALUES;
    private static final int MAX_ADJUSTED_CYCLE = 334;
    private static final int[] MAX_VALUES;
    public static final int MAX_VALUE_OF_ERA = 9999;
    private static final int[] MIN_VALUES;
    public static final int MIN_VALUE_OF_ERA = 1;
    private static final int[] MONTH_LENGTH;
    private static final int[] NUM_DAYS;
    private static final String PATH_SEP;
    private static final int POSITION_DAY_OF_MONTH = 5;
    private static final int POSITION_DAY_OF_YEAR = 6;
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient int dayOfMonth;
    private final transient DayOfWeek dayOfWeek;
    private final transient int dayOfYear;
    private final transient HijrahEra era;
    private final long gregorianEpochDay;
    private final transient boolean isLeapYear;
    private final transient int monthOfYear;
    private final transient int yearOfEra;

    private static void checkValidDayOfMonth(int i11) {
        if (i11 < 1 || i11 > getMaximumDayOfMonth()) {
            throw new DateTimeException("Invalid day of month of Hijrah date, day " + i11 + " greater than " + getMaximumDayOfMonth() + " or less than 1");
        }
    }

    private static void checkValidDayOfYear(int i11) {
        if (i11 < 1 || i11 > getMaximumDayOfYear()) {
            throw new DateTimeException("Invalid day of year of Hijrah date");
        }
    }

    private static void checkValidMonth(int i11) {
        if (i11 < 1 || i11 > 12) {
            throw new DateTimeException("Invalid month of Hijrah date");
        }
    }

    private static void checkValidYearOfEra(int i11) {
        if (i11 < 1 || i11 > 9999) {
            throw new DateTimeException("Invalid year of Hijrah Era");
        }
    }

    public static HijrahDate now() {
        return now(Clock.systemDefaultZone());
    }

    /* renamed from: of */
    public static HijrahDate m158354of(int i11, int i12, int i13) {
        return i11 >= 1 ? m158356of(HijrahEra.AH, i11, i12, i13) : m158356of(HijrahEra.BEFORE_AH, 1 - i11, i12, i13);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public boolean isLeapYear() {
        return this.isLeapYear;
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.temporal.Temporal
    public /* bridge */ /* synthetic */ long until(Temporal temporal, TemporalUnit temporalUnit) {
        return super.until(temporal, temporalUnit);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.chrono.HijrahDate$1 */
    public static /* synthetic */ class C386931 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;

        static {
            int[] iArr = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr;
            try {
                iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_WEEK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.EPOCH_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MONTH_OF_YEAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        int[] iArr = {0, 30, 59, 89, 118, 148, InterfaceC32369r.f125195d1, 207, 236, 266, 295, PullToRefreshBase.f98898D};
        NUM_DAYS = iArr;
        LEAP_NUM_DAYS = new int[]{0, 30, 59, 89, 118, 148, InterfaceC32369r.f125195d1, 207, 236, 266, 295, PullToRefreshBase.f98898D};
        MONTH_LENGTH = new int[]{30, 29, 30, 29, 30, 29, 30, 29, 30, 29, 30, 29};
        LEAP_MONTH_LENGTH = new int[]{30, 29, 30, 29, 30, 29, 30, 29, 30, 29, 30, 30};
        MIN_VALUES = new int[]{0, 1, 0, 1, 0, 1, 1};
        LEAST_MAX_VALUES = new int[]{1, 9999, 11, 51, 5, 29, 354};
        MAX_VALUES = new int[]{1, 9999, 11, 52, 6, 30, 355};
        CYCLEYEAR_START_DATE = new int[]{0, 354, 709, 1063, 1417, 1772, 2126, 2481, 2835, 3189, 3544, 3898, InterfaceC40426f.f147442E0, 4607, 4961, 5315, HandlerRequestCode.KAKAO_REQUEST_CODE, 6024, 6379, 6733, 7087, 7442, 7796, 8150, 8505, 8859, 9214, 9568, 9922, 10277};
        char c11 = File.separatorChar;
        FILE_SEP = c11;
        PATH_SEP = File.pathSeparator;
        DEFAULT_CONFIG_PATH = "org" + c11 + "threeten" + c11 + "bp" + c11 + "chrono";
        ADJUSTED_MONTH_DAYS = new HashMap<>();
        ADJUSTED_MONTH_LENGTHS = new HashMap<>();
        ADJUSTED_CYCLE_YEARS = new HashMap<>();
        DEFAULT_MONTH_DAYS = new Integer[iArr.length];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr2 = NUM_DAYS;
            if (i12 >= iArr2.length) {
                break;
            }
            DEFAULT_MONTH_DAYS[i12] = Integer.valueOf(iArr2[i12]);
            i12++;
        }
        DEFAULT_LEAP_MONTH_DAYS = new Integer[LEAP_NUM_DAYS.length];
        int i13 = 0;
        while (true) {
            int[] iArr3 = LEAP_NUM_DAYS;
            if (i13 >= iArr3.length) {
                break;
            }
            DEFAULT_LEAP_MONTH_DAYS[i13] = Integer.valueOf(iArr3[i13]);
            i13++;
        }
        DEFAULT_MONTH_LENGTHS = new Integer[MONTH_LENGTH.length];
        int i14 = 0;
        while (true) {
            int[] iArr4 = MONTH_LENGTH;
            if (i14 >= iArr4.length) {
                break;
            }
            DEFAULT_MONTH_LENGTHS[i14] = Integer.valueOf(iArr4[i14]);
            i14++;
        }
        DEFAULT_LEAP_MONTH_LENGTHS = new Integer[LEAP_MONTH_LENGTH.length];
        int i15 = 0;
        while (true) {
            int[] iArr5 = LEAP_MONTH_LENGTH;
            if (i15 >= iArr5.length) {
                break;
            }
            DEFAULT_LEAP_MONTH_LENGTHS[i15] = Integer.valueOf(iArr5[i15]);
            i15++;
        }
        DEFAULT_CYCLE_YEARS = new Integer[CYCLEYEAR_START_DATE.length];
        int i16 = 0;
        while (true) {
            int[] iArr6 = CYCLEYEAR_START_DATE;
            if (i16 >= iArr6.length) {
                break;
            }
            DEFAULT_CYCLE_YEARS[i16] = Integer.valueOf(iArr6[i16]);
            i16++;
        }
        ADJUSTED_CYCLES = new Long[MAX_ADJUSTED_CYCLE];
        int i17 = 0;
        while (true) {
            Long[] lArr = ADJUSTED_CYCLES;
            if (i17 >= lArr.length) {
                break;
            }
            lArr[i17] = Long.valueOf(i17 * 10631);
            i17++;
        }
        ADJUSTED_MIN_VALUES = new Integer[MIN_VALUES.length];
        int i18 = 0;
        while (true) {
            int[] iArr7 = MIN_VALUES;
            if (i18 >= iArr7.length) {
                break;
            }
            ADJUSTED_MIN_VALUES[i18] = Integer.valueOf(iArr7[i18]);
            i18++;
        }
        ADJUSTED_LEAST_MAX_VALUES = new Integer[LEAST_MAX_VALUES.length];
        int i19 = 0;
        while (true) {
            int[] iArr8 = LEAST_MAX_VALUES;
            if (i19 >= iArr8.length) {
                break;
            }
            ADJUSTED_LEAST_MAX_VALUES[i19] = Integer.valueOf(iArr8[i19]);
            i19++;
        }
        ADJUSTED_MAX_VALUES = new Integer[MAX_VALUES.length];
        while (true) {
            int[] iArr9 = MAX_VALUES;
            if (i11 >= iArr9.length) {
                try {
                    readDeviationConfig();
                    return;
                } catch (IOException | ParseException unused) {
                    return;
                }
            } else {
                ADJUSTED_MAX_VALUES[i11] = Integer.valueOf(iArr9[i11]);
                i11++;
            }
        }
    }

    private static void addDeviationAsHijrah(int i11, int i12, int i13, int i14, int i15) {
        char c11;
        int i16;
        if (i11 < 1) {
            throw new IllegalArgumentException("startYear < 1");
        }
        if (i13 < 1) {
            throw new IllegalArgumentException("endYear < 1");
        }
        if (i12 < 0 || i12 > 11) {
            throw new IllegalArgumentException("startMonth < 0 || startMonth > 11");
        }
        if (i14 < 0 || i14 > 11) {
            throw new IllegalArgumentException("endMonth < 0 || endMonth > 11");
        }
        if (i13 > 9999) {
            throw new IllegalArgumentException("endYear > 9999");
        }
        if (i13 < i11) {
            throw new IllegalArgumentException("startYear > endYear");
        }
        if (i13 == i11 && i14 < i12) {
            throw new IllegalArgumentException("startYear == endYear && endMonth < startMonth");
        }
        boolean zIsLeapYear = isLeapYear(i11);
        Integer[] numArr = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i11));
        if (numArr == null) {
            if (!zIsLeapYear) {
                numArr = new Integer[NUM_DAYS.length];
                int i17 = 0;
                while (true) {
                    int[] iArr = NUM_DAYS;
                    if (i17 >= iArr.length) {
                        break;
                    }
                    numArr[i17] = Integer.valueOf(iArr[i17]);
                    i17++;
                }
            } else {
                numArr = new Integer[LEAP_NUM_DAYS.length];
                int i18 = 0;
                while (true) {
                    int[] iArr2 = LEAP_NUM_DAYS;
                    if (i18 >= iArr2.length) {
                        break;
                    }
                    numArr[i18] = Integer.valueOf(iArr2[i18]);
                    i18++;
                }
            }
        }
        Integer[] numArr2 = new Integer[numArr.length];
        for (int i19 = 0; i19 < 12; i19++) {
            if (i19 > i12) {
                numArr2[i19] = Integer.valueOf(numArr[i19].intValue() - i15);
            } else {
                Integer num = numArr[i19];
                num.intValue();
                numArr2[i19] = num;
            }
        }
        ADJUSTED_MONTH_DAYS.put(Integer.valueOf(i11), numArr2);
        Integer[] numArr3 = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i11));
        if (numArr3 == null) {
            if (!zIsLeapYear) {
                numArr3 = new Integer[MONTH_LENGTH.length];
                int i21 = 0;
                while (true) {
                    int[] iArr3 = MONTH_LENGTH;
                    if (i21 >= iArr3.length) {
                        break;
                    }
                    numArr3[i21] = Integer.valueOf(iArr3[i21]);
                    i21++;
                }
            } else {
                numArr3 = new Integer[LEAP_MONTH_LENGTH.length];
                int i22 = 0;
                while (true) {
                    int[] iArr4 = LEAP_MONTH_LENGTH;
                    if (i22 >= iArr4.length) {
                        break;
                    }
                    numArr3[i22] = Integer.valueOf(iArr4[i22]);
                    i22++;
                }
            }
        }
        Integer[] numArr4 = new Integer[numArr3.length];
        for (int i23 = 0; i23 < 12; i23++) {
            if (i23 == i12) {
                numArr4[i23] = Integer.valueOf(numArr3[i23].intValue() - i15);
            } else {
                Integer num2 = numArr3[i23];
                num2.intValue();
                numArr4[i23] = num2;
            }
        }
        ADJUSTED_MONTH_LENGTHS.put(Integer.valueOf(i11), numArr4);
        if (i11 != i13) {
            int i24 = i11 - 1;
            int i25 = i24 / 30;
            int i26 = i24 % 30;
            Integer[] numArr5 = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i25));
            if (numArr5 == null) {
                int length = CYCLEYEAR_START_DATE.length;
                Integer[] numArr6 = new Integer[length];
                for (int i27 = 0; i27 < length; i27++) {
                    numArr6[i27] = Integer.valueOf(CYCLEYEAR_START_DATE[i27]);
                }
                numArr5 = numArr6;
            }
            for (int i28 = i26 + 1; i28 < CYCLEYEAR_START_DATE.length; i28++) {
                numArr5[i28] = Integer.valueOf(numArr5[i28].intValue() - i15);
            }
            ADJUSTED_CYCLE_YEARS.put(Integer.valueOf(i25), numArr5);
            int i29 = i13 - 1;
            int i31 = i29 / 30;
            if (i25 != i31) {
                int i32 = i25 + 1;
                while (true) {
                    Long[] lArr = ADJUSTED_CYCLES;
                    if (i32 >= lArr.length) {
                        break;
                    }
                    lArr[i32] = Long.valueOf(lArr[i32].longValue() - i15);
                    i32++;
                }
                i16 = 1;
                c11 = 11;
                int i33 = i31 + 1;
                while (true) {
                    Long[] lArr2 = ADJUSTED_CYCLES;
                    if (i33 >= lArr2.length) {
                        break;
                    }
                    lArr2[i33] = Long.valueOf(lArr2[i33].longValue() + i15);
                    i33++;
                    i31 = i31;
                }
            } else {
                i16 = 1;
                c11 = 11;
            }
            int i34 = i31;
            int i35 = i29 % 30;
            Integer[] numArr7 = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i34));
            if (numArr7 == null) {
                int length2 = CYCLEYEAR_START_DATE.length;
                Integer[] numArr8 = new Integer[length2];
                for (int i36 = 0; i36 < length2; i36++) {
                    numArr8[i36] = Integer.valueOf(CYCLEYEAR_START_DATE[i36]);
                }
                numArr7 = numArr8;
            }
            for (int i37 = i35 + i16; i37 < CYCLEYEAR_START_DATE.length; i37++) {
                numArr7[i37] = Integer.valueOf(numArr7[i37].intValue() + i15);
            }
            ADJUSTED_CYCLE_YEARS.put(Integer.valueOf(i34), numArr7);
        } else {
            c11 = 11;
        }
        boolean zIsLeapYear2 = isLeapYear(i13);
        Integer[] numArr9 = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i13));
        if (numArr9 == null) {
            if (!zIsLeapYear2) {
                numArr9 = new Integer[NUM_DAYS.length];
                int i38 = 0;
                while (true) {
                    int[] iArr5 = NUM_DAYS;
                    if (i38 >= iArr5.length) {
                        break;
                    }
                    numArr9[i38] = Integer.valueOf(iArr5[i38]);
                    i38++;
                }
            } else {
                numArr9 = new Integer[LEAP_NUM_DAYS.length];
                int i39 = 0;
                while (true) {
                    int[] iArr6 = LEAP_NUM_DAYS;
                    if (i39 >= iArr6.length) {
                        break;
                    }
                    numArr9[i39] = Integer.valueOf(iArr6[i39]);
                    i39++;
                }
            }
        }
        Integer[] numArr10 = new Integer[numArr9.length];
        for (int i41 = 0; i41 < 12; i41++) {
            if (i41 > i14) {
                numArr10[i41] = Integer.valueOf(numArr9[i41].intValue() + i15);
            } else {
                Integer num3 = numArr9[i41];
                num3.intValue();
                numArr10[i41] = num3;
            }
        }
        ADJUSTED_MONTH_DAYS.put(Integer.valueOf(i13), numArr10);
        Integer[] numArr11 = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i13));
        if (numArr11 == null) {
            if (!zIsLeapYear2) {
                numArr11 = new Integer[MONTH_LENGTH.length];
                int i42 = 0;
                while (true) {
                    int[] iArr7 = MONTH_LENGTH;
                    if (i42 >= iArr7.length) {
                        break;
                    }
                    numArr11[i42] = Integer.valueOf(iArr7[i42]);
                    i42++;
                }
            } else {
                numArr11 = new Integer[LEAP_MONTH_LENGTH.length];
                int i43 = 0;
                while (true) {
                    int[] iArr8 = LEAP_MONTH_LENGTH;
                    if (i43 >= iArr8.length) {
                        break;
                    }
                    numArr11[i43] = Integer.valueOf(iArr8[i43]);
                    i43++;
                }
            }
        }
        Integer[] numArr12 = new Integer[numArr11.length];
        for (int i44 = 0; i44 < 12; i44++) {
            if (i44 == i14) {
                numArr12[i44] = Integer.valueOf(numArr11[i44].intValue() + i15);
            } else {
                Integer num4 = numArr11[i44];
                num4.intValue();
                numArr12[i44] = num4;
            }
        }
        HashMap<Integer, Integer[]> map = ADJUSTED_MONTH_LENGTHS;
        map.put(Integer.valueOf(i13), numArr12);
        Integer[] numArr13 = map.get(Integer.valueOf(i11));
        Integer[] numArr14 = map.get(Integer.valueOf(i13));
        HashMap<Integer, Integer[]> map2 = ADJUSTED_MONTH_DAYS;
        Integer[] numArr15 = map2.get(Integer.valueOf(i11));
        Integer[] numArr16 = map2.get(Integer.valueOf(i13));
        int iIntValue = numArr13[i12].intValue();
        int iIntValue2 = numArr14[i14].intValue();
        int iIntValue3 = numArr15[c11].intValue() + numArr13[c11].intValue();
        int iIntValue4 = numArr16[c11].intValue() + numArr14[c11].intValue();
        Integer[] numArr17 = ADJUSTED_MAX_VALUES;
        int iIntValue5 = numArr17[5].intValue();
        Integer[] numArr18 = ADJUSTED_LEAST_MAX_VALUES;
        int iIntValue6 = numArr18[5].intValue();
        if (iIntValue5 < iIntValue) {
            iIntValue5 = iIntValue;
        }
        if (iIntValue5 < iIntValue2) {
            iIntValue5 = iIntValue2;
        }
        numArr17[5] = Integer.valueOf(iIntValue5);
        if (iIntValue6 <= iIntValue) {
            iIntValue = iIntValue6;
        }
        if (iIntValue <= iIntValue2) {
            iIntValue2 = iIntValue;
        }
        numArr18[5] = Integer.valueOf(iIntValue2);
        int iIntValue7 = numArr17[6].intValue();
        int iIntValue8 = numArr18[6].intValue();
        if (iIntValue7 < iIntValue3) {
            iIntValue7 = iIntValue3;
        }
        if (iIntValue7 < iIntValue4) {
            iIntValue7 = iIntValue4;
        }
        numArr17[6] = Integer.valueOf(iIntValue7);
        if (iIntValue8 <= iIntValue3) {
            iIntValue3 = iIntValue8;
        }
        if (iIntValue3 <= iIntValue4) {
            iIntValue4 = iIntValue3;
        }
        numArr18[6] = Integer.valueOf(iIntValue4);
    }

    public static HijrahDate from(TemporalAccessor temporalAccessor) {
        return HijrahChronology.INSTANCE.date(temporalAccessor);
    }

    private static Integer[] getAdjustedCycle(int i11) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i11));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? DEFAULT_CYCLE_YEARS : numArr;
    }

    private static Integer[] getAdjustedMonthDays(int i11) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_MONTH_DAYS.get(Integer.valueOf(i11));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? isLeapYear((long) i11) ? DEFAULT_LEAP_MONTH_DAYS : DEFAULT_MONTH_DAYS : numArr;
    }

    private static Integer[] getAdjustedMonthLength(int i11) {
        Integer[] numArr;
        try {
            numArr = ADJUSTED_MONTH_LENGTHS.get(Integer.valueOf(i11));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        return numArr == null ? isLeapYear((long) i11) ? DEFAULT_LEAP_MONTH_LENGTHS : DEFAULT_MONTH_LENGTHS : numArr;
    }

    private static InputStream getConfigFileInputStream() throws IOException {
        ZipFile zipFile;
        String property = System.getProperty("org.threeten.bp.i18n.HijrahDate.deviationConfigFile");
        if (property == null) {
            property = DEFAULT_CONFIG_FILENAME;
        }
        String property2 = System.getProperty("org.threeten.bp.i18n.HijrahDate.deviationConfigDir");
        if (property2 != null) {
            if (property2.length() != 0 || !property2.endsWith(System.getProperty("file.separator"))) {
                property2 = property2 + System.getProperty("file.separator");
            }
            File file = new File(property2 + FILE_SEP + property);
            if (file.exists()) {
                return new FileInputStream(file);
            }
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(System.getProperty("java.class.path"), PATH_SEP);
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            File file2 = new File(strNextToken);
            if (file2.exists()) {
                if (file2.isDirectory()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strNextToken);
                    char c11 = FILE_SEP;
                    sb2.append(c11);
                    String str = DEFAULT_CONFIG_PATH;
                    sb2.append(str);
                    if (new File(sb2.toString(), property).exists()) {
                        return new FileInputStream(strNextToken + c11 + str + c11 + property);
                    }
                } else {
                    try {
                        zipFile = new ZipFile(file2);
                    } catch (IOException unused) {
                        zipFile = null;
                    }
                    if (zipFile != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(DEFAULT_CONFIG_PATH);
                        char c12 = FILE_SEP;
                        sb3.append(c12);
                        sb3.append(property);
                        String string = sb3.toString();
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry == null) {
                            if (c12 == '/') {
                                string = string.replace('/', '\\');
                            } else if (c12 == '\\') {
                                string = string.replace('\\', '/');
                            }
                            entry = zipFile.getEntry(string);
                        }
                        if (entry != null) {
                            return zipFile.getInputStream(entry);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    private static int getCycleNumber(long j11) {
        Long[] lArr = ADJUSTED_CYCLES;
        for (int i11 = 0; i11 < lArr.length; i11++) {
            try {
                if (j11 < lArr[i11].longValue()) {
                    return i11 - 1;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                return ((int) j11) / 10631;
            }
        }
        return ((int) j11) / 10631;
    }

    private static int getDayOfCycle(long j11, int i11) {
        Long lValueOf;
        try {
            lValueOf = ADJUSTED_CYCLES[i11];
        } catch (ArrayIndexOutOfBoundsException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(i11 * 10631);
        }
        return (int) (j11 - lValueOf.longValue());
    }

    public static int getMaximumDayOfMonth() {
        return ADJUSTED_MAX_VALUES[5].intValue();
    }

    public static int getMaximumDayOfYear() {
        return ADJUSTED_MAX_VALUES[6].intValue();
    }

    public static int getSmallestMaximumDayOfMonth() {
        return ADJUSTED_LEAST_MAX_VALUES[5].intValue();
    }

    public static int getSmallestMaximumDayOfYear() {
        return ADJUSTED_LEAST_MAX_VALUES[6].intValue();
    }

    public static int getYearLength(int i11) {
        Integer[] numArr;
        int i12 = i11 - 1;
        int i13 = i12 / 30;
        try {
            numArr = ADJUSTED_CYCLE_YEARS.get(Integer.valueOf(i13));
        } catch (ArrayIndexOutOfBoundsException unused) {
            numArr = null;
        }
        if (numArr == null) {
            return isLeapYear((long) i11) ? 355 : 354;
        }
        int i14 = i12 % 30;
        if (i14 != 29) {
            return numArr[i14 + 1].intValue() - numArr[i14].intValue();
        }
        Long[] lArr = ADJUSTED_CYCLES;
        return (lArr[i13 + 1].intValue() - lArr[i13].intValue()) - numArr[i14].intValue();
    }

    public static boolean isLeapYear(long j11) {
        if (j11 <= 0) {
            j11 = -j11;
        }
        return ((j11 * 11) + 14) % 30 < 11;
    }

    public static HijrahDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static HijrahDate ofEpochDay(long j11) {
        return new HijrahDate(j11);
    }

    private static void parseLine(String str, int i11) throws NumberFormatException, ParseException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(58);
            if (iIndexOf == -1) {
                throw new ParseException("Offset has incorrect format at line " + i11 + C3734b.f7400h, i11);
            }
            try {
                int i12 = Integer.parseInt(strNextToken.substring(iIndexOf + 1, strNextToken.length()));
                int iIndexOf2 = strNextToken.indexOf(45);
                if (iIndexOf2 == -1) {
                    throw new ParseException("Start and end year/month has incorrect format at line " + i11 + C3734b.f7400h, i11);
                }
                String strSubstring = strNextToken.substring(0, iIndexOf2);
                String strSubstring2 = strNextToken.substring(iIndexOf2 + 1, iIndexOf);
                int iIndexOf3 = strSubstring.indexOf(47);
                int iIndexOf4 = strSubstring2.indexOf(47);
                if (iIndexOf3 == -1) {
                    throw new ParseException("Start year/month has incorrect format at line " + i11 + C3734b.f7400h, i11);
                }
                String strSubstring3 = strSubstring.substring(0, iIndexOf3);
                String strSubstring4 = strSubstring.substring(iIndexOf3 + 1, strSubstring.length());
                try {
                    int i13 = Integer.parseInt(strSubstring3);
                    try {
                        int i14 = Integer.parseInt(strSubstring4);
                        if (iIndexOf4 == -1) {
                            throw new ParseException("End year/month has incorrect format at line " + i11 + C3734b.f7400h, i11);
                        }
                        String strSubstring5 = strSubstring2.substring(0, iIndexOf4);
                        String strSubstring6 = strSubstring2.substring(iIndexOf4 + 1, strSubstring2.length());
                        try {
                            int i15 = Integer.parseInt(strSubstring5);
                            try {
                                int i16 = Integer.parseInt(strSubstring6);
                                if (i13 == -1 || i14 == -1 || i15 == -1 || i16 == -1) {
                                    throw new ParseException("Unknown error at line " + i11 + C3734b.f7400h, i11);
                                }
                                addDeviationAsHijrah(i13, i14, i15, i16, i12);
                            } catch (NumberFormatException unused) {
                                throw new ParseException("End month is not properly set at line " + i11 + C3734b.f7400h, i11);
                            }
                        } catch (NumberFormatException unused2) {
                            throw new ParseException("End year is not properly set at line " + i11 + C3734b.f7400h, i11);
                        }
                    } catch (NumberFormatException unused3) {
                        throw new ParseException("Start month is not properly set at line " + i11 + C3734b.f7400h, i11);
                    }
                } catch (NumberFormatException unused4) {
                    throw new ParseException("Start year is not properly set at line " + i11 + C3734b.f7400h, i11);
                }
            } catch (NumberFormatException unused5) {
                throw new ParseException("Offset is not properly set at line " + i11 + C3734b.f7400h, i11);
            }
        }
    }

    private Object readResolve() {
        return new HijrahDate(this.gregorianEpochDay);
    }

    private static HijrahDate resolvePreviousValid(int i11, int i12, int i13) {
        int monthDays = getMonthDays(i12 - 1, i11);
        if (i13 > monthDays) {
            i13 = monthDays;
        }
        return m158354of(i11, i12, i13);
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    private static long yearToGregorianEpochDay(int i11) {
        Long lValueOf;
        int i12 = i11 - 1;
        int i13 = i12 / 30;
        int i14 = i12 % 30;
        int iIntValue = getAdjustedCycle(i13)[Math.abs(i14)].intValue();
        if (i14 < 0) {
            iIntValue = -iIntValue;
        }
        try {
            lValueOf = ADJUSTED_CYCLES[i13];
        } catch (ArrayIndexOutOfBoundsException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(i13 * 10631);
        }
        return (lValueOf.longValue() + iIntValue) - 492149;
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public HijrahChronology getChronology() {
        return HijrahChronology.INSTANCE;
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public HijrahEra getEra() {
        return this.era;
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        int value;
        int i11;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        switch (C386931.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                value = this.dayOfMonth;
                return value;
            case 2:
                value = this.dayOfYear;
                return value;
            case 3:
                i11 = (this.dayOfMonth - 1) / 7;
                value = i11 + 1;
                return value;
            case 4:
                value = this.yearOfEra;
                return value;
            case 5:
                value = this.dayOfWeek.getValue();
                return value;
            case 6:
                i11 = (this.dayOfMonth - 1) % 7;
                value = i11 + 1;
                return value;
            case 7:
                i11 = (this.dayOfYear - 1) % 7;
                value = i11 + 1;
                return value;
            case 8:
                return toEpochDay();
            case 9:
                i11 = (this.dayOfYear - 1) / 7;
                value = i11 + 1;
                return value;
            case 10:
                value = this.monthOfYear;
                return value;
            case 11:
                value = this.yearOfEra;
                return value;
            case 12:
                value = this.era.getValue();
                return value;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        return getMonthLength(this.monthOfYear - 1, this.yearOfEra);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public int lengthOfYear() {
        return getYearLength(this.yearOfEra);
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl
    public HijrahDate plusDays(long j11) {
        return new HijrahDate(this.gregorianEpochDay + j11);
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl
    public HijrahDate plusMonths(long j11) {
        if (j11 == 0) {
            return this;
        }
        int i11 = (this.monthOfYear - 1) + ((int) j11);
        int iSafeSubtract = i11 / 12;
        int i12 = i11 % 12;
        while (i12 < 0) {
            i12 += 12;
            iSafeSubtract = Jdk8Methods.safeSubtract(iSafeSubtract, 1);
        }
        return m158356of(this.era, Jdk8Methods.safeAdd(this.yearOfEra, iSafeSubtract), i12 + 1, this.dayOfMonth);
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl
    public HijrahDate plusYears(long j11) {
        if (j11 == 0) {
            return this;
        }
        return m158356of(this.era, Jdk8Methods.safeAdd(this.yearOfEra, (int) j11), this.monthOfYear, this.dayOfMonth);
    }

    @Override // org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p836bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        if (isSupported(temporalField)) {
            ChronoField chronoField = (ChronoField) temporalField;
            int i11 = C386931.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? getChronology().range(chronoField) : ValueRange.m158367of(1L, 1000L) : ValueRange.m158367of(1L, 5L) : ValueRange.m158367of(1L, lengthOfYear()) : ValueRange.m158367of(1L, lengthOfMonth());
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public long toEpochDay() {
        return getGregorianEpochDay(this.yearOfEra, this.monthOfYear, this.dayOfMonth);
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.chrono.ChronoLocalDate
    public /* bridge */ /* synthetic */ ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        return super.until(chronoLocalDate);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    private HijrahDate(long j11) {
        int[] hijrahDateInfo = getHijrahDateInfo(j11);
        checkValidYearOfEra(hijrahDateInfo[1]);
        checkValidMonth(hijrahDateInfo[2]);
        checkValidDayOfMonth(hijrahDateInfo[3]);
        checkValidDayOfYear(hijrahDateInfo[4]);
        this.era = HijrahEra.m158357of(hijrahDateInfo[0]);
        int i11 = hijrahDateInfo[1];
        this.yearOfEra = i11;
        this.monthOfYear = hijrahDateInfo[2];
        this.dayOfMonth = hijrahDateInfo[3];
        this.dayOfYear = hijrahDateInfo[4];
        this.dayOfWeek = DayOfWeek.m158320of(hijrahDateInfo[5]);
        this.gregorianEpochDay = j11;
        this.isLeapYear = isLeapYear(i11);
    }

    private static int getDayOfMonth(int i11, int i12, int i13) {
        int iIntValue;
        Integer[] adjustedMonthDays = getAdjustedMonthDays(i13);
        if (i11 >= 0) {
            if (i12 > 0) {
                iIntValue = adjustedMonthDays[i12].intValue();
            } else {
                return i11;
            }
        } else {
            if (isLeapYear(i13)) {
                i11 += 355;
            } else {
                i11 += 354;
            }
            if (i12 > 0) {
                iIntValue = adjustedMonthDays[i12].intValue();
            } else {
                return i11;
            }
        }
        return i11 - iIntValue;
    }

    private static int getDayOfYear(int i11, int i12, int i13) {
        Integer[] adjustedCycle = getAdjustedCycle(i11);
        if (i12 > 0) {
            return i12 - adjustedCycle[i13].intValue();
        }
        return adjustedCycle[i13].intValue() + i12;
    }

    private static long getGregorianEpochDay(int i11, int i12, int i13) {
        return yearToGregorianEpochDay(i11) + getMonthDays(i12 - 1, i11) + i13;
    }

    private static int[] getHijrahDateInfo(long j11) {
        int i11;
        int i12;
        int dayOfYear;
        int monthOfYear;
        int dayOfMonth;
        int value;
        int i13;
        long j12 = j11 - (-492148);
        if (j12 >= 0) {
            int cycleNumber = getCycleNumber(j12);
            int dayOfCycle = getDayOfCycle(j12, cycleNumber);
            int yearInCycle = getYearInCycle(cycleNumber, dayOfCycle);
            dayOfYear = getDayOfYear(cycleNumber, dayOfCycle, yearInCycle);
            i11 = (cycleNumber * 30) + yearInCycle + 1;
            monthOfYear = getMonthOfYear(dayOfYear, i11);
            dayOfMonth = getDayOfMonth(dayOfYear, monthOfYear, i11) + 1;
            value = HijrahEra.AH.getValue();
        } else {
            int i14 = (int) j12;
            int i15 = i14 / 10631;
            int i16 = i14 % 10631;
            if (i16 == 0) {
                i15++;
                i16 = -10631;
            }
            int yearInCycle2 = getYearInCycle(i15, i16);
            int dayOfYear2 = getDayOfYear(i15, i16, yearInCycle2);
            i11 = 1 - ((i15 * 30) - yearInCycle2);
            if (isLeapYear(i11)) {
                i12 = dayOfYear2 + 355;
            } else {
                i12 = dayOfYear2 + 354;
            }
            dayOfYear = i12;
            monthOfYear = getMonthOfYear(dayOfYear, i11);
            dayOfMonth = getDayOfMonth(dayOfYear, monthOfYear, i11) + 1;
            value = HijrahEra.BEFORE_AH.getValue();
        }
        int i17 = dayOfMonth;
        int i18 = i11;
        int i19 = value;
        int i21 = (int) ((j11 - (-492153)) % 7);
        if (i21 <= 0) {
            i13 = 7;
        } else {
            i13 = 0;
        }
        return new int[]{i19, i18, monthOfYear + 1, i17, dayOfYear + 1, i21 + i13};
    }

    private static int getMonthDays(int i11, int i12) {
        return getAdjustedMonthDays(i12)[i11].intValue();
    }

    public static int getMonthLength(int i11, int i12) {
        return getAdjustedMonthLength(i12)[i11].intValue();
    }

    private static int getMonthOfYear(int i11, int i12) {
        int i13;
        Integer[] adjustedMonthDays = getAdjustedMonthDays(i12);
        int i14 = 0;
        if (i11 >= 0) {
            while (i14 < adjustedMonthDays.length) {
                if (i11 < adjustedMonthDays[i14].intValue()) {
                    return i14 - 1;
                }
                i14++;
            }
            return 11;
        }
        if (isLeapYear(i12)) {
            i13 = i11 + 355;
        } else {
            i13 = i11 + 354;
        }
        while (i14 < adjustedMonthDays.length) {
            if (i13 < adjustedMonthDays[i14].intValue()) {
                return i14 - 1;
            }
            i14++;
        }
        return 11;
    }

    private static int getYearInCycle(int i11, long j11) {
        Integer[] adjustedCycle = getAdjustedCycle(i11);
        int i12 = 0;
        if (j11 == 0) {
            return 0;
        }
        if (j11 > 0) {
            while (i12 < adjustedCycle.length) {
                if (j11 < adjustedCycle[i12].intValue()) {
                    return i12 - 1;
                }
                i12++;
            }
            return 29;
        }
        long j12 = -j11;
        while (i12 < adjustedCycle.length) {
            if (j12 <= adjustedCycle[i12].intValue()) {
                return i12 - 1;
            }
            i12++;
        }
        return 29;
    }

    public static HijrahDate now(Clock clock) {
        return HijrahChronology.INSTANCE.dateNow(clock);
    }

    /* renamed from: of */
    public static HijrahDate m158356of(HijrahEra hijrahEra, int i11, int i12, int i13) {
        Jdk8Methods.requireNonNull(hijrahEra, "era");
        checkValidYearOfEra(i11);
        checkValidMonth(i12);
        checkValidDayOfMonth(i13);
        return new HijrahDate(getGregorianEpochDay(hijrahEra.prolepticYear(i11), i12, i13));
    }

    private static void readDeviationConfig() throws Throwable {
        InputStream configFileInputStream = getConfigFileInputStream();
        if (configFileInputStream != null) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(configFileInputStream));
                int i11 = 0;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            i11++;
                            parseLine(line.trim(), i11);
                        } else {
                            bufferedReader2.close();
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static ChronoLocalDate readExternal(DataInput dataInput) throws IOException {
        return HijrahChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.chrono.ChronoLocalDate
    public final ChronoLocalDateTime<HijrahDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public HijrahDate minus(TemporalAmount temporalAmount) {
        return (HijrahDate) super.minus(temporalAmount);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public HijrahDate with(TemporalAdjuster temporalAdjuster) {
        return (HijrahDate) super.with(temporalAdjuster);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public HijrahDate minus(long j11, TemporalUnit temporalUnit) {
        return (HijrahDate) super.minus(j11, temporalUnit);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public HijrahDate plus(TemporalAmount temporalAmount) {
        return (HijrahDate) super.plus(temporalAmount);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.temporal.Temporal
    public HijrahDate with(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            chronoField.checkValidValue(j11);
            int i11 = (int) j11;
            switch (C386931.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()]) {
                case 1:
                    return resolvePreviousValid(this.yearOfEra, this.monthOfYear, i11);
                case 2:
                    int i12 = i11 - 1;
                    return resolvePreviousValid(this.yearOfEra, (i12 / 30) + 1, (i12 % 30) + 1);
                case 3:
                    return plusDays((j11 - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
                case 4:
                    if (this.yearOfEra < 1) {
                        i11 = 1 - i11;
                    }
                    return resolvePreviousValid(i11, this.monthOfYear, this.dayOfMonth);
                case 5:
                    return plusDays(j11 - this.dayOfWeek.getValue());
                case 6:
                    return plusDays(j11 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 7:
                    return plusDays(j11 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return new HijrahDate(i11);
                case 9:
                    return plusDays((j11 - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
                case 10:
                    return resolvePreviousValid(this.yearOfEra, i11, this.dayOfMonth);
                case 11:
                    return resolvePreviousValid(i11, this.monthOfYear, this.dayOfMonth);
                case 12:
                    return resolvePreviousValid(1 - this.yearOfEra, this.monthOfYear, this.dayOfMonth);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            }
        }
        return (HijrahDate) temporalField.adjustInto(this, j11);
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.temporal.Temporal
    public HijrahDate plus(long j11, TemporalUnit temporalUnit) {
        return (HijrahDate) super.plus(j11, temporalUnit);
    }

    /* renamed from: of */
    public static HijrahDate m158355of(LocalDate localDate) {
        return new HijrahDate(localDate.toEpochDay());
    }
}
