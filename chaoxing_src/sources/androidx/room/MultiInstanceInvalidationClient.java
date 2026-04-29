package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.IMultiInstanceInvalidationCallback;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.InvalidationTracker;
import h50.InterfaceC33546d;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35421u1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C36985o;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.flow.InterfaceC36955i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMultiInstanceInvalidationClient.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,146:1\n1#2:147\n60#3:148\n63#3:152\n50#4:149\n55#4:151\n107#5:150\n*S KotlinDebug\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n*L\n133#1:148\n133#1:152\n133#1:149\n133#1:151\n133#1:150\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MultiInstanceInvalidationClient {
    private final Context appContext;
    private int clientId;

    @NotNull
    private final InterfaceC37110o0 coroutineScope;

    @NotNull
    private final InterfaceC36955i<Set<String>> invalidatedTables;

    @NotNull
    private final IMultiInstanceInvalidationCallback invalidationCallback;

    @Nullable
    private IMultiInstanceInvalidationService invalidationService;

    @NotNull
    private final InvalidationTracker invalidationTracker;

    @NotNull
    private final String name;

    @NotNull
    private final MultiInstanceInvalidationClient$observer$1 observer;

    @NotNull
    private final ServiceConnection serviceConnection;

    @NotNull
    private final AtomicBoolean stopped;

    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.room.MultiInstanceInvalidationClient$observer$1] */
    public MultiInstanceInvalidationClient(@NotNull Context context, @NotNull String name, @NotNull InvalidationTracker invalidationTracker) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(invalidationTracker, "invalidationTracker");
        this.name = name;
        this.invalidationTracker = invalidationTracker;
        this.appContext = context.getApplicationContext();
        this.coroutineScope = invalidationTracker.getDatabase$room_runtime_release().getCoroutineScope();
        this.stopped = new AtomicBoolean(true);
        this.invalidatedTables = C36985o.m152284a(0, 0, BufferOverflow.SUSPEND);
        final String[] tableNames$room_runtime_release = invalidationTracker.getTableNames$room_runtime_release();
        this.observer = new InvalidationTracker.Observer(tableNames$room_runtime_release) { // from class: androidx.room.MultiInstanceInvalidationClient$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public boolean isRemote$room_runtime_release() {
                return true;
            }

            @Override // androidx.room.InvalidationTracker.Observer
            public void onInvalidated(Set<String> tables) {
                C35645f0.m144276p(tables, "tables");
                if (this.this$0.stopped.get()) {
                    return;
                }
                try {
                    IMultiInstanceInvalidationService iMultiInstanceInvalidationService = this.this$0.invalidationService;
                    if (iMultiInstanceInvalidationService != null) {
                        iMultiInstanceInvalidationService.broadcastInvalidation(this.this$0.clientId, (String[]) tables.toArray(new String[0]));
                    }
                } catch (RemoteException e11) {
                    Log.w(Room.LOG_TAG, "Cannot broadcast invalidation", e11);
                }
            }
        };
        this.invalidationCallback = new IMultiInstanceInvalidationCallback.Stub() { // from class: androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1
            @Override // androidx.room.IMultiInstanceInvalidationCallback
            public void onInvalidation(String[] tables) {
                C35645f0.m144276p(tables, "tables");
                C37084j.m152652f(this.this$0.coroutineScope, null, null, new C1937x5cbf7351(tables, this.this$0, null), 3, null);
            }
        };
        this.serviceConnection = new ServiceConnection() { // from class: androidx.room.MultiInstanceInvalidationClient$serviceConnection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name2, IBinder service) {
                C35645f0.m144276p(name2, "name");
                C35645f0.m144276p(service, "service");
                this.this$0.invalidationService = IMultiInstanceInvalidationService.Stub.asInterface(service);
                this.this$0.registerCallback();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name2) {
                C35645f0.m144276p(name2, "name");
                this.this$0.invalidationService = null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerCallback() {
        try {
            IMultiInstanceInvalidationService iMultiInstanceInvalidationService = this.invalidationService;
            if (iMultiInstanceInvalidationService != null) {
                this.clientId = iMultiInstanceInvalidationService.registerCallback(this.invalidationCallback, this.name);
            }
        } catch (RemoteException e11) {
            Log.w(Room.LOG_TAG, "Cannot register multi-instance invalidation callback", e11);
        }
    }

    @NotNull
    public final InterfaceC36951e<Set<String>> createFlow(@NotNull final String[] resolvedTableNames) {
        C35645f0.m144276p(resolvedTableNames, "resolvedTableNames");
        final InterfaceC36955i<Set<String>> interfaceC36955i = this.invalidatedTables;
        return new InterfaceC36951e<Set<? extends String>>() { // from class: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n61#2:223\n62#2:239\n134#3,2:224\n136#3:227\n137#3,4:229\n141#3:234\n142#3,2:236\n13402#4:226\n13403#4:235\n1863#5:228\n1864#5:233\n1#6:238\n*S KotlinDebug\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n*L\n135#1:226\n135#1:235\n136#1:228\n136#1:233\n*E\n"})
            /* renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2 */
            public static final class C19362<T> implements InterfaceC36952f {
                final /* synthetic */ String[] $resolvedTableNames$inlined;
                final /* synthetic */ InterfaceC36952f $this_unsafeFlow;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC33546d(m135785c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", m135786f = "MultiInstanceInvalidationClient.android.kt", m135787i = {}, m135788l = {239}, m135789m = "emit", m135790n = {}, m135791s = {})
                /* renamed from: androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
                        return C19362.this.emit(null, this);
                    }
                }

                public C19362(InterfaceC36952f interfaceC36952f, String[] strArr) {
                    this.$this_unsafeFlow = interfaceC36952f;
                    this.$resolvedTableNames$inlined = strArr;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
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
                        InterfaceC36952f interfaceC36952f = this.$this_unsafeFlow;
                        Set set = (Set) obj;
                        Set setM143429d = C35421u1.m143429d();
                        for (String str : this.$resolvedTableNames$inlined) {
                            Iterator<T> it = set.iterator();
                            while (it.hasNext()) {
                                if (C36670g0.m149920c2(str, (String) it.next(), true)) {
                                    setM143429d.add(str);
                                }
                            }
                        }
                        Set setM143426a = C35421u1.m143426a(setM143429d);
                        if (setM143426a.isEmpty()) {
                            setM143426a = null;
                        }
                        if (setM143426a != null) {
                            anonymousClass1.label = 1;
                            if (interfaceC36952f.emit(setM143426a, anonymousClass1) == objM143544l) {
                                return objM143544l;
                            }
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C35328a1.m140697n(obj2);
                    }
                    return C35487h2.f133515a;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f<? super Set<? extends String>> interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36955i.collect(new C19362(interfaceC36952f, resolvedTableNames), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    public final InvalidationTracker getInvalidationTracker() {
        return this.invalidationTracker;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void start(@NotNull Intent serviceIntent) {
        C35645f0.m144276p(serviceIntent, "serviceIntent");
        if (this.stopped.compareAndSet(true, false)) {
            this.appContext.bindService(serviceIntent, this.serviceConnection, 1);
            this.invalidationTracker.addRemoteObserver$room_runtime_release(this.observer);
        }
    }

    public final void stop() {
        if (this.stopped.compareAndSet(false, true)) {
            this.invalidationTracker.removeObserver(this.observer);
            try {
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = this.invalidationService;
                if (iMultiInstanceInvalidationService != null) {
                    iMultiInstanceInvalidationService.unregisterCallback(this.invalidationCallback, this.clientId);
                }
            } catch (RemoteException e11) {
                Log.w(Room.LOG_TAG, "Cannot unregister multi-instance invalidation callback", e11);
            }
            this.appContext.unbindService(this.serviceConnection);
        }
    }
}
