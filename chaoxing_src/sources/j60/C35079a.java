package j60;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import k60.AbstractC35270a;
import kotlin.collections.AbstractC35366c1;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35079a extends AbstractC35270a {

    /* renamed from: g */
    @NotNull
    public static final a f132564g = new a(null);

    /* renamed from: h */
    @InterfaceC38922g
    @NotNull
    public static final C35079a f132565h = new C35079a(1, 0, 7);

    /* renamed from: i */
    @InterfaceC38922g
    @NotNull
    public static final C35079a f132566i = new C35079a(new int[0]);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBuiltInsBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInsBinaryVersion.kt\norg/jetbrains/kotlin/metadata/builtins/BuiltInsBinaryVersion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1549#2:34\n1620#2,3:35\n*S KotlinDebug\n*F\n+ 1 BuiltInsBinaryVersion.kt\norg/jetbrains/kotlin/metadata/builtins/BuiltInsBinaryVersion$Companion\n*L\n29#1:34\n29#1:35,3\n*E\n"})
    /* renamed from: j60.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C35079a m139143a(@NotNull InputStream stream) {
            C35645f0.m144276p(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            C41568l c41568l = new C41568l(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(c41568l, 10));
            Iterator<Integer> it = c41568l.iterator();
            while (it.hasNext()) {
                ((AbstractC35366c1) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrM143283Z5 = C35411r0.m143283Z5(arrayList);
            return new C35079a(Arrays.copyOf(iArrM143283Z5, iArrM143283Z5.length));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35079a(@NotNull int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        C35645f0.m144276p(numbers, "numbers");
    }

    /* renamed from: h */
    public boolean m139142h() {
        return m140378f(f132565h);
    }
}
