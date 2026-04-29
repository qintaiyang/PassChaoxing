package retrofit2;

import java.lang.annotation.Annotation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6815i0 implements InterfaceC6813h0 {

    /* renamed from: X */
    public static final InterfaceC6813h0 f20472X = new C6815i0();

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public static Annotation[] m22325a(Annotation[] annotationArr) {
        if (C6817j0.m22340l(annotationArr, InterfaceC6813h0.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f20472X;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return InterfaceC6813h0.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof InterfaceC6813h0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + InterfaceC6813h0.class.getName() + "()";
    }
}
