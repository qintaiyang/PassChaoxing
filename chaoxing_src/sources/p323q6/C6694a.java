package p323q6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.request.model.Status;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6694a<T> {

    /* renamed from: e */
    public static final int f20194e = -1;

    /* renamed from: a */
    @NonNull
    public final Status f20195a;

    /* renamed from: b */
    @NonNull
    public final int f20196b;

    /* renamed from: c */
    @Nullable
    public final T f20197c;

    /* renamed from: d */
    @Nullable
    public final Throwable f20198d;

    /* renamed from: a */
    public static <T> C6694a<T> m22071a(@NonNull int code, @Nullable Throwable throwable, T data) {
        return new C6694a<>(Status.ERROR, code, data, throwable);
    }

    /* renamed from: b */
    public static <T> C6694a<T> m22072b(@Nullable Throwable throwable, T data) {
        return new C6694a<>(Status.ERROR, -1, data, throwable);
    }

    /* renamed from: c */
    public static C6694a m22073c() {
        return new C6694a(Status.IDLE, -1, null, null);
    }

    /* renamed from: h */
    public static C6694a m22074h() {
        return new C6694a(Status.LOADING, -1, null, null);
    }

    /* renamed from: i */
    public static <T> C6694a<T> m22075i(@Nullable T data) {
        return new C6694a<>(Status.LOADING, -1, data, null);
    }

    /* renamed from: j */
    public static <T> C6694a<T> m22076j(@NonNull int code, @Nullable T data) {
        return new C6694a<>(Status.SUCCESS, code, data, null);
    }

    /* renamed from: k */
    public static <T> C6694a<T> m22077k(@Nullable T data) {
        return new C6694a<>(Status.SUCCESS, -1, data, null);
    }

    /* renamed from: d */
    public boolean m22078d() {
        return this.f20195a == Status.ERROR;
    }

    /* renamed from: e */
    public boolean m22079e() {
        return this.f20195a == Status.IDLE;
    }

    /* renamed from: f */
    public boolean m22080f() {
        return this.f20195a == Status.LOADING;
    }

    /* renamed from: g */
    public boolean m22081g() {
        return this.f20195a == Status.SUCCESS;
    }

    public C6694a(@NonNull Status status, @NonNull int code, @Nullable T data, @Nullable Throwable throwable) {
        this.f20195a = status;
        this.f20196b = code;
        this.f20197c = data;
        this.f20198d = throwable;
    }
}
