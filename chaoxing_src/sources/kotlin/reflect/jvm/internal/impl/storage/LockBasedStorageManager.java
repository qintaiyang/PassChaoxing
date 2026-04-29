package kotlin.reflect.jvm.internal.impl.storage;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.C35487h2;
import kotlin.reflect.jvm.internal.impl.utils.C36554d;
import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LockBasedStorageManager implements InterfaceC36414m {

    /* renamed from: d */
    public static final String f135950d = C36680l0.m150148W5(LockBasedStorageManager.class.getCanonicalName(), C3734b.f7400h, "");

    /* renamed from: e */
    public static final InterfaceC36414m f135951e = new C36388a("NO_LOCKS", InterfaceC36393f.f135962a, C36406e.f135981b);

    /* renamed from: f */
    public static final /* synthetic */ boolean f135952f = false;

    /* renamed from: a */
    public final InterfaceC36411j f135953a;

    /* renamed from: b */
    public final InterfaceC36393f f135954b;

    /* renamed from: c */
    public final String f135955c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum NotValue {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$a */
    public static class C36388a extends LockBasedStorageManager {
        public C36388a(String str, InterfaceC36393f interfaceC36393f, InterfaceC36411j interfaceC36411j) {
            super(str, interfaceC36393f, interfaceC36411j, null);
        }

        /* renamed from: j */
        public static /* synthetic */ void m148564j(int i11) {
            String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 1 ? 3 : 2];
            if (i11 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i11 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i11 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager
        @NotNull
        /* renamed from: p */
        public <K, V> C36401n<V> mo148563p(@NotNull String str, K k11) {
            if (str == null) {
                m148564j(0);
            }
            C36401n<V> c36401nM148588a = C36401n.m148588a();
            if (c36401nM148588a == null) {
                m148564j(1);
            }
            return c36401nM148588a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$b */
    public class C36389b<T> extends C36397j<T> {

        /* renamed from: e */
        public final /* synthetic */ Object f135956e;

        /* renamed from: a */
        private static /* synthetic */ void m148565a(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36389b(LockBasedStorageManager lockBasedStorageManager, InterfaceC39199a interfaceC39199a, Object obj) {
            super(lockBasedStorageManager, interfaceC39199a);
            this.f135956e = obj;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36395h
        @NotNull
        /* renamed from: e */
        public C36401n<T> mo148566e(boolean z11) {
            C36401n<T> c36401nM148589d = C36401n.m148589d(this.f135956e);
            if (c36401nM148589d == null) {
                m148565a(0);
            }
            return c36401nM148589d;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$c */
    public class C36390c<T> extends AbstractC36398k<T> {

        /* renamed from: f */
        public final /* synthetic */ InterfaceC39210l f135958f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC39210l f135959g;

        /* renamed from: a */
        private static /* synthetic */ void m148567a(int i11) {
            String str = i11 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i11 != 2 ? 2 : 3];
            if (i11 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i11 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i11 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36390c(LockBasedStorageManager lockBasedStorageManager, InterfaceC39199a interfaceC39199a, InterfaceC39210l interfaceC39210l, InterfaceC39210l interfaceC39210l2) {
            super(lockBasedStorageManager, interfaceC39199a);
            this.f135958f = interfaceC39210l;
            this.f135959g = interfaceC39210l2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36395h
        @NotNull
        /* renamed from: e */
        public C36401n<T> mo148566e(boolean z11) {
            InterfaceC39210l interfaceC39210l = this.f135958f;
            if (interfaceC39210l == null) {
                C36401n<T> c36401nMo148566e = super.mo148566e(z11);
                if (c36401nMo148566e == null) {
                    m148567a(0);
                }
                return c36401nMo148566e;
            }
            C36401n<T> c36401nM148589d = C36401n.m148589d(interfaceC39210l.invoke(Boolean.valueOf(z11)));
            if (c36401nM148589d == null) {
                m148567a(1);
            }
            return c36401nM148589d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.AbstractC36396i
        /* renamed from: f */
        public void mo148568f(@NotNull T t11) {
            if (t11 == null) {
                m148567a(2);
            }
            this.f135959g.invoke(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$d */
    public static class C36391d<K, V> extends C36392e<K, V> implements InterfaceC36402a<K, V> {

        /* renamed from: d */
        public static final /* synthetic */ boolean f135961d = false;

        public /* synthetic */ C36391d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, C36388a c36388a) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* renamed from: b */
        private static /* synthetic */ void m148569b(int i11) {
            String str = i11 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 3 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 == 2) {
                objArr[0] = "computation";
            } else if (i11 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i11 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i11 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i11 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36391d(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<C36394g<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, null);
            if (lockBasedStorageManager == null) {
                m148569b(0);
            }
            if (concurrentMap == null) {
                m148569b(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36392e, kotlin.reflect.jvm.internal.impl.storage.InterfaceC36402a
        @NotNull
        /* renamed from: a */
        public V mo148570a(K k11, @NotNull InterfaceC39199a<? extends V> interfaceC39199a) {
            if (interfaceC39199a == null) {
                m148569b(2);
            }
            V v11 = (V) super.mo148570a(k11, interfaceC39199a);
            if (v11 == null) {
                m148569b(3);
            }
            return v11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$e */
    public static class C36392e<K, V> extends C36399l<C36394g<K, V>, V> implements InterfaceC36403b<K, V> {
        public /* synthetic */ C36392e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, C36388a c36388a) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* renamed from: b */
        private static /* synthetic */ void m148571b(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i11 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$e$a */
        public class a implements InterfaceC39210l<C36394g<K, V>, V> {
            @Override // q50.InterfaceC39210l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public V invoke(C36394g<K, V> c36394g) {
                return (V) c36394g.f135964b.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36392e(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<C36394g<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new a());
            if (lockBasedStorageManager == null) {
                m148571b(0);
            }
            if (concurrentMap == null) {
                m148571b(1);
            }
        }

        @Nullable
        /* renamed from: a */
        public V mo148570a(K k11, @NotNull InterfaceC39199a<? extends V> interfaceC39199a) {
            if (interfaceC39199a == null) {
                m148571b(2);
            }
            return invoke(new C36394g(k11, interfaceC39199a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$f */
    public interface InterfaceC36393f {

        /* renamed from: a */
        public static final InterfaceC36393f f135962a = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$f$a */
        public static class a implements InterfaceC36393f {
            /* renamed from: b */
            public static /* synthetic */ void m148574b(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.InterfaceC36393f
            @NotNull
            /* renamed from: a */
            public RuntimeException mo148573a(@NotNull Throwable th2) {
                if (th2 == null) {
                    m148574b(0);
                }
                throw C36554d.m149131b(th2);
            }
        }

        @NotNull
        /* renamed from: a */
        RuntimeException mo148573a(@NotNull Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$g */
    public static class C36394g<K, V> {

        /* renamed from: a */
        public final K f135963a;

        /* renamed from: b */
        public final InterfaceC39199a<? extends V> f135964b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f135963a.equals(((C36394g) obj).f135963a);
        }

        public int hashCode() {
            return this.f135963a.hashCode();
        }

        public C36394g(K k11, InterfaceC39199a<? extends V> interfaceC39199a) {
            this.f135963a = k11;
            this.f135964b = interfaceC39199a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$h */
    public static class C36395h<T> implements InterfaceC36410i<T> {

        /* renamed from: a */
        public final LockBasedStorageManager f135965a;

        /* renamed from: b */
        public final InterfaceC39199a<? extends T> f135966b;

        /* renamed from: c */
        @Nullable
        public volatile Object f135967c;

        /* renamed from: a */
        private static /* synthetic */ void m148576a(int i11) {
            String str = (i11 == 2 || i11 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 2 || i11 == 3) ? 2 : 3];
            if (i11 == 1) {
                objArr[0] = "computable";
            } else if (i11 == 2 || i11 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i11 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i11 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i11 != 2 && i11 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 2 && i11 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public C36395h(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
            if (lockBasedStorageManager == null) {
                m148576a(0);
            }
            if (interfaceC39199a == null) {
                m148576a(1);
            }
            this.f135967c = NotValue.NOT_COMPUTED;
            this.f135965a = lockBasedStorageManager;
            this.f135966b = interfaceC39199a;
        }

        /* renamed from: c */
        public boolean m148578c() {
            return (this.f135967c == NotValue.NOT_COMPUTED || this.f135967c == NotValue.COMPUTING) ? false : true;
        }

        @NotNull
        /* renamed from: e */
        public C36401n<T> mo148566e(boolean z11) {
            C36401n<T> c36401nMo148563p = this.f135965a.mo148563p("in a lazy value", null);
            if (c36401nMo148563p == null) {
                m148576a(2);
            }
            return c36401nMo148563p;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // q50.InterfaceC39199a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public T invoke() {
            T tInvoke;
            Object obj = this.f135967c;
            if (!(obj instanceof NotValue)) {
                return (T) WrappedValues.m149109f(obj);
            }
            this.f135965a.f135953a.lock();
            try {
                Object obj2 = this.f135967c;
                if (obj2 instanceof NotValue) {
                    NotValue notValue = NotValue.COMPUTING;
                    if (obj2 == notValue) {
                        this.f135967c = NotValue.RECURSION_WAS_DETECTED;
                        C36401n<T> c36401nMo148566e = mo148566e(true);
                        if (!c36401nMo148566e.m148591c()) {
                            tInvoke = c36401nMo148566e.m148590b();
                        } else if (obj2 == NotValue.RECURSION_WAS_DETECTED) {
                            C36401n<T> c36401nMo148566e2 = mo148566e(false);
                            if (c36401nMo148566e2.m148591c()) {
                                this.f135967c = notValue;
                                try {
                                    tInvoke = this.f135966b.invoke();
                                    mo148577b(tInvoke);
                                    this.f135967c = tInvoke;
                                } catch (Throwable th2) {
                                    if (C36554d.m149130a(th2)) {
                                        this.f135967c = NotValue.NOT_COMPUTED;
                                        throw th2;
                                    }
                                    if (this.f135967c == NotValue.COMPUTING) {
                                        this.f135967c = WrappedValues.m149106c(th2);
                                    }
                                    throw this.f135965a.f135954b.mo148573a(th2);
                                }
                            } else {
                                tInvoke = c36401nMo148566e2.m148590b();
                            }
                        }
                    }
                } else {
                    tInvoke = (T) WrappedValues.m149109f(obj2);
                }
                return tInvoke;
            } finally {
                this.f135965a.f135953a.unlock();
            }
        }

        /* renamed from: b */
        public void mo148577b(T t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$i */
    public static abstract class AbstractC36396i<T> extends C36395h<T> {

        /* renamed from: d */
        @Nullable
        public volatile C36412k<T> f135968d;

        /* renamed from: a */
        private static /* synthetic */ void m148579a(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* renamed from: f */
        public abstract void mo148568f(T t11);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC36396i(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
            super(lockBasedStorageManager, interfaceC39199a);
            if (lockBasedStorageManager == null) {
                m148579a(0);
            }
            if (interfaceC39199a == null) {
                m148579a(1);
            }
            this.f135968d = null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36395h
        /* renamed from: b */
        public final void mo148577b(T t11) {
            this.f135968d = new C36412k<>(t11);
            try {
                mo148568f(t11);
            } finally {
                this.f135968d = null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36395h, q50.InterfaceC39199a
        public T invoke() {
            C36412k<T> c36412k = this.f135968d;
            return (c36412k == null || !c36412k.m148596b()) ? (T) super.invoke() : c36412k.m148595a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$j */
    public static class C36397j<T> extends C36395h<T> implements InterfaceC36409h<T> {

        /* renamed from: d */
        public static final /* synthetic */ boolean f135969d = false;

        /* renamed from: a */
        private static /* synthetic */ void m148580a(int i11) {
            String str = i11 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 2 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "computable";
            } else if (i11 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i11 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i11 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36397j(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
            super(lockBasedStorageManager, interfaceC39199a);
            if (lockBasedStorageManager == null) {
                m148580a(0);
            }
            if (interfaceC39199a == null) {
                m148580a(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36395h, q50.InterfaceC39199a
        @NotNull
        public T invoke() {
            T t11 = (T) super.invoke();
            if (t11 == null) {
                m148580a(2);
            }
            return t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$k */
    public static abstract class AbstractC36398k<T> extends AbstractC36396i<T> implements InterfaceC36409h<T> {

        /* renamed from: e */
        public static final /* synthetic */ boolean f135970e = false;

        /* renamed from: a */
        private static /* synthetic */ void m148581a(int i11) {
            String str = i11 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 2 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "computable";
            } else if (i11 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i11 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i11 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC36398k(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
            super(lockBasedStorageManager, interfaceC39199a);
            if (lockBasedStorageManager == null) {
                m148581a(0);
            }
            if (interfaceC39199a == null) {
                m148581a(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.AbstractC36396i, kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36395h, q50.InterfaceC39199a
        @NotNull
        public T invoke() {
            T t11 = (T) super.invoke();
            if (t11 == null) {
                m148581a(2);
            }
            return t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$l */
    public static class C36399l<K, V> implements InterfaceC36408g<K, V> {

        /* renamed from: a */
        public final LockBasedStorageManager f135971a;

        /* renamed from: b */
        public final ConcurrentMap<K, Object> f135972b;

        /* renamed from: c */
        public final InterfaceC39210l<? super K, ? extends V> f135973c;

        /* renamed from: b */
        private static /* synthetic */ void m148582b(int i11) {
            String str = (i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 3 || i11 == 4) ? 2 : 3];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 == 2) {
                objArr[0] = "compute";
            } else if (i11 == 3 || i11 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i11 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i11 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i11 != 3 && i11 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 3 && i11 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public C36399l(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l) {
            if (lockBasedStorageManager == null) {
                m148582b(0);
            }
            if (concurrentMap == null) {
                m148582b(1);
            }
            if (interfaceC39210l == null) {
                m148582b(2);
            }
            this.f135971a = lockBasedStorageManager;
            this.f135972b = concurrentMap;
            this.f135973c = interfaceC39210l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g
        /* renamed from: d */
        public boolean mo148583d(K k11) {
            Object obj = this.f135972b.get(k11);
            return (obj == null || obj == NotValue.COMPUTING) ? false : true;
        }

        /* renamed from: e */
        public LockBasedStorageManager m148584e() {
            return this.f135971a;
        }

        @NotNull
        /* renamed from: f */
        public final AssertionError m148585f(K k11, Object obj) {
            AssertionError assertionError = (AssertionError) LockBasedStorageManager.m148551q(new AssertionError("Race condition detected on input " + k11 + ". Old value is " + obj + " under " + this.f135971a));
            if (assertionError == null) {
                m148582b(4);
            }
            return assertionError;
        }

        @NotNull
        /* renamed from: g */
        public C36401n<V> m148586g(K k11, boolean z11) {
            C36401n<V> c36401nMo148563p = this.f135971a.mo148563p("", k11);
            if (c36401nMo148563p == null) {
                m148582b(3);
            }
            return c36401nMo148563p;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
  0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v17 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x0087, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:42:0x00a4, B:43:0x00a5, B:44:0x00af, B:45:0x00b0, B:46:0x00b7, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:49:0x0018, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
        @Override // q50.InterfaceC39210l
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public V invoke(K k11) {
            V vM148590b;
            Object obj = this.f135972b.get(k11);
            if (obj != null && obj != NotValue.COMPUTING) {
                return (V) WrappedValues.m149107d(obj);
            }
            this.f135971a.f135953a.lock();
            try {
                Object obj2 = this.f135972b.get(k11);
                NotValue notValue = NotValue.COMPUTING;
                if (obj2 == notValue) {
                    obj2 = NotValue.RECURSION_WAS_DETECTED;
                    C36401n<V> c36401nM148586g = m148586g(k11, true);
                    if (!c36401nM148586g.m148591c()) {
                        vM148590b = c36401nM148586g.m148590b();
                    } else if (obj2 == NotValue.RECURSION_WAS_DETECTED) {
                        C36401n<V> c36401nM148586g2 = m148586g(k11, false);
                        if (!c36401nM148586g2.m148591c()) {
                            vM148590b = c36401nM148586g2.m148590b();
                        } else {
                            if (obj2 == null) {
                                AssertionError assertionErrorM148585f = null;
                                try {
                                    this.f135972b.put(k11, notValue);
                                    V vInvoke = this.f135973c.invoke(k11);
                                    Object objPut = this.f135972b.put(k11, WrappedValues.m149105b(vInvoke));
                                    if (objPut == notValue) {
                                        return vInvoke;
                                    }
                                    assertionErrorM148585f = m148585f(k11, objPut);
                                    throw assertionErrorM148585f;
                                } catch (Throwable th2) {
                                    if (C36554d.m149130a(th2)) {
                                        this.f135972b.remove(k11);
                                        throw th2;
                                    }
                                    if (th2 == assertionErrorM148585f) {
                                        throw this.f135971a.f135954b.mo148573a(th2);
                                    }
                                    Object objPut2 = this.f135972b.put(k11, WrappedValues.m149106c(th2));
                                    if (objPut2 != NotValue.COMPUTING) {
                                        throw m148585f(k11, objPut2);
                                    }
                                    throw this.f135971a.f135954b.mo148573a(th2);
                                }
                            }
                            vM148590b = (V) WrappedValues.m149107d(obj2);
                        }
                    }
                }
                return vM148590b;
            } finally {
                this.f135971a.f135953a.unlock();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m */
    public static class C36400m<K, V> extends C36399l<K, V> implements InterfaceC36407f<K, V> {

        /* renamed from: d */
        public static final /* synthetic */ boolean f135974d = false;

        /* renamed from: b */
        private static /* synthetic */ void m148587b(int i11) {
            String str = i11 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 3 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 == 2) {
                objArr[0] = "compute";
            } else if (i11 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i11 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i11 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36400m(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l) {
            super(lockBasedStorageManager, concurrentMap, interfaceC39210l);
            if (lockBasedStorageManager == null) {
                m148587b(0);
            }
            if (concurrentMap == null) {
                m148587b(1);
            }
            if (interfaceC39210l == null) {
                m148587b(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C36399l, q50.InterfaceC39210l
        @NotNull
        public V invoke(K k11) {
            V v11 = (V) super.invoke(k11);
            if (v11 == null) {
                m148587b(3);
            }
            return v11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$n */
    public static class C36401n<T> {

        /* renamed from: c */
        public static final /* synthetic */ boolean f135975c = false;

        /* renamed from: a */
        public final T f135976a;

        /* renamed from: b */
        public final boolean f135977b;

        @NotNull
        /* renamed from: a */
        public static <T> C36401n<T> m148588a() {
            return new C36401n<>(null, true);
        }

        @NotNull
        /* renamed from: d */
        public static <T> C36401n<T> m148589d(T t11) {
            return new C36401n<>(t11, false);
        }

        /* renamed from: b */
        public T m148590b() {
            return this.f135976a;
        }

        /* renamed from: c */
        public boolean m148591c() {
            return this.f135977b;
        }

        public C36401n(T t11, boolean z11) {
            this.f135976a = t11;
            this.f135977b = z11;
        }

        public String toString() {
            if (m148591c()) {
                return "FALL_THROUGH";
            }
            return String.valueOf(this.f135976a);
        }
    }

    public /* synthetic */ LockBasedStorageManager(String str, InterfaceC36393f interfaceC36393f, InterfaceC36411j interfaceC36411j, C36388a c36388a) {
        this(str, interfaceC36393f, interfaceC36411j);
    }

    public LockBasedStorageManager(@NotNull String str, @NotNull InterfaceC36393f interfaceC36393f, @NotNull InterfaceC36411j interfaceC36411j) {
        if (str == null) {
            m148547j(4);
        }
        if (interfaceC36393f == null) {
            m148547j(5);
        }
        if (interfaceC36411j == null) {
            m148547j(6);
        }
        this.f135953a = interfaceC36411j;
        this.f135954b = interfaceC36393f;
        this.f135955c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ void m148547j(int i11) {
        String str = (i11 == 10 || i11 == 13 || i11 == 20 || i11 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 10 || i11 == 13 || i11 == 20 || i11 == 37) ? 2 : 3];
        if (i11 == 1 || i11 == 3 || i11 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i11 != 6) {
            switch (i11) {
                case 8:
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case 28:
                case 30:
                case 31:
                case 32:
                case 34:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i11 == 10 || i11 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i11 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i11 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 10 && i11 != 13 && i11 != 20 && i11 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: m */
    public static <K> ConcurrentMap<K, Object> m148550m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    @NotNull
    /* renamed from: q */
    public static <T extends Throwable> T m148551q(@NotNull T t11) {
        if (t11 == null) {
            m148547j(36);
        }
        StackTraceElement[] stackTrace = t11.getStackTrace();
        int length = stackTrace.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            if (!stackTrace[i11].getClassName().startsWith(f135950d)) {
                break;
            }
            i11++;
        }
        List listSubList = Arrays.asList(stackTrace).subList(i11, length);
        t11.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
        return t11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: a */
    public <K, V> InterfaceC36407f<K, V> mo148552a(@NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l) {
        if (interfaceC39210l == null) {
            m148547j(9);
        }
        InterfaceC36407f<K, V> interfaceC36407fM148561n = m148561n(interfaceC39210l, m148550m());
        if (interfaceC36407fM148561n == null) {
            m148547j(10);
        }
        return interfaceC36407fM148561n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: b */
    public <K, V> InterfaceC36408g<K, V> mo148553b(@NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l) {
        if (interfaceC39210l == null) {
            m148547j(19);
        }
        InterfaceC36408g<K, V> interfaceC36408gM148562o = m148562o(interfaceC39210l, m148550m());
        if (interfaceC36408gM148562o == null) {
            m148547j(20);
        }
        return interfaceC36408gM148562o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: c */
    public <T> InterfaceC36409h<T> mo148554c(@NotNull InterfaceC39199a<? extends T> interfaceC39199a, @NotNull T t11) {
        if (interfaceC39199a == null) {
            m148547j(26);
        }
        if (t11 == null) {
            m148547j(27);
        }
        return new C36389b(this, interfaceC39199a, t11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: d */
    public <T> InterfaceC36409h<T> mo148555d(@NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m148547j(23);
        }
        return new C36397j(this, interfaceC39199a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: e */
    public <T> InterfaceC36410i<T> mo148556e(@NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m148547j(30);
        }
        return new C36395h(this, interfaceC39199a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: f */
    public <T> InterfaceC36409h<T> mo148557f(@NotNull InterfaceC39199a<? extends T> interfaceC39199a, InterfaceC39210l<? super Boolean, ? extends T> interfaceC39210l, @NotNull InterfaceC39210l<? super T, C35487h2> interfaceC39210l2) {
        if (interfaceC39199a == null) {
            m148547j(28);
        }
        if (interfaceC39210l2 == null) {
            m148547j(29);
        }
        return new C36390c(this, interfaceC39199a, interfaceC39210l, interfaceC39210l2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: g */
    public <K, V> InterfaceC36402a<K, V> mo148558g() {
        return new C36391d(this, m148550m(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    @NotNull
    /* renamed from: h */
    public <K, V> InterfaceC36403b<K, V> mo148559h() {
        return new C36392e(this, m148550m(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m
    /* renamed from: i */
    public <T> T mo148560i(@NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m148547j(34);
        }
        this.f135953a.lock();
        try {
            return interfaceC39199a.invoke();
        } finally {
        }
    }

    @NotNull
    /* renamed from: n */
    public <K, V> InterfaceC36407f<K, V> m148561n(@NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l, @NotNull ConcurrentMap<K, Object> concurrentMap) {
        if (interfaceC39210l == null) {
            m148547j(14);
        }
        if (concurrentMap == null) {
            m148547j(15);
        }
        return new C36400m(this, concurrentMap, interfaceC39210l);
    }

    @NotNull
    /* renamed from: o */
    public <K, V> InterfaceC36408g<K, V> m148562o(@NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l, @NotNull ConcurrentMap<K, Object> concurrentMap) {
        if (interfaceC39210l == null) {
            m148547j(21);
        }
        if (concurrentMap == null) {
            m148547j(22);
        }
        return new C36399l(this, concurrentMap, interfaceC39210l);
    }

    @NotNull
    /* renamed from: p */
    public <K, V> C36401n<V> mo148563p(@NotNull String str, K k11) {
        String str2;
        if (str == null) {
            m148547j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (k11 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k11;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) m148551q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f135955c + ")";
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (InterfaceC39210l<InterruptedException, C35487h2>) null);
    }

    public LockBasedStorageManager(String str, @Nullable Runnable runnable, @Nullable InterfaceC39210l<InterruptedException, C35487h2> interfaceC39210l) {
        this(str, InterfaceC36393f.f135962a, InterfaceC36411j.f135982a.m148594a(runnable, interfaceC39210l));
    }
}
