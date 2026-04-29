package p875q6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.request.model.Status;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39223a<T> {

    /* renamed from: e */
    public static final int f142516e = -1;

    /* renamed from: a */
    @NonNull
    public final Status f142517a;

    /* renamed from: b */
    @NonNull
    public final int f142518b;

    /* renamed from: c */
    @Nullable
    public final T f142519c;

    /* renamed from: d */
    @Nullable
    public final Throwable f142520d;

    /* renamed from: a */
    public static <T> C39223a<T> m159621a(@NonNull int code, @Nullable Throwable throwable, T data) {
        return new C39223a<>(Status.ERROR, code, data, throwable);
    }

    /* renamed from: b */
    public static <T> C39223a<T> m159622b(@Nullable Throwable throwable, T data) {
        return new C39223a<>(Status.ERROR, -1, data, throwable);
    }

    /* renamed from: c */
    public static C39223a m159623c() {
        return new C39223a(Status.IDLE, -1, null, null);
    }

    /* renamed from: h */
    public static C39223a m159624h() {
        return new C39223a(Status.LOADING, -1, null, null);
    }

    /* renamed from: i */
    public static <T> C39223a<T> m159625i(@Nullable T data) {
        return new C39223a<>(Status.LOADING, -1, data, null);
    }

    /* renamed from: j */
    public static <T> C39223a<T> m159626j(@NonNull int code, @Nullable T data) {
        return new C39223a<>(Status.SUCCESS, code, data, null);
    }

    /* renamed from: k */
    public static <T> C39223a<T> m159627k(@Nullable T data) {
        return new C39223a<>(Status.SUCCESS, -1, data, null);
    }

    /* renamed from: d */
    public boolean m159628d() {
        return this.f142517a == Status.ERROR;
    }

    /* renamed from: e */
    public boolean m159629e() {
        return this.f142517a == Status.IDLE;
    }

    /* renamed from: f */
    public boolean m159630f() {
        return this.f142517a == Status.LOADING;
    }

    /* renamed from: g */
    public boolean m159631g() {
        return this.f142517a == Status.SUCCESS;
    }

    public C39223a(@NonNull Status status, @NonNull int code, @Nullable T data, @Nullable Throwable throwable) {
        this.f142517a = status;
        this.f142518b = code;
        this.f142519c = data;
        this.f142520d = throwable;
    }
}
