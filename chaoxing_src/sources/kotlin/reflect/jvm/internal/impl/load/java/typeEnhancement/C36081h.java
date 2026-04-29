package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35340a0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35435z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36081h {

    /* renamed from: a */
    @NotNull
    public final Map<String, C36080g> f134894a = new LinkedHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h$a */
    public final class a {

        /* renamed from: a */
        @NotNull
        public final String f134895a;

        /* renamed from: b */
        public final /* synthetic */ C36081h f134896b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n1208#2,2:255\n1238#2,4:257\n1208#2,2:261\n1238#2,4:263\n1549#2:267\n1620#2,3:268\n1549#2:271\n1620#2,3:272\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n*L\n226#1:255,2\n226#1:257,4\n237#1:261,2\n237#1:263,4\n245#1:267\n245#1:268,3\n246#1:271\n246#1:272,3\n*E\n"})
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.h$a$a, reason: collision with other inner class name */
        public final class C42257a {

            /* renamed from: a */
            @NotNull
            public final String f134897a;

            /* renamed from: b */
            @NotNull
            public final List<Pair<String, C36084k>> f134898b;

            /* renamed from: c */
            @NotNull
            public Pair<String, C36084k> f134899c;

            /* renamed from: d */
            public final /* synthetic */ a f134900d;

            public C42257a(@NotNull a aVar, String functionName) {
                C35645f0.m144276p(functionName, "functionName");
                this.f134900d = aVar;
                this.f134897a = functionName;
                this.f134898b = new ArrayList();
                this.f134899c = C35632j1.m144207a(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, null);
            }

            @NotNull
            /* renamed from: a */
            public final Pair<String, C36080g> m146418a() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f134955a;
                String strM146417b = this.f134900d.m146417b();
                String str = this.f134897a;
                List<Pair<String, C36084k>> list = this.f134898b;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).getFirst());
                }
                String strM146537k = signatureBuildingComponents.m146537k(strM146417b, signatureBuildingComponents.m146536j(str, arrayList, this.f134899c.getFirst()));
                C36084k second = this.f134899c.getSecond();
                List<Pair<String, C36084k>> list2 = this.f134898b;
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((C36084k) ((Pair) it2.next()).getSecond());
                }
                return C35632j1.m144207a(strM146537k, new C36080g(second, arrayList2));
            }

            /* renamed from: b */
            public final void m146419b(@NotNull String type, @NotNull C36077d... qualifiers) {
                C36084k c36084k;
                C35645f0.m144276p(type, "type");
                C35645f0.m144276p(qualifiers, "qualifiers");
                List<Pair<String, C36084k>> list = this.f134898b;
                if (qualifiers.length == 0) {
                    c36084k = null;
                } else {
                    Iterable<C35435z0> iterableM141254Pz = C35340a0.m141254Pz(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterableM141254Pz, 10)), 16));
                    for (C35435z0 c35435z0 : iterableM141254Pz) {
                        linkedHashMap.put(Integer.valueOf(c35435z0.m143476e()), (C36077d) c35435z0.m143477f());
                    }
                    c36084k = new C36084k(linkedHashMap);
                }
                list.add(C35632j1.m144207a(type, c36084k));
            }

            /* renamed from: c */
            public final void m146420c(@NotNull String type, @NotNull C36077d... qualifiers) {
                C35645f0.m144276p(type, "type");
                C35645f0.m144276p(qualifiers, "qualifiers");
                Iterable<C35435z0> iterableM141254Pz = C35340a0.m141254Pz(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(iterableM141254Pz, 10)), 16));
                for (C35435z0 c35435z0 : iterableM141254Pz) {
                    linkedHashMap.put(Integer.valueOf(c35435z0.m143476e()), (C36077d) c35435z0.m143477f());
                }
                this.f134899c = C35632j1.m144207a(type, new C36084k(linkedHashMap));
            }

            /* renamed from: d */
            public final void m146421d(@NotNull JvmPrimitiveType type) {
                C35645f0.m144276p(type, "type");
                String desc = type.getDesc();
                C35645f0.m144275o(desc, "type.desc");
                this.f134899c = C35632j1.m144207a(desc, null);
            }
        }

        public a(@NotNull C36081h c36081h, String className) {
            C35645f0.m144276p(className, "className");
            this.f134896b = c36081h;
            this.f134895a = className;
        }

        /* renamed from: a */
        public final void m146416a(@NotNull String name, @NotNull InterfaceC39210l<? super C42257a, C35487h2> block) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(block, "block");
            Map map = this.f134896b.f134894a;
            C42257a c42257a = new C42257a(this, name);
            block.invoke(c42257a);
            Pair<String, C36080g> pairM146418a = c42257a.m146418a();
            map.put(pairM146418a.getFirst(), pairM146418a.getSecond());
        }

        @NotNull
        /* renamed from: b */
        public final String m146417b() {
            return this.f134895a;
        }
    }

    @NotNull
    /* renamed from: b */
    public final Map<String, C36080g> m146415b() {
        return this.f134894a;
    }
}
