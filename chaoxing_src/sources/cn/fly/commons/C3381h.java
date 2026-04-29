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

/* renamed from: cn.fly.commons.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3381h {

    /* renamed from: a */
    private static final String f5054a = C3387n.m6897a("004!bjbadg@e");

    /* renamed from: b */
    private static C3381h f5055b;

    /* renamed from: c */
    private NetCommunicator f5056c;

    /* renamed from: f */
    private String f5059f;

    /* renamed from: d */
    private SimpleDateFormat f5057d = new SimpleDateFormat(C3387n.m6897a("025-cacacacafifafafibabagddidiVi-bdbd0i]dgdgbjcjcjcjgdeb"));

    /* renamed from: e */
    private HashMap<String, Object> f5058e = new HashMap<>();

    /* renamed from: g */
    private String f5060g = C3387n.m6897a("008Pdgddbhbf'cb%bdUd");

    /* renamed from: h */
    private Runnable f5061h = new AbstractRunnableC3524i() { // from class: cn.fly.commons.h.1
        @Override // cn.fly.tools.utils.AbstractRunnableC3524i
        /* renamed from: a */
        public void mo6162a() {
            if (C3327c.m6562d()) {
                C3381h.this.m6825b();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6825b() {
        boolean zM6824a;
        File[] fileArrListFiles;
        if (this.f5058e.size() > 0) {
            zM6824a = m6824a(this.f5058e);
            if (!zM6824a) {
                m6828c(this.f5058e);
            }
            this.f5058e.clear();
        } else {
            zM6824a = true;
        }
        if (zM6824a) {
            File fileM6829d = m6829d();
            if (!fileM6829d.exists() || !fileM6829d.isDirectory() || (fileArrListFiles = fileM6829d.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (m6824a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: c */
    private void m6827c() {
        if (this.f5056c == null) {
            this.f5056c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* renamed from: d */
    private File m6829d() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f5054a);
    }

    private C3381h() {
        this.f5059f = null;
        this.f5059f = UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static synchronized C3381h m6818a() {
        try {
            if (f5055b == null) {
                f5055b = new C3381h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5055b;
    }

    /* renamed from: c */
    private void m6828c(HashMap<String, Object> map) {
        File[] fileArrListFiles;
        try {
            File fileM6829d = m6829d();
            if (!fileM6829d.exists() || !fileM6829d.isDirectory()) {
                fileM6829d.delete();
                fileM6829d.mkdirs();
            }
            StringBuilder sb2 = new StringBuilder();
            String str = f5054a;
            sb2.append(str);
            sb2.append("_");
            int i11 = 0;
            sb2.append(0);
            File file = new File(fileM6829d, sb2.toString());
            if (file.exists() && (fileArrListFiles = fileM6829d.listFiles()) != null && fileArrListFiles.length > 0) {
                file = new File(fileM6829d, str + "_0");
                while (file.exists()) {
                    i11++;
                    file = new File(fileM6829d, f5054a + "_" + i11);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), map);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: a */
    public synchronized void m6831a(int i11, int i12, Throwable th2, String str) {
        m6820a(i11, i12, th2, null, str);
    }

    /* renamed from: a */
    public synchronized void m6830a(int i11, int i12, String str, String str2) {
        m6820a(i11, i12, null, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private synchronized void m6820a(int i11, int i12, Throwable th2, String str, String str2) {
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
            message.arg1 = 1;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (th2 == null) {
                th2 = str;
            }
            message.obj = new Object[]{lValueOf, th2, Integer.valueOf(i11), Integer.valueOf(i12), str2};
            C3320ac.f4788b.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.h.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() {
                    C3381h.this.m6821a(message);
                }
            });
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: b */
    private boolean m6826b(HashMap<String, Object> map) throws Throwable {
        if (map != null && !map.isEmpty()) {
            HashMap<String, Object> mapM6911e = C3390q.m6911e();
            mapM6911e.put(C3387n.m6897a("006d9bhbhbibhdg"), map);
            m6827c();
            HashMap map2 = (HashMap) this.f5056c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM6911e, C3383j.m6847a().m6855a("dtc") + "/v2/sdrl", true);
            if (map2 != null && !map2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6821a(Message message) {
        String strValueOf;
        if (this.f5058e.size() > 10) {
            m6828c(this.f5058e);
            this.f5058e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.f5058e.put(C3387n.m6897a("0029dgba"), this.f5059f);
        ArrayList arrayList = (ArrayList) this.f5058e.get(C3387n.m6897a("004e_bgdgHg"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put(C3387n.m6897a("002ag"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            strValueOf = m6819a((Throwable) obj);
        } else {
            strValueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            strValueOf = strValueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        map.put(C3387n.m6897a("002Vbdch"), "[" + this.f5057d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + strValueOf);
        map.put(C3387n.m6897a("002dg"), objArr[2]);
        map.put(C3387n.m6897a("002h5bi"), objArr[3]);
        map.put(this.f5060g, objArr[4]);
        arrayList.add(map);
        this.f5058e.put(C3387n.m6897a("004e3bgdgHg"), arrayList);
        if (C3379f.m6812a()) {
            return;
        }
        C3320ac.f4788b.execute(this.f5061h);
    }

    /* renamed from: a */
    private boolean m6824a(HashMap<String, Object> map) {
        try {
            return m6826b(map);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            try {
                return m6826b(map);
            } catch (Throwable th3) {
                FlyLog.getInstance().m7920d(th3);
                return false;
            }
        }
    }

    /* renamed from: a */
    private String m6819a(Throwable th2) {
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
                    String strM6897a = C3387n.m6897a("023FchNdg8cj>gbaPcfdabhDbad9cj;g+bhbg[cGchgdbibibd");
                    C3391r.m6924a(stringWriter);
                    return strM6897a;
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
