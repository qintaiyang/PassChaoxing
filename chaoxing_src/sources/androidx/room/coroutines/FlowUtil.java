package androidx.room.coroutines;

import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import h50.InterfaceC33546d;
import java.util.Arrays;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFlowBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,40:1\n53#2:41\n55#2:45\n50#3:42\n55#3:44\n107#4:43\n*S KotlinDebug\n*F\n+ 1 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n*L\n37#1:41\n37#1:45\n37#1:42\n37#1:44\n37#1:43\n*E\n"})
@InterfaceC38925j(name = "FlowUtil")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FlowUtil {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <R> InterfaceC36951e<R> createFlow(@NotNull final RoomDatabase db2, final boolean z11, @NotNull String[] tableNames, @NotNull final InterfaceC39210l<? super SQLiteConnection, ? extends R> block) {
        C35645f0.m144276p(db2, "db");
        C35645f0.m144276p(tableNames, "tableNames");
        C35645f0.m144276p(block, "block");
        final InterfaceC36951e interfaceC36951eM152137W = C36953g.m152137W(db2.getInvalidationTracker().createFlow((String[]) Arrays.copyOf(tableNames, tableNames.length), true));
        return new InterfaceC36951e<R>() { // from class: androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n*L\n1#1,222:1\n54#2:223\n38#3:224\n*E\n"})
            /* renamed from: androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2 */
            public static final class C19702<T> implements InterfaceC36952f {
                final /* synthetic */ InterfaceC39210l $block$inlined;
                final /* synthetic */ RoomDatabase $db$inlined;
                final /* synthetic */ boolean $inTransaction$inlined;
                final /* synthetic */ InterfaceC36952f $this_unsafeFlow;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC33546d(m135785c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", m135786f = "FlowBuilder.kt", m135787i = {}, m135788l = {224, 223}, m135789m = "emit", m135790n = {}, m135791s = {})
                /* renamed from: androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC35446e interfaceC35446e) {
                        super(interfaceC35446e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C19702.this.emit(null, this);
                    }
                }

                public C19702(InterfaceC36952f interfaceC36952f, RoomDatabase roomDatabase, boolean z11, InterfaceC39210l interfaceC39210l) {
                    this.$this_unsafeFlow = interfaceC36952f;
                    this.$db$inlined = roomDatabase;
                    this.$inTransaction$inlined = z11;
                    this.$block$inlined = interfaceC39210l;
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
                
                    if (r8.emit(r9, r0) == r1) goto L22;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    InterfaceC36952f interfaceC36952f;
                    if (interfaceC35446e instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC35446e;
                        int i11 = anonymousClass1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i11 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC35446e);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM143544l = C35460b.m143544l();
                    int i12 = anonymousClass1.label;
                    if (i12 == 0) {
                        C35328a1.m140697n(obj2);
                        InterfaceC36952f interfaceC36952f2 = this.$this_unsafeFlow;
                        RoomDatabase roomDatabase = this.$db$inlined;
                        boolean z11 = this.$inTransaction$inlined;
                        InterfaceC39210l interfaceC39210l = this.$block$inlined;
                        anonymousClass1.L$0 = interfaceC36952f2;
                        anonymousClass1.label = 1;
                        Object objPerformSuspending = DBUtil.performSuspending(roomDatabase, true, z11, interfaceC39210l, anonymousClass1);
                        if (objPerformSuspending != objM143544l) {
                            obj2 = objPerformSuspending;
                            interfaceC36952f = interfaceC36952f2;
                        }
                        return objM143544l;
                    }
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C35328a1.m140697n(obj2);
                        return C35487h2.f133515a;
                    }
                    InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) anonymousClass1.L$0;
                    C35328a1.m140697n(obj2);
                    interfaceC36952f = interfaceC36952f3;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36951eM152137W.collect(new C19702(interfaceC36952f, db2, z11, block), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        };
    }
}
