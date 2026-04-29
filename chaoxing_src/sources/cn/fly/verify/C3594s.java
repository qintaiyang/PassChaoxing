package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.util.C3612a;
import cn.fly.verify.util.C3617f;
import cn.fly.verify.util.C3623l;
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
public class C3594s {

    /* renamed from: a */
    private static Boolean f6706a;

    /* renamed from: b */
    private static byte[] f6707b;

    /* renamed from: c */
    private static ArrayList<HashMap<String, Object>> f6708c;

    /* renamed from: d */
    private static ExecutorService f6709d = Executors.newSingleThreadExecutor();

    /* renamed from: e */
    private static String f6710e;

    /* renamed from: f */
    private static ArrayList<HashMap<String, Object>> m8951f() {
        try {
            String strM8836j = C3579e.m8836j();
            if (!TextUtils.isEmpty(strM8836j)) {
                String[] strArrSplit = strM8836j.split("&&");
                if (strArrSplit.length == 2) {
                    String str = strArrSplit[0];
                    return (ArrayList) HashonHelper.fromJson(C3617f.m9056b(C3612a.m9020a(str), strArrSplit[1]).trim(), ArrayList.class);
                }
                C3579e.m8825b((String) null);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static HashMap<String, Object> m8947b(C3595t c3595t, boolean z11) {
        c3595t.m8959a(z11);
        return C3592q.m8936a(c3595t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static boolean m8952g() throws IOException {
        Boolean bool;
        if (f6706a == null) {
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
            f6706a = bool;
        }
        return f6706a.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m8953h() {
        if (f6708c == null) {
            ArrayList<HashMap<String, Object>> arrayListM8951f = m8951f();
            f6708c = arrayListM8951f;
            if (arrayListM8951f == null) {
                f6708c = new ArrayList<>();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static byte[] m8954i() {
        if (f6707b == null) {
            try {
                f6707b = C3617f.m9054a();
            } catch (Throwable th2) {
                C3634v.m9148a(th2);
            }
        }
        return f6707b;
    }

    /* renamed from: a */
    public static void m8944a(final C3595t c3595t) {
        f6709d.execute(new Runnable() { // from class: cn.fly.verify.s.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    if (c3595t.m8973d().equals("start")) {
                        C3623l.m9077a(true);
                        C3623l.m9087b(true);
                        C3623l.m9091c(true);
                    }
                    C3594s.m8953h();
                    C3594s.f6708c.add(C3594s.m8947b(c3595t, C3594s.m8952g()));
                    String strFromObject = HashonHelper.fromObject(C3594s.f6708c);
                    if (!TextUtils.isEmpty(strFromObject)) {
                        String[] strArrM9055a = C3617f.m9055a(C3594s.m8954i(), strFromObject);
                        C3579e.m8825b(strArrM9055a[0] + "&&" + strArrM9055a[1]);
                    }
                } catch (Throwable th2) {
                    C3634v.m9148a(th2);
                    C3579e.m8825b((String) null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    public static void m8945a(C3596u c3596u) {
        f6709d.execute(new Runnable() { // from class: cn.fly.verify.s.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C3594s.m8953h();
                } catch (Throwable th2) {
                    C3634v.m9148a(th2);
                }
                if (C3594s.f6708c.isEmpty()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put("list", C3594s.f6708c);
                if (TextUtils.isEmpty(C3594s.f6710e)) {
                    String unused = C3594s.f6710e = C3593r.m8937a(4, null);
                }
                C3590o.m8930a().m8932a(map, C3594s.f6710e);
                ArrayList unused2 = C3594s.f6708c = null;
                C3579e.m8825b((String) null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
