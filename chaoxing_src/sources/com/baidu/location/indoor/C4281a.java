package com.baidu.location.indoor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Base64;
import com.alipay.sdk.widget.AbstractC3977c;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: com.baidu.location.indoor.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4281a extends AbstractC4278g {

    /* renamed from: a */
    private static HashMap<String, Long> f10180a = new HashMap<>();

    /* renamed from: l */
    private static Object f10181l = new Object();

    /* renamed from: m */
    private static C4281a f10182m = null;

    /* renamed from: d */
    private Context f10185d;

    /* renamed from: f */
    private String f10187f;

    /* renamed from: h */
    private a f10189h;

    /* renamed from: j */
    private Handler f10191j;

    /* renamed from: k */
    private Runnable f10192k;

    /* renamed from: b */
    private String f10183b = "https://loc.map.baidu.com/indoorlocbuildinginfo.php";

    /* renamed from: c */
    private final SimpleDateFormat f10184c = new SimpleDateFormat("yyyyMM");

    /* renamed from: i */
    private String f10190i = null;

    /* renamed from: g */
    private HashSet<String> f10188g = new HashSet<>();

    /* renamed from: e */
    private boolean f10186e = false;

    /* renamed from: com.baidu.location.indoor.a$a */
    public interface a {
        /* renamed from: a */
        void m10641a(boolean z9);
    }

    /* renamed from: d */
    private Date m10632d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        return calendar.getTime();
    }

    /* renamed from: c */
    public void m10640c() {
        this.f10187f = null;
        this.f10188g.clear();
    }

    /* renamed from: c */
    private void m10631c(String str) {
        for (String str2 : str.split(",")) {
            this.f10188g.add(str2.toLowerCase());
        }
    }

    /* renamed from: d */
    private void m10633d(String str) throws NoSuchAlgorithmException, IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f10185d.getCacheDir(), C4280i.m10593a((this.f10187f + this.f10184c.format(new Date())).getBytes(), false)));
            fileWriter.write(new String(Base64.encode(str.getBytes(), 0), "UTF-8"));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    private void m10635f(String str) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f10185d.getCacheDir(), "buildings"), true);
            fileWriter.write(str + "\n");
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: b */
    public void mo9373b() {
        this.f10038dN = this.f10183b;
        this.f10042dR.clear();
        this.f10042dR.put(MapBundleKey.MapObjKey.OBJ_BID, "none");
        this.f10042dR.put("bldg", this.f10187f);
        this.f10042dR.put("mb", Build.MODEL);
        this.f10042dR.put("msdk", "2.0");
        this.f10042dR.put("cuid", C4271b.m10541a().f9973c);
        this.f10042dR.put("anchors", AbstractC3977c.f8021c);
    }

    public C4281a(Context context) {
        this.f10185d = context;
        this.f10042dR = new HashMap();
        this.f10191j = new Handler();
        this.f10192k = new Runnable() { // from class: com.baidu.location.indoor.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C4281a.this.f10190i != null) {
                    C4281a c4281a = C4281a.this;
                    c4281a.f10187f = c4281a.f10190i;
                    ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
                    if (executorServiceM9890c != null) {
                        C4281a c4281a2 = C4281a.this;
                        c4281a2.m10578a(executorServiceM9890c, c4281a2.f10183b);
                    } else {
                        C4281a c4281a3 = C4281a.this;
                        c4281a3.m10582e(c4281a3.f10183b);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    private String m10629a(Date date) throws NoSuchAlgorithmException, IOException {
        File file = new File(this.f10185d.getCacheDir(), C4280i.m10593a((this.f10187f + this.f10184c.format(date)).getBytes(), false));
        if (!file.isFile()) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String str = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str = str + line + "\n";
            }
            bufferedReader.close();
            if (!str.equals("")) {
                return new String(Base64.decode(str.getBytes(), 0));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    private void m10634e() {
        try {
            File file = new File(this.f10185d.getCacheDir(), C4280i.m10593a((this.f10187f + this.f10184c.format(m10632d())).getBytes(), false));
            if (file.isFile()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public boolean m10639b(String str) {
        HashSet<String> hashSet;
        return (this.f10187f == null || (hashSet = this.f10188g) == null || hashSet.isEmpty() || !this.f10188g.contains(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    @Override // com.baidu.location.p110h.AbstractC4278g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9372a(boolean z9) throws NoSuchAlgorithmException, IOException {
        boolean z10;
        String str;
        String strOptString;
        if (!z9 || (str = this.f10040dP) == null) {
            z10 = false;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(str.getBytes(), 0)));
                if (jSONObject.has("anchorinfo") && (strOptString = jSONObject.optString("anchorinfo")) != null && !strOptString.equals("")) {
                    this.f10188g.clear();
                    m10631c(strOptString);
                    m10633d(strOptString);
                    try {
                        m10634e();
                    } catch (Exception unused) {
                    }
                    z10 = true;
                }
            } catch (Exception unused2) {
            }
        }
        if (!z10 && this.f10190i == null) {
            this.f10190i = this.f10187f;
            this.f10191j.postDelayed(this.f10192k, 60000L);
        } else if (z10) {
            this.f10190i = null;
        } else {
            m10635f(this.f10190i);
            this.f10190i = null;
            String strM10629a = m10629a(m10632d());
            if (strM10629a != null) {
                m10631c(strM10629a);
                a aVar = this.f10189h;
                if (aVar != null) {
                    aVar.m10641a(true);
                }
            }
        }
        this.f10186e = false;
        a aVar2 = this.f10189h;
        if (aVar2 != null) {
            aVar2.m10641a(z10);
        }
    }

    /* renamed from: a */
    public boolean m10636a() {
        HashSet<String> hashSet = this.f10188g;
        return (hashSet == null || hashSet.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    public boolean m10637a(String str) {
        String str2 = this.f10187f;
        return (str2 == null || !str2.equalsIgnoreCase(str) || this.f10188g.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    public boolean m10638a(String str, a aVar) {
        if (!this.f10186e) {
            this.f10189h = aVar;
            this.f10186e = true;
            this.f10187f = str;
            try {
                String strM10629a = m10629a(new Date());
                if (strM10629a == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (f10180a.get(str) == null || jCurrentTimeMillis - f10180a.get(str).longValue() > 86400000) {
                        f10180a.put(str, Long.valueOf(jCurrentTimeMillis));
                        ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
                        if (executorServiceM9890c != null) {
                            m10578a(executorServiceM9890c, this.f10183b);
                        } else {
                            m10582e(this.f10183b);
                        }
                    }
                } else {
                    m10631c(strM10629a);
                    a aVar2 = this.f10189h;
                    if (aVar2 != null) {
                        aVar2.m10641a(true);
                    }
                    this.f10186e = false;
                }
            } catch (Exception unused) {
                this.f10186e = false;
            }
        }
        return false;
    }
}
