package p590fz;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.download.C28838d;
import com.liulishuo.okdownload.core.download.RunnableC28840f;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.RetryException;
import java.io.IOException;
import p590fz.InterfaceC33193c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fz.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33194d implements InterfaceC33193c.a, InterfaceC33193c.b {
    @Override // p590fz.InterfaceC33193c.b
    /* renamed from: a */
    public long mo134824a(RunnableC28840f runnableC28840f) throws IOException {
        try {
            return runnableC28840f.processFetch();
        } catch (IOException e11) {
            runnableC28840f.getCache().m115187a(e11);
            throw e11;
        }
    }

    @Override // p590fz.InterfaceC33193c.a
    @NonNull
    /* renamed from: b */
    public InterfaceC28831a.a mo134825b(RunnableC28840f runnableC28840f) throws IOException {
        C28838d cache = runnableC28840f.getCache();
        while (true) {
            try {
                if (!cache.m115193g()) {
                    return runnableC28840f.processConnect();
                }
                throw InterruptException.SIGNAL;
            } catch (IOException e11) {
                if (e11 instanceof RetryException) {
                    runnableC28840f.resetConnectForRetry();
                } else {
                    runnableC28840f.getCache().m115187a(e11);
                    runnableC28840f.getOutputStream().m115234c(runnableC28840f.getBlockIndex());
                    throw e11;
                }
            }
        }
    }
}
