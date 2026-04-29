package h50;

import com.chaoxing.mobile.login.C16774n;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.InterfaceC35332b1;
import kotlin.annotation.AnnotationTarget;
import p50.InterfaceC38925j;
import p929rq.C39598f;
import z40.InterfaceC41873d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.TYPE})
@InterfaceC41873d(allowedTargets = {AnnotationTarget.CLASS})
@InterfaceC35332b1(version = "1.3")
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: h50.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public @interface InterfaceC33546d {
    @InterfaceC38925j(name = "c")
    /* renamed from: c */
    String m135785c() default "";

    @InterfaceC38925j(name = C39598f.f143720f)
    /* renamed from: f */
    String m135786f() default "";

    @InterfaceC38925j(name = "i")
    /* renamed from: i */
    int[] m135787i() default {};

    @InterfaceC38925j(name = NotifyType.LIGHTS)
    /* renamed from: l */
    int[] m135788l() default {};

    @InterfaceC38925j(name = NBSSpanMetricUnit.Minute)
    /* renamed from: m */
    String m135789m() default "";

    @InterfaceC38925j(name = C16774n.f59671j)
    /* renamed from: n */
    String[] m135790n() default {};

    @InterfaceC38925j(name = "s")
    /* renamed from: s */
    String[] m135791s() default {};

    @InterfaceC38925j(name = "v")
    /* renamed from: v */
    int m135792v() default 1;
}
