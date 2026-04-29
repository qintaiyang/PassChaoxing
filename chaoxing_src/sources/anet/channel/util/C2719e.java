package anet.channel.util;

import anet.channel.request.Request;
import anet.channel.thread.ThreadPoolExecutorFactory;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2719e {

    /* renamed from: a */
    private static Map<String, Integer> f2446a;

    static {
        HashMap map = new HashMap();
        f2446a = map;
        map.put("tpatch", 3);
        f2446a.put("so", 3);
        f2446a.put("json", 3);
        f2446a.put("html", 4);
        f2446a.put("htm", 4);
        f2446a.put("css", 5);
        f2446a.put("js", 5);
        f2446a.put("webp", 6);
        f2446a.put("png", 6);
        f2446a.put("jpg", 6);
        f2446a.put("do", 6);
        f2446a.put("zip", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        f2446a.put("bin", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        f2446a.put("apk", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
    }

    /* renamed from: a */
    public static int m2665a(Request request) {
        Integer num;
        if (request == null) {
            throw new NullPointerException("url is null!");
        }
        if (request.getHeaders().containsKey(HttpConstant.X_PV)) {
            return 1;
        }
        String strTrySolveFileExtFromUrlPath = HttpHelper.trySolveFileExtFromUrlPath(request.getHttpUrl().path());
        if (strTrySolveFileExtFromUrlPath == null || (num = f2446a.get(strTrySolveFileExtFromUrlPath)) == null) {
            return 6;
        }
        return num.intValue();
    }
}
