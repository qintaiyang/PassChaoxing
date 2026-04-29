package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import j50.InterfaceC35063f;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35401o {
    @NotNull
    /* renamed from: a */
    public static final <T> T[] m142793a(@NotNull T[] reference, int i11) throws NegativeArraySizeException {
        C35645f0.m144276p(reference, "reference");
        Object objNewInstance = Array.newInstance(reference.getClass().getComponentType(), i11);
        C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) objNewInstance);
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: c */
    public static final void m142795c(int i11, int i12) {
        if (i11 <= i12) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i11 + ") is greater than size (" + i12 + ").");
    }

    /* renamed from: d */
    public static final /* synthetic */ <T> T[] m142796d(T[] tArr) {
        if (tArr != null) {
            return tArr;
        }
        C35645f0.m144285y(0, ExifInterface.GPS_DIRECTION_TRUE);
        return (T[]) new Object[0];
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final String m142797e(byte[] bArr, Charset charset) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new String(bArr, charset);
    }

    /* renamed from: f */
    public static final /* synthetic */ <T> T[] m142798f(Collection<? extends T> collection) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144285y(0, "T?");
        return (T[]) collection.toArray(new Object[0]);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC38925j(name = "contentDeepHashCode")
    /* renamed from: b */
    public static final <T> int m142794b(@Nullable T[] tArr) {
        return Arrays.deepHashCode(tArr);
    }
}
