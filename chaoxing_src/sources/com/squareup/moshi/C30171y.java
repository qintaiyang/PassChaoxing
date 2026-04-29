package com.squareup.moshi;

import androidx.exifinterface.media.ExifInterface;
import com.squareup.moshi.C30166t;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.TypesJVMKt;
import n20.C37856a;
import n20.C37857b;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30171y {
    @InterfaceC36742u
    /* renamed from: a */
    public static final /* synthetic */ <T> AbstractC30154h<T> m122181a(C30166t c30166t) {
        C35645f0.m144276p(c30166t, "<this>");
        C35645f0.m144285y(6, ExifInterface.GPS_DIRECTION_TRUE);
        return m122182b(c30166t, null);
    }

    @InterfaceC36742u
    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC30154h<T> m122182b(@NotNull C30166t c30166t, @NotNull InterfaceC36578r ktype) {
        C35645f0.m144276p(c30166t, "<this>");
        C35645f0.m144276p(ktype, "ktype");
        AbstractC30154h<T> abstractC30154hM122121d = c30166t.m122121d(TypesJVMKt.m144788f(ktype));
        if ((abstractC30154hM122121d instanceof C37857b) || (abstractC30154hM122121d instanceof C37856a)) {
            return abstractC30154hM122121d;
        }
        if (ktype.mo144521e()) {
            AbstractC30154h<T> abstractC30154hM122044j = abstractC30154hM122121d.m122044j();
            C35645f0.m144275o(abstractC30154hM122044j, "{\n    adapter.nullSafe()\n  }");
            return abstractC30154hM122044j;
        }
        AbstractC30154h<T> abstractC30154hM122043i = abstractC30154hM122121d.m122043i();
        C35645f0.m144275o(abstractC30154hM122043i, "{\n    adapter.nonNull()\n  }");
        return abstractC30154hM122043i;
    }

    @InterfaceC36742u
    /* renamed from: c */
    public static final /* synthetic */ <T> C30166t.c m122183c(C30166t.c cVar, AbstractC30154h<T> adapter) {
        C35645f0.m144276p(cVar, "<this>");
        C35645f0.m144276p(adapter, "adapter");
        C35645f0.m144285y(6, ExifInterface.GPS_DIRECTION_TRUE);
        C30166t.c cVarM122131c = cVar.m122131c(TypesJVMKt.m144788f(null), adapter);
        C35645f0.m144275o(cVarM122131c, "add(typeOf<T>().javaType, adapter)");
        return cVarM122131c;
    }
}
