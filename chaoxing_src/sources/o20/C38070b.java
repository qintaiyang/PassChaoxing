package o20;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.C30166t;
import com.squareup.moshi.C30170x;
import com.squareup.moshi.C30172z;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.JsonReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC36572l;
import kotlin.reflect.InterfaceC36576p;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.C35741b;
import kotlin.reflect.jvm.C35744e;
import n20.C37858c;
import o20.C38069a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38070b implements AbstractC30154h.e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02dd  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Object] */
    @Override // com.squareup.moshi.AbstractC30154h.e
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC30154h<?> mo122017a(@NotNull Type type, @NotNull Set<? extends Annotation> annotations, @NotNull C30166t moshi) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Object next;
        String name;
        InterfaceC35736g interfaceC35736gMo144524n;
        Type typeM144915g;
        InterfaceC30153g next2;
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(moshi, "moshi");
        if (!annotations.isEmpty()) {
            return null;
        }
        Class<?> clsM122187d = C30172z.m122187d(type);
        if (clsM122187d.isInterface() || clsM122187d.isEnum() || !clsM122187d.isAnnotationPresent(C38071c.f140598a) || C37858c.m155799m(clsM122187d)) {
            return null;
        }
        try {
            AbstractC30154h<?> abstractC30154hM155792f = C37858c.m155792f(moshi, type, clsM122187d);
            if (abstractC30154hM155792f != null) {
                return abstractC30154hM155792f;
            }
        } catch (RuntimeException e11) {
            if (!(e11.getCause() instanceof ClassNotFoundException)) {
                throw e11;
            }
        }
        if (clsM122187d.isLocalClass()) {
            throw new IllegalArgumentException(("Cannot serialize local class or object expression " + clsM122187d.getName()).toString());
        }
        InterfaceC35725d interfaceC35725dM158883i = C38917b.m158883i(clsM122187d);
        if (interfaceC35725dM158883i.isAbstract()) {
            throw new IllegalArgumentException(("Cannot serialize abstract class " + clsM122187d.getName()).toString());
        }
        if (interfaceC35725dM158883i.mo144422k()) {
            throw new IllegalArgumentException(("Cannot serialize inner class " + clsM122187d.getName()).toString());
        }
        if (interfaceC35725dM158883i.mo144415B() != null) {
            throw new IllegalArgumentException(("Cannot serialize object declaration " + clsM122187d.getName()).toString());
        }
        if (interfaceC35725dM158883i.mo144423m()) {
            throw new IllegalArgumentException(("Cannot reflectively serialize sealed class " + clsM122187d.getName() + ". Please register an adapter.").toString());
        }
        InterfaceC35738i interfaceC35738iM144836L = KClasses.m144836L(interfaceC35725dM158883i);
        if (interfaceC35738iM144836L == null) {
            return null;
        }
        List<KParameter> parameters = interfaceC35738iM144836L.getParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(parameters, 10)), 16));
        for (Object obj : parameters) {
            linkedHashMap.put(((KParameter) obj).getName(), obj);
        }
        boolean z11 = true;
        C35741b.m144904b(interfaceC35738iM144836L, true);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (InterfaceC36576p interfaceC36576p : KClasses.m144834J(interfaceC35725dM158883i)) {
            KParameter kParameter = (KParameter) linkedHashMap.get(interfaceC36576p.getName());
            C35741b.m144904b(interfaceC36576p, z11);
            Iterator it = interfaceC36576p.getAnnotations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Annotation) next) instanceof InterfaceC30153g) {
                    break;
                }
            }
            InterfaceC30153g interfaceC30153g = (InterfaceC30153g) next;
            List listM143303d6 = C35411r0.m143303d6(interfaceC36576p.getAnnotations());
            if (kParameter != null) {
                C35396m0.m142729s0(listM143303d6, kParameter.getAnnotations());
                if (interfaceC30153g == null) {
                    Iterator it2 = kParameter.getAnnotations().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = 0;
                            break;
                        }
                        next2 = it2.next();
                        if (((Annotation) next2) instanceof InterfaceC30153g) {
                            break;
                        }
                    }
                    interfaceC30153g = next2;
                }
            }
            Field fieldM144911c = C35744e.m144911c(interfaceC36576p);
            if (Modifier.isTransient(fieldM144911c != null ? fieldM144911c.getModifiers() : 0)) {
                if (kParameter != null && !kParameter.mo144781o()) {
                    throw new IllegalArgumentException(("No default value for transient constructor " + kParameter).toString());
                }
            } else if (interfaceC30153g == null || interfaceC30153g.ignore() != z11) {
                if (kParameter != null && !C35645f0.m144267g(kParameter.getType(), interfaceC36576p.getReturnType())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('\'');
                    sb2.append(interfaceC36576p.getName());
                    sb2.append("' has a constructor parameter of type ");
                    C35645f0.m144273m(kParameter);
                    sb2.append(kParameter.getType());
                    sb2.append(" but a property of type ");
                    sb2.append(interfaceC36576p.getReturnType());
                    sb2.append('.');
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                if ((interfaceC36576p instanceof InterfaceC36572l) || kParameter != null) {
                    if (interfaceC30153g == null || (name = interfaceC30153g.name()) == null) {
                        name = interfaceC36576p.getName();
                        String str = name;
                        interfaceC35736gMo144524n = interfaceC36576p.getReturnType().mo144524n();
                        if (!(interfaceC35736gMo144524n instanceof InterfaceC35725d)) {
                            InterfaceC35725d interfaceC35725d = (InterfaceC35725d) interfaceC35736gMo144524n;
                            if (interfaceC35725d.mo144426x()) {
                                typeM144915g = C38917b.m158879e(interfaceC35725d);
                                if (!interfaceC36576p.getReturnType().getArguments().isEmpty()) {
                                    List<C36580t> arguments = interfaceC36576p.getReturnType().getArguments();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it3 = arguments.iterator();
                                    while (it3.hasNext()) {
                                        InterfaceC36578r interfaceC36578rM149245g = ((C36580t) it3.next()).m149245g();
                                        Type typeM144915g2 = interfaceC36578rM149245g != null ? C35744e.m144915g(interfaceC36578rM149245g) : null;
                                        if (typeM144915g2 != null) {
                                            arrayList.add(typeM144915g2);
                                        }
                                    }
                                    Object[] array = arrayList.toArray(new Type[0]);
                                    C35645f0.m144274n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                    Type[] typeArr = (Type[]) array;
                                    typeM144915g = C30170x.m122176m(typeM144915g, (Type[]) Arrays.copyOf(typeArr, typeArr.length));
                                }
                            } else {
                                typeM144915g = C35744e.m144915g(interfaceC36576p.getReturnType());
                            }
                        } else {
                            if (!(interfaceC35736gMo144524n instanceof InterfaceC36579s)) {
                                throw new IllegalStateException("Not possible!");
                            }
                            typeM144915g = C35744e.m144915g(interfaceC36576p.getReturnType());
                        }
                        Type typeM155807u = C37858c.m155807u(type, clsM122187d, typeM144915g);
                        Object[] array2 = listM143303d6.toArray(new Annotation[0]);
                        C35645f0.m144274n(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        AbstractC30154h adapter = moshi.m122124g(typeM155807u, C37858c.m155801o((Annotation[]) array2), interfaceC36576p.getName());
                        String name2 = interfaceC36576p.getName();
                        C35645f0.m144275o(adapter, "adapter");
                        C35645f0.m144274n(interfaceC36576p, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Any, kotlin.Any?>");
                        linkedHashMap2.put(name2, new C38069a.a(str, adapter, interfaceC36576p, kParameter, kParameter == null ? kParameter.getIndex() : -1));
                        z11 = true;
                    } else {
                        if (C35645f0.m144267g(name, InterfaceC30153g.f114645I)) {
                            name = null;
                        }
                        if (name == null) {
                        }
                        String str2 = name;
                        interfaceC35736gMo144524n = interfaceC36576p.getReturnType().mo144524n();
                        if (!(interfaceC35736gMo144524n instanceof InterfaceC35725d)) {
                        }
                        Type typeM155807u2 = C37858c.m155807u(type, clsM122187d, typeM144915g);
                        Object[] array22 = listM143303d6.toArray(new Annotation[0]);
                        C35645f0.m144274n(array22, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        AbstractC30154h adapter2 = moshi.m122124g(typeM155807u2, C37858c.m155801o((Annotation[]) array22), interfaceC36576p.getName());
                        String name22 = interfaceC36576p.getName();
                        C35645f0.m144275o(adapter2, "adapter");
                        C35645f0.m144274n(interfaceC36576p, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Any, kotlin.Any?>");
                        linkedHashMap2.put(name22, new C38069a.a(str2, adapter2, interfaceC36576p, kParameter, kParameter == null ? kParameter.getIndex() : -1));
                        z11 = true;
                    }
                }
            } else if (kParameter != null && !kParameter.mo144781o()) {
                throw new IllegalArgumentException(("No default value for ignored constructor " + kParameter).toString());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (KParameter kParameter2 : interfaceC35738iM144836L.getParameters()) {
            C38069a.a aVar = (C38069a.a) C35679w0.m144480k(linkedHashMap2).remove(kParameter2.getName());
            if (aVar == null && !kParameter2.mo144781o()) {
                throw new IllegalArgumentException(("No property for required constructor " + kParameter2).toString());
            }
            arrayList2.add(aVar);
        }
        int size = arrayList2.size();
        Iterator it4 = linkedHashMap2.entrySet().iterator();
        while (true) {
            int i11 = size;
            if (!it4.hasNext()) {
                break;
            }
            size = i11 + 1;
            arrayList2.add(C38069a.a.m156752g((C38069a.a) ((Map.Entry) it4.next()).getValue(), null, null, null, null, i11, 15, null));
        }
        List listM143396x2 = C35411r0.m143396x2(arrayList2);
        List list = listM143396x2;
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((C38069a.a) it5.next()).m156761j());
        }
        Object[] array3 = arrayList3.toArray(new String[0]);
        C35645f0.m144274n(array3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array3;
        JsonReader.C30138b options = JsonReader.C30138b.m122000a((String[]) Arrays.copyOf(strArr, strArr.length));
        C35645f0.m144275o(options, "options");
        return new C38069a(interfaceC35738iM144836L, arrayList2, listM143396x2, options).m122044j();
    }
}
