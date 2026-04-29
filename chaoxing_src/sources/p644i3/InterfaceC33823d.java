package p644i3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
/* renamed from: i3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public @interface InterfaceC33823d {

    /* renamed from: J */
    public static final int f129195J = 0;

    /* renamed from: K */
    public static final int f129196K = 1;

    /* renamed from: L */
    public static final int f129197L = 2;

    boolean memoizeStaticMethod() default false;

    int override() default 0;

    boolean skipStaticMethod() default false;

    String staticMethodName() default "";
}
