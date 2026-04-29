package androidx.room;

import androidx.room.util.DBUtil;
import h50.InterfaceC33546d;
import java.util.ArrayList;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36952f;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", m135786f = "InvalidationTracker.kt", m135787i = {0, 1}, m135788l = {233, 233, 237}, m135789m = "invokeSuspend", m135790n = {"$this$flow", "$this$flow"}, m135791s = {"L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TriggerBasedInvalidationTracker$createFlow$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super Set<? extends String>>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ String[] $resolvedTableNames;
    final /* synthetic */ int[] $tableIds;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", m135786f = "InvalidationTracker.kt", m135787i = {}, m135788l = {233}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1 */
    public static final class C19531 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;
        final /* synthetic */ TriggerBasedInvalidationTracker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19531(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC35446e<? super C19531> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.this$0 = triggerBasedInvalidationTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19531(this.this$0, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C19531) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.this$0;
                this.label = 1;
                if (triggerBasedInvalidationTracker.syncTriggers$room_runtime_release(this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$createFlow$1$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,604:1\n3912#2:605\n4011#2:606\n13467#2,2:607\n4012#2,2:609\n13469#2:611\n4014#2:612\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$createFlow$1$2\n*L\n245#1:605\n245#1:606\n245#1:607,2\n245#1:609,2\n245#1:611\n245#1:612\n*E\n"})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2 */
    public static final class C19542<T> implements InterfaceC36952f {
        final /* synthetic */ InterfaceC36952f<Set<String>> $$this$flow;
        final /* synthetic */ Ref.ObjectRef<int[]> $currentVersions;
        final /* synthetic */ boolean $emitInitialState;
        final /* synthetic */ String[] $resolvedTableNames;
        final /* synthetic */ int[] $tableIds;

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC35446e interfaceC35446e) {
            return emit((int[]) obj, (InterfaceC35446e<? super C35487h2>) interfaceC35446e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C19542(Ref.ObjectRef<int[]> objectRef, boolean z11, InterfaceC36952f<? super Set<String>> interfaceC36952f, String[] strArr, int[] iArr) {
            this.$currentVersions = objectRef;
            this.$emitInitialState = z11;
            this.$$this$flow = interfaceC36952f;
            this.$resolvedTableNames = strArr;
            this.$tableIds = iArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            if (r14.emit(r2, r0) == r1) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
        
            if (r14.emit(r2, r0) == r1) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
        
            return r1;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(int[] iArr, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 triggerBasedInvalidationTracker$createFlow$1$2$emit$1;
            C19542<T> c19542;
            Object obj;
            if (interfaceC35446e instanceof TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) {
                triggerBasedInvalidationTracker$createFlow$1$2$emit$1 = (TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) interfaceC35446e;
                int i11 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$1 = new TriggerBasedInvalidationTracker$createFlow$1$2$emit$1(this, interfaceC35446e);
                }
            }
            Object obj2 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj2);
                Ref.ObjectRef<int[]> objectRef = this.$currentVersions;
                if (objectRef.element == null) {
                    if (this.$emitInitialState) {
                        InterfaceC36952f<Set<String>> interfaceC36952f = this.$$this$flow;
                        Set<String> setM142313wz = C35340a0.m142313wz(this.$resolvedTableNames);
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$1.L$0 = this;
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$1.L$1 = iArr;
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$1.label = 1;
                    }
                    c19542 = this;
                    obj = iArr;
                } else {
                    String[] strArr = this.$resolvedTableNames;
                    int[] iArr2 = this.$tableIds;
                    ArrayList arrayList = new ArrayList();
                    int length = strArr.length;
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < length) {
                        String str = strArr[i13];
                        int i15 = i14 + 1;
                        int[] iArr3 = objectRef.element;
                        if (iArr3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        int i16 = iArr2[i14];
                        if (iArr3[i16] != iArr[i16]) {
                            arrayList.add(str);
                        }
                        i13++;
                        i14 = i15;
                    }
                    if (!arrayList.isEmpty()) {
                        InterfaceC36952f<Set<String>> interfaceC36952f2 = this.$$this$flow;
                        Set<String> setM143313f6 = C35411r0.m143313f6(arrayList);
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$1.L$0 = this;
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$1.L$1 = iArr;
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$1.label = 2;
                    }
                    c19542 = this;
                    obj = iArr;
                }
            } else {
                if (i12 != 1 && i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = (T) ((int[]) triggerBasedInvalidationTracker$createFlow$1$2$emit$1.L$1);
                c19542 = (C19542) triggerBasedInvalidationTracker$createFlow$1$2$emit$1.L$0;
                C35328a1.m140697n(obj2);
                obj = obj3;
            }
            c19542.$currentVersions.element = (T) obj;
            return C35487h2.f133515a;
        }
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC36952f<? super Set<? extends String>> interfaceC36952f, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke2((InterfaceC36952f<? super Set<String>>) interfaceC36952f, interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, int[] iArr, boolean z11, String[] strArr, InterfaceC35446e<? super TriggerBasedInvalidationTracker$createFlow$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = triggerBasedInvalidationTracker;
        this.$tableIds = iArr;
        this.$emitInitialState = z11;
        this.$resolvedTableNames = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.this$0, this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, interfaceC35446e);
        triggerBasedInvalidationTracker$createFlow$1.L$0 = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC36952f<? super Set<String>> interfaceC36952f, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((TriggerBasedInvalidationTracker$createFlow$1) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (kotlinx.coroutines.C37017h.m152350h((kotlin.coroutines.InterfaceC35450i) r12, r5, r11) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0093, code lost:
    
        if (r12.collect(r4, r11) != r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC36952f interfaceC36952f;
        InterfaceC36952f interfaceC36952f2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C35328a1.m140697n(obj);
                        throw new KotlinNothingValueException();
                    }
                    interfaceC36952f2 = (InterfaceC36952f) this.L$0;
                    C35328a1.m140697n(obj);
                    interfaceC36952f = interfaceC36952f2;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ObservedTableVersions observedTableVersions = this.this$0.observedTableVersions;
                    C19542 c19542 = new C19542(objectRef, this.$emitInitialState, interfaceC36952f, this.$resolvedTableNames, this.$tableIds);
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    interfaceC36952f2 = (InterfaceC36952f) this.L$0;
                    C35328a1.m140697n(obj);
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) this.L$0;
                if (this.this$0.observedTableStates.onObserverAdded$room_runtime_release(this.$tableIds)) {
                    RoomDatabase roomDatabase = this.this$0.database;
                    this.L$0 = interfaceC36952f3;
                    this.label = 1;
                    Object coroutineContext = DBUtil.getCoroutineContext(roomDatabase, false, this);
                    if (coroutineContext != objM143544l) {
                        interfaceC36952f2 = interfaceC36952f3;
                        obj = coroutineContext;
                    }
                    return objM143544l;
                }
                interfaceC36952f = interfaceC36952f3;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                ObservedTableVersions observedTableVersions2 = this.this$0.observedTableVersions;
                C19542 c195422 = new C19542(objectRef2, this.$emitInitialState, interfaceC36952f, this.$resolvedTableNames, this.$tableIds);
                this.L$0 = null;
                this.label = 3;
            }
            C19531 c19531 = new C19531(this.this$0, null);
            this.L$0 = interfaceC36952f2;
            this.label = 2;
        } catch (Throwable th2) {
            this.this$0.observedTableStates.onObserverRemoved$room_runtime_release(this.$tableIds);
            throw th2;
        }
    }
}
