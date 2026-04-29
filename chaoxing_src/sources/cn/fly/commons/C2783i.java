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

/* renamed from: cn.fly.commons.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2783i {

    /* renamed from: a */
    private static final String f3116a = C2789o.m3336a("004 dldcec*g");

    /* renamed from: b */
    private static C2783i f3117b;

    /* renamed from: c */
    private NetCommunicator f3118c;

    /* renamed from: f */
    private String f3121f;

    /* renamed from: d */
    private SimpleDateFormat f3119d = new SimpleDateFormat(C2789o.m3336a("0252ecececechkhchchkdcdciffkfk)k0dfdf)kLfifidlelelelifgd"));

    /* renamed from: e */
    private HashMap<String, Object> f3120e = new HashMap<>();

    /* renamed from: g */
    private int f3122g = -1;

    /* renamed from: h */
    private Runnable f3123h = new cn.fly.tools.utils.i() { // from class: cn.fly.commons.i.1
        /* renamed from: a */
        public void m3282a() {
            if (C2728c.m2983d()) {
                C2783i.this.m3276c();
            }
        }
    };

    /* renamed from: b */
    private synchronized int m3274b() {
        return this.f3122g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3276c() {
        boolean zM3273a;
        File[] fileArrListFiles;
        if (this.f3120e.size() > 0) {
            zM3273a = m3273a(this.f3120e);
            if (!zM3273a) {
                m3277c(this.f3120e);
            }
            this.f3120e.clear();
        } else {
            zM3273a = true;
        }
        if (zM3273a) {
            File fileM3279e = m3279e();
            if (!fileM3279e.exists() || !fileM3279e.isDirectory() || (fileArrListFiles = fileM3279e.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (m3273a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m3275b(HashMap<String, Object> map) throws Throwable {
        if (map != null && !map.isEmpty()) {
            HashMap<String, Object> mapM3348e = C2791q.m3348e();
            mapM3348e.put(C2789o.m3336a("006f?djdjdkdjfi"), map);
            m3278d();
            HashMap map2 = (HashMap) this.f3118c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM3348e, C2784j.m3284a().m3292a("dtc") + "/v2/drl", true);
            if (map2 != null && !map2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private void m3278d() {
        if (this.f3118c == null) {
            this.f3118c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* renamed from: e */
    private File m3279e() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f3116a);
    }

    private C2783i() {
        this.f3121f = null;
        this.f3121f = UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static synchronized C2783i m3267a() {
        try {
            if (f3117b == null) {
                f3117b = new C2783i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3117b;
    }

    /* renamed from: a */
    public synchronized void m3280a(int i2) {
        this.f3122g = i2;
    }

    /* renamed from: a */
    public synchronized void m3281a(int i2, Throwable th) {
        try {
            try {
                m3269a(i2, m3274b(), th, null, "-99");
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private synchronized void m3269a(int i2, int i3, Throwable th, String str, String str2) {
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
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (th == null) {
                th = str;
            }
            message.obj = new Object[]{lValueOf, th, Integer.valueOf(i2), Integer.valueOf(i3), str2};
            C2721ac.f2839b.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.i.2
                /* renamed from: a */
                public void m3283a() {
                    C2783i.this.m3270a(message);
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    private void m3277c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileM3279e = m3279e();
            if (!fileM3279e.exists() || !fileM3279e.isDirectory()) {
                fileM3279e.delete();
                fileM3279e.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            String str = f3116a;
            sb.append(str);
            sb.append("_");
            int i2 = 0;
            sb.append(0);
            File file = new File(fileM3279e, sb.toString());
            if (file.exists() && (fileArrListFiles = fileM3279e.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileM3279e, str + "_0");
                while (file.exists()) {
                    i2++;
                    file = new File(fileM3279e, f3116a + "_" + i2);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3270a(Message message) {
        String strValueOf;
        if (this.f3120e.size() > 10) {
            m3277c(this.f3120e);
            this.f3120e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.f3120e.put(C2789o.m3336a("002Qfidc"), this.f3121f);
        ArrayList arrayList = (ArrayList) this.f3120e.get(C2789o.m3336a("004g>difi2i"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(C2789o.m3336a("002ci"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = m3268a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(C2789o.m3336a("002Tdfej"), "[" + this.f3119d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(C2789o.m3336a("002fi"), objArr[2]);
        map.put(C2789o.m3336a("002j<dk"), objArr[3]);
        arrayList.add(map);
        this.f3120e.put(C2789o.m3336a("004gIdifiXi"), arrayList);
        if (C2780f.m3242a()) {
            return;
        }
        C2721ac.f2839b.execute(this.f3123h);
    }

    /* renamed from: a */
    private boolean m3273a(HashMap<String, Object> map) {
        try {
            return m3275b(map);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            try {
                return m3275b(map);
            } catch (Throwable th2) {
                FlyLog.getInstance().d(th2);
                return false;
            }
        }
    }

    /* renamed from: a */
    private String m3268a(Throwable th) {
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
                    String strM3336a = C2789o.m3336a("023)ejLfi(elEidc-ehfcdjBdcf[elNi=djdiCe(ejifdkdkdf");
                    C2792r.m3361a(stringWriter);
                    return strM3336a;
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
