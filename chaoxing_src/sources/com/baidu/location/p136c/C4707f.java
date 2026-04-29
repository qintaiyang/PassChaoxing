package com.baidu.location.p136c;

import android.net.wifi.WifiConfiguration;
import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import com.baidu.location.Jni;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.google.android.material.timepicker.TimeModel;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.ccg.C30869a;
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
import org.joda.time.DateTimeConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p921rh.C39569b;

/* renamed from: com.baidu.location.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4707f {

    /* renamed from: a */
    private static Object f11203a = new Object();

    /* renamed from: b */
    private static C4707f f11204b;

    /* renamed from: c */
    private Handler f11205c = null;

    /* renamed from: d */
    private String f11206d = null;

    /* renamed from: e */
    private int f11207e = 24;

    /* renamed from: f */
    private a f11208f = null;

    /* renamed from: g */
    private long f11209g = 0;

    /* renamed from: com.baidu.location.c.f$a */
    public class a extends AbstractC4804g {

        /* renamed from: b */
        private boolean f11212b = false;

        /* renamed from: c */
        private int f11213c = 0;

        /* renamed from: d */
        private JSONArray f11214d = null;

        /* renamed from: e */
        private JSONArray f11215e = null;

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) throws IOException {
            JSONObject jSONObject;
            boolean z12;
            if (z11 && this.f11767dP != null) {
                try {
                    jSONObject = new JSONObject(this.f11767dP);
                    z12 = true;
                } catch (Exception unused) {
                    jSONObject = null;
                    z12 = false;
                }
                if (z12 && jSONObject != null) {
                    try {
                        jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, System.currentTimeMillis());
                        jSONObject.put("data", this.f11215e);
                        try {
                            File file = new File(C4707f.this.f11206d, "wcnf.dat");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                            bufferedWriter.write(new String(Base64.encode(jSONObject.toString().getBytes(), 0), "UTF-8"));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            this.f11212b = false;
        }

        public a() {
            this.f11769dR = new HashMap();
        }

        /* renamed from: a */
        public void m13278a(boolean z11, JSONArray jSONArray, JSONArray jSONArray2) {
            if (this.f11212b) {
                return;
            }
            this.f11212b = true;
            if (z11) {
                this.f11213c = 1;
            } else {
                this.f11213c = 0;
            }
            this.f11214d = jSONArray;
            this.f11215e = jSONArray2;
            ExecutorService executorServiceM13171c = C4698w.m13169a().m13171c();
            if (executorServiceM13171c != null) {
                m13859a(executorServiceM13171c, C4806i.m13891d());
            } else {
                m13863e(C4806i.m13891d());
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11765dN = C4806i.m13891d();
            this.f11769dR.clear();
            this.f11769dR.put("qt", "cltrw");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", this.f11214d);
                jSONObject.put("frt", this.f11213c);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            this.f11769dR.put("cltr[0]", "" + strEncodeOfflineLocationUpdateRequest);
            this.f11769dR.put(C30869a.f118761l, 1);
            this.f11769dR.put(C39569b.a.f143600m, Jni.encode(C4797b.m13822a().m13831d()));
            this.f11769dR.put("trtm", String.format(Locale.CHINA, TimeModel.NUMBER_FORMAT, Long.valueOf(System.currentTimeMillis())));
        }
    }

    /* renamed from: com.baidu.location.c.f$b */
    public class b {

        /* renamed from: a */
        public String f11216a;

        /* renamed from: b */
        public int f11217b;

        public b(String str, int i11) {
            this.f11216a = str;
            this.f11217b = i11;
        }
    }

    /* renamed from: a */
    public static C4707f m13270a() {
        C4707f c4707f;
        synchronized (f11203a) {
            try {
                if (f11204b == null) {
                    f11204b = new C4707f();
                }
                c4707f = f11204b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4707f;
    }

    /* renamed from: a */
    private List<b> m13271a(List<WifiConfiguration> list) {
        int iIntValue;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WifiConfiguration wifiConfiguration : list) {
            String str = wifiConfiguration.SSID;
            try {
                iIntValue = ((Integer) C4806i.m13883b(wifiConfiguration, "numAssociation")).intValue();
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
    public void m13275d() throws IOException {
        HashMap map;
        boolean z11;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (this.f11206d == null) {
            return;
        }
        try {
            File file = new File(this.f11206d, "wcnf.dat");
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z12 = true;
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
                            z11 = jSONObject.getInt("ison") != 0;
                            try {
                                if (jSONObject.has(C30869a.f118761l)) {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject(C30869a.f118761l);
                                    if (jSONObject2.has("frq")) {
                                        this.f11207e = jSONObject2.getInt("frq");
                                    }
                                }
                                if (jSONObject.has(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP)) {
                                    jCurrentTimeMillis = jSONObject.getLong(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP);
                                }
                                if (jSONObject.has("data")) {
                                    JSONArray jSONArray3 = jSONObject.getJSONArray("data");
                                    map = new HashMap();
                                    try {
                                        int length = jSONArray3.length();
                                        for (int i11 = 0; i11 < length; i11++) {
                                            JSONObject jSONObject3 = jSONArray3.getJSONObject(i11);
                                            if (jSONObject3.has("ssid") && jSONObject3.has("num")) {
                                                map.put(jSONObject3.getString("ssid"), new b(jSONObject3.getString("ssid"), jSONObject3.getInt("num")));
                                            }
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        e.printStackTrace();
                                        if (!z11) {
                                        }
                                        if (System.currentTimeMillis() - jCurrentTimeMillis <= this.f11207e * DateTimeConstants.MILLIS_PER_HOUR) {
                                        }
                                    }
                                } else {
                                    map = null;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                map = null;
                            }
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    map = null;
                    z11 = true;
                }
                if (!z11) {
                    this.f11207e *= 4;
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis <= this.f11207e * DateTimeConstants.MILLIS_PER_HOUR) {
                    return;
                }
                List<b> listM13271a = m13271a(C4768f.m13694a().m13743o());
                if (jCurrentTimeMillis != 0) {
                    if (listM13271a != null && listM13271a.size() > 0) {
                        jSONArray = new JSONArray();
                        if (map != null && map.size() > 0) {
                            jSONArray2 = null;
                            for (b bVar : listM13271a) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("ssid", bVar.f11216a);
                                jSONObject4.put("num", bVar.f11217b);
                                jSONArray.put(jSONObject4);
                                if (!map.containsKey(bVar.f11216a) || bVar.f11217b != ((b) map.get(bVar.f11216a)).f11217b) {
                                    if (jSONArray2 == null) {
                                        jSONArray2 = new JSONArray();
                                    }
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("ssid", bVar.f11216a);
                                    jSONObject5.put("num", bVar.f11217b);
                                    jSONArray2.put(jSONObject5);
                                }
                            }
                        }
                        z12 = false;
                        if (jSONArray2 != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jSONArray2 = null;
                    z12 = false;
                    if (jSONArray2 != null) {
                    }
                } else if (listM13271a != null && listM13271a.size() > 0) {
                    jSONArray2 = new JSONArray();
                    JSONArray jSONArray4 = new JSONArray();
                    for (b bVar2 : listM13271a) {
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("ssid", bVar2.f11216a);
                        jSONObject6.put("num", bVar2.f11217b);
                        jSONArray2.put(jSONObject6);
                        jSONArray4.put(jSONObject6);
                    }
                    jSONArray = jSONArray4;
                    if (jSONArray2 != null || jSONArray == null) {
                        return;
                    }
                    m13273a(z12, jSONArray2, jSONArray);
                    return;
                }
                jSONArray = null;
                jSONArray2 = null;
                z12 = false;
                if (jSONArray2 != null) {
                }
            } else {
                jCurrentTimeMillis = 0;
            }
            map = null;
            z11 = true;
            if (!z11) {
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis <= this.f11207e * DateTimeConstants.MILLIS_PER_HOUR) {
            }
        } catch (Exception e14) {
            e14.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m13276b() {
        if (this.f11205c == null) {
            this.f11205c = new Handler() { // from class: com.baidu.location.c.f.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) throws IOException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (message.what == 1) {
                        C4707f.this.m13275d();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
        }
        this.f11206d = C4806i.m13897f();
    }

    /* renamed from: c */
    public void m13277c() {
        Handler handler;
        if (System.currentTimeMillis() - this.f11209g > 3600000 && (handler = this.f11205c) != null) {
            handler.sendEmptyMessage(1);
            this.f11209g = System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    private void m13273a(boolean z11, JSONArray jSONArray, JSONArray jSONArray2) {
        if (this.f11208f == null) {
            this.f11208f = new a();
        }
        if (C4806i.m13885b()) {
            return;
        }
        this.f11208f.m13278a(z11, jSONArray, jSONArray2);
    }
}
