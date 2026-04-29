package p1015vd;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.async2.CallData;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vd.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC40730b<T> {

    /* renamed from: a */
    public static final int f148359a = 0;

    /* renamed from: b */
    public static final int f148360b = 1;

    /* renamed from: c */
    public static final int f148361c = 10;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vd.b$a */
    public interface a extends b {
        /* renamed from: b */
        <T> InterfaceC40730b<T> mo165578b(InterfaceC40731c<T> callable, Executor executor);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vd.b$b */
    public interface b {
        /* renamed from: a */
        <T> InterfaceC40730b<T> mo165579a(InterfaceC40731c<T> callable);
    }

    boolean cancel();

    @MainThread
    LiveData<CallData<T>> execute();

    boolean isCanceled();

    boolean isDone();
}
