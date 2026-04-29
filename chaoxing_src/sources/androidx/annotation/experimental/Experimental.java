package androidx.annotation.experimental;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import z40.InterfaceC41872c;
import z40.InterfaceC41873d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.ANNOTATION_TYPE})
@InterfaceC41873d(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS})
@InterfaceC41872c(AnnotationRetention.BINARY)
@InterfaceC35700o(message = "This annotation has been replaced by `@RequiresOptIn`", replaceWith = @InterfaceC36765z0(expression = "RequiresOptIn", imports = {"androidx.annotation.RequiresOptIn"}))
@Retention(RetentionPolicy.CLASS)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public @interface Experimental {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Level {
        WARNING,
        ERROR
    }

    Level level() default Level.ERROR;
}
