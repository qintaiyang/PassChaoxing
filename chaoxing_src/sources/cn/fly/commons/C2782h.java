package cn.fly.commons;

import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* renamed from: cn.fly.commons.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2782h {

    /* renamed from: a */
    private static final String f3105a = C2788n.m3334a("004!bjbadg@e");

    /* renamed from: b */
    private static C2782h f3106b;

    /* renamed from: c */
    private NetCommunicator f3107c;

    /* renamed from: f */
    private String f3110f;

    /* renamed from: d */
    private SimpleDateFormat f3108d = new SimpleDateFormat(C2788n.m3334a("025-cacacacafifafafibabagddidiVi-bdbd0i]dgdgbjcjcjcjgdeb"));

    /* renamed from: e */
    private HashMap<String, Object> f3109e = new HashMap<>();

    /* renamed from: g */
    private String f3111g = C2788n.m3334a("008Pdgddbhbf'cb%bdUd");

    /* renamed from: h */
    private Runnable f3112h = new cn.fly.tools.utils.i() { // from class: cn.fly.commons.h.1
        /* renamed from: a */
        public void m3265a() {
            if (C2728c.m2983d()) {
                C2782h.this.m3258b();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3258b() {
        boolean zM3257a;
        File[] fileArrListFiles;
        if (this.f3109e.size() > 0) {
            zM3257a = m3257a(this.f3109e);
            if (!zM3257a) {
                m3261c(this.f3109e);
            }
            this.f3109e.clear();
        } else {
            zM3257a = true;
        }
        if (zM3257a) {
            File fileM3262d = m3262d();
            if (!fileM3262d.exists() || !fileM3262d.isDirectory() || (fileArrListFiles = fileM3262d.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (m3257a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: c */
    private void m3260c() {
        if (this.f3107c == null) {
            this.f3107c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* renamed from: d */
    private File m3262d() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f3105a);
    }

    private C2782h() {
        this.f3110f = null;
        this.f3110f = UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static synchronized C2782h m3251a() {
        try {
            if (f3106b == null) {
                f3106b = new C2782h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3106b;
    }

    /* renamed from: c */
    private void m3261c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileM3262d = m3262d();
            if (!fileM3262d.exists() || !fileM3262d.isDirectory()) {
                fileM3262d.delete();
                fileM3262d.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            String str = f3105a;
            sb.append(str);
            sb.append("_");
            int i2 = 0;
            sb.append(0);
            File file = new File(fileM3262d, sb.toString());
            if (file.exists() && (fileArrListFiles = fileM3262d.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileM3262d, str + "_0");
                while (file.exists()) {
                    i2++;
                    file = new File(fileM3262d, f3105a + "_" + i2);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* renamed from: a */
    public synchronized void m3264a(int i2, int i3, Throwable th, String str) {
        m3253a(i2, i3, th, null, str);
    }

    /* renamed from: a */
    public synchronized void m3263a(int i2, int i3, String str, String str2) {
        m3253a(i2, i3, null, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private synchronized void m3253a(int i2, int i3, Throwable th, String str, String str2) {
        try {
            if (th == null) {
                FlyLog.getInstance().d(str, new Object[0]);
            } else {
                FlyLog.getInstance().d(th);
            }
            if (C2780f.m3242a()) {
                return;
            }
            final Message message = new Message();
            message.what = 1;
            message.arg1 = 1;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (th == null) {
                th = str;
            }
            message.obj = new Object[]{lValueOf, th, Integer.valueOf(i2), Integer.valueOf(i3), str2};
            C2721ac.f2839b.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.h.2
                /* renamed from: a */
                public void m3266a() {
                    C2782h.this.m3254a(message);
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private boolean m3259b(HashMap<String, Object> map) throws Throwable {
        if (map != null && !map.isEmpty()) {
            HashMap<String, Object> mapM3348e = C2791q.m3348e();
            mapM3348e.put(C2788n.m3334a("006d9bhbhbibhdg"), map);
            m3260c();
            HashMap map2 = (HashMap) this.f3107c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM3348e, C2784j.m3284a().m3292a("dtc") + "/v2/sdrl", true);
            if (map2 != null && !map2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3254a(Message message) {
        String strValueOf;
        if (this.f3109e.size() > 10) {
            m3261c(this.f3109e);
            this.f3109e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.f3109e.put(C2788n.m3334a("0029dgba"), this.f3110f);
        ArrayList arrayList = (ArrayList) this.f3109e.get(C2788n.m3334a("004e_bgdgHg"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(C2788n.m3334a("002ag"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = m3252a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(C2788n.m3334a("002Vbdch"), "[" + this.f3108d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(C2788n.m3334a("002dg"), objArr[2]);
        map.put(C2788n.m3334a("002h5bi"), objArr[3]);
        map.put(this.f3111g, objArr[4]);
        arrayList.add(map);
        this.f3109e.put(C2788n.m3334a("004e3bgdgHg"), arrayList);
        if (C2780f.m3242a()) {
            return;
        }
        C2721ac.f2839b.execute(this.f3112h);
    }

    /* renamed from: a */
    private boolean m3257a(HashMap<String, Object> map) {
        try {
            return m3259b(map);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            try {
                return m3259b(map);
            } catch (Throwable th2) {
                FlyLog.getInstance().d(th2);
                return false;
            }
        }
    }

    /* renamed from: a */
    private String m3252a(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        while (true) {
            StringWriter stringWriter = null;
            if (cause != null) {
                try {
                    if (cause instanceof UnknownHostException) {
                        C2792r.m3361a(null);
                        return "";
                    }
                    cause = cause.getCause();
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                StringWriter stringWriter2 = new StringWriter();
                try {
                    PrintWriter printWriter = new PrintWriter(stringWriter2);
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    String string = stringWriter2.toString();
                    C2792r.m3361a(stringWriter2);
                    return string;
                } catch (Throwable th3) {
                    th = th3;
                    stringWriter = stringWriter2;
                }
            }
            th = th2;
            try {
                if (th instanceof OutOfMemoryError) {
                    String strM3334a = C2788n.m3334a("023FchNdg8cj>gbaPcfdabhDbad9cj;g+bhbg[cGchgdbibibd");
                    C2792r.m3361a(stringWriter);
                    return strM3334a;
                }
                String message = th.getMessage();
                C2792r.m3361a(stringWriter);
                return message;
            } catch (Throwable th4) {
                C2792r.m3361a(stringWriter);
                throw th4;
            }
        }
    }
}
