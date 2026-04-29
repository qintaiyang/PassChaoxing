package com.baidu.location.p103c;

import android.net.wifi.WifiConfiguration;
import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import com.baidu.location.Jni;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;

/* renamed from: com.baidu.location.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4181f {

    /* renamed from: a */
    private static Object f9476a = new Object();

    /* renamed from: b */
    private static C4181f f9477b;

    /* renamed from: c */
    private Handler f9478c = null;

    /* renamed from: d */
    private String f9479d = null;

    /* renamed from: e */
    private int f9480e = 24;

    /* renamed from: f */
    private a f9481f = null;

    /* renamed from: g */
    private long f9482g = 0;

    /* renamed from: com.baidu.location.c.f$a */
    public class a extends AbstractC4278g {

        /* renamed from: b */
        private boolean f9485b = false;

        /* renamed from: c */
        private int f9486c = 0;

        /* renamed from: d */
        private JSONArray f9487d = null;

        /* renamed from: e */
        private JSONArray f9488e = null;

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) throws JSONException, IOException {
            JSONObject jSONObject;
            boolean z10;
            if (z9 && this.f10040dP != null) {
                try {
                    jSONObject = new JSONObject(this.f10040dP);
                    z10 = true;
                } catch (Exception unused) {
                    jSONObject = null;
                    z10 = false;
                }
                if (z10 && jSONObject != null) {
                    try {
                        jSONObject.put("tt", System.currentTimeMillis());
                        jSONObject.put(AbstractC6021e.f18737m, this.f9488e);
                        try {
                            File file = new File(C4181f.this.f9479d, "wcnf.dat");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                            bufferedWriter.write(new String(Base64.encode(jSONObject.toString().getBytes(), 0), "UTF-8"));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            this.f9485b = false;
        }

        public a() {
            this.f10042dR = new HashMap();
        }

        /* renamed from: a */
        public void m9997a(boolean z9, JSONArray jSONArray, JSONArray jSONArray2) {
            if (this.f9485b) {
                return;
            }
            this.f9485b = true;
            if (z9) {
                this.f9486c = 1;
            } else {
                this.f9486c = 0;
            }
            this.f9487d = jSONArray;
            this.f9488e = jSONArray2;
            ExecutorService executorServiceM9890c = C4172w.m9888a().m9890c();
            if (executorServiceM9890c != null) {
                m10578a(executorServiceM9890c, C4280i.m10610d());
            } else {
                m10582e(C4280i.m10610d());
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() throws JSONException {
            this.f10038dN = C4280i.m10610d();
            this.f10042dR.clear();
            this.f10042dR.put("qt", "cltrw");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AbstractC6021e.f18737m, this.f9487d);
                jSONObject.put("frt", this.f9486c);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            this.f10042dR.put("cltr[0]", "" + strEncodeOfflineLocationUpdateRequest);
            this.f10042dR.put("cfg", 1);
            this.f10042dR.put("info", Jni.encode(C4271b.m10541a().m10550d()));
            this.f10042dR.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }
    }

    /* renamed from: com.baidu.location.c.f$b */
    public class b {

        /* renamed from: a */
        public String f9489a;

        /* renamed from: b */
        public int f9490b;

        public b(String str, int i9) {
            this.f9489a = str;
            this.f9490b = i9;
        }
    }

    /* renamed from: a */
    public static C4181f m9989a() {
        C4181f c4181f;
        synchronized (f9476a) {
            try {
                if (f9477b == null) {
                    f9477b = new C4181f();
                }
                c4181f = f9477b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4181f;
    }

    /* renamed from: a */
    private List<b> m9990a(List<WifiConfiguration> list) {
        int iIntValue;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WifiConfiguration wifiConfiguration : list) {
            String str = wifiConfiguration.SSID;
            try {
                iIntValue = ((Integer) C4280i.m10602b(wifiConfiguration, "numAssociation")).intValue();
            } catch (Throwable unused) {
                iIntValue = 0;
            }
            if (iIntValue > 0 && str != null) {
                arrayList.add(new b(str, iIntValue));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ee A[Catch: Exception -> 0x00e5, TryCatch #2 {Exception -> 0x00e5, blocks: (B:4:0x0015, B:52:0x00ee, B:53:0x00f4, B:55:0x0105, B:58:0x0117, B:60:0x011d, B:61:0x012b, B:63:0x0131, B:87:0x01c2, B:66:0x0152, B:68:0x0158, B:70:0x015f, B:72:0x0165, B:73:0x016a, B:75:0x0170, B:77:0x0190, B:80:0x01a0, B:81:0x01a5, B:46:0x00e1), top: B:95:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105 A[Catch: Exception -> 0x00e5, TryCatch #2 {Exception -> 0x00e5, blocks: (B:4:0x0015, B:52:0x00ee, B:53:0x00f4, B:55:0x0105, B:58:0x0117, B:60:0x011d, B:61:0x012b, B:63:0x0131, B:87:0x01c2, B:66:0x0152, B:68:0x0158, B:70:0x015f, B:72:0x0165, B:73:0x016a, B:75:0x0170, B:77:0x0190, B:80:0x01a0, B:81:0x01a5, B:46:0x00e1), top: B:95:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c0 A[ADDED_TO_REGION] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9994d() throws JSONException, IOException {
        HashMap map;
        boolean z9;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (this.f9479d == null) {
            return;
        }
        try {
            File file = new File(this.f9479d, "wcnf.dat");
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z10 = true;
            if (file.exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            stringBuffer.append(line);
                        }
                    }
                    bufferedReader.close();
                    String string = stringBuffer.toString();
                    if (string != null) {
                        JSONObject jSONObject = new JSONObject(new String(Base64.decode(string.getBytes(), 0)));
                        if (jSONObject.has("ison")) {
                            z9 = jSONObject.getInt("ison") != 0;
                            try {
                                if (jSONObject.has("cfg")) {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject("cfg");
                                    if (jSONObject2.has("frq")) {
                                        this.f9480e = jSONObject2.getInt("frq");
                                    }
                                }
                                if (jSONObject.has("tt")) {
                                    jCurrentTimeMillis = jSONObject.getLong("tt");
                                }
                                if (jSONObject.has(AbstractC6021e.f18737m)) {
                                    JSONArray jSONArray3 = jSONObject.getJSONArray(AbstractC6021e.f18737m);
                                    map = new HashMap();
                                    try {
                                        int length = jSONArray3.length();
                                        for (int i9 = 0; i9 < length; i9++) {
                                            JSONObject jSONObject3 = jSONArray3.getJSONObject(i9);
                                            if (jSONObject3.has("ssid") && jSONObject3.has("num")) {
                                                map.put(jSONObject3.getString("ssid"), new b(jSONObject3.getString("ssid"), jSONObject3.getInt("num")));
                                            }
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        e.printStackTrace();
                                        if (!z9) {
                                        }
                                        if (System.currentTimeMillis() - jCurrentTimeMillis <= this.f9480e * 3600000) {
                                        }
                                    }
                                } else {
                                    map = null;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                map = null;
                            }
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    map = null;
                    z9 = true;
                }
                if (!z9) {
                    this.f9480e *= 4;
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis <= this.f9480e * 3600000) {
                    return;
                }
                List<b> listM9990a = m9990a(C4242f.m10413a().m10462o());
                if (jCurrentTimeMillis != 0) {
                    if (listM9990a != null && listM9990a.size() > 0) {
                        jSONArray = new JSONArray();
                        if (map != null && map.size() > 0) {
                            jSONArray2 = null;
                            for (b bVar : listM9990a) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("ssid", bVar.f9489a);
                                jSONObject4.put("num", bVar.f9490b);
                                jSONArray.put(jSONObject4);
                                if (!map.containsKey(bVar.f9489a) || bVar.f9490b != ((b) map.get(bVar.f9489a)).f9490b) {
                                    if (jSONArray2 == null) {
                                        jSONArray2 = new JSONArray();
                                    }
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("ssid", bVar.f9489a);
                                    jSONObject5.put("num", bVar.f9490b);
                                    jSONArray2.put(jSONObject5);
                                }
                            }
                        }
                        z10 = false;
                        if (jSONArray2 != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jSONArray2 = null;
                    z10 = false;
                    if (jSONArray2 != null) {
                    }
                } else if (listM9990a != null && listM9990a.size() > 0) {
                    jSONArray2 = new JSONArray();
                    JSONArray jSONArray4 = new JSONArray();
                    for (b bVar2 : listM9990a) {
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("ssid", bVar2.f9489a);
                        jSONObject6.put("num", bVar2.f9490b);
                        jSONArray2.put(jSONObject6);
                        jSONArray4.put(jSONObject6);
                    }
                    jSONArray = jSONArray4;
                    if (jSONArray2 != null || jSONArray == null) {
                        return;
                    }
                    m9992a(z10, jSONArray2, jSONArray);
                    return;
                }
                jSONArray = null;
                jSONArray2 = null;
                z10 = false;
                if (jSONArray2 != null) {
                }
            } else {
                jCurrentTimeMillis = 0;
            }
            map = null;
            z9 = true;
            if (!z9) {
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis <= this.f9480e * 3600000) {
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m9995b() {
        if (this.f9478c == null) {
            this.f9478c = new Handler() { // from class: com.baidu.location.c.f.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) throws JSONException, IOException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (message.what == 1) {
                        C4181f.this.m9994d();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
        }
        this.f9479d = C4280i.m10616f();
    }

    /* renamed from: c */
    public void m9996c() {
        Handler handler;
        if (System.currentTimeMillis() - this.f9482g > 3600000 && (handler = this.f9478c) != null) {
            handler.sendEmptyMessage(1);
            this.f9482g = System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    private void m9992a(boolean z9, JSONArray jSONArray, JSONArray jSONArray2) {
        if (this.f9481f == null) {
            this.f9481f = new a();
        }
        if (C4280i.m10604b()) {
            return;
        }
        this.f9481f.m9997a(z9, jSONArray, jSONArray2);
    }
}
