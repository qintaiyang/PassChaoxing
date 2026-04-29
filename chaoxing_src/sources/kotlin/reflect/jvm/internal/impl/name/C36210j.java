package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,265:1\n1179#2,2:266\n1253#2,4:268\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n*L\n264#1:266,2\n264#1:268,4\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.name.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36210j {

    /* renamed from: a */
    @NotNull
    public static final C36203c f135405a;

    /* renamed from: b */
    @NotNull
    public static final C36203c f135406b;

    static {
        C36203c c36203c = new C36203c("java.lang");
        f135405a = c36203c;
        C36203c c36203cM147304c = c36203c.m147304c(C36206f.m147335h("annotation"));
        C35645f0.m144275o(c36203cM147304c, "JAVA_LANG_PACKAGE.child(…identifier(\"annotation\"))");
        f135406b = c36203cM147304c;
    }

    /* renamed from: k */
    public static final C36202b m147370k(String str) {
        return new C36202b(C36209i.f135353a.m147347b(), C36206f.m147335h(str));
    }

    /* renamed from: l */
    public static final C36202b m147371l(String str) {
        return new C36202b(C36209i.f135353a.m147351f(), C36206f.m147335h(str));
    }

    /* renamed from: m */
    public static final C36202b m147372m(String str) {
        return new C36202b(C36209i.f135353a.m147348c(), C36206f.m147335h(str));
    }

    /* renamed from: n */
    public static final C36202b m147373n(String str) {
        return new C36202b(C36209i.f135353a.m147349d(), C36206f.m147335h(str));
    }

    /* renamed from: o */
    public static final C36202b m147374o(String str) {
        return new C36202b(C36209i.f135353a.m147350e(), C36206f.m147335h(str));
    }

    /* renamed from: q */
    public static final C36202b m147376q(C36206f c36206f) {
        C36209i c36209i = C36209i.f135353a;
        return new C36202b(c36209i.m147346a().m147296h(), C36206f.m147335h(c36206f.m147340d() + c36209i.m147346a().m147298j().m147340d()));
    }

    /* renamed from: r */
    public static final C36202b m147377r(String str) {
        return new C36202b(C36209i.f135353a.m147352g(), C36206f.m147335h(str));
    }

    /* renamed from: s */
    public static final C36202b m147378s(String str) {
        return new C36202b(C36209i.f135353a.m147353h(), C36206f.m147335h(str));
    }

    /* renamed from: t */
    public static final C36202b m147379t(C36202b c36202b) {
        return new C36202b(C36209i.f135353a.m147351f(), C36206f.m147335h('U' + c36202b.m147298j().m147340d()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static final <K, V> Map<V, K> m147375p(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairM144207a = C35632j1.m144207a(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairM144207a.getFirst(), pairM144207a.getSecond());
        }
        return linkedHashMap;
    }
}
