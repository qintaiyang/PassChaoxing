package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.time.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36727l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.l$a */
    public static final /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136630a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f136630a = iArr;
        }
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: a */
    public static final double m150779a(double d11, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
        C35645f0.m144276p(sourceUnit, "sourceUnit");
        C35645f0.m144276p(targetUnit, "targetUnit");
        long jConvert = targetUnit.getTimeUnit$kotlin_stdlib().convert(1L, sourceUnit.getTimeUnit$kotlin_stdlib());
        return jConvert > 0 ? d11 * jConvert : d11 / sourceUnit.getTimeUnit$kotlin_stdlib().convert(1L, targetUnit.getTimeUnit$kotlin_stdlib());
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: b */
    public static final long m150780b(long j11, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
        C35645f0.m144276p(sourceUnit, "sourceUnit");
        C35645f0.m144276p(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit$kotlin_stdlib().convert(j11, sourceUnit.getTimeUnit$kotlin_stdlib());
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: c */
    public static final long m150781c(long j11, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
        C35645f0.m144276p(sourceUnit, "sourceUnit");
        C35645f0.m144276p(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit$kotlin_stdlib().convert(j11, sourceUnit.getTimeUnit$kotlin_stdlib());
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    @NotNull
    /* renamed from: d */
    public static final DurationUnit m150782d(@NotNull TimeUnit timeUnit) {
        C35645f0.m144276p(timeUnit, "<this>");
        switch (a.f136630a[timeUnit.ordinal()]) {
            case 1:
                return DurationUnit.NANOSECONDS;
            case 2:
                return DurationUnit.MICROSECONDS;
            case 3:
                return DurationUnit.MILLISECONDS;
            case 4:
                return DurationUnit.SECONDS;
            case 5:
                return DurationUnit.MINUTES;
            case 6:
                return DurationUnit.HOURS;
            case 7:
                return DurationUnit.DAYS;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    @NotNull
    /* renamed from: e */
    public static final TimeUnit m150783e(@NotNull DurationUnit durationUnit) {
        C35645f0.m144276p(durationUnit, "<this>");
        return durationUnit.getTimeUnit$kotlin_stdlib();
    }
}
