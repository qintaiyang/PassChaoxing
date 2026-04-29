package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.AbstractC37102m2;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatcherLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1963#2,14:135\n*S KotlinDebug\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatcherLoader\n*L\n38#1:135,14\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37034b0 {

    /* renamed from: a */
    @NotNull
    public static final C37034b0 f137182a;

    /* renamed from: b */
    public static final boolean f137183b = false;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public static final AbstractC37102m2 f137184c;

    static {
        C37034b0 c37034b0 = new C37034b0();
        f137182a = c37034b0;
        C37069s0.m152570f(C37037c0.f137188a, true);
        f137184c = c37034b0.m152440a();
    }

    /* renamed from: a */
    public final AbstractC37102m2 m152440a() {
        Object next;
        AbstractC37102m2 abstractC37102m2M152448f;
        try {
            List listM149335I3 = SequencesKt___SequencesKt.m149335I3(SequencesKt__SequencesKt.m149283j(ServiceLoader.load(InterfaceC37031a0.class, InterfaceC37031a0.class.getClassLoader()).iterator()));
            Iterator it = listM149335I3.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo151098a = ((InterfaceC37031a0) next).mo151098a();
                    do {
                        Object next2 = it.next();
                        int iMo151098a2 = ((InterfaceC37031a0) next2).mo151098a();
                        if (iMo151098a < iMo151098a2) {
                            next = next2;
                            iMo151098a = iMo151098a2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC37031a0 interfaceC37031a0 = (InterfaceC37031a0) next;
            if (interfaceC37031a0 != null && (abstractC37102m2M152448f = C37037c0.m152448f(interfaceC37031a0, listM149335I3)) != null) {
                return abstractC37102m2M152448f;
            }
            return C37037c0.m152444b(null, null, 3, null);
        } catch (Throwable th2) {
            return C37037c0.m152444b(th2, null, 2, null);
        }
    }
}
