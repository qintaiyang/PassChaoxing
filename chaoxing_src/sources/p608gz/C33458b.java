package p608gz;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.download.RunnableC28840f;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p559ez.C32916a;
import p559ez.C32918c;
import p590fz.InterfaceC33193c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33458b implements InterfaceC33193c.a {

    /* renamed from: a */
    public static final String f128178a = "HeaderInterceptor";

    @Override // p590fz.InterfaceC33193c.a
    @NonNull
    /* renamed from: b */
    public InterfaceC28831a.a mo134825b(RunnableC28840f runnableC28840f) throws IOException, NumberFormatException {
        long jM115062B;
        C32918c info = runnableC28840f.getInfo();
        InterfaceC28831a connectionOrCreate = runnableC28840f.getConnectionOrCreate();
        C28854g task = runnableC28840f.getTask();
        Map<String, List<String>> mapM115301w = task.m115301w();
        if (mapM115301w != null) {
            C28829c.m115069c(mapM115301w, connectionOrCreate);
        }
        if (mapM115301w == null || !mapM115301w.containsKey("User-Agent")) {
            C28829c.m115067a(connectionOrCreate);
        }
        int blockIndex = runnableC28840f.getBlockIndex();
        C32916a c32916aM133875e = info.m133875e(blockIndex);
        if (c32916aM133875e != null) {
            connectionOrCreate.addHeader("Range", ("bytes=" + c32916aM133875e.m133861d() + Constants.ACCEPT_TIME_SEPARATOR_SERVER) + c32916aM133875e.m133862e());
            C28829c.m115075i(f128178a, "AssembleHeaderRange (" + task.mo115043c() + ") block(" + blockIndex + ") downloadFrom(" + c32916aM133875e.m133861d() + ") currentOffset(" + c32916aM133875e.m133860c() + ")");
            String strM133877g = info.m133877g();
            if (!C28829c.m115087u(strM133877g)) {
                connectionOrCreate.addHeader("If-Match", strM133877g);
            }
            if (!runnableC28840f.getCache().m115193g()) {
                C28856i.m115325l().m115327b().m115116a().connectStart(task, blockIndex, connectionOrCreate.mo115101e());
                InterfaceC28831a.a aVarProcessConnect = runnableC28840f.processConnect();
                if (!runnableC28840f.getCache().m115193g()) {
                    Map<String, List<String>> mapMo115098b = aVarProcessConnect.mo115098b();
                    if (mapMo115098b == null) {
                        mapMo115098b = new HashMap<>();
                    }
                    C28856i.m115325l().m115327b().m115116a().connectEnd(task, blockIndex, aVarProcessConnect.getResponseCode(), mapMo115098b);
                    C28856i.m115325l().m115331f().m115215j(aVarProcessConnect, blockIndex, info).m115223a();
                    String strMo115099c = aVarProcessConnect.mo115099c("Content-Length");
                    if (strMo115099c != null && strMo115099c.length() != 0) {
                        jM115062B = C28829c.m115061A(strMo115099c);
                    } else {
                        jM115062B = C28829c.m115062B(aVarProcessConnect.mo115099c("Content-Range"));
                    }
                    runnableC28840f.setResponseContentLength(jM115062B);
                    return aVarProcessConnect;
                }
                throw InterruptException.SIGNAL;
            }
            throw InterruptException.SIGNAL;
        }
        throw new IOException("No block-info found on " + blockIndex);
    }
}
