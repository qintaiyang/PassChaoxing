package kotlin;

import com.chaoxing.mobile.chat.widget.C10256w;
import j50.InterfaceC35063f;
import java.io.Serializable;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38923h;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC38923h
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Result<T> implements Serializable {

    @NotNull
    public static final C35324a Companion = new C35324a(null);

    @Nullable
    private final Object value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Failure implements Serializable {

        @InterfaceC38922g
        @NotNull
        public final Throwable exception;

        public Failure(@NotNull Throwable exception) {
            C35645f0.m144276p(exception, "exception");
            this.exception = exception;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof Failure) && C35645f0.m144267g(this.exception, ((Failure) obj).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(" + this.exception + ')';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.Result$a */
    public static final class C35324a {
        public /* synthetic */ C35324a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35324a() {
        }

        @InterfaceC38925j(name = C10256w.f34831j)
        @InterfaceC35063f
        /* renamed from: a */
        public final <T> Object m140680a(Throwable exception) {
            C35645f0.m144276p(exception, "exception");
            return Result.m170506constructorimpl(C35328a1.m140684a(exception));
        }

        @InterfaceC38925j(name = "success")
        @InterfaceC35063f
        /* renamed from: b */
        public final <T> Object m140681b(T t11) {
            return Result.m170506constructorimpl(t11);
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Result m170505boximpl(Object obj) {
        return new Result(obj);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m170507equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof Result) && C35645f0.m144267g(obj, ((Result) obj2).m170515unboximpl());
    }

    @Nullable
    /* renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m170509exceptionOrNullimpl(Object obj) {
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        return null;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m170511hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m170512isFailureimpl(Object obj) {
        return obj instanceof Failure;
    }

    /* renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m170513isSuccessimpl(Object obj) {
        return !(obj instanceof Failure);
    }

    @NotNull
    /* renamed from: toString-impl, reason: not valid java name */
    public static String m170514toStringimpl(Object obj) {
        if (obj instanceof Failure) {
            return ((Failure) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m170507equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m170511hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m170514toStringimpl(this.value);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m170515unboximpl() {
        return this.value;
    }

    @InterfaceC36762y0
    private /* synthetic */ Result(Object obj) {
        this.value = obj;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m170508equalsimpl0(Object obj, Object obj2) {
        return C35645f0.m144267g(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: getOrNull-impl, reason: not valid java name */
    private static final T m170510getOrNullimpl(Object obj) {
        if (m170512isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @InterfaceC36762y0
    public static /* synthetic */ void getValue$annotations() {
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m170506constructorimpl(@Nullable Object obj) {
        return obj;
    }
}
