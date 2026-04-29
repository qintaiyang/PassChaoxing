package kotlin.reflect.full;

import androidx.activity.C0264s;
import androidx.exifinterface.media.ExifInterface;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.collections.C35381h0;
import kotlin.collections.C35402o0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35723b;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKAnnotatedElements.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KAnnotatedElements.kt\nkotlin/reflect/full/KAnnotatedElements\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n20#1:105\n288#2,2:103\n288#2,2:106\n288#2,2:108\n*S KotlinDebug\n*F\n+ 1 KAnnotatedElements.kt\nkotlin/reflect/full/KAnnotatedElements\n*L\n29#1:105\n20#1:103,2\n29#1:106,2\n62#1:108,2\n*E\n"})
@InterfaceC38925j(name = "KAnnotatedElements")
/* renamed from: kotlin.reflect.full.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35730b {
    @InterfaceC35332b1(version = "1.1")
    /* renamed from: a */
    public static final /* synthetic */ <T extends Annotation> T m144882a(InterfaceC35723b interfaceC35723b) {
        Object next;
        C35645f0.m144276p(interfaceC35723b, "<this>");
        Iterator<T> it = interfaceC35723b.getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C35645f0.m144285y(3, ExifInterface.GPS_DIRECTION_TRUE);
            if (C0264s.m968a((Annotation) next)) {
                break;
            }
        }
        C35645f0.m144285y(1, "T?");
        return (T) next;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: b */
    public static final /* synthetic */ <T extends Annotation> List<T> m144883b(InterfaceC35723b interfaceC35723b) {
        C35645f0.m144276p(interfaceC35723b, "<this>");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return m144884c(interfaceC35723b, C35661n0.m144339d(Annotation.class));
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    @NotNull
    /* renamed from: c */
    public static final <T extends Annotation> List<T> m144884c(@NotNull InterfaceC35723b interfaceC35723b, @NotNull InterfaceC35725d<T> klass) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object next;
        C35645f0.m144276p(interfaceC35723b, "<this>");
        C35645f0.m144276p(klass, "klass");
        List<T> listM142799h1 = C35402o0.m142799h1(interfaceC35723b.getAnnotations(), C38917b.m158879e(klass));
        if (!listM142799h1.isEmpty()) {
            return listM142799h1;
        }
        Class<? extends Annotation> clsM144879b = C35729a.f133782a.m144879b(C38917b.m158879e(klass));
        if (clsM144879b != null) {
            Iterator<T> it = interfaceC35723b.getAnnotations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C35645f0.m144267g(C38917b.m158879e(C38917b.m158875a((Annotation) next)), clsM144879b)) {
                    break;
                }
            }
            Annotation annotation = (Annotation) next;
            if (annotation != null) {
                Object objInvoke = annotation.getClass().getMethod("value", null).invoke(annotation, null);
                C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.full.KAnnotatedElements.findAnnotations>");
                return C35407q.m143078t((Annotation[]) objInvoke);
            }
        }
        return C35381h0.m142535J();
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: d */
    public static final /* synthetic */ <T extends Annotation> boolean m144885d(InterfaceC35723b interfaceC35723b) {
        Object next;
        C35645f0.m144276p(interfaceC35723b, "<this>");
        Iterator<T> it = interfaceC35723b.getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C35645f0.m144285y(3, ExifInterface.GPS_DIRECTION_TRUE);
            if (C0264s.m968a((Annotation) next)) {
                break;
            }
        }
        C35645f0.m144285y(1, "T?");
        return ((Annotation) next) != null;
    }
}
