package j50;

import androidx.exifinterface.media.ExifInterface;
import kotlin.C35335c0;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import l50.C37331d;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j50.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35071n {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public static final C35070m f132556a = new C37331d();

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC36762y0
    /* renamed from: a */
    public static final boolean m139114a(int i11, int i12, int i13) {
        return C35335c0.f133360g.m140710h(i11, i12, i13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: b */
    public static final /* synthetic */ <T> T m139115b(Object obj) throws ClassNotFoundException {
        try {
            C35645f0.m144285y(1, ExifInterface.GPS_DIRECTION_TRUE);
            return obj;
        } catch (ClassCastException e11) {
            ClassLoader classLoader = obj.getClass().getClassLoader();
            C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
            ClassLoader classLoader2 = Object.class.getClassLoader();
            if (C35645f0.m144267g(classLoader, classLoader2)) {
                throw e11;
            }
            throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e11);
        }
    }
}
