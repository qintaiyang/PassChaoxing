package com.tencent.open.utils;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.p450a.C30385f;
import com.tencent.open.p450a.InterfaceC30386g;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30422j {

    /* renamed from: a */
    private static Map<String, C30422j> f115807a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    private static String f115808b = null;

    /* renamed from: c */
    private Context f115809c;

    /* renamed from: d */
    private String f115810d;

    /* renamed from: e */
    private JSONObject f115811e = null;

    /* renamed from: f */
    private long f115812f = 0;

    /* renamed from: g */
    private int f115813g = 0;

    /* renamed from: h */
    private boolean f115814h = true;

    /* renamed from: b */
    private void m123229b() {
        if (this.f115813g != 0) {
            m123232d("update thread is running, return");
            return;
        }
        this.f115813g = 1;
        final HashMap map = new HashMap();
        map.put("appid", this.f115810d);
        map.put("status_os", Build.VERSION.RELEASE);
        map.put("status_machine", C30419g.m123206a().m123211c());
        map.put("status_version", Build.VERSION.SDK);
        map.put(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, Constants.SDK_VERSION);
        map.put("sdkp", "a");
        C30425m.m123263a(new Runnable() { // from class: com.tencent.open.utils.j.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    InterfaceC30386g interfaceC30386gM123040a = C30385f.m123036a().m123040a("https://cgi.connect.qq.com/qqconnectopen/openapi/policy_conf", map);
                    String strMo123030a = interfaceC30386gM123040a.mo123030a();
                    SLog.m123118i("openSDK_LOG.OpenConfig", "update: get config statusCode " + interfaceC30386gM123040a.mo123033d());
                    C30422j.this.m123228a(C30426n.m123304d(strMo123030a));
                } catch (Exception e11) {
                    SLog.m123117e("openSDK_LOG.OpenConfig", "get config error ", e11);
                }
                C30422j.this.f115813g = 0;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: c */
    private String m123230c(String str) throws IOException {
        InputStream inputStreamOpen;
        String str2;
        String string = "";
        try {
            try {
                if (this.f115810d != null) {
                    str2 = str + C3734b.f7400h + this.f115810d;
                } else {
                    str2 = str;
                }
                inputStreamOpen = this.f115809c.openFileInput(str2);
            } catch (IOException e11) {
                e11.printStackTrace();
                return "";
            }
        } catch (FileNotFoundException unused) {
            inputStreamOpen = this.f115809c.getAssets().open(str);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charset.forName("UTF-8")));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        stringBuffer.append(line);
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        inputStreamOpen.close();
                    }
                } catch (Throwable th2) {
                    try {
                        inputStreamOpen.close();
                        bufferedReader.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    throw th2;
                }
            } catch (IOException e14) {
                e14.printStackTrace();
            }
        }
        string = stringBuffer.toString();
        inputStreamOpen.close();
        bufferedReader.close();
        return string;
    }

    /* renamed from: d */
    private void m123232d(String str) {
        if (this.f115814h) {
            SLog.m123122v("openSDK_LOG.OpenConfig", str + "; appid: " + this.f115810d);
        }
    }

    private C30422j(Context context, String str) {
        this.f115809c = null;
        this.f115810d = null;
        this.f115809c = context.getApplicationContext();
        this.f115810d = str;
        m123225a();
        m123229b();
    }

    /* renamed from: a */
    public static C30422j m123224a(Context context, String str) {
        C30422j c30422j;
        synchronized (f115807a) {
            try {
                SLog.m123122v("openSDK_LOG.OpenConfig", "getInstance begin");
                if (str != null) {
                    f115808b = str;
                }
                if (str == null && (str = f115808b) == null) {
                    str = "0";
                }
                c30422j = f115807a.get(str);
                if (c30422j == null) {
                    c30422j = new C30422j(context, str);
                    f115807a.put(str, c30422j);
                }
                SLog.m123122v("openSDK_LOG.OpenConfig", "getInstance end");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c30422j;
    }

    /* renamed from: b */
    public boolean m123234b(String str) {
        m123232d("get " + str);
        m123231c();
        Object objOpt = this.f115811e.opt(str);
        if (objOpt == null) {
            return false;
        }
        if (objOpt instanceof Integer) {
            return !objOpt.equals(0);
        }
        if (objOpt instanceof Boolean) {
            return ((Boolean) objOpt).booleanValue();
        }
        return false;
    }

    /* renamed from: a */
    private void m123225a() {
        try {
            this.f115811e = new JSONObject(m123230c("com.tencent.open.config.json"));
        } catch (JSONException unused) {
            this.f115811e = new JSONObject();
        }
    }

    /* renamed from: a */
    private void m123227a(String str, String str2) throws IOException {
        try {
            if (this.f115810d != null) {
                str = str + C3734b.f7400h + this.f115810d;
            }
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.f115809c.openFileOutput(str, 0), Charset.forName("UTF-8"));
            outputStreamWriter.write(str2);
            outputStreamWriter.flush();
            outputStreamWriter.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m123231c() {
        int iOptInt = this.f115811e.optInt("Common_frequency");
        if (iOptInt == 0) {
            iOptInt = 1;
        }
        if (SystemClock.elapsedRealtime() - this.f115812f >= iOptInt * DateTimeConstants.MILLIS_PER_HOUR) {
            m123229b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m123228a(JSONObject jSONObject) throws IOException {
        m123232d("cgi back, do update");
        this.f115811e = jSONObject;
        m123227a("com.tencent.open.config.json", jSONObject.toString());
        this.f115812f = SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    public int m123233a(String str) {
        m123232d("get " + str);
        m123231c();
        return this.f115811e.optInt(str);
    }
}
