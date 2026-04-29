package y50;

import java.lang.Comparable;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: y50.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC41562f<T extends Comparable<? super T>> extends InterfaceC41563g<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.f$a */
    public static final class a {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m168199a(@NotNull InterfaceC41562f<T> interfaceC41562f, @NotNull T value) {
            C35645f0.m144276p(value, "value");
            return interfaceC41562f.mo168190a(interfaceC41562f.getStart(), value) && interfaceC41562f.mo168190a(value, interfaceC41562f.getEndInclusive());
        }

        /* renamed from: b */
        public static <T extends Comparable<? super T>> boolean m168200b(@NotNull InterfaceC41562f<T> interfaceC41562f) {
            return !interfaceC41562f.mo168190a(interfaceC41562f.getStart(), interfaceC41562f.getEndInclusive());
        }
    }

    /* renamed from: a */
    boolean mo168190a(@NotNull T t11, @NotNull T t12);

    @Override // y50.InterfaceC41563g
    boolean contains(@NotNull T t11);

    @Override // y50.InterfaceC41563g
    boolean isEmpty();
}
