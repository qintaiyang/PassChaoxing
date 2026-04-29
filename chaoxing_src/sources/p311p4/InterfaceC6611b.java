package p311p4;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC6611b<T> {

    /* renamed from: a */
    public static final int f19986a = 0;

    /* renamed from: b */
    public static final int f19987b = 1;

    /* renamed from: c */
    public static final int f19988c = 10;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p4.b$a */
    public interface a extends b {
        /* renamed from: b */
        <T> InterfaceC6611b<T> mo21748b(InterfaceC6612c<T> callable, Executor executor);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p4.b$b */
    public interface b {
        /* renamed from: a */
        <T> InterfaceC6611b<T> mo21749a(InterfaceC6612c<T> callable);
    }

    boolean cancel();

    @MainThread
    LiveData<AiCallData<T>> execute();

    boolean isCanceled();

    boolean isDone();
}
