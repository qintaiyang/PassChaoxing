package p40;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: p40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public @interface InterfaceC38911g {

    /* renamed from: Q */
    public static final String f141889Q = "none";

    /* renamed from: R */
    public static final String f141890R = "custom";

    /* renamed from: S */
    public static final String f141891S = "io.reactivex:computation";

    /* renamed from: T */
    public static final String f141892T = "io.reactivex:io";

    /* renamed from: U */
    public static final String f141893U = "io.reactivex:new-thread";

    /* renamed from: V */
    public static final String f141894V = "io.reactivex:trampoline";

    /* renamed from: W */
    public static final String f141895W = "io.reactivex:single";

    String value();
}
