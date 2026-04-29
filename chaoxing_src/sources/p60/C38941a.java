package p60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35396m0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSyntheticJavaPartsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1360#2:91\n1446#2,5:92\n1855#2,2:97\n1360#2:99\n1446#2,5:100\n1855#2,2:105\n1855#2,2:107\n1360#2:109\n1446#2,5:110\n1855#2,2:115\n*S KotlinDebug\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n*L\n54#1:91\n54#1:92,5\n63#1:97,2\n68#1:99\n68#1:100,5\n72#1:105,2\n77#1:107,2\n82#1:109\n82#1:110,5\n87#1:115,2\n*E\n"})
/* renamed from: p60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38941a implements InterfaceC38945e {

    /* renamed from: b */
    @NotNull
    public final List<InterfaceC38945e> f141908b;

    /* JADX WARN: Multi-variable type inference failed */
    public C38941a(@NotNull List<? extends InterfaceC38945e> inner) {
        C35645f0.m144276p(inner, "inner");
        this.f141908b = inner;
    }

    @Override // p60.InterfaceC38945e
    /* renamed from: a */
    public void mo158889a(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor, @NotNull List<InterfaceC35851c> result) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        C35645f0.m144276p(result, "result");
        Iterator<T> it = this.f141908b.iterator();
        while (it.hasNext()) {
            ((InterfaceC38945e) it.next()).mo158889a(_context_receiver_0, thisDescriptor, result);
        }
    }

    @Override // p60.InterfaceC38945e
    /* renamed from: b */
    public void mo158890b(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor, @NotNull C36206f name, @NotNull Collection<InterfaceC35955s0> result) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(result, "result");
        Iterator<T> it = this.f141908b.iterator();
        while (it.hasNext()) {
            ((InterfaceC38945e) it.next()).mo158890b(_context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p60.InterfaceC38945e
    @NotNull
    /* renamed from: c */
    public List<C36206f> mo158891c(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        List<InterfaceC38945e> list = this.f141908b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, ((InterfaceC38945e) it.next()).mo158891c(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p60.InterfaceC38945e
    @NotNull
    /* renamed from: d */
    public List<C36206f> mo158892d(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        List<InterfaceC38945e> list = this.f141908b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, ((InterfaceC38945e) it.next()).mo158892d(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p60.InterfaceC38945e
    /* renamed from: e */
    public void mo158893e(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor, @NotNull C36206f name, @NotNull Collection<InterfaceC35955s0> result) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(result, "result");
        Iterator<T> it = this.f141908b.iterator();
        while (it.hasNext()) {
            ((InterfaceC38945e) it.next()).mo158893e(_context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p60.InterfaceC38945e
    /* renamed from: f */
    public void mo158894f(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor, @NotNull C36206f name, @NotNull List<InterfaceC35854d> result) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(result, "result");
        Iterator<T> it = this.f141908b.iterator();
        while (it.hasNext()) {
            ((InterfaceC38945e) it.next()).mo158894f(_context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p60.InterfaceC38945e
    @NotNull
    /* renamed from: g */
    public List<C36206f> mo158895g(@NotNull C36010d _context_receiver_0, @NotNull InterfaceC35854d thisDescriptor) {
        C35645f0.m144276p(_context_receiver_0, "_context_receiver_0");
        C35645f0.m144276p(thisDescriptor, "thisDescriptor");
        List<InterfaceC38945e> list = this.f141908b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, ((InterfaceC38945e) it.next()).mo158895g(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }
}
