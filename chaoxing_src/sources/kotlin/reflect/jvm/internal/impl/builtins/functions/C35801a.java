package kotlin.reflect.jvm.internal.impl.builtins.functions;

import a60.C0101a;
import b60.InterfaceC2886b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.InterfaceC35794a;
import kotlin.reflect.jvm.internal.impl.builtins.InterfaceC35798e;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuiltInFictitiousFunctionClassFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInFictitiousFunctionClassFactory.kt\norg/jetbrains/kotlin/builtins/functions/BuiltInFictitiousFunctionClassFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n800#2,11:69\n800#2,11:80\n*S KotlinDebug\n*F\n+ 1 BuiltInFictitiousFunctionClassFactory.kt\norg/jetbrains/kotlin/builtins/functions/BuiltInFictitiousFunctionClassFactory\n*L\n53#1:69,11\n57#1:80,11\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.functions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35801a implements InterfaceC2886b {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36414m f133969a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35855d0 f133970b;

    public C35801a(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(module, "module");
        this.f133969a = storageManager;
        this.f133970b = module;
    }

    @Override // b60.InterfaceC2886b
    /* renamed from: a */
    public boolean mo4001a(@NotNull C36203c packageFqName, @NotNull C36206f name) {
        C35645f0.m144276p(packageFqName, "packageFqName");
        C35645f0.m144276p(name, "name");
        String strM147338b = name.m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        return (C36670g0.m149884J2(strM147338b, "Function", false, 2, null) || C36670g0.m149884J2(strM147338b, "KFunction", false, 2, null) || C36670g0.m149884J2(strM147338b, "SuspendFunction", false, 2, null) || C36670g0.m149884J2(strM147338b, "KSuspendFunction", false, 2, null)) && FunctionClassKind.Companion.m145154c(strM147338b, packageFqName) != null;
    }

    @Override // b60.InterfaceC2886b
    @Nullable
    /* renamed from: b */
    public InterfaceC35854d mo4002b(@NotNull C36202b classId) {
        C35645f0.m144276p(classId, "classId");
        if (classId.m147299k() || classId.m147300l()) {
            return null;
        }
        String strM147303b = classId.m147297i().m147303b();
        C35645f0.m144275o(strM147303b, "classId.relativeClassName.asString()");
        if (!C36680l0.m150209n3(strM147303b, "Function", false, 2, null)) {
            return null;
        }
        C36203c c36203cM147296h = classId.m147296h();
        C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
        FunctionClassKind.C35800a.a aVarM145154c = FunctionClassKind.Companion.m145154c(strM147303b, c36203cM147296h);
        if (aVarM145154c == null) {
            return null;
        }
        FunctionClassKind functionClassKindM145156a = aVarM145154c.m145156a();
        int iM145157b = aVarM145154c.m145157b();
        List<InterfaceC35864g0> listMo145457N = this.f133970b.mo145422O(c36203cM147296h).mo145457N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo145457N) {
            if (obj instanceof InterfaceC35794a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof InterfaceC35798e) {
                arrayList2.add(obj2);
            }
        }
        InterfaceC35864g0 interfaceC35864g0 = (InterfaceC35798e) C35411r0.m143210L2(arrayList2);
        if (interfaceC35864g0 == null) {
            interfaceC35864g0 = (InterfaceC35794a) C35411r0.m143185G2(arrayList);
        }
        return new C0101a(this.f133969a, interfaceC35864g0, functionClassKindM145156a, iM145157b);
    }

    @Override // b60.InterfaceC2886b
    @NotNull
    /* renamed from: c */
    public Collection<InterfaceC35854d> mo4003c(@NotNull C36203c packageFqName) {
        C35645f0.m144276p(packageFqName, "packageFqName");
        return C35424v1.m143436k();
    }
}
