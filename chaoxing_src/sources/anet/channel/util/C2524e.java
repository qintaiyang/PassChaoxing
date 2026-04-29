package anet.channel.util;

import anet.channel.request.Request;
import anet.channel.thread.ThreadPoolExecutorFactory;
import java.util.HashMap;
import java.util.Map;
import p342s4.C7181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2524e {

    /* renamed from: a */
    private static Map<String, Integer> f1716a;

    static {
        HashMap map = new HashMap();
        f1716a = map;
        map.put("tpatch", 3);
        f1716a.put("so", 3);
        f1716a.put("json", 3);
        f1716a.put("html", 4);
        f1716a.put("htm", 4);
        f1716a.put("css", 5);
        f1716a.put("js", 5);
        f1716a.put(C7181c.f22549p, 6);
        f1716a.put(C7181c.f22545l, 6);
        f1716a.put(C7181c.f22543j, 6);
        f1716a.put("do", 6);
        f1716a.put(C7181c.f22525L, Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        f1716a.put("bin", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        f1716a.put(C7181c.f22527N, Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
    }

    /* renamed from: a */
    public static int m1729a(Request request) {
        Integer num;
        if (request == null) {
            throw new NullPointerException("url is null!");
        }
        if (request.getHeaders().containsKey(HttpConstant.X_PV)) {
            return 1;
        }
        String strTrySolveFileExtFromUrlPath = HttpHelper.trySolveFileExtFromUrlPath(request.getHttpUrl().path());
        if (strTrySolveFileExtFromUrlPath == null || (num = f1716a.get(strTrySolveFileExtFromUrlPath)) == null) {
            return 6;
        }
        return num.intValue();
    }
}
