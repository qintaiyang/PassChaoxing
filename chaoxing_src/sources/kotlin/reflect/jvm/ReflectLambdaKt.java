package kotlin.reflect.jvm;

import k60.C35276g;
import kotlin.InterfaceC36764z;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.jvm.internal.C35790i;
import kotlin.reflect.jvm.internal.C36569v;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import m60.C37674e;
import m60.C37675f;
import m60.C37678i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nreflectLambda.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectLambda.kt\nkotlin/reflect/jvm/ReflectLambdaKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReflectLambdaKt {
    @InterfaceC35740a
    @Nullable
    /* renamed from: a */
    public static final <R> InterfaceC35738i<R> m144902a(@NotNull InterfaceC36764z<? extends R> interfaceC36764z) {
        C35645f0.m144276p(interfaceC36764z, "<this>");
        Metadata metadata = (Metadata) interfaceC36764z.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrM140670d1 = metadata.m140670d1();
        if (strArrM140670d1.length == 0) {
            strArrM140670d1 = null;
        }
        if (strArrM140670d1 == null) {
            return null;
        }
        Pair<C37675f, ProtoBuf.Function> pairM154778j = C37678i.m154778j(strArrM140670d1, metadata.m140671d2());
        C37675f c37675fComponent1 = pairM154778j.component1();
        ProtoBuf.Function functionComponent2 = pairM154778j.component2();
        C37674e c37674e = new C37674e(metadata.m140673mv(), (metadata.m140675xi() & 8) != 0);
        Class<?> cls = interfaceC36764z.getClass();
        ProtoBuf.TypeTable typeTable = functionComponent2.getTypeTable();
        C35645f0.m144275o(typeTable, "proto.typeTable");
        return new KFunctionImpl(C35790i.f133946d, (InterfaceC35955s0) C36569v.m149221h(cls, functionComponent2, c37675fComponent1, new C35276g(typeTable), c37674e, ReflectLambdaKt$reflect$descriptor$1.INSTANCE));
    }
}
