package kotlin.reflect.jvm.internal.impl.load.java.components;

import h60.InterfaceC33558a;
import h60.InterfaceC33560b;
import h60.InterfaceC33566e;
import h60.InterfaceC33574m;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35378g0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.C36010d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JavaTargetAnnotationDescriptor extends JavaAnnotationDescriptor {

    /* renamed from: h */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f134612h = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(JavaTargetAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: g */
    @NotNull
    public final InterfaceC36409h f134613g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaTargetAnnotationDescriptor(@NotNull InterfaceC33558a annotation, @NotNull C36010d c11) {
        super(c11, annotation, C35803h.a.f134030H);
        C35645f0.m144276p(annotation, "annotation");
        C35645f0.m144276p(c11, "c");
        this.f134613g = c11.m146080e().mo148555d(new InterfaceC39199a<Map<C36206f, ? extends AbstractC36283g<? extends Object>>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaTargetAnnotationDescriptor$allValueArguments$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final Map<C36206f, ? extends AbstractC36283g<? extends Object>> invoke() {
                InterfaceC33560b interfaceC33560bM145954b = this.this$0.m145954b();
                AbstractC36283g<?> abstractC36283gM145959c = interfaceC33560bM145954b instanceof InterfaceC33566e ? JavaAnnotationTargetMapper.f134605a.m145959c(((InterfaceC33566e) this.this$0.m145954b()).getElements()) : interfaceC33560bM145954b instanceof InterfaceC33574m ? JavaAnnotationTargetMapper.f134605a.m145959c(C35378g0.m142517l(this.this$0.m145954b())) : null;
                Map<C36206f, ? extends AbstractC36283g<? extends Object>> mapM142585k = abstractC36283gM145959c != null ? C35388j1.m142585k(C35632j1.m144207a(C35985b.f134618a.m145973d(), abstractC36283gM145959c)) : null;
                return mapM142585k == null ? C35391k1.m142667z() : mapM142585k;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: a */
    public Map<C36206f, AbstractC36283g<Object>> mo145388a() {
        return (Map) C36413l.m148597a(this.f134613g, this, f134612h[0]);
    }
}
