package y50;

import java.lang.Comparable;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
/* renamed from: y50.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC41574r<T extends Comparable<? super T>> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.r$a */
    public static final class a {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m168237a(@NotNull InterfaceC41574r<T> interfaceC41574r, @NotNull T value) {
            C35645f0.m144276p(value, "value");
            return value.compareTo(interfaceC41574r.getStart()) >= 0 && value.compareTo(interfaceC41574r.mo168126c()) < 0;
        }

        /* renamed from: b */
        public static <T extends Comparable<? super T>> boolean m168238b(@NotNull InterfaceC41574r<T> interfaceC41574r) {
            if (interfaceC41574r.getStart().compareTo(interfaceC41574r.mo168126c()) >= 0) {
                return true;
            }
            return false;
        }
    }

    @NotNull
    /* renamed from: c */
    T mo168126c();

    boolean contains(@NotNull T t11);

    @NotNull
    T getStart();

    boolean isEmpty();
}
