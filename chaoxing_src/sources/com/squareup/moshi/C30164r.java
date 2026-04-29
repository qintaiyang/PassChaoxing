package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import o20.C38070b;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(message = "this moved to avoid a package name conflict in the Java Platform Module System.", replaceWith = @InterfaceC36765z0(expression = "com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory", imports = {}))
/* renamed from: com.squareup.moshi.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30164r implements AbstractC30154h.e {

    /* renamed from: a */
    public final /* synthetic */ C38070b f114741a = new C38070b();

    @Override // com.squareup.moshi.AbstractC30154h.e
    @Nullable
    /* renamed from: a */
    public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
        C38070b c38070b = this.f114741a;
        C35645f0.m144275o(type, "create(...)");
        C35645f0.m144275o(set, "create(...)");
        C35645f0.m144275o(c30166t, "create(...)");
        return c38070b.mo122017a(type, set, c30166t);
    }
}
