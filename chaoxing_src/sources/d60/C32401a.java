package d60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35894l;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C36115o;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36320b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.C36553c;
import org.jetbrains.annotations.NotNull;
import p60.C38944d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPackagePartScopeCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagePartScopeCache.kt\norg/jetbrains/kotlin/descriptors/runtime/components/PackagePartScopeCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n73#2,2:43\n1603#3,9:45\n1855#3:54\n1856#3:56\n1612#3:57\n1603#3,9:58\n1855#3:67\n1856#3:69\n1612#3:70\n1#4:55\n1#4:68\n1#4:71\n*S KotlinDebug\n*F\n+ 1 PackagePartScopeCache.kt\norg/jetbrains/kotlin/descriptors/runtime/components/PackagePartScopeCache\n*L\n22#1:43,2\n27#1:45,9\n27#1:54\n27#1:56\n27#1:57\n35#1:58,9\n35#1:67\n35#1:69\n35#1:70\n27#1:55\n35#1:68\n22#1:71\n*E\n"})
/* renamed from: d60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32401a {

    /* renamed from: a */
    @NotNull
    public final DeserializedDescriptorResolver f125403a;

    /* renamed from: b */
    @NotNull
    public final C32407g f125404b;

    /* renamed from: c */
    @NotNull
    public final ConcurrentHashMap<C36202b, MemberScope> f125405c;

    public C32401a(@NotNull DeserializedDescriptorResolver resolver, @NotNull C32407g kotlinClassFinder) {
        C35645f0.m144276p(resolver, "resolver");
        C35645f0.m144276p(kotlinClassFinder, "kotlinClassFinder");
        this.f125403a = resolver;
        this.f125404b = kotlinClassFinder;
        this.f125405c = new ConcurrentHashMap<>();
    }

    @NotNull
    /* renamed from: a */
    public final MemberScope m132016a(@NotNull C32406f fileClass) {
        Collection collectionM142517l;
        C35645f0.m144276p(fileClass, "fileClass");
        ConcurrentHashMap<C36202b, MemberScope> concurrentHashMap = this.f125405c;
        C36202b c36202bMo132034c = fileClass.mo132034c();
        MemberScope memberScope = concurrentHashMap.get(c36202bMo132034c);
        if (memberScope == null) {
            C36203c c36203cM147296h = fileClass.mo132034c().m147296h();
            C35645f0.m144275o(c36203cM147296h, "fileClass.classId.packageFqName");
            if (fileClass.mo132033b().m146578c() == KotlinClassHeader.Kind.MULTIFILE_CLASS) {
                List<String> listM146581f = fileClass.mo132033b().m146581f();
                collectionM142517l = new ArrayList();
                Iterator<T> it = listM146581f.iterator();
                while (it.hasNext()) {
                    C36202b c36202bM147291m = C36202b.m147291m(C38944d.m158907d((String) it.next()).m158908e());
                    C35645f0.m144275o(c36202bM147291m, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
                    InterfaceC36116p interfaceC36116pM146661b = C36115o.m146661b(this.f125404b, c36202bM147291m, C36553c.m149129a(this.f125403a.m146515d().m148490g()));
                    if (interfaceC36116pM146661b != null) {
                        collectionM142517l.add(interfaceC36116pM146661b);
                    }
                }
            } else {
                collectionM142517l = C35378g0.m142517l(fileClass);
            }
            C35894l c35894l = new C35894l(this.f125403a.m146515d().m148499p(), c36203cM147296h);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collectionM142517l.iterator();
            while (it2.hasNext()) {
                MemberScope memberScopeM146513b = this.f125403a.m146513b(c35894l, (InterfaceC36116p) it2.next());
                if (memberScopeM146513b != null) {
                    arrayList.add(memberScopeM146513b);
                }
            }
            List listM143288a6 = C35411r0.m143288a6(arrayList);
            MemberScope memberScopeM148262a = C36320b.f135706d.m148262a("package " + c36203cM147296h + " (" + fileClass + ')', listM143288a6);
            MemberScope memberScopePutIfAbsent = concurrentHashMap.putIfAbsent(c36202bMo132034c, memberScopeM148262a);
            memberScope = memberScopePutIfAbsent == null ? memberScopeM148262a : memberScopePutIfAbsent;
        }
        C35645f0.m144275o(memberScope, "cache.getOrPut(fileClass…ileClass)\", scopes)\n    }");
        return memberScope;
    }
}
