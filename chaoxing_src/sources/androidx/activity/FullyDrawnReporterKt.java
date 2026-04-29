package androidx.activity;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FullyDrawnReporterKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporterKt$reportWhenComplete$1\n*L\n1#1,190:1\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.activity.FullyDrawnReporterKt", m135786f = "FullyDrawnReporter.kt", m135787i = {0}, m135788l = {185}, m135789m = "reportWhenComplete", m135790n = {"$this$reportWhenComplete"}, m135791s = {"L$0"})
    /* renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1 */
    public static final class C02231 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
        }

        public C02231(InterfaceC35446e<? super C02231> interfaceC35446e) {
            super(interfaceC35446e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.h2] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object reportWhenComplete(@NotNull FullyDrawnReporter fullyDrawnReporter, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C02231 c02231;
        FullyDrawnReporter fullyDrawnReporter2;
        if (interfaceC35446e instanceof C02231) {
            c02231 = (C02231) interfaceC35446e;
            int i11 = c02231.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c02231.label = i11 - Integer.MIN_VALUE;
            } else {
                c02231 = new C02231(interfaceC35446e);
            }
        }
        Object obj = c02231.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c02231.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return C35487h2.f133515a;
                }
                c02231.L$0 = fullyDrawnReporter;
                c02231.label = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (interfaceC39210l.invoke(c02231) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) c02231.L$0;
                C35328a1.m140697n(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            C35639c0.m144233d(1);
            fullyDrawnReporter2.removeReporter();
            C35639c0.m144232c(1);
            fullyDrawnReporter = C35487h2.f133515a;
            return fullyDrawnReporter;
        } catch (Throwable th2) {
            C35639c0.m144233d(1);
            fullyDrawnReporter.removeReporter();
            C35639c0.m144232c(1);
            throw th2;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        fullyDrawnReporter.addReporter();
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return C35487h2.f133515a;
        }
        try {
            interfaceC39210l.invoke(interfaceC35446e);
            C35639c0.m144233d(1);
            fullyDrawnReporter.removeReporter();
            C35639c0.m144232c(1);
            return C35487h2.f133515a;
        } catch (Throwable th2) {
            C35639c0.m144233d(1);
            fullyDrawnReporter.removeReporter();
            C35639c0.m144232c(1);
            throw th2;
        }
    }
}
