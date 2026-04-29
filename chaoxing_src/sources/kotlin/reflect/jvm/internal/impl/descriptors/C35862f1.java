package kotlin.reflect.jvm.internal.impl.descriptors;

import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Map;
import kotlin.collections.C35388j1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35862f1 {

    /* renamed from: a */
    @NotNull
    public static final C35862f1 f134217a = new C35862f1();

    /* renamed from: b */
    @NotNull
    public static final Map<AbstractC35865g1, Integer> f134218b;

    /* renamed from: c */
    @NotNull
    public static final h f134219c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$a */
    public static final class a extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final a f134220c = new a();

        public a() {
            super("inherited", false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$b */
    public static final class b extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final b f134221c = new b();

        public b() {
            super(UMModuleRegister.INNER, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$c */
    public static final class c extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final c f134222c = new c();

        public c() {
            super("invisible_fake", false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$d */
    public static final class d extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final d f134223c = new d();

        public d() {
            super("local", false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$e */
    public static final class e extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final e f134224c = new e();

        public e() {
            super(PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$f */
    public static final class f extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final f f134225c = new f();

        public f() {
            super("private_to_this", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: b */
        public String mo5291b() {
            return "private/*private to this*/";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$g */
    public static final class g extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final g f134226c = new g();

        public g() {
            super("protected", true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$h */
    public static final class h extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final h f134227c = new h();

        public h() {
            super("public", true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.f1$i */
    public static final class i extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final i f134228c = new i();

        public i() {
            super("unknown", false);
        }
    }

    static {
        Map mapM142581g = C35388j1.m142581g();
        mapM142581g.put(f.f134225c, 0);
        mapM142581g.put(e.f134224c, 0);
        mapM142581g.put(b.f134221c, 1);
        mapM142581g.put(g.f134226c, 1);
        h hVar = h.f134227c;
        mapM142581g.put(hVar, 2);
        f134218b = C35388j1.m142578d(mapM142581g);
        f134219c = hVar;
    }

    @Nullable
    /* renamed from: a */
    public final Integer m145434a(@NotNull AbstractC35865g1 first, @NotNull AbstractC35865g1 second) {
        C35645f0.m144276p(first, "first");
        C35645f0.m144276p(second, "second");
        if (first == second) {
            return 0;
        }
        Map<AbstractC35865g1, Integer> map = f134218b;
        Integer num = map.get(first);
        Integer num2 = map.get(second);
        if (num == null || num2 == null || C35645f0.m144267g(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* renamed from: b */
    public final boolean m145435b(@NotNull AbstractC35865g1 visibility) {
        C35645f0.m144276p(visibility, "visibility");
        return visibility == e.f134224c || visibility == f.f134225c;
    }
}
