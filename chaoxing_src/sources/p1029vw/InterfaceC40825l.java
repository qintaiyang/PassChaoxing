package p1029vw;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@Documented
/* renamed from: vw.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public @interface InterfaceC40825l {
    String[] imports() default {};

    String replacement();

    String[] staticImports() default {};
}
