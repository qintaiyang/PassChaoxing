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

/* renamed from: cn.fly.commons.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2865h {

    /* renamed from: a */
    private static final String f3347a = C2871n.m3606a("004!bjbadg@e");

    /* renamed from: b */
    private static C2865h f3348b;

    /* renamed from: c */
    private NetCommunicator f3349c;

    /* renamed from: f */
    private String f3352f;

    /* renamed from: d */
    private SimpleDateFormat f3350d = new SimpleDateFormat(C2871n.m3606a("025-cacacacafifafafibabagddidiVi-bdbd0i]dgdgbjcjcjcjgdeb"));

    /* renamed from: e */
    private HashMap<String, Object> f3351e = new HashMap<>();

    /* renamed from: g */
    private String f3353g = C2871n.m3606a("008Pdgddbhbf'cb%bdUd");

    /* renamed from: h */
    private Runnable f3354h = new AbstractRunnableC3008i() { // from class: cn.fly.commons.h.1
        @Override // cn.fly.tools.utils.AbstractRunnableC3008i
        /* renamed from: a */
        public void mo2871a() {
            if (C2811c.m3271d()) {
                C2865h.this.m3534b();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3534b() {
        boolean zM3533a;
        File[] fileArrListFiles;
        if (this.f3351e.size() > 0) {
            zM3533a = m3533a(this.f3351e);
            if (!zM3533a) {
                m3537c(this.f3351e);
            }
            this.f3351e.clear();
        } else {
            zM3533a = true;
        }
        if (zM3533a) {
            File fileM3538d = m3538d();
            if (!fileM3538d.exists() || !fileM3538d.isDirectory() || (fileArrListFiles = fileM3538d.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (m3533a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: c */
    private void m3536c() {
        if (this.f3349c == null) {
            this.f3349c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* renamed from: d */
    private File m3538d() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f3347a);
    }

    private C2865h() {
        this.f3352f = null;
        this.f3352f = UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static synchronized C2865h m3527a() {
        try {
            if (f3348b == null) {
                f3348b = new C2865h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3348b;
    }

    /* renamed from: c */
    private void m3537c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileM3538d = m3538d();
            if (!fileM3538d.exists() || !fileM3538d.isDirectory()) {
                fileM3538d.delete();
                fileM3538d.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            String str = f3347a;
            sb.append(str);
            sb.append("_");
            int i9 = 0;
            sb.append(0);
            File file = new File(fileM3538d, sb.toString());
            if (file.exists() && (fileArrListFiles = fileM3538d.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileM3538d, str + "_0");
                while (file.exists()) {
                    i9++;
                    file = new File(fileM3538d, f3347a + "_" + i9);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: a */
    public synchronized void m3540a(int i9, int i10, Throwable th, String str) {
        m3529a(i9, i10, th, null, str);
    }

    /* renamed from: a */
    public synchronized void m3539a(int i9, int i10, String str, String str2) {
        m3529a(i9, i10, null, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private synchronized void m3529a(int i9, int i10, Throwable th, String str, String str2) {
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
            message.arg1 = 1;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (th == null) {
                th = str;
            }
            message.obj = new Object[]{lValueOf, th, Integer.valueOf(i9), Integer.valueOf(i10), str2};
            C2804ac.f3081b.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.h.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() {
                    C2865h.this.m3530a(message);
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private boolean m3535b(HashMap<String, Object> map) throws Throwable {
        if (map != null && !map.isEmpty()) {
            HashMap<String, Object> mapM3620e = C2874q.m3620e();
            mapM3620e.put(C2871n.m3606a("006d9bhbhbibhdg"), map);
            m3536c();
            HashMap map2 = (HashMap) this.f3349c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM3620e, C2867j.m3556a().m3564a("dtc") + "/v2/sdrl", true);
            if (map2 != null && !map2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3530a(Message message) {
        String strValueOf;
        if (this.f3351e.size() > 10) {
            m3537c(this.f3351e);
            this.f3351e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.f3351e.put(C2871n.m3606a("0029dgba"), this.f3352f);
        ArrayList arrayList = (ArrayList) this.f3351e.get(C2871n.m3606a("004e_bgdgHg"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(C2871n.m3606a("002ag"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = m3528a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(C2871n.m3606a("002Vbdch"), "[" + this.f3350d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(C2871n.m3606a("002dg"), objArr[2]);
        map.put(C2871n.m3606a("002h5bi"), objArr[3]);
        map.put(this.f3353g, objArr[4]);
        arrayList.add(map);
        this.f3351e.put(C2871n.m3606a("004e3bgdgHg"), arrayList);
        if (C2863f.m3521a()) {
            return;
        }
        C2804ac.f3081b.execute(this.f3354h);
    }

    /* renamed from: a */
    private boolean m3533a(HashMap<String, Object> map) {
        try {
            return m3535b(map);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            try {
                return m3535b(map);
            } catch (Throwable th2) {
                FlyLog.getInstance().m4629d(th2);
                return false;
            }
        }
    }

    /* renamed from: a */
    private String m3528a(Throwable th) {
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
                    String strM3606a = C2871n.m3606a("023FchNdg8cj>gbaPcfdabhDbad9cj;g+bhbg[cGchgdbibibd");
                    C2875r.m3633a(stringWriter);
                    return strM3606a;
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
