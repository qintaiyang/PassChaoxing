package cn.com.chinatelecom.account.p019a;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.request.Request;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.p020a.C2632c;
import cn.com.chinatelecom.account.api.p022c.C2641a;
import cn.com.chinatelecom.account.api.p023d.C2652c;
import cn.com.chinatelecom.account.api.p023d.C2656g;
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

/* renamed from: cn.com.chinatelecom.account.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2628c extends C2641a {

    /* renamed from: b */
    private static final String f2074b = "c";

    /* renamed from: b */
    private static int m2068b(Context context) {
        try {
            return C2652c.m2187b(context, "key_c_l_l_v", 0);
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized Queue<String> m2073c(Context context, List<String> list, int i2) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        try {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            String strM2056a = C2627b.m2056a(context);
            if (!TextUtils.isEmpty(strM2056a)) {
                try {
                    JSONArray jSONArray = new JSONArray(new String(Helper.dneulret(C2632c.m2091a(strM2056a))));
                    int length = jSONArray.length();
                    for (int i3 = 0; i3 < length && i3 <= 10; i3++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i3);
                        if (jSONObject != null) {
                            concurrentLinkedQueue.add(jSONObject.toString());
                        }
                    }
                    C2627b.m2057a(context, "");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (i2 == -1) {
                for (String str : list) {
                    try {
                        if (new JSONObject(str).getInt("rt") != 0) {
                            concurrentLinkedQueue.add(str);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            } else if (i2 == 0) {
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
    private static String m2069b(Context context, String str) {
        return C2626a.m2055a(context, C2656g.m2241c(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m2074c(Context context) throws Throwable {
        C2627b.m2057a(context, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m2070b(Context context, Queue<String> queue) throws UnsupportedEncodingException {
        JSONArray jSONArray = new JSONArray();
        String string = jSONArray.toString();
        if (!queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(new JSONObject(it.next()));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (jSONArray.length() <= 0) {
            return "";
        }
        String string2 = jSONArray.toString();
        if (!TextUtils.isEmpty(string2)) {
            try {
                string = URLEncoder.encode(Helper.guulam(context, string2), Request.DEFAULT_CHARSET);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return m2069b(context, string);
    }

    /* renamed from: a */
    private static void m2064a(Context context, int i2) {
        try {
            C2652c.m2184a(context, "key_c_l_l_v", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    private static void m2071b(final Context context, final List<String> list, final int i2) {
        C2641a.m2131a(new Runnable() { // from class: cn.com.chinatelecom.account.a.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x0003, B:5:0x0013, B:7:0x001b, B:9:0x0021, B:10:0x0026, B:17:0x0035, B:20:0x003c, B:21:0x0045), top: B:30:0x0003 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Queue queueM2073c = C2628c.m2073c(context, list, i2);
                    if (!queueM2073c.isEmpty()) {
                        String strM2070b = C2628c.m2070b(context, (Queue<String>) queueM2073c);
                        JSONObject jSONObject = null;
                        int i3 = -1;
                        try {
                            if (!TextUtils.isEmpty(strM2070b)) {
                                JSONObject jSONObject2 = new JSONObject(strM2070b);
                                try {
                                    i3 = jSONObject2.getInt("code");
                                    jSONObject = jSONObject2;
                                } catch (Exception e2) {
                                    e = e2;
                                    jSONObject = jSONObject2;
                                    e.printStackTrace();
                                    if (jSONObject == null) {
                                        C2628c.m2072b(context, (Queue<String>) queueM2073c, i2);
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                        if (jSONObject == null && i3 == 0) {
                            C2628c.m2074c(context);
                            queueM2073c.clear();
                        } else {
                            C2628c.m2072b(context, (Queue<String>) queueM2073c, i2);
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
    public static void m2065a(Context context, String str) {
        int i2;
        str.getClass();
        i2 = 0;
        switch (str) {
            case "OFF":
                i2 = -2;
                break;
            case "ERROR":
                i2 = -1;
                break;
        }
        m2064a(context, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2072b(Context context, Queue<String> queue, int i2) throws Throwable {
        String strEneulret;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (queue != null && !queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                try {
                    jSONObject = new JSONObject(it.next());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (i2 != -1 || jSONObject.getInt("rt") != 0) {
                    jSONArray.put(jSONObject);
                    i3++;
                    if (i3 > 10) {
                        break;
                    }
                }
            }
        }
        if (jSONArray.length() > 0) {
            try {
                strEneulret = Helper.eneulret(jSONArray.toString());
            } catch (Exception e3) {
                e3.printStackTrace();
                strEneulret = null;
            }
        } else {
            strEneulret = "";
        }
        if (TextUtils.isEmpty(strEneulret)) {
            return;
        }
        C2627b.m2057a(context, strEneulret);
    }

    /* renamed from: a */
    public static void m2066a(Context context, List<String> list) {
        int iM2068b = m2068b(context);
        if (iM2068b == -2) {
            return;
        }
        m2071b(context, list, iM2068b);
    }
}
