package androidx.window.layout;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.window.layout.WindowMetricsCalculator;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.window.layout.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2589d {
    static {
        WindowMetricsCalculator.Companion companion = WindowMetricsCalculator.Companion;
    }

    @NotNull
    /* renamed from: a */
    public static WindowMetrics m2329a(WindowMetricsCalculator windowMetricsCalculator, @NotNull Context context) {
        C35645f0.m144276p(context, "context");
        throw new NotImplementedError("Must override computeCurrentWindowMetrics(context) and provide an implementation.");
    }

    @NotNull
    /* renamed from: b */
    public static WindowMetrics m2330b(WindowMetricsCalculator windowMetricsCalculator, @NotNull Context context) {
        C35645f0.m144276p(context, "context");
        throw new NotImplementedError("Must override computeMaximumWindowMetrics(context) and provide an implementation.");
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: c */
    public static WindowMetricsCalculator m2331c() {
        return WindowMetricsCalculator.Companion.getOrCreate();
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public static void m2332d(@NotNull WindowMetricsCalculatorDecorator windowMetricsCalculatorDecorator) {
        WindowMetricsCalculator.Companion.overrideDecorator(windowMetricsCalculatorDecorator);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public static void m2333e() {
        WindowMetricsCalculator.Companion.reset();
    }
}
