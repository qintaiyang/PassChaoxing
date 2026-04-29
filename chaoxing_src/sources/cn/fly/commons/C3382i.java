package cn.fly.commons;

import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.AbstractRunnableC3524i;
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
public class C3382i {

    /* renamed from: a */
    private static final String f5065a = C3388o.m6899a("004 dldcec*g");

    /* renamed from: b */
    private static C3382i f5066b;

    /* renamed from: c */
    private NetCommunicator f5067c;

    /* renamed from: f */
    private String f5070f;

    /* renamed from: d */
    private SimpleDateFormat f5068d = new SimpleDateFormat(C3388o.m6899a("0252ecececechkhchchkdcdciffkfk)k0dfdf)kLfifidlelelelifgd"));

    /* renamed from: e */
    private HashMap<String, Object> f5069e = new HashMap<>();

    /* renamed from: g */
    private int f5071g = -1;

    /* renamed from: h */
    private Runnable f5072h = new AbstractRunnableC3524i() { // from class: cn.fly.commons.i.1
        @Override // cn.fly.tools.utils.AbstractRunnableC3524i
        /* renamed from: a */
        public void mo6162a() {
            if (C3327c.m6562d()) {
                C3382i.this.m6841c();
            }
        }
    };

    /* renamed from: b */
    private synchronized int m6839b() {
        return this.f5071g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m6841c() {
        boolean zM6838a;
        File[] fileArrListFiles;
        if (this.f5069e.size() > 0) {
            zM6838a = m6838a(this.f5069e);
            if (!zM6838a) {
                m6842c(this.f5069e);
            }
            this.f5069e.clear();
        } else {
            zM6838a = true;
        }
        if (zM6838a) {
            File fileM6844e = m6844e();
            if (!fileM6844e.exists() || !fileM6844e.isDirectory() || (fileArrListFiles = fileM6844e.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (m6838a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m6840b(HashMap<String, Object> map) throws Throwable {
        if (map != null && !map.isEmpty()) {
            HashMap<String, Object> mapM6911e = C3390q.m6911e();
            mapM6911e.put(C3388o.m6899a("006f?djdjdkdjfi"), map);
            m6843d();
            HashMap map2 = (HashMap) this.f5067c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM6911e, C3383j.m6847a().m6855a("dtc") + "/v2/drl", true);
            if (map2 != null && !map2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private void m6843d() {
        if (this.f5067c == null) {
            this.f5067c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* renamed from: e */
    private File m6844e() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f5065a);
    }

    private C3382i() {
        this.f5070f = null;
        this.f5070f = UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static synchronized C3382i m6832a() {
        try {
            if (f5066b == null) {
                f5066b = new C3382i();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5066b;
    }

    /* renamed from: a */
    public synchronized void m6845a(int i11) {
        this.f5071g = i11;
    }

    /* renamed from: a */
    public synchronized void m6846a(int i11, Throwable th2) {
        try {
            try {
                m6834a(i11, m6839b(), th2, null, "-99");
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private synchronized void m6834a(int i11, int i12, Throwable th2, String str, String str2) {
        try {
            if (th2 == null) {
                FlyLog.getInstance().m7919d(str, new Object[0]);
            } else {
                FlyLog.getInstance().m7920d(th2);
            }
            if (C3379f.m6812a()) {
                return;
            }
            final Message message = new Message();
            message.what = 1;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (th2 == null) {
                th2 = str;
            }
            message.obj = new Object[]{lValueOf, th2, Integer.valueOf(i11), Integer.valueOf(i12), str2};
            C3320ac.f4788b.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.i.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() {
                    C3382i.this.m6835a(message);
                }
            });
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: c */
    private void m6842c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileM6844e = m6844e();
            if (!fileM6844e.exists() || !fileM6844e.isDirectory()) {
                fileM6844e.delete();
                fileM6844e.mkdirs();
            }
            StringBuilder sb2 = new StringBuilder();
            String str = f5065a;
            sb2.append(str);
            sb2.append("_");
            int i11 = 0;
            sb2.append(0);
            File file = new File(fileM6844e, sb2.toString());
            if (file.exists() && (fileArrListFiles = fileM6844e.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileM6844e, str + "_0");
                while (file.exists()) {
                    i11++;
                    file = new File(fileM6844e, f5065a + "_" + i11);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6835a(Message message) {
        String strValueOf;
        if (this.f5069e.size() > 10) {
            m6842c(this.f5069e);
            this.f5069e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.f5069e.put(C3388o.m6899a("002Qfidc"), this.f5070f);
        ArrayList arrayList = (ArrayList) this.f5069e.get(C3388o.m6899a("004g>difi2i"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(C3388o.m6899a("002ci"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = m6833a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(C3388o.m6899a("002Tdfej"), "[" + this.f5068d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(C3388o.m6899a("002fi"), objArr[2]);
        map.put(C3388o.m6899a("002j<dk"), objArr[3]);
        arrayList.add(map);
        this.f5069e.put(C3388o.m6899a("004gIdifiXi"), arrayList);
        if (C3379f.m6812a()) {
            return;
        }
        C3320ac.f4788b.execute(this.f5072h);
    }

    /* renamed from: a */
    private boolean m6838a(HashMap<String, Object> map) {
        try {
            return m6840b(map);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            try {
                return m6840b(map);
            } catch (Throwable th3) {
                FlyLog.getInstance().m7920d(th3);
                return false;
            }
        }
    }

    /* renamed from: a */
    private String m6833a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        Throwable cause = th2;
        while (true) {
            StringWriter stringWriter = null;
            if (cause != null) {
                try {
                    if (cause instanceof UnknownHostException) {
                        C3391r.m6924a(null);
                        return "";
                    }
                    cause = cause.getCause();
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                StringWriter stringWriter2 = new StringWriter();
                try {
                    PrintWriter printWriter = new PrintWriter(stringWriter2);
                    th2.printStackTrace(printWriter);
                    printWriter.flush();
                    String string = stringWriter2.toString();
                    C3391r.m6924a(stringWriter2);
                    return string;
                } catch (Throwable th4) {
                    th = th4;
                    stringWriter = stringWriter2;
                }
            }
            th = th3;
            try {
                if (th instanceof OutOfMemoryError) {
                    String strM6899a = C3388o.m6899a("023)ejLfi(elEidc-ehfcdjBdcf[elNi=djdiCe(ejifdkdkdf");
                    C3391r.m6924a(stringWriter);
                    return strM6899a;
                }
                String message = th.getMessage();
                C3391r.m6924a(stringWriter);
                return message;
            } catch (Throwable th5) {
                C3391r.m6924a(stringWriter);
                throw th5;
            }
        }
    }
}
