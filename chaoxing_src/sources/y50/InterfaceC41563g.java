package y50;

import java.lang.Comparable;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC41563g<T extends Comparable<? super T>> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.g$a */
    public static final class a {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m168201a(@NotNull InterfaceC41563g<T> interfaceC41563g, @NotNull T value) {
            C35645f0.m144276p(value, "value");
            return value.compareTo(interfaceC41563g.getStart()) >= 0 && value.compareTo(interfaceC41563g.getEndInclusive()) <= 0;
        }

        /* renamed from: b */
        public static <T extends Comparable<? super T>> boolean m168202b(@NotNull InterfaceC41563g<T> interfaceC41563g) {
            if (interfaceC41563g.getStart().compareTo(interfaceC41563g.getEndInclusive()) > 0) {
                return true;
            }
            return false;
        }
    }

    boolean contains(@NotNull T t11);

    @NotNull
    T getEndInclusive();

    @NotNull
    T getStart();

    boolean isEmpty();
}
