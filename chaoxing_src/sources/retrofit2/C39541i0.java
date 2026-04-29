package retrofit2;

import java.lang.annotation.Annotation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39541i0 implements InterfaceC39539h0 {

    /* renamed from: X */
    public static final InterfaceC39539h0 f143458X = new C39541i0();

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public static Annotation[] m160455a(Annotation[] annotationArr) {
        if (C39543j0.m160470l(annotationArr, InterfaceC39539h0.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f143458X;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return InterfaceC39539h0.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof InterfaceC39539h0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + InterfaceC39539h0.class.getName() + "()";
    }
}
