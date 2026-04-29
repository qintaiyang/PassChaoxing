package cn.com.chinatelecom.account.p034a;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.p035a.C2715c;
import cn.com.chinatelecom.account.api.p037c.C2724a;
import cn.com.chinatelecom.account.api.p038d.C2735c;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;
import xcrash.TombstoneParser;

/* renamed from: cn.com.chinatelecom.account.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2711c extends C2724a {

    /* renamed from: b */
    private static final String f2316b = "c";

    /* renamed from: b */
    private static int m2373b(Context context) {
        try {
            return C2735c.m2492b(context, "key_c_l_l_v", 0);
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized Queue<String> m2378c(Context context, List<String> list, int i9) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        try {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            String strM2361a = C2710b.m2361a(context);
            if (!TextUtils.isEmpty(strM2361a)) {
                try {
                    JSONArray jSONArray = new JSONArray(new String(Helper.dneulret(C2715c.m2396a(strM2361a))));
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length && i10 <= 10; i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        if (jSONObject != null) {
                            concurrentLinkedQueue.add(jSONObject.toString());
                        }
                    }
                    C2710b.m2362a(context, "");
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            if (i9 == -1) {
                for (String str : list) {
                    try {
                        if (new JSONObject(str).getInt("rt") != 0) {
                            concurrentLinkedQueue.add(str);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } else if (i9 == 0) {
                concurrentLinkedQueue.addAll(list);
            }
            while (concurrentLinkedQueue.size() > 10) {
                concurrentLinkedQueue.poll();
            }
        } catch (Throwable th) {
            throw th;
        }
        return concurrentLinkedQueue;
    }

    /* renamed from: b */
    private static String m2374b(Context context, String str) {
        return C2709a.m2360a(context, C2739g.m2546c(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m2379c(Context context) throws Throwable {
        C2710b.m2362a(context, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m2375b(Context context, Queue<String> queue) throws UnsupportedEncodingException {
        JSONArray jSONArray = new JSONArray();
        String string = jSONArray.toString();
        if (!queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(new JSONObject(it.next()));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        if (jSONArray.length() <= 0) {
            return "";
        }
        String string2 = jSONArray.toString();
        if (!TextUtils.isEmpty(string2)) {
            try {
                string = URLEncoder.encode(Helper.guulam(context, string2), "UTF-8");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return m2374b(context, string);
    }

    /* renamed from: a */
    private static void m2369a(Context context, int i9) {
        try {
            C2735c.m2489a(context, "key_c_l_l_v", i9);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: b */
    private static void m2376b(final Context context, final List<String> list, final int i9) {
        C2724a.m2436a(new Runnable() { // from class: cn.com.chinatelecom.account.a.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x0003, B:5:0x0013, B:7:0x001b, B:9:0x0021, B:10:0x0026, B:17:0x0035, B:20:0x003c, B:21:0x0045), top: B:30:0x0003 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Queue queueM2378c = C2711c.m2378c(context, list, i9);
                    if (!queueM2378c.isEmpty()) {
                        String strM2375b = C2711c.m2375b(context, (Queue<String>) queueM2378c);
                        JSONObject jSONObject = null;
                        int i10 = -1;
                        try {
                            if (!TextUtils.isEmpty(strM2375b)) {
                                JSONObject jSONObject2 = new JSONObject(strM2375b);
                                try {
                                    i10 = jSONObject2.getInt(TombstoneParser.f24050v);
                                    jSONObject = jSONObject2;
                                } catch (Exception e10) {
                                    e = e10;
                                    jSONObject = jSONObject2;
                                    e.printStackTrace();
                                    if (jSONObject == null) {
                                        C2711c.m2377b(context, (Queue<String>) queueM2378c, i9);
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                        if (jSONObject == null && i10 == 0) {
                            C2711c.m2379c(context);
                            queueM2378c.clear();
                        } else {
                            C2711c.m2377b(context, (Queue<String>) queueM2378c, i9);
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m2370a(Context context, String str) {
        int i9;
        str.getClass();
        i9 = 0;
        switch (str) {
            case "OFF":
                i9 = -2;
                break;
            case "ERROR":
                i9 = -1;
                break;
        }
        m2369a(context, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2377b(Context context, Queue<String> queue, int i9) throws Throwable {
        String strEneulret;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (queue != null && !queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                try {
                    jSONObject = new JSONObject(it.next());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (i9 != -1 || jSONObject.getInt("rt") != 0) {
                    jSONArray.put(jSONObject);
                    i10++;
                    if (i10 > 10) {
                        break;
                    }
                }
            }
        }
        if (jSONArray.length() > 0) {
            try {
                strEneulret = Helper.eneulret(jSONArray.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
                strEneulret = null;
            }
        } else {
            strEneulret = "";
        }
        if (TextUtils.isEmpty(strEneulret)) {
            return;
        }
        C2710b.m2362a(context, strEneulret);
    }

    /* renamed from: a */
    public static void m2371a(Context context, List<String> list) {
        int iM2373b = m2373b(context);
        if (iM2373b == -2) {
            return;
        }
        m2376b(context, list, iM2373b);
    }
}
