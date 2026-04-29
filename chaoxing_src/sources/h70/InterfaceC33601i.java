package h70;

import h70.InterfaceC33598f;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.InterfaceC35665p0;
import z40.InterfaceC41871b;
import z40.InterfaceC41872c;
import z40.InterfaceC41873d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.TYPE})
@InterfaceC41873d(allowedTargets = {AnnotationTarget.CLASS, AnnotationTarget.PROPERTY})
@InterfaceC41872c(AnnotationRetention.SOURCE)
@InterfaceC41871b
@Repeatable(a.class)
@Retention(RetentionPolicy.SOURCE)
/* renamed from: h70.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public @interface InterfaceC33601i<T, P extends InterfaceC33598f<? super T>> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Target({ElementType.TYPE})
    @InterfaceC41873d(allowedTargets = {AnnotationTarget.CLASS, AnnotationTarget.PROPERTY})
    @InterfaceC41872c(AnnotationRetention.SOURCE)
    @InterfaceC35665p0
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: h70.i$a */
    public @interface a {
        InterfaceC33601i[] value();
    }
}
