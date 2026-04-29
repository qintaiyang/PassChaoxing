package androidx.core.util;

import android.annotation.SuppressLint;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.core.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1351k {
    @SuppressLint({"MissingNullability"})
    /* renamed from: b */
    public static Predicate m1799b(final Predicate predicate) {
        return new Predicate() { // from class: androidx.core.util.j
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return C1351k.m1802e(predicate, obj);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate2) {
                return C1351k.m1798a(this, predicate2);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return C1351k.m1799b(this);
            }

            @Override // androidx.core.util.Predicate
            /* renamed from: or */
            public /* synthetic */ Predicate mo1603or(Predicate predicate2) {
                return C1351k.m1800c(this, predicate2);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    /* renamed from: g */
    public static <T> Predicate<T> m1804g(@SuppressLint({"MissingNullability"}) final Object obj) {
        return obj == null ? new Predicate() { // from class: androidx.core.util.g
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate) {
                return C1351k.m1798a(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return C1351k.m1799b(this);
            }

            @Override // androidx.core.util.Predicate
            /* renamed from: or */
            public /* synthetic */ Predicate mo1603or(Predicate predicate) {
                return C1351k.m1800c(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return C1345e.m1797a(obj2);
            }
        } : new Predicate() { // from class: androidx.core.util.h
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate) {
                return C1351k.m1798a(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return C1351k.m1799b(this);
            }

            @Override // androidx.core.util.Predicate
            /* renamed from: or */
            public /* synthetic */ Predicate mo1603or(Predicate predicate) {
                return C1351k.m1800c(this, predicate);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    /* renamed from: a */
    public static Predicate m1798a(final Predicate predicate, @SuppressLint({"MissingNullability"}) final Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new Predicate() { // from class: androidx.core.util.i
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return C1351k.m1801d(predicate, predicate2, obj);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate3) {
                return C1351k.m1798a(this, predicate3);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return C1351k.m1799b(this);
            }

            @Override // androidx.core.util.Predicate
            /* renamed from: or */
            public /* synthetic */ Predicate mo1603or(Predicate predicate3) {
                return C1351k.m1800c(this, predicate3);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    /* renamed from: c */
    public static Predicate m1800c(final Predicate predicate, @SuppressLint({"MissingNullability"}) final Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new Predicate() { // from class: androidx.core.util.f
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return C1351k.m1803f(predicate, predicate2, obj);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate3) {
                return C1351k.m1798a(this, predicate3);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return C1351k.m1799b(this);
            }

            @Override // androidx.core.util.Predicate
            /* renamed from: or */
            public /* synthetic */ Predicate mo1603or(Predicate predicate3) {
                return C1351k.m1800c(this, predicate3);
            }
        };
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m1801d(Predicate predicate, Predicate predicate2, Object obj) {
        if (predicate.test(obj) && predicate2.test(obj)) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static /* synthetic */ boolean m1802e(Predicate predicate, Object obj) {
        return !predicate.test(obj);
    }

    /* renamed from: f */
    public static /* synthetic */ boolean m1803f(Predicate predicate, Predicate predicate2, Object obj) {
        if (!predicate.test(obj) && !predicate2.test(obj)) {
            return false;
        }
        return true;
    }

    @SuppressLint({"MissingNullability"})
    /* renamed from: j */
    public static <T> Predicate<T> m1807j(@SuppressLint({"MissingNullability"}) Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return predicate.negate();
    }
}
