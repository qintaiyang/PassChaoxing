package androidx.room;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.room.InvalidationTracker;
import com.alipay.sdk.widget.C4504d;
import h50.InterfaceC33546d;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class RoomTrackingLiveData<T> extends LiveData<T> {

    @NotNull
    private final AtomicBoolean computing;

    @NotNull
    private final InvalidationLiveDataContainer container;

    @NotNull
    private final RoomDatabase database;
    private final boolean inTransaction;

    @NotNull
    private final AtomicBoolean invalid;

    @NotNull
    private final InterfaceC35450i launchContext;

    @NotNull
    private final InvalidationTracker.Observer observer;

    @NotNull
    private final AtomicBoolean registeredObserver;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomTrackingLiveData$invalidated$1", m135786f = "RoomTrackingLiveData.android.kt", m135787i = {}, m135788l = {113}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.RoomTrackingLiveData$invalidated$1 */
    public static final class C19491 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;
        final /* synthetic */ RoomTrackingLiveData<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19491(RoomTrackingLiveData<T> roomTrackingLiveData, InterfaceC35446e<? super C19491> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.this$0 = roomTrackingLiveData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19491(this.this$0, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C19491) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                RoomTrackingLiveData<T> roomTrackingLiveData = this.this$0;
                this.label = 1;
                if (roomTrackingLiveData.refresh(this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomTrackingLiveData$onActive$1", m135786f = "RoomTrackingLiveData.android.kt", m135787i = {}, m135788l = {123}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.RoomTrackingLiveData$onActive$1 */
    public static final class C19501 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;
        final /* synthetic */ RoomTrackingLiveData<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19501(RoomTrackingLiveData<T> roomTrackingLiveData, InterfaceC35446e<? super C19501> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.this$0 = roomTrackingLiveData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19501(this.this$0, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C19501) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                RoomTrackingLiveData<T> roomTrackingLiveData = this.this$0;
                this.label = 1;
                if (roomTrackingLiveData.refresh(this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.RoomTrackingLiveData", m135786f = "RoomTrackingLiveData.android.kt", m135787i = {0, 0}, m135788l = {82}, m135789m = C4504d.f9769w, m135790n = {"this", "computed"}, m135791s = {"L$0", "I$0"})
    /* renamed from: androidx.room.RoomTrackingLiveData$refresh$1 */
    public static final class C19511 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ RoomTrackingLiveData<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19511(RoomTrackingLiveData<T> roomTrackingLiveData, InterfaceC35446e<? super C19511> interfaceC35446e) {
            super(interfaceC35446e);
            this.this$0 = roomTrackingLiveData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.refresh(this);
        }
    }

    public /* synthetic */ RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z11, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(roomDatabase, invalidationLiveDataContainer, z11, strArr);
    }

    @Nullable
    public abstract Object compute(@NotNull InterfaceC35446e<? super T> interfaceC35446e);

    private RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z11, String[] strArr) {
        this.database = roomDatabase;
        this.container = invalidationLiveDataContainer;
        this.inTransaction = z11;
        this.observer = new RoomTrackingLiveData$observer$1(strArr, this);
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.launchContext = roomDatabase.inCompatibilityMode$room_runtime_release() ? z11 ? roomDatabase.getTransactionContext$room_runtime_release() : roomDatabase.getQueryContext() : EmptyCoroutineContext.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a A[Catch: all -> 0x0033, Exception -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0035, blocks: (B:12:0x002c, B:29:0x006a), top: B:49:0x002c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002c, B:27:0x0062, B:29:0x006a, B:36:0x0085, B:33:0x007a, B:34:0x0082), top: B:48:0x0022, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005f -> B:27:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0094 -> B:41:0x0096). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refresh(InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C19511 c19511;
        RoomTrackingLiveData roomTrackingLiveData;
        RoomTrackingLiveData<T> roomTrackingLiveData2;
        RoomTrackingLiveData<T> roomTrackingLiveData3;
        if (interfaceC35446e instanceof C19511) {
            c19511 = (C19511) interfaceC35446e;
            int i11 = c19511.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19511.label = i11 - Integer.MIN_VALUE;
            } else {
                c19511 = new C19511(this, interfaceC35446e);
            }
        }
        Object obj = c19511.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19511.label;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i13 = c19511.I$0;
                roomTrackingLiveData = (RoomTrackingLiveData) c19511.L$0;
                try {
                    C35328a1.m140697n(obj);
                    Object obj2 = obj;
                    int i14 = i13;
                    roomTrackingLiveData = roomTrackingLiveData;
                    while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                        c19511.L$0 = roomTrackingLiveData;
                        c19511.I$0 = 1;
                        c19511.label = 1;
                        Object objCompute = roomTrackingLiveData.compute(c19511);
                        if (objCompute == objM143544l) {
                            return objM143544l;
                        }
                        obj2 = objCompute;
                        i14 = 1;
                    }
                    if (i14 != 0) {
                        roomTrackingLiveData.postValue(obj2);
                    }
                    if (i14 != 0 || !roomTrackingLiveData3.invalid.get()) {
                        return C35487h2.f133515a;
                    }
                    roomTrackingLiveData2 = roomTrackingLiveData3;
                    if (roomTrackingLiveData2.computing.compareAndSet(false, true)) {
                        roomTrackingLiveData3 = roomTrackingLiveData2;
                        i14 = 0;
                        if (i14 != 0) {
                        }
                        return C35487h2.f133515a;
                    }
                    obj2 = null;
                    roomTrackingLiveData = roomTrackingLiveData2;
                    i14 = 0;
                    while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                    }
                    if (i14 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    return C35487h2.f133515a;
                } catch (Exception e11) {
                    throw new RuntimeException("Exception while computing database live data.", e11);
                }
            }
            C35328a1.m140697n(obj);
            if (this.registeredObserver.compareAndSet(false, true)) {
                this.database.getInvalidationTracker().addWeakObserver(this.observer);
            }
            roomTrackingLiveData2 = this;
            if (roomTrackingLiveData2.computing.compareAndSet(false, true)) {
            }
        } finally {
            roomTrackingLiveData.computing.set(false);
        }
    }

    @NotNull
    public final RoomDatabase getDatabase() {
        return this.database;
    }

    public final boolean getInTransaction() {
        return this.inTransaction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void invalidated() {
        boolean zHasActiveObservers = hasActiveObservers();
        if (this.invalid.compareAndSet(false, true) && zHasActiveObservers) {
            C37084j.m152652f(this.database.getCoroutineScope(), this.launchContext, null, new C19491(this, null), 2, null);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        this.container.onActive(this);
        C37084j.m152652f(this.database.getCoroutineScope(), this.launchContext, null, new C19501(this, null), 2, null);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        this.container.onInactive(this);
    }
}
