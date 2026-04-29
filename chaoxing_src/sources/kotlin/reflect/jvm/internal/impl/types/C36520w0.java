package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36535c;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36537e;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n105#1,9:134\n105#1,9:143\n105#1,9:152\n766#2:161\n857#2,2:162\n*S KotlinDebug\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n*L\n74#1:134,9\n78#1:143,9\n82#1:152,9\n99#1:161\n99#1:162,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36520w0 extends AbstractC36537e<AbstractC36516u0<?>, AbstractC36516u0<?>> implements Iterable<AbstractC36516u0<?>>, InterfaceC39452a {

    /* renamed from: b */
    @NotNull
    public static final a f136148b = new a(null);

    /* renamed from: c */
    @NotNull
    public static final C36520w0 f136149c = new C36520w0((List<? extends AbstractC36516u0<?>>) C35381h0.m142535J());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.w0$a */
    public static final class a extends TypeRegistry<AbstractC36516u0<?>, AbstractC36516u0<?>> {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        /* renamed from: b */
        public int mo149060b(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String key, @NotNull InterfaceC39210l<? super String, Integer> compute) {
            int iIntValue;
            C35645f0.m144276p(concurrentHashMap, "<this>");
            C35645f0.m144276p(key, "key");
            C35645f0.m144276p(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = concurrentHashMap.get(key);
                    if (num2 == null) {
                        Integer numInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(numInvoke.intValue()));
                        num2 = numInvoke;
                    }
                    C35645f0.m144275o(num2, "this[key] ?: compute(key…is.putIfAbsent(key, it) }");
                    iIntValue = num2.intValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iIntValue;
        }

        @NotNull
        /* renamed from: g */
        public final C36520w0 m149061g(@NotNull List<? extends AbstractC36516u0<?>> attributes) {
            C35645f0.m144276p(attributes, "attributes");
            return attributes.isEmpty() ? m149062h() : new C36520w0(attributes, null);
        }

        @NotNull
        /* renamed from: h */
        public final C36520w0 m149062h() {
            return C36520w0.f136149c;
        }
    }

    public /* synthetic */ C36520w0(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends AbstractC36516u0<?>>) list);
    }

    public C36520w0(List<? extends AbstractC36516u0<?>> list) {
        for (AbstractC36516u0<?> abstractC36516u0 : list) {
            mo149085d(abstractC36516u0.mo148908b(), abstractC36516u0);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36533a
    @NotNull
    /* renamed from: c */
    public TypeRegistry<AbstractC36516u0<?>, AbstractC36516u0<?>> mo149053c() {
        return f136148b;
    }

    @NotNull
    /* renamed from: i */
    public final C36520w0 m149054i(@NotNull C36520w0 other) {
        C35645f0.m144276p(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f136148b.m149083e().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AbstractC36516u0<?> abstractC36516u0 = mo149084a().get(iIntValue);
            AbstractC36516u0<?> abstractC36516u02 = other.mo149084a().get(iIntValue);
            C36551a.m149112a(arrayList, abstractC36516u0 == null ? abstractC36516u02 != null ? abstractC36516u02.mo148907a(abstractC36516u0) : null : abstractC36516u0.mo148907a(abstractC36516u02));
        }
        return f136148b.m149061g(arrayList);
    }

    /* renamed from: k */
    public final boolean m149055k(@NotNull AbstractC36516u0<?> attribute) {
        C35645f0.m144276p(attribute, "attribute");
        return mo149084a().get(f136148b.m149082d(attribute.mo148908b())) != null;
    }

    @NotNull
    /* renamed from: l */
    public final C36520w0 m149056l(@NotNull C36520w0 other) {
        C35645f0.m144276p(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f136148b.m149083e().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AbstractC36516u0<?> abstractC36516u0 = mo149084a().get(iIntValue);
            AbstractC36516u0<?> abstractC36516u02 = other.mo149084a().get(iIntValue);
            C36551a.m149112a(arrayList, abstractC36516u0 == null ? abstractC36516u02 != null ? abstractC36516u02.mo148909c(abstractC36516u0) : null : abstractC36516u0.mo148909c(abstractC36516u02));
        }
        return f136148b.m149061g(arrayList);
    }

    @NotNull
    /* renamed from: m */
    public final C36520w0 m149057m(@NotNull AbstractC36516u0<?> attribute) {
        C35645f0.m144276p(attribute, "attribute");
        if (m149055k(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new C36520w0(attribute);
        }
        return f136148b.m149061g(C35411r0.m143202J4(C35411r0.m143288a6(this), attribute));
    }

    @NotNull
    /* renamed from: n */
    public final C36520w0 m149058n(@NotNull AbstractC36516u0<?> attribute) {
        C35645f0.m144276p(attribute, "attribute");
        if (!isEmpty()) {
            AbstractC36535c<AbstractC36516u0<?>> abstractC36535cMo149084a = mo149084a();
            ArrayList arrayList = new ArrayList();
            for (AbstractC36516u0<?> abstractC36516u0 : abstractC36535cMo149084a) {
                if (!C35645f0.m144267g(abstractC36516u0, attribute)) {
                    arrayList.add(abstractC36516u0);
                }
            }
            if (arrayList.size() != mo149084a().mo149088a()) {
                return f136148b.m149061g(arrayList);
            }
        }
        return this;
    }

    public C36520w0(AbstractC36516u0<?> abstractC36516u0) {
        this((List<? extends AbstractC36516u0<?>>) C35378g0.m142517l(abstractC36516u0));
    }
}
