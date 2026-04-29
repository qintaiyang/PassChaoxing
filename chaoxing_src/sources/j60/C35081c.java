package j60;

import java.io.InputStream;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.C36228f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nreadPackageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 readPackageFragment.kt\norg/jetbrains/kotlin/metadata/builtins/ReadPackageFragmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
/* renamed from: j60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35081c {
    @NotNull
    /* renamed from: a */
    public static final Pair<ProtoBuf.PackageFragment, C35079a> m139145a(@NotNull InputStream inputStream) {
        ProtoBuf.PackageFragment from;
        C35645f0.m144276p(inputStream, "<this>");
        try {
            C35079a c35079aM139143a = C35079a.f132564g.m139143a(inputStream);
            if (c35079aM139143a.m139142h()) {
                C36228f c36228fM147573d = C36228f.m147573d();
                C35080b.m139144a(c36228fM147573d);
                from = ProtoBuf.PackageFragment.parseFrom(inputStream, c36228fM147573d);
            } else {
                from = null;
            }
            Pair<ProtoBuf.PackageFragment, C35079a> pairM144207a = C35632j1.m144207a(from, c35079aM139143a);
            C35493b.m143717a(inputStream, null);
            return pairM144207a;
        } finally {
        }
    }
}
