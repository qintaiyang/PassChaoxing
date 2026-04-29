package com.chaoxing.reader.epub;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23717z1<T> {

    /* renamed from: a */
    @NonNull
    public final Status f88403a;

    /* renamed from: b */
    @Nullable
    public final String f88404b;

    /* renamed from: c */
    @Nullable
    public final T f88405c;

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            C23717z1 c23717z1 = (C23717z1) o11;
            if (this.f88403a != c23717z1.f88403a) {
                return false;
            }
            String str = this.f88404b;
            if (str == null ? c23717z1.f88404b != null : !str.equals(c23717z1.f88404b)) {
                return false;
            }
            T t11 = this.f88405c;
            T t12 = c23717z1.f88405c;
            if (t11 != null) {
                return t11.equals(t12);
            }
            if (t12 == null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static <T> C23717z1<T> m95808a(String msg, @Nullable T data) {
        return new C23717z1<>(Status.ERROR, data, msg);
    }

    /* renamed from: e */
    public static <T> C23717z1<T> m95809e(@Nullable T data) {
        return new C23717z1<>(Status.IDLE, data, null);
    }

    /* renamed from: j */
    public static <T> C23717z1<T> m95810j(@Nullable T data) {
        return new C23717z1<>(Status.LOADING, data, null);
    }

    /* renamed from: k */
    public static <T> C23717z1<T> m95811k(@Nullable T data) {
        return new C23717z1<>(Status.SUCCESS, data, null);
    }

    @Nullable
    /* renamed from: b */
    public T m95812b() {
        return this.f88405c;
    }

    @Nullable
    /* renamed from: c */
    public String m95813c() {
        return this.f88404b;
    }

    @NonNull
    /* renamed from: d */
    public Status m95814d() {
        return this.f88403a;
    }

    /* renamed from: f */
    public boolean m95815f() {
        return this.f88403a == Status.ERROR;
    }

    /* renamed from: g */
    public boolean m95816g() {
        return this.f88403a == Status.IDLE;
    }

    /* renamed from: h */
    public boolean m95817h() {
        return this.f88403a == Status.LOADING;
    }

    public int hashCode() {
        int iHashCode = this.f88403a.hashCode() * 31;
        String str = this.f88404b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        T t11 = this.f88405c;
        return iHashCode2 + (t11 != null ? t11.hashCode() : 0);
    }

    /* renamed from: i */
    public boolean m95818i() {
        return this.f88403a == Status.SUCCESS;
    }

    public String toString() {
        return "Resource{ status=" + this.f88403a + ", message='" + this.f88404b + "', data=" + this.f88405c + " }";
    }

    public C23717z1(@NonNull Status status, @Nullable T data, @Nullable String message) {
        this.f88403a = status;
        this.f88405c = data;
        this.f88404b = message;
    }
}
