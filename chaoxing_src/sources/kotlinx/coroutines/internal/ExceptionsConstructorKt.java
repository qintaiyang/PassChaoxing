package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37085j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nExceptionsConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/ExceptionsConstructorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1#2:117\n11335#3:118\n11670#3,3:119\n12904#3,3:136\n1963#4,14:122\n*S KotlinDebug\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/ExceptionsConstructorKt\n*L\n45#1:118\n45#1:119,3\n82#1:136,3\n63#1:122,14\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ExceptionsConstructorKt {

    /* renamed from: a */
    public static final int f137164a = m152400e(Throwable.class, -1);

    /* renamed from: b */
    @NotNull
    public static final AbstractC37052k f137165b;

    /* renamed from: b */
    public static final <E extends Throwable> InterfaceC39210l<Throwable, Throwable> m152397b(Class<E> cls) throws SecurityException {
        Object next;
        InterfaceC39210l<Throwable, Throwable> interfaceC39210l;
        Pair pairM144207a;
        ExceptionsConstructorKt$createConstructor$nullResult$1 exceptionsConstructorKt$createConstructor$nullResult$1 = new InterfaceC39210l() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$nullResult$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final Void invoke(@NotNull Throwable th2) {
                return null;
            }
        };
        if (f137164a == m152400e(cls, 0)) {
            Constructor<?>[] constructors = cls.getConstructors();
            ArrayList arrayList = new ArrayList(constructors.length);
            int length = constructors.length;
            int i11 = 0;
            while (true) {
                next = null;
                if (i11 >= length) {
                    break;
                }
                final Constructor<?> constructor = constructors[i11];
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                int length2 = parameterTypes.length;
                if (length2 == 0) {
                    pairM144207a = C35632j1.m144207a(m152401f(new InterfaceC39210l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final Throwable invoke(@NotNull Throwable th2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(null);
                            C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            Throwable th3 = (Throwable) objNewInstance;
                            th3.initCause(th2);
                            return th3;
                        }
                    }), 0);
                } else if (length2 != 1) {
                    pairM144207a = length2 != 2 ? C35632j1.m144207a(null, -1) : (C35645f0.m144267g(parameterTypes[0], String.class) && C35645f0.m144267g(parameterTypes[1], Throwable.class)) ? C35632j1.m144207a(m152401f(new InterfaceC39210l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final Throwable invoke(@NotNull Throwable th2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th2.getMessage(), th2);
                            C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            return (Throwable) objNewInstance;
                        }
                    }), 3) : C35632j1.m144207a(null, -1);
                } else {
                    Class<?> cls2 = parameterTypes[0];
                    pairM144207a = C35645f0.m144267g(cls2, String.class) ? C35632j1.m144207a(m152401f(new InterfaceC39210l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final Throwable invoke(@NotNull Throwable th2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th2.getMessage());
                            C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            Throwable th3 = (Throwable) objNewInstance;
                            th3.initCause(th2);
                            return th3;
                        }
                    }), 2) : C35645f0.m144267g(cls2, Throwable.class) ? C35632j1.m144207a(m152401f(new InterfaceC39210l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final Throwable invoke(@NotNull Throwable th2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th2);
                            C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            return (Throwable) objNewInstance;
                        }
                    }), 1) : C35632j1.m144207a(null, -1);
                }
                arrayList.add(pairM144207a);
                i11++;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).getSecond()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Pair) next2).getSecond()).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Pair pair = (Pair) next;
            if (pair != null && (interfaceC39210l = (InterfaceC39210l) pair.getFirst()) != null) {
                return interfaceC39210l;
            }
        }
        return exceptionsConstructorKt$createConstructor$nullResult$1;
    }

    static {
        AbstractC37052k abstractC37052k;
        try {
            abstractC37052k = C37060o.m152524a() ? C37035b1.f137185a : C37038d.f137190a;
        } catch (Throwable unused) {
            abstractC37052k = C37035b1.f137185a;
        }
        f137165b = abstractC37052k;
    }

    /* renamed from: d */
    public static /* synthetic */ int m152399d(Class cls, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return m152398c(cls, i11);
    }

    /* renamed from: f */
    public static final InterfaceC39210l<Throwable, Throwable> m152401f(final InterfaceC39210l<? super Throwable, ? extends Throwable> interfaceC39210l) {
        return new InterfaceC39210l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final Throwable invoke(@NotNull Throwable th2) {
                Object objM170506constructorimpl;
                InterfaceC39210l<Throwable, Throwable> interfaceC39210l2 = interfaceC39210l;
                try {
                    Result.C35324a c35324a = Result.Companion;
                    Throwable thInvoke = interfaceC39210l2.invoke(th2);
                    if (!C35645f0.m144267g(th2.getMessage(), thInvoke.getMessage()) && !C35645f0.m144267g(thInvoke.getMessage(), th2.toString())) {
                        thInvoke = null;
                    }
                    objM170506constructorimpl = Result.m170506constructorimpl(thInvoke);
                } catch (Throwable th3) {
                    Result.C35324a c35324a2 = Result.Companion;
                    objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th3));
                }
                return (Throwable) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: g */
    public static final <E extends Throwable> E m152402g(@NotNull E e11) {
        Object objM170506constructorimpl;
        if (!(e11 instanceof InterfaceC37085j0)) {
            return (E) f137165b.mo152441a(e11.getClass()).invoke(e11);
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(((InterfaceC37085j0) e11).createCopy());
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            objM170506constructorimpl = null;
        }
        return (E) objM170506constructorimpl;
    }

    /* renamed from: c */
    public static final int m152398c(Class<?> cls, int i11) {
        do {
            int i12 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i12++;
                }
            }
            i11 += i12;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i11;
    }

    /* renamed from: e */
    public static final int m152400e(Class<?> cls, int i11) {
        Object objM170506constructorimpl;
        C38917b.m158883i(cls);
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(Integer.valueOf(m152399d(cls, 0, 1, null)));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Integer numValueOf = Integer.valueOf(i11);
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            objM170506constructorimpl = numValueOf;
        }
        return ((Number) objM170506constructorimpl).intValue();
    }
}
