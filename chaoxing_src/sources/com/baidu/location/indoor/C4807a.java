package com.baidu.location.indoor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Base64;
import com.alipay.sdk.widget.AbstractC4503c;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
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
public class C4807a extends AbstractC4804g {

    /* renamed from: a */
    private static HashMap<String, Long> f11907a = new HashMap<>();

    /* renamed from: l */
    private static Object f11908l = new Object();

    /* renamed from: m */
    private static C4807a f11909m = null;

    /* renamed from: d */
    private Context f11912d;

    /* renamed from: f */
    private String f11914f;

    /* renamed from: h */
    private a f11916h;

    /* renamed from: j */
    private Handler f11918j;

    /* renamed from: k */
    private Runnable f11919k;

    /* renamed from: b */
    private String f11910b = "https://loc.map.baidu.com/indoorlocbuildinginfo.php";

    /* renamed from: c */
    private final SimpleDateFormat f11911c = new SimpleDateFormat("yyyyMM");

    /* renamed from: i */
    private String f11917i = null;

    /* renamed from: g */
    private HashSet<String> f11915g = new HashSet<>();

    /* renamed from: e */
    private boolean f11913e = false;

    /* renamed from: com.baidu.location.indoor.a$a */
    public interface a {
        /* renamed from: a */
        void m13922a(boolean z11);
    }

    /* renamed from: d */
    private Date m13913d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        return calendar.getTime();
    }

    /* renamed from: c */
    public void m13921c() {
        this.f11914f = null;
        this.f11915g.clear();
    }

    /* renamed from: c */
    private void m13912c(String str) {
        for (String str2 : str.split(",")) {
            this.f11915g.add(str2.toLowerCase());
        }
    }

    /* renamed from: d */
    private void m13914d(String str) throws NoSuchAlgorithmException, IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f11912d.getCacheDir(), C4806i.m13874a((this.f11914f + this.f11911c.format(new Date())).getBytes(), false)));
            fileWriter.write(new String(Base64.encode(str.getBytes(), 0), "UTF-8"));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    private void m13916f(String str) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f11912d.getCacheDir(), "buildings"), true);
            fileWriter.write(str + "\n");
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: b */
    public void mo12654b() {
        this.f11765dN = this.f11910b;
        this.f11769dR.clear();
        this.f11769dR.put(MapBundleKey.MapObjKey.OBJ_BID, "none");
        this.f11769dR.put("bldg", this.f11914f);
        this.f11769dR.put("mb", Build.MODEL);
        this.f11769dR.put("msdk", "2.0");
        this.f11769dR.put("cuid", C4797b.m13822a().f11700c);
        this.f11769dR.put("anchors", AbstractC4503c.f9748c);
    }

    public C4807a(Context context) {
        this.f11912d = context;
        this.f11769dR = new HashMap();
        this.f11918j = new Handler();
        this.f11919k = new Runnable() { // from class: com.baidu.location.indoor.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C4807a.this.f11917i != null) {
                    C4807a c4807a = C4807a.this;
                    c4807a.f11914f = c4807a.f11917i;
                    ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
                    if (executorServiceM13171c != null) {
                        C4807a c4807a2 = C4807a.this;
                        c4807a2.m13859a(executorServiceM13171c, c4807a2.f11910b);
                    } else {
                        C4807a c4807a3 = C4807a.this;
                        c4807a3.m13863e(c4807a3.f11910b);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    private String m13910a(Date date) throws NoSuchAlgorithmException, IOException {
        File file = new File(this.f11912d.getCacheDir(), C4806i.m13874a((this.f11914f + this.f11911c.format(date)).getBytes(), false));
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
    private void m13915e() {
        try {
            File file = new File(this.f11912d.getCacheDir(), C4806i.m13874a((this.f11914f + this.f11911c.format(m13913d())).getBytes(), false));
            if (file.isFile()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public boolean m13920b(String str) {
        HashSet<String> hashSet;
        return (this.f11914f == null || (hashSet = this.f11915g) == null || hashSet.isEmpty() || !this.f11915g.contains(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    @Override // com.baidu.location.p143h.AbstractC4804g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo12653a(boolean z11) throws NoSuchAlgorithmException, IOException {
        boolean z12;
        String str;
        String strOptString;
        if (!z11 || (str = this.f11767dP) == null) {
            z12 = false;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(str.getBytes(), 0)));
                if (jSONObject.has("anchorinfo") && (strOptString = jSONObject.optString("anchorinfo")) != null && !strOptString.equals("")) {
                    this.f11915g.clear();
                    m13912c(strOptString);
                    m13914d(strOptString);
                    try {
                        m13915e();
                    } catch (Exception unused) {
                    }
                    z12 = true;
                }
            } catch (Exception unused2) {
            }
        }
        if (!z12 && this.f11917i == null) {
            this.f11917i = this.f11914f;
            this.f11918j.postDelayed(this.f11919k, 60000L);
        } else if (z12) {
            this.f11917i = null;
        } else {
            m13916f(this.f11917i);
            this.f11917i = null;
            String strM13910a = m13910a(m13913d());
            if (strM13910a != null) {
                m13912c(strM13910a);
                a aVar = this.f11916h;
                if (aVar != null) {
                    aVar.m13922a(true);
                }
            }
        }
        this.f11913e = false;
        a aVar2 = this.f11916h;
        if (aVar2 != null) {
            aVar2.m13922a(z12);
        }
    }

    /* renamed from: a */
    public boolean m13917a() {
        HashSet<String> hashSet = this.f11915g;
        return (hashSet == null || hashSet.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    public boolean m13918a(String str) {
        String str2 = this.f11914f;
        return (str2 == null || !str2.equalsIgnoreCase(str) || this.f11915g.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    public boolean m13919a(String str, a aVar) {
        if (!this.f11913e) {
            this.f11916h = aVar;
            this.f11913e = true;
            this.f11914f = str;
            try {
                String strM13910a = m13910a(new Date());
                if (strM13910a == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (f11907a.get(str) == null || jCurrentTimeMillis - f11907a.get(str).longValue() > 86400000) {
                        f11907a.put(str, Long.valueOf(jCurrentTimeMillis));
                        ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
                        if (executorServiceM13171c != null) {
                            m13859a(executorServiceM13171c, this.f11910b);
                        } else {
                            m13863e(this.f11910b);
                        }
                    }
                } else {
                    m13912c(strM13910a);
                    a aVar2 = this.f11916h;
                    if (aVar2 != null) {
                        aVar2.m13922a(true);
                    }
                    this.f11913e = false;
                }
            } catch (Exception unused) {
                this.f11913e = false;
            }
        }
        return false;
    }
}
