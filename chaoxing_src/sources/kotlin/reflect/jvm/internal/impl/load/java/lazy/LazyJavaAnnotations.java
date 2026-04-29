package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import h60.InterfaceC33558a;
import h60.InterfaceC33564d;
import java.util.Iterator;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.components.C35985b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyJavaAnnotations implements InterfaceC35844e {

    /* renamed from: a */
    @NotNull
    public final C36010d f134657a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC33564d f134658b;

    /* renamed from: c */
    public final boolean f134659c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36408g<InterfaceC33558a, InterfaceC35842c> f134660d;

    public LazyJavaAnnotations(@NotNull C36010d c11, @NotNull InterfaceC33564d annotationOwner, boolean z11) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(annotationOwner, "annotationOwner");
        this.f134657a = c11;
        this.f134658b = annotationOwner;
        this.f134659c = z11;
        this.f134660d = c11.m146076a().m146067u().mo148553b(new InterfaceC39210l<InterfaceC33558a, InterfaceC35842c>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations$annotationDescriptors$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35842c invoke(@NotNull InterfaceC33558a annotation) {
                C35645f0.m144276p(annotation, "annotation");
                return C35985b.f134618a.m145974e(annotation, this.this$0.f134657a, this.this$0.f134659c);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    @Nullable
    /* renamed from: b */
    public InterfaceC35842c mo145390b(@NotNull C36203c fqName) {
        InterfaceC35842c interfaceC35842cInvoke;
        C35645f0.m144276p(fqName, "fqName");
        InterfaceC33558a interfaceC33558aMo135846b = this.f134658b.mo135846b(fqName);
        return (interfaceC33558aMo135846b == null || (interfaceC35842cInvoke = this.f134660d.invoke(interfaceC33558aMo135846b)) == null) ? C35985b.f134618a.m145970a(fqName, this.f134658b, this.f134657a) : interfaceC35842cInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        return this.f134658b.getAnnotations().isEmpty() && !this.f134658b.mo135847v();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC35842c> iterator() {
        return SequencesKt___SequencesKt.m149392X0(SequencesKt___SequencesKt.m149374S2(SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(this.f134658b.getAnnotations()), this.f134660d), C35985b.f134618a.m145970a(C35803h.a.f134101y, this.f134658b, this.f134657a))).iterator();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    /* renamed from: f0 */
    public boolean mo145391f0(@NotNull C36203c c36203c) {
        return InterfaceC35844e.b.m145399b(this, c36203c);
    }

    public /* synthetic */ LazyJavaAnnotations(C36010d c36010d, InterfaceC33564d interfaceC33564d, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36010d, interfaceC33564d, (i11 & 4) != 0 ? false : z11);
    }
}
