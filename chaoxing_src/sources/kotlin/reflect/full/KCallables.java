package kotlin.reflect.full;

import h50.C33548f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.C35675u0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.C36569v;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKCallables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallables.kt\nkotlin/reflect/full/KCallables\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n661#2,11:83\n661#2,11:94\n766#2:105\n857#2,2:106\n661#2,11:108\n1#3:119\n*S KotlinDebug\n*F\n+ 1 KCallables.kt\nkotlin/reflect/full/KCallables\n*L\n23#1:83,11\n31#1:94,11\n38#1:105\n38#1:106,2\n45#1:108,11\n*E\n"})
@InterfaceC38925j(name = "KCallables")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KCallables {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35332b1(version = "1.3")
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object m144816a(@NotNull InterfaceC35724c<? extends R> interfaceC35724c, @NotNull Object[] objArr, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        KCallables$callSuspend$1 kCallables$callSuspend$1;
        if (interfaceC35446e instanceof KCallables$callSuspend$1) {
            kCallables$callSuspend$1 = (KCallables$callSuspend$1) interfaceC35446e;
            int i11 = kCallables$callSuspend$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kCallables$callSuspend$1.label = i11 - Integer.MIN_VALUE;
            } else {
                kCallables$callSuspend$1 = new KCallables$callSuspend$1(interfaceC35446e);
            }
        }
        Object objCall = kCallables$callSuspend$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = kCallables$callSuspend$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objCall);
            if (!interfaceC35724c.isSuspend()) {
                return interfaceC35724c.call(Arrays.copyOf(objArr, objArr.length));
            }
            if (!(interfaceC35724c instanceof InterfaceC35738i)) {
                throw new IllegalArgumentException("Cannot callSuspend on a property " + interfaceC35724c + ": suspend properties are not supported yet");
            }
            kCallables$callSuspend$1.L$0 = interfaceC35724c;
            kCallables$callSuspend$1.L$1 = objArr;
            kCallables$callSuspend$1.label = 1;
            C35675u0 c35675u0 = new C35675u0(2);
            c35675u0.m144438b(objArr);
            c35675u0.m144437a(kCallables$callSuspend$1);
            objCall = interfaceC35724c.call(c35675u0.m144440d(new Object[c35675u0.m144439c()]));
            if (objCall == C35460b.m143544l()) {
                C33548f.m135800c(kCallables$callSuspend$1);
            }
            if (objCall == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC35724c = (InterfaceC35724c) kCallables$callSuspend$1.L$0;
            C35328a1.m140697n(objCall);
        }
        return (!C35645f0.m144267g(interfaceC35724c.getReturnType().mo144524n(), C35661n0.m144339d(C35487h2.class)) || interfaceC35724c.getReturnType().mo144521e()) ? objCall : C35487h2.f133515a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35332b1(version = "1.3")
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object m144817b(@NotNull InterfaceC35724c<? extends R> interfaceC35724c, @NotNull Map<KParameter, ? extends Object> map, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        KCallables$callSuspendBy$1 kCallables$callSuspendBy$1;
        if (interfaceC35446e instanceof KCallables$callSuspendBy$1) {
            kCallables$callSuspendBy$1 = (KCallables$callSuspendBy$1) interfaceC35446e;
            int i11 = kCallables$callSuspendBy$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kCallables$callSuspendBy$1.label = i11 - Integer.MIN_VALUE;
            } else {
                kCallables$callSuspendBy$1 = new KCallables$callSuspendBy$1(interfaceC35446e);
            }
        }
        Object objM144942t = kCallables$callSuspendBy$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = kCallables$callSuspendBy$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM144942t);
            if (!interfaceC35724c.isSuspend()) {
                return interfaceC35724c.callBy(map);
            }
            if (!(interfaceC35724c instanceof InterfaceC35738i)) {
                throw new IllegalArgumentException("Cannot callSuspendBy on a property " + interfaceC35724c + ": suspend properties are not supported yet");
            }
            KCallableImpl<?> kCallableImplM149215b = C36569v.m149215b(interfaceC35724c);
            if (kCallableImplM149215b == null) {
                throw new KotlinReflectionInternalError("This callable does not support a default call: " + interfaceC35724c);
            }
            kCallables$callSuspendBy$1.L$0 = interfaceC35724c;
            kCallables$callSuspendBy$1.L$1 = map;
            kCallables$callSuspendBy$1.L$2 = kCallableImplM149215b;
            kCallables$callSuspendBy$1.label = 1;
            objM144942t = kCallableImplM149215b.m144942t(map, kCallables$callSuspendBy$1);
            if (objM144942t == C35460b.m143544l()) {
                C33548f.m135800c(kCallables$callSuspendBy$1);
            }
            if (objM144942t == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC35724c = (InterfaceC35724c) kCallables$callSuspendBy$1.L$0;
            C35328a1.m140697n(objM144942t);
        }
        return (!C35645f0.m144267g(interfaceC35724c.getReturnType().mo144524n(), C35661n0.m144339d(C35487h2.class)) || interfaceC35724c.getReturnType().mo144521e()) ? objM144942t : C35487h2.f133515a;
    }

    @InterfaceC35332b1(version = "1.1")
    @Nullable
    /* renamed from: c */
    public static final KParameter m144818c(@NotNull InterfaceC35724c<?> interfaceC35724c, @NotNull String name) {
        C35645f0.m144276p(interfaceC35724c, "<this>");
        C35645f0.m144276p(name, "name");
        Iterator<T> it = interfaceC35724c.getParameters().iterator();
        Object obj = null;
        boolean z11 = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (C35645f0.m144267g(((KParameter) next).getName(), name)) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj2 = next;
                }
            } else if (z11) {
                obj = obj2;
            }
        }
        return (KParameter) obj;
    }

    @Nullable
    /* renamed from: d */
    public static final KParameter m144819d(@NotNull InterfaceC35724c<?> interfaceC35724c) {
        C35645f0.m144276p(interfaceC35724c, "<this>");
        Iterator<T> it = interfaceC35724c.getParameters().iterator();
        Object obj = null;
        boolean z11 = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((KParameter) next).mo144780h() == KParameter.Kind.EXTENSION_RECEIVER) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj2 = next;
                }
            } else if (z11) {
                obj = obj2;
            }
        }
        return (KParameter) obj;
    }

    @Nullable
    /* renamed from: f */
    public static final KParameter m144821f(@NotNull InterfaceC35724c<?> interfaceC35724c) {
        C35645f0.m144276p(interfaceC35724c, "<this>");
        Iterator<T> it = interfaceC35724c.getParameters().iterator();
        Object obj = null;
        boolean z11 = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((KParameter) next).mo144780h() == KParameter.Kind.INSTANCE) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj2 = next;
                }
            } else if (z11) {
                obj = obj2;
            }
        }
        return (KParameter) obj;
    }

    @NotNull
    /* renamed from: h */
    public static final List<KParameter> m144823h(@NotNull InterfaceC35724c<?> interfaceC35724c) {
        C35645f0.m144276p(interfaceC35724c, "<this>");
        List<KParameter> parameters = interfaceC35724c.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((KParameter) obj).mo144780h() == KParameter.Kind.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: e */
    public static /* synthetic */ void m144820e(InterfaceC35724c interfaceC35724c) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: g */
    public static /* synthetic */ void m144822g(InterfaceC35724c interfaceC35724c) {
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: i */
    public static /* synthetic */ void m144824i(InterfaceC35724c interfaceC35724c) {
    }
}
