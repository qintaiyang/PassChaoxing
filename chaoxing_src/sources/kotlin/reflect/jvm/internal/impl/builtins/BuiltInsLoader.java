package kotlin.reflect.jvm.internal.impl.builtins;

import b60.InterfaceC2885a;
import b60.InterfaceC2886b;
import b60.InterfaceC2887c;
import java.util.ServiceLoader;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35867h0;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface BuiltInsLoader {

    /* renamed from: a */
    @NotNull
    public static final Companion f133947a = Companion.f133948a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f133948a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final InterfaceC35477f0<BuiltInsLoader> f133949b = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<BuiltInsLoader>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader$Companion$Instance$2
            @Override // q50.InterfaceC39199a
            @NotNull
            public final BuiltInsLoader invoke() {
                ServiceLoader implementations = ServiceLoader.load(BuiltInsLoader.class, BuiltInsLoader.class.getClassLoader());
                C35645f0.m144275o(implementations, "implementations");
                BuiltInsLoader builtInsLoader = (BuiltInsLoader) C35411r0.m143200J2(implementations);
                if (builtInsLoader != null) {
                    return builtInsLoader;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
        });

        @NotNull
        /* renamed from: a */
        public final BuiltInsLoader m145120a() {
            return f133949b.getValue();
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC35867h0 mo145119a(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull Iterable<? extends InterfaceC2886b> iterable, @NotNull InterfaceC2887c interfaceC2887c, @NotNull InterfaceC2885a interfaceC2885a, boolean z11);
}
