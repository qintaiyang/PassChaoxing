package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface Predicate<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.webrtc.Predicate$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* renamed from: a */
        public static Predicate m158500a(final Predicate predicate, final Predicate predicate2) {
            return new Predicate<Object>() { // from class: org.webrtc.Predicate.2
                @Override // org.webrtc.Predicate
                public boolean test(Object obj) {
                    return Predicate.this.test(obj) && predicate2.test(obj);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ Predicate<Object> and(Predicate<? super Object> predicate3) {
                    return CC.m158500a(this, predicate3);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ Predicate<Object> negate() {
                    return CC.m158501b(this);
                }

                @Override // org.webrtc.Predicate
                /* renamed from: or */
                public /* synthetic */ Predicate<Object> mo158475or(Predicate<? super Object> predicate3) {
                    return CC.m158502c(this, predicate3);
                }
            };
        }

        /* renamed from: b */
        public static Predicate m158501b(final Predicate predicate) {
            return new Predicate<Object>() { // from class: org.webrtc.Predicate.3
                @Override // org.webrtc.Predicate
                public boolean test(Object obj) {
                    return !Predicate.this.test(obj);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ Predicate<Object> and(Predicate<? super Object> predicate2) {
                    return CC.m158500a(this, predicate2);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ Predicate<Object> negate() {
                    return CC.m158501b(this);
                }

                @Override // org.webrtc.Predicate
                /* renamed from: or */
                public /* synthetic */ Predicate<Object> mo158475or(Predicate<? super Object> predicate2) {
                    return CC.m158502c(this, predicate2);
                }
            };
        }

        /* renamed from: c */
        public static Predicate m158502c(final Predicate predicate, final Predicate predicate2) {
            return new Predicate<Object>() { // from class: org.webrtc.Predicate.1
                @Override // org.webrtc.Predicate
                public boolean test(Object obj) {
                    return Predicate.this.test(obj) || predicate2.test(obj);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ Predicate<Object> and(Predicate<? super Object> predicate3) {
                    return CC.m158500a(this, predicate3);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ Predicate<Object> negate() {
                    return CC.m158501b(this);
                }

                @Override // org.webrtc.Predicate
                /* renamed from: or */
                public /* synthetic */ Predicate<Object> mo158475or(Predicate<? super Object> predicate3) {
                    return CC.m158502c(this, predicate3);
                }
            };
        }
    }

    Predicate<T> and(Predicate<? super T> predicate);

    Predicate<T> negate();

    /* renamed from: or */
    Predicate<T> mo158475or(Predicate<? super T> predicate);

    boolean test(T t11);
}
