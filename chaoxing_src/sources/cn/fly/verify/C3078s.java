package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.util.C3096a;
import cn.fly.verify.util.C3101f;
import cn.fly.verify.util.C3107l;
import com.arthenica.ffmpegkit.C4023g;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: cn.fly.verify.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3078s {

    /* renamed from: a */
    private static Boolean f4999a;

    /* renamed from: b */
    private static byte[] f5000b;

    /* renamed from: c */
    private static ArrayList<HashMap<String, Object>> f5001c;

    /* renamed from: d */
    private static ExecutorService f5002d = Executors.newSingleThreadExecutor();

    /* renamed from: e */
    private static String f5003e;

    /* renamed from: f */
    private static ArrayList<HashMap<String, Object>> m5660f() {
        try {
            String strM5545j = C3063e.m5545j();
            if (!TextUtils.isEmpty(strM5545j)) {
                String[] strArrSplit = strM5545j.split("&&");
                if (strArrSplit.length == 2) {
                    String str = strArrSplit[0];
                    return (ArrayList) HashonHelper.fromJson(C3101f.m5765b(C3096a.m5729a(str), strArrSplit[1]).trim(), ArrayList.class);
                }
                C3063e.m5534b((String) null);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static HashMap<String, Object> m5656b(C3079t c3079t, boolean z9) {
        c3079t.m5668a(z9);
        return C3076q.m5645a(c3079t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static boolean m5661g() throws IOException {
        Boolean bool;
        if (f4999a == null) {
            File file = new File(FlySDK.getContext().getFilesDir(), ".preverfy_xhs");
            if (file.exists()) {
                bool = Boolean.FALSE;
            } else {
                try {
                    file.createNewFile();
                } catch (IOException unused) {
                }
                bool = Boolean.TRUE;
            }
            f4999a = bool;
        }
        return f4999a.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m5662h() {
        if (f5001c == null) {
            ArrayList<HashMap<String, Object>> arrayListM5660f = m5660f();
            f5001c = arrayListM5660f;
            if (arrayListM5660f == null) {
                f5001c = new ArrayList<>();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static byte[] m5663i() {
        if (f5000b == null) {
            try {
                f5000b = C3101f.m5763a();
            } catch (Throwable th) {
                C3118v.m5857a(th);
            }
        }
        return f5000b;
    }

    /* renamed from: a */
    public static void m5653a(final C3079t c3079t) {
        f5002d.execute(new Runnable() { // from class: cn.fly.verify.s.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (c3079t.m5682d().equals(C4023g.f8162d)) {
                        C3107l.m5786a(true);
                        C3107l.m5796b(true);
                        C3107l.m5800c(true);
                    }
                    C3078s.m5662h();
                    C3078s.f5001c.add(C3078s.m5656b(c3079t, C3078s.m5661g()));
                    String strFromObject = HashonHelper.fromObject(C3078s.f5001c);
                    if (!TextUtils.isEmpty(strFromObject)) {
                        String[] strArrM5764a = C3101f.m5764a(C3078s.m5663i(), strFromObject);
                        C3063e.m5534b(strArrM5764a[0] + "&&" + strArrM5764a[1]);
                    }
                } catch (Throwable th) {
                    C3118v.m5857a(th);
                    C3063e.m5534b((String) null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    public static void m5654a(C3080u c3080u) {
        f5002d.execute(new Runnable() { // from class: cn.fly.verify.s.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C3078s.m5662h();
                } catch (Throwable th) {
                    C3118v.m5857a(th);
                }
                if (C3078s.f5001c.isEmpty()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put("list", C3078s.f5001c);
                if (TextUtils.isEmpty(C3078s.f5003e)) {
                    String unused = C3078s.f5003e = C3077r.m5646a(4, null);
                }
                C3074o.m5639a().m5641a(map, C3078s.f5003e);
                ArrayList unused2 = C3078s.f5001c = null;
                C3063e.m5534b((String) null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
