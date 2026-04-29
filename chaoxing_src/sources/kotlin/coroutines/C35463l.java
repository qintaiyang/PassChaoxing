package kotlin.coroutines;

import androidx.concurrent.futures.C0995a;
import h50.InterfaceC33545c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC36762y0
/* renamed from: kotlin.coroutines.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35463l<T> implements InterfaceC35446e<T>, InterfaceC33545c {

    /* renamed from: b */
    @NotNull
    public static final a f133500b = new a(null);

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater<C35463l<?>, Object> f133501c = AtomicReferenceFieldUpdater.newUpdater(C35463l.class, Object.class, "result");

    /* renamed from: a */
    @NotNull
    public final InterfaceC35446e<T> f133502a;

    @Nullable
    private volatile Object result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.coroutines.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m143550a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C35463l(@NotNull InterfaceC35446e<? super T> delegate, @Nullable Object obj) {
        C35645f0.m144276p(delegate, "delegate");
        this.f133502a = delegate;
        this.result = obj;
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: a */
    public final Object m143549a() throws Throwable {
        Object obj = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
        if (obj == coroutineSingletons) {
            if (C0995a.m1537a(f133501c, this, coroutineSingletons, C35460b.m143544l())) {
                return C35460b.m143544l();
            }
            obj = this.result;
        }
        if (obj == CoroutineSingletons.RESUMED) {
            return C35460b.m143544l();
        }
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
        return obj;
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<T> interfaceC35446e = this.f133502a;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return this.f133502a.getContext();
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) {
        while (true) {
            Object obj2 = this.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
            if (obj2 == coroutineSingletons) {
                if (C0995a.m1537a(f133501c, this, coroutineSingletons, obj)) {
                    return;
                }
            } else {
                if (obj2 != C35460b.m143544l()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (C0995a.m1537a(f133501c, this, C35460b.m143544l(), CoroutineSingletons.RESUMED)) {
                    this.f133502a.resumeWith(obj);
                    return;
                }
            }
        }
    }

    @NotNull
    public String toString() {
        return "SafeContinuation for " + this.f133502a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC36762y0
    public C35463l(@NotNull InterfaceC35446e<? super T> delegate) {
        this(delegate, CoroutineSingletons.UNDECIDED);
        C35645f0.m144276p(delegate, "delegate");
    }
}
