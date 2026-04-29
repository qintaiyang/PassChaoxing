package p590fz;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.download.RunnableC28840f;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.RetryException;
import com.liulishuo.okdownload.core.file.C28849f;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p559ez.C32916a;
import p559ez.C32918c;
import p590fz.InterfaceC33193c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33191a implements InterfaceC33193c.a, InterfaceC33193c.b {

    /* renamed from: a */
    public static final String f127555a = "BreakpointInterceptor";

    /* renamed from: b */
    public static final Pattern f127556b = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");

    @IntRange(from = -1)
    /* renamed from: d */
    public static long m134823d(@NonNull String str) {
        Matcher matcher = f127556b.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    @Override // p590fz.InterfaceC33193c.a
    @NonNull
    /* renamed from: b */
    public InterfaceC28831a.a mo134825b(RunnableC28840f runnableC28840f) throws IOException {
        InterfaceC28831a.a aVarProcessConnect = runnableC28840f.processConnect();
        C32918c info = runnableC28840f.getInfo();
        if (runnableC28840f.getCache().m115193g()) {
            throw InterruptException.SIGNAL;
        }
        if (info.m133876f() == 1 && !info.m133885o()) {
            long jM134826c = m134826c(aVarProcessConnect);
            long jM133882l = info.m133882l();
            if (jM134826c > 0 && jM134826c != jM133882l) {
                C28829c.m115075i(f127555a, "SingleBlock special check: the response instance-length[" + jM134826c + "] isn't equal to the instance length from trial-connection[" + jM133882l + "]");
                boolean z11 = info.m133875e(0).m133861d() != 0;
                C32916a c32916a = new C32916a(0L, jM134826c);
                info.m133890t();
                info.m133871a(c32916a);
                if (z11) {
                    C28829c.m115066F(f127555a, "Discard breakpoint because of on this special case, we have to download from beginning");
                    throw new RetryException("Discard breakpoint because of on this special case, we have to download from beginning");
                }
                C28856i.m115325l().m115327b().m115116a().downloadFromBeginning(runnableC28840f.getTask(), info, ResumeFailedCause.CONTENT_LENGTH_CHANGED);
            }
        }
        try {
            if (runnableC28840f.getDownloadStore().mo115059o(info)) {
                return aVarProcessConnect;
            }
            throw new IOException("Update store failed!");
        } catch (Exception e11) {
            throw new IOException("Update store failed!", e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @IntRange(from = -1)
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long m134826c(@NonNull InterfaceC28831a.a aVar) {
        long j11;
        String strMo115099c = aVar.mo115099c("Content-Range");
        if (!C28829c.m115087u(strMo115099c)) {
            long jM134823d = m134823d(strMo115099c);
            j11 = jM134823d > 0 ? jM134823d + 1 : -1L;
        }
        if (j11 >= 0) {
            return j11;
        }
        String strMo115099c2 = aVar.mo115099c("Content-Length");
        return !C28829c.m115087u(strMo115099c2) ? Long.parseLong(strMo115099c2) : j11;
    }

    @Override // p590fz.InterfaceC33193c.b
    /* renamed from: a */
    public long mo134824a(RunnableC28840f runnableC28840f) throws IOException {
        boolean z11;
        long responseContentLength = runnableC28840f.getResponseContentLength();
        int blockIndex = runnableC28840f.getBlockIndex();
        if (responseContentLength != -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        C28849f outputStream = runnableC28840f.getOutputStream();
        long j11 = 0;
        while (true) {
            try {
                long jLoopFetch = runnableC28840f.loopFetch();
                if (jLoopFetch == -1) {
                    break;
                }
                j11 += jLoopFetch;
            } finally {
                runnableC28840f.flushNoCallbackIncreaseBytes();
                if (!runnableC28840f.getCache().m115198l()) {
                    outputStream.m115235e(blockIndex);
                }
            }
        }
        if (z11) {
            outputStream.m115241k(blockIndex);
            if (j11 != responseContentLength) {
                throw new IOException("Fetch-length isn't equal to the response content-length, " + j11 + "!= " + responseContentLength);
            }
        }
        return j11;
    }
}
