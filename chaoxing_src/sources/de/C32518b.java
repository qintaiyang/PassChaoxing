package de;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.network.Status;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32518b<T> {

    /* renamed from: e */
    public static final int f125852e = -1;

    /* renamed from: a */
    @NonNull
    public final Status f125853a;

    /* renamed from: b */
    @NonNull
    public final int f125854b;

    /* renamed from: c */
    @Nullable
    public final T f125855c;

    /* renamed from: d */
    @Nullable
    public final Throwable f125856d;

    /* renamed from: a */
    public static <T> C32518b<T> m132366a(@NonNull int code, @Nullable Throwable throwable, T data) {
        return new C32518b<>(Status.ERROR, code, data, throwable);
    }

    /* renamed from: b */
    public static <T> C32518b<T> m132367b(@Nullable Throwable throwable, T data) {
        return new C32518b<>(Status.ERROR, -1, data, throwable);
    }

    /* renamed from: c */
    public static C32518b m132368c() {
        return new C32518b(Status.IDLE, -1, null, null);
    }

    /* renamed from: h */
    public static C32518b m132369h() {
        return new C32518b(Status.LOADING, -1, null, null);
    }

    /* renamed from: i */
    public static <T> C32518b<T> m132370i(@Nullable T data) {
        return new C32518b<>(Status.LOADING, -1, data, null);
    }

    /* renamed from: j */
    public static <T> C32518b<T> m132371j(@NonNull int code, @Nullable T data) {
        return new C32518b<>(Status.SUCCESS, code, data, null);
    }

    /* renamed from: k */
    public static <T> C32518b<T> m132372k(@Nullable T data) {
        return new C32518b<>(Status.SUCCESS, -1, data, null);
    }

    /* renamed from: d */
    public boolean m132373d() {
        return this.f125853a == Status.ERROR;
    }

    /* renamed from: e */
    public boolean m132374e() {
        return this.f125853a == Status.IDLE;
    }

    /* renamed from: f */
    public boolean m132375f() {
        return this.f125853a == Status.LOADING;
    }

    /* renamed from: g */
    public boolean m132376g() {
        return this.f125853a == Status.SUCCESS;
    }

    public C32518b(@NonNull Status status, @NonNull int code, @Nullable T data, @Nullable Throwable throwable) {
        this.f125853a = status;
        this.f125854b = code;
        this.f125855c = data;
        this.f125856d = throwable;
    }
}
