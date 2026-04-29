package kotlin.coroutines;

import androidx.activity.C0264s;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36742u;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.coroutines.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35461j {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36742u
    @Nullable
    /* renamed from: a */
    public static final <E extends InterfaceC35450i.b> E m143547a(@NotNull InterfaceC35450i.b bVar, @NotNull InterfaceC35450i.c<E> key) {
        C35645f0.m144276p(bVar, "<this>");
        C35645f0.m144276p(key, "key");
        if (!(key instanceof AbstractC35443b)) {
            if (bVar.getKey() == key) {
                return bVar;
            }
            return null;
        }
        AbstractC35443b abstractC35443b = (AbstractC35443b) key;
        if (abstractC35443b.m143509a(bVar.getKey())) {
            E e11 = (E) abstractC35443b.m143510b(bVar);
            if (C0264s.m968a(e11)) {
                return e11;
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36742u
    @NotNull
    /* renamed from: b */
    public static final InterfaceC35450i m143548b(@NotNull InterfaceC35450i.b bVar, @NotNull InterfaceC35450i.c<?> key) {
        C35645f0.m144276p(bVar, "<this>");
        C35645f0.m144276p(key, "key");
        if (!(key instanceof AbstractC35443b)) {
            return bVar.getKey() == key ? EmptyCoroutineContext.INSTANCE : bVar;
        }
        AbstractC35443b abstractC35443b = (AbstractC35443b) key;
        return (!abstractC35443b.m143509a(bVar.getKey()) || abstractC35443b.m143510b(bVar) == null) ? bVar : EmptyCoroutineContext.INSTANCE;
    }
}
