package androidx.room;

import h50.InterfaceC33546d;
import hk.C33666o;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.C36992v;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.flow.InterfaceC36980j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableVersions\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,604:1\n230#2,5:605\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableVersions\n*L\n590#1:605,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ObservedTableVersions {

    @NotNull
    private final InterfaceC36980j<int[]> versions;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.ObservedTableVersions", m135786f = "InvalidationTracker.kt", m135787i = {}, m135788l = {602}, m135789m = C33666o.f128687U, m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.ObservedTableVersions$collect$1 */
    public static final class C19381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C19381(InterfaceC35446e<? super C19381> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ObservedTableVersions.this.collect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(@NotNull InterfaceC36952f<? super int[]> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        C19381 c19381;
        if (interfaceC35446e instanceof C19381) {
            c19381 = (C19381) interfaceC35446e;
            int i11 = c19381.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19381.label = i11 - Integer.MIN_VALUE;
            } else {
                c19381 = new C19381(interfaceC35446e);
            }
        }
        Object obj = c19381.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19381.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36980j<int[]> interfaceC36980j = this.versions;
            c19381.label = 1;
            if (interfaceC36980j.collect(interfaceC36952f, c19381) == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final void increment(@NotNull Set<Integer> tableIds) {
        int[] value;
        int[] iArr;
        C35645f0.m144276p(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        InterfaceC36980j<int[]> interfaceC36980j = this.versions;
        do {
            value = interfaceC36980j.getValue();
            int[] iArr2 = value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = tableIds.contains(Integer.valueOf(i11)) ? iArr2[i11] + 1 : iArr2[i11];
            }
        } while (!interfaceC36980j.compareAndSet(value, iArr));
    }

    public ObservedTableVersions(int i11) {
        this.versions = C36992v.m152299a(new int[i11]);
    }
}
