package kotlin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import p50.InterfaceC38925j;
import z40.InterfaceC41872c;
import z40.InterfaceC41873d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.TYPE})
@InterfaceC41873d(allowedTargets = {AnnotationTarget.CLASS})
@InterfaceC41872c(AnnotationRetention.RUNTIME)
@InterfaceC35332b1(version = "1.3")
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public @interface Metadata {
    @InterfaceC38925j(name = "bv")
    /* renamed from: bv */
    int[] m140669bv() default {1, 0, 3};

    @InterfaceC38925j(name = "d1")
    /* renamed from: d1 */
    String[] m140670d1() default {};

    @InterfaceC38925j(name = "d2")
    /* renamed from: d2 */
    String[] m140671d2() default {};

    @InterfaceC38925j(name = "k")
    /* renamed from: k */
    int m140672k() default 1;

    @InterfaceC38925j(name = "mv")
    /* renamed from: mv */
    int[] m140673mv() default {};

    @InterfaceC38925j(name = "pn")
    /* renamed from: pn */
    String m140674pn() default "";

    @InterfaceC38925j(name = "xi")
    /* renamed from: xi */
    int m140675xi() default 0;

    @InterfaceC38925j(name = "xs")
    /* renamed from: xs */
    String m140676xs() default "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.Metadata$a */
    public static final class C35323a {
        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Bytecode version had no significant use in Kotlin metadata and it will be removed in a future version.")
        /* renamed from: a */
        public static /* synthetic */ void m140677a() {
        }

        @InterfaceC35332b1(version = "1.2")
        /* renamed from: b */
        public static /* synthetic */ void m140678b() {
        }

        @InterfaceC35332b1(version = "1.1")
        /* renamed from: c */
        public static /* synthetic */ void m140679c() {
        }
    }
}
