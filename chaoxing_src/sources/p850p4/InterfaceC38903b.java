package p850p4;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC38903b<T> {

    /* renamed from: a */
    public static final int f141886a = 0;

    /* renamed from: b */
    public static final int f141887b = 1;

    /* renamed from: c */
    public static final int f141888c = 10;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p4.b$a */
    public interface a extends b {
        /* renamed from: b */
        <T> InterfaceC38903b<T> mo158855b(InterfaceC38904c<T> callable, Executor executor);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p4.b$b */
    public interface b {
        /* renamed from: a */
        <T> InterfaceC38903b<T> mo158856a(InterfaceC38904c<T> callable);
    }

    boolean cancel();

    @MainThread
    LiveData<AiCallData<T>> execute();

    boolean isCanceled();

    boolean isDone();
}
