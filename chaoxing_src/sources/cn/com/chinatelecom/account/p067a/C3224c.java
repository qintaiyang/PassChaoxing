package cn.com.chinatelecom.account.p067a;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.p068a.C3228c;
import cn.com.chinatelecom.account.api.p070c.C3237a;
import cn.com.chinatelecom.account.api.p071d.C3248c;
import cn.com.chinatelecom.account.api.p071d.C3252g;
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
public class C3224c extends C3237a {

    /* renamed from: b */
    private static final String f4017b = "c";

    /* renamed from: b */
    private static int m5664b(Context context) {
        try {
            return C3248c.m5783b(context, "key_c_l_l_v", 0);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized Queue<String> m5669c(Context context, List<String> list, int i11) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        try {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            String strM5652a = C3223b.m5652a(context);
            if (!TextUtils.isEmpty(strM5652a)) {
                try {
                    JSONArray jSONArray = new JSONArray(new String(Helper.dneulret(C3228c.m5687a(strM5652a))));
                    int length = jSONArray.length();
                    for (int i12 = 0; i12 < length && i12 <= 10; i12++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i12);
                        if (jSONObject != null) {
                            concurrentLinkedQueue.add(jSONObject.toString());
                        }
                    }
                    C3223b.m5653a(context, "");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (i11 == -1) {
                for (String str : list) {
                    try {
                        if (new JSONObject(str).getInt("rt") != 0) {
                            concurrentLinkedQueue.add(str);
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
            } else if (i11 == 0) {
                concurrentLinkedQueue.addAll(list);
            }
            while (concurrentLinkedQueue.size() > 10) {
                concurrentLinkedQueue.poll();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return concurrentLinkedQueue;
    }

    /* renamed from: b */
    private static String m5665b(Context context, String str) {
        return C3222a.m5651a(context, C3252g.m5837c(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m5670c(Context context) throws Throwable {
        C3223b.m5653a(context, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m5666b(Context context, Queue<String> queue) throws UnsupportedEncodingException {
        JSONArray jSONArray = new JSONArray();
        String string = jSONArray.toString();
        if (!queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(new JSONObject(it.next()));
                } catch (Exception e11) {
                    e11.printStackTrace();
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
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return m5665b(context, string);
    }

    /* renamed from: a */
    private static void m5660a(Context context, int i11) {
        try {
            C3248c.m5780a(context, "key_c_l_l_v", i11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    private static void m5667b(final Context context, final List<String> list, final int i11) {
        C3237a.m5727a(new Runnable() { // from class: cn.com.chinatelecom.account.a.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x0003, B:5:0x0013, B:7:0x001b, B:9:0x0021, B:10:0x0026, B:17:0x0035, B:20:0x003c, B:21:0x0045), top: B:30:0x0003 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Queue queueM5669c = C3224c.m5669c(context, list, i11);
                    if (!queueM5669c.isEmpty()) {
                        String strM5666b = C3224c.m5666b(context, (Queue<String>) queueM5669c);
                        JSONObject jSONObject = null;
                        int i12 = -1;
                        try {
                            if (!TextUtils.isEmpty(strM5666b)) {
                                JSONObject jSONObject2 = new JSONObject(strM5666b);
                                try {
                                    i12 = jSONObject2.getInt("code");
                                    jSONObject = jSONObject2;
                                } catch (Exception e11) {
                                    e = e11;
                                    jSONObject = jSONObject2;
                                    e.printStackTrace();
                                    if (jSONObject == null) {
                                        C3224c.m5668b(context, (Queue<String>) queueM5669c, i11);
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                        }
                        if (jSONObject == null && i12 == 0) {
                            C3224c.m5670c(context);
                            queueM5669c.clear();
                        } else {
                            C3224c.m5668b(context, (Queue<String>) queueM5669c, i11);
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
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
    public static void m5661a(Context context, String str) {
        int i11;
        str.getClass();
        i11 = 0;
        switch (str) {
            case "OFF":
                i11 = -2;
                break;
            case "ERROR":
                i11 = -1;
                break;
        }
        m5660a(context, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m5668b(Context context, Queue<String> queue, int i11) throws Throwable {
        String strEneulret;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (queue != null && !queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                try {
                    jSONObject = new JSONObject(it.next());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (i11 != -1 || jSONObject.getInt("rt") != 0) {
                    jSONArray.put(jSONObject);
                    i12++;
                    if (i12 > 10) {
                        break;
                    }
                }
            }
        }
        if (jSONArray.length() > 0) {
            try {
                strEneulret = Helper.eneulret(jSONArray.toString());
            } catch (Exception e12) {
                e12.printStackTrace();
                strEneulret = null;
            }
        } else {
            strEneulret = "";
        }
        if (TextUtils.isEmpty(strEneulret)) {
            return;
        }
        C3223b.m5653a(context, strEneulret);
    }

    /* renamed from: a */
    public static void m5662a(Context context, List<String> list) {
        int iM5664b = m5664b(context);
        if (iM5664b == -2) {
            return;
        }
        m5667b(context, list, iM5664b);
    }
}
