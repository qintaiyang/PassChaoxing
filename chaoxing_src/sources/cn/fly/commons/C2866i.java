package cn.fly.commons;

import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.AbstractRunnableC3008i;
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
public class C2866i {

    /* renamed from: a */
    private static final String f3358a = C2872o.m3608a("004 dldcec*g");

    /* renamed from: b */
    private static C2866i f3359b;

    /* renamed from: c */
    private NetCommunicator f3360c;

    /* renamed from: f */
    private String f3363f;

    /* renamed from: d */
    private SimpleDateFormat f3361d = new SimpleDateFormat(C2872o.m3608a("0252ecececechkhchchkdcdciffkfk)k0dfdf)kLfifidlelelelifgd"));

    /* renamed from: e */
    private HashMap<String, Object> f3362e = new HashMap<>();

    /* renamed from: g */
    private int f3364g = -1;

    /* renamed from: h */
    private Runnable f3365h = new AbstractRunnableC3008i() { // from class: cn.fly.commons.i.1
        @Override // cn.fly.tools.utils.AbstractRunnableC3008i
        /* renamed from: a */
        public void mo2871a() {
            if (C2811c.m3271d()) {
                C2866i.this.m3550c();
            }
        }
    };

    /* renamed from: b */
    private synchronized int m3548b() {
        return this.f3364g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3550c() {
        boolean zM3547a;
        File[] fileArrListFiles;
        if (this.f3362e.size() > 0) {
            zM3547a = m3547a(this.f3362e);
            if (!zM3547a) {
                m3551c(this.f3362e);
            }
            this.f3362e.clear();
        } else {
            zM3547a = true;
        }
        if (zM3547a) {
            File fileM3553e = m3553e();
            if (!fileM3553e.exists() || !fileM3553e.isDirectory() || (fileArrListFiles = fileM3553e.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (m3547a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m3549b(HashMap<String, Object> map) throws Throwable {
        if (map != null && !map.isEmpty()) {
            HashMap<String, Object> mapM3620e = C2874q.m3620e();
            mapM3620e.put(C2872o.m3608a("006f?djdjdkdjfi"), map);
            m3552d();
            HashMap map2 = (HashMap) this.f3360c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM3620e, C2867j.m3556a().m3564a("dtc") + "/v2/drl", true);
            if (map2 != null && !map2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private void m3552d() {
        if (this.f3360c == null) {
            this.f3360c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* renamed from: e */
    private File m3553e() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f3358a);
    }

    private C2866i() {
        this.f3363f = null;
        this.f3363f = UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static synchronized C2866i m3541a() {
        try {
            if (f3359b == null) {
                f3359b = new C2866i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3359b;
    }

    /* renamed from: a */
    public synchronized void m3554a(int i9) {
        this.f3364g = i9;
    }

    /* renamed from: a */
    public synchronized void m3555a(int i9, Throwable th) {
        try {
            try {
                m3543a(i9, m3548b(), th, null, "-99");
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
    private synchronized void m3543a(int i9, int i10, Throwable th, String str, String str2) {
        try {
            if (th == null) {
                FlyLog.getInstance().m4628d(str, new Object[0]);
            } else {
                FlyLog.getInstance().m4629d(th);
            }
            if (C2863f.m3521a()) {
                return;
            }
            final Message message = new Message();
            message.what = 1;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (th == null) {
                th = str;
            }
            message.obj = new Object[]{lValueOf, th, Integer.valueOf(i9), Integer.valueOf(i10), str2};
            C2804ac.f3081b.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.i.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() {
                    C2866i.this.m3544a(message);
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    private void m3551c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileM3553e = m3553e();
            if (!fileM3553e.exists() || !fileM3553e.isDirectory()) {
                fileM3553e.delete();
                fileM3553e.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            String str = f3358a;
            sb.append(str);
            sb.append("_");
            int i9 = 0;
            sb.append(0);
            File file = new File(fileM3553e, sb.toString());
            if (file.exists() && (fileArrListFiles = fileM3553e.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileM3553e, str + "_0");
                while (file.exists()) {
                    i9++;
                    file = new File(fileM3553e, f3358a + "_" + i9);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3544a(Message message) {
        String strValueOf;
        if (this.f3362e.size() > 10) {
            m3551c(this.f3362e);
            this.f3362e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.f3362e.put(C2872o.m3608a("002Qfidc"), this.f3363f);
        ArrayList arrayList = (ArrayList) this.f3362e.get(C2872o.m3608a("004g>difi2i"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(C2872o.m3608a("002ci"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = m3542a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(C2872o.m3608a("002Tdfej"), "[" + this.f3361d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(C2872o.m3608a("002fi"), objArr[2]);
        map.put(C2872o.m3608a("002j<dk"), objArr[3]);
        arrayList.add(map);
        this.f3362e.put(C2872o.m3608a("004gIdifiXi"), arrayList);
        if (C2863f.m3521a()) {
            return;
        }
        C2804ac.f3081b.execute(this.f3365h);
    }

    /* renamed from: a */
    private boolean m3547a(HashMap<String, Object> map) {
        try {
            return m3549b(map);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            try {
                return m3549b(map);
            } catch (Throwable th2) {
                FlyLog.getInstance().m4629d(th2);
                return false;
            }
        }
    }

    /* renamed from: a */
    private String m3542a(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        while (true) {
            StringWriter stringWriter = null;
            if (cause != null) {
                try {
                    if (cause instanceof UnknownHostException) {
                        C2875r.m3633a(null);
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
                    C2875r.m3633a(stringWriter2);
                    return string;
                } catch (Throwable th3) {
                    th = th3;
                    stringWriter = stringWriter2;
                }
            }
            th = th2;
            try {
                if (th instanceof OutOfMemoryError) {
                    String strM3608a = C2872o.m3608a("023)ejLfi(elEidc-ehfcdjBdcf[elNi=djdiCe(ejifdkdkdf");
                    C2875r.m3633a(stringWriter);
                    return strM3608a;
                }
                String message = th.getMessage();
                C2875r.m3633a(stringWriter);
                return message;
            } catch (Throwable th4) {
                C2875r.m3633a(stringWriter);
                throw th4;
            }
        }
    }
}
