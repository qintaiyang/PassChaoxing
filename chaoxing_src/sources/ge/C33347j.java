package ge;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.network.ServerException;
import com.chaoxing.library.network.Status;
import de.C32518b;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33347j<T> extends C32518b<T> {
    /* renamed from: l */
    public static C33347j m135181l(Throwable throwable) {
        return new C33347j(Status.ERROR, -1, null, throwable);
    }

    public C33347j(@NonNull Status status, @NonNull int code, @Nullable T data, @Nullable Throwable throwable) {
        super(status, code, data, throwable);
    }

    /* renamed from: m */
    public static <T> C33347j<T> m135182m(C39533e0<T> c39533e0, boolean z11) {
        Throwable serverException;
        Status status;
        boolean zM160417g = c39533e0.m160417g();
        int iM160414b = c39533e0.m160414b();
        T t11 = null;
        apiDataEmptyException = null;
        Throwable apiDataEmptyException = null;
        if (zM160417g) {
            T tM160413a = c39533e0.m160413a();
            if (tM160413a == null && z11) {
                zM160417g = false;
                apiDataEmptyException = new ApiDataEmptyException();
            }
            Throwable th2 = apiDataEmptyException;
            t11 = tM160413a;
            serverException = th2;
        } else {
            serverException = new ServerException(iM160414b);
        }
        if (zM160417g) {
            status = Status.SUCCESS;
        } else {
            status = Status.ERROR;
        }
        return new C33347j<>(status, iM160414b, t11, serverException);
    }
}
