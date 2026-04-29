package kotlin.time;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDurationJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationJvm.kt\nkotlin/time/DurationJvmKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
/* renamed from: kotlin.time.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36724i {

    /* renamed from: a */
    public static final boolean f136624a = false;

    /* renamed from: b */
    @NotNull
    public static final ThreadLocal<DecimalFormat>[] f136625b;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i11 = 0; i11 < 4; i11++) {
            threadLocalArr[i11] = new ThreadLocal<>();
        }
        f136625b = threadLocalArr;
    }

    /* renamed from: a */
    public static final DecimalFormat m150752a(int i11) {
        DecimalFormat decimalFormat = new DecimalFormat("0");
        if (i11 > 0) {
            decimalFormat.setMinimumFractionDigits(i11);
        }
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat;
    }

    @NotNull
    /* renamed from: b */
    public static final String m150753b(double d11, int i11) {
        DecimalFormat decimalFormatM150752a;
        ThreadLocal<DecimalFormat>[] threadLocalArr = f136625b;
        if (i11 < threadLocalArr.length) {
            ThreadLocal<DecimalFormat> threadLocal = threadLocalArr[i11];
            DecimalFormat decimalFormatM150752a2 = threadLocal.get();
            if (decimalFormatM150752a2 == null) {
                decimalFormatM150752a2 = m150752a(i11);
                threadLocal.set(decimalFormatM150752a2);
            }
            decimalFormatM150752a = decimalFormatM150752a2;
        } else {
            decimalFormatM150752a = m150752a(i11);
        }
        String str = decimalFormatM150752a.format(d11);
        C35645f0.m144275o(str, "format(...)");
        return str;
    }

    /* renamed from: c */
    public static final boolean m150754c() {
        return f136624a;
    }
}
