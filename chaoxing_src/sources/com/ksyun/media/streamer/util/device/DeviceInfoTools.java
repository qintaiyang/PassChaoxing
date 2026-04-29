package com.ksyun.media.streamer.util.device;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.chaoxing.mobile.office.utils.C20074a;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DeviceInfoTools {
    public static final int REQUEST_ERROR_FAILED = -1001;
    public static final int REQUEST_ERROR_PARSE_FILED = -1002;

    /* renamed from: a */
    private static final String f108107a = "DeviceInfoTools";

    /* renamed from: b */
    private static final boolean f108108b = true;

    /* renamed from: c */
    private static final int f108109c = 5000;

    /* renamed from: d */
    private static final int f108110d = 5000;

    /* renamed from: u */
    private static DeviceInfoTools f108111u;
    public InterfaceC28430b mRequestListener;

    /* renamed from: o */
    private SharedPreferences f108122o;

    /* renamed from: p */
    private SharedPreferences.Editor f108123p;

    /* renamed from: s */
    private String f108126s;

    /* renamed from: t */
    private DeviceInfo f108127t;

    /* renamed from: e */
    private final String f108112e = "last_save_time";

    /* renamed from: f */
    private long f108113f = C20074a.f73703d;

    /* renamed from: g */
    private final long f108114g = 86400000;

    /* renamed from: h */
    private final long f108115h = 60000;

    /* renamed from: i */
    private final int f108116i = 3;

    /* renamed from: j */
    private int f108117j = 0;

    /* renamed from: k */
    private boolean f108118k = false;

    /* renamed from: l */
    private String f108119l = Build.MODEL;

    /* renamed from: m */
    private String f108120m = Build.VERSION.RELEASE;

    /* renamed from: n */
    private final String f108121n = "ksydeviceinfo";

    /* renamed from: r */
    private final String f108125r = "http://devinfo.ks-live.com:8420/info";

    /* renamed from: q */
    private final Handler f108124q = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.streamer.util.device.DeviceInfoTools$a */
    public class AsyncTaskC28429a extends AsyncTask<String, Void, Void> {

        /* renamed from: a */
        String f108130a;

        /* renamed from: b */
        String f108131b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public AsyncTaskC28429a(String str, String str2) {
            this.f108130a = str;
            this.f108131b = str2;
        }

        /* JADX WARN: Not initialized variable reg: 1, insn: 0x00ae: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:166), block:B:12:0x00ae */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01b4  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void m114551a(String... strArr) throws Throwable {
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            HttpURLConnection httpURLConnection3 = null;
            try {
                try {
                    String strReplace = this.f108130a.replace(" ", "%20");
                    DeviceInfoTools.this.f108126s = "http://devinfo.ks-live.com:8420/info?model=" + strReplace + "&osver=" + this.f108131b;
                    httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(DeviceInfoTools.this.f108126s).openConnection());
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.setReadTimeout(5000);
                        int responseCode = httpURLConnection.getResponseCode();
                        Log.d(DeviceInfoTools.f108107a, "responseCode=" + responseCode);
                        Log.d(DeviceInfoTools.f108107a, "mRequestUrl=" + DeviceInfoTools.this.f108126s);
                        if (responseCode == 200) {
                            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            StringBuffer stringBuffer = new StringBuffer("");
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    stringBuffer.append(line);
                                } else {
                                    try {
                                        break;
                                    } catch (JSONException e11) {
                                        e11.printStackTrace();
                                        Log.e(DeviceInfoTools.f108107a, "get info error:parse failed:");
                                        InterfaceC28430b interfaceC28430b = DeviceInfoTools.this.mRequestListener;
                                        if (interfaceC28430b != null) {
                                            interfaceC28430b.m114552a(-1002);
                                        }
                                    }
                                }
                            }
                            JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                            int i11 = jSONObject.getInt("errno");
                            if (i11 == 0) {
                                String string = jSONObject.getString(C39569b.a.f143600m);
                                DeviceInfoTools.this.f108113f = jSONObject.getInt("interval") * 60000;
                                JSONObject jSONObject2 = new JSONObject(string);
                                if (this.f108130a.equals(DeviceInfoTools.this.f108119l)) {
                                    DeviceInfoTools deviceInfoTools = DeviceInfoTools.this;
                                    deviceInfoTools.f108127t = new DeviceInfo(jSONObject2, deviceInfoTools.f108119l, DeviceInfoTools.this.f108120m);
                                    DeviceInfoTools deviceInfoTools2 = DeviceInfoTools.this;
                                    deviceInfoTools2.m114539a(deviceInfoTools2.f108127t);
                                }
                                InterfaceC28430b interfaceC28430b2 = DeviceInfoTools.this.mRequestListener;
                                if (interfaceC28430b2 != null) {
                                    interfaceC28430b2.m114553a(responseCode, new DeviceInfo(jSONObject2, this.f108130a, this.f108131b));
                                }
                            } else {
                                Log.e(DeviceInfoTools.f108107a, "get info error:" + jSONObject.getString("errmsg"));
                                DeviceInfoTools.this.m114547e();
                                InterfaceC28430b interfaceC28430b3 = DeviceInfoTools.this.mRequestListener;
                                if (interfaceC28430b3 != null) {
                                    interfaceC28430b3.m114552a(i11);
                                }
                            }
                            inputStreamReader.close();
                            bufferedReader.close();
                        } else {
                            Log.e(DeviceInfoTools.f108107a, "send request to server failed!");
                            if (responseCode < 400 || responseCode > 500) {
                                DeviceInfoTools.this.m114546d();
                            } else {
                                DeviceInfoTools.this.m114547e();
                            }
                            InterfaceC28430b interfaceC28430b4 = DeviceInfoTools.this.mRequestListener;
                            if (interfaceC28430b4 != null) {
                                interfaceC28430b4.m114552a(responseCode);
                            }
                        }
                    } catch (Exception e12) {
                        e = e12;
                        Log.e(DeviceInfoTools.f108107a, "Send request failed");
                        e.printStackTrace();
                        DeviceInfoTools.this.m114546d();
                        InterfaceC28430b interfaceC28430b5 = DeviceInfoTools.this.mRequestListener;
                        if (interfaceC28430b5 != null) {
                            interfaceC28430b5.m114552a(-1001);
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection3 = httpURLConnection2;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                httpURLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                if (httpURLConnection3 != null) {
                }
                throw th;
            }
            httpURLConnection.disconnect();
            return null;
        }

        @Override // android.os.AsyncTask
        public /* synthetic */ Void doInBackground(String[] strArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM114551a = m114551a(strArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM114551a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.util.device.DeviceInfoTools$b */
    public interface InterfaceC28430b {
        /* renamed from: a */
        void m114552a(int i11);

        /* renamed from: a */
        void m114553a(int i11, Object obj);
    }

    /* renamed from: c */
    private boolean m114544c() {
        if (this.f108122o == null) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f108122o.getLong("last_save_time", 0L);
        return j11 != 0 && jCurrentTimeMillis - j11 >= this.f108113f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m114546d() {
        if (this.f108117j <= 3) {
            this.f108124q.postDelayed(new Runnable() { // from class: com.ksyun.media.streamer.util.device.DeviceInfoTools.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    DeviceInfoTools.this.m114538a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 60000L);
            this.f108117j++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m114547e() {
        this.f108124q.postDelayed(new Runnable() { // from class: com.ksyun.media.streamer.util.device.DeviceInfoTools.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DeviceInfoTools.this.m114538a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 86400000L);
    }

    public static DeviceInfoTools getInstance() {
        if (f108111u == null) {
            synchronized (DeviceInfoTools.class) {
                try {
                    if (f108111u == null) {
                        f108111u = new DeviceInfoTools();
                    }
                } finally {
                }
            }
        }
        return f108111u;
    }

    public void init(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("the context must not null");
        }
        if (this.f108122o == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("ksydeviceinfo", 0);
            this.f108122o = sharedPreferences;
            this.f108123p = sharedPreferences.edit();
        }
        m114538a();
    }

    public void sendDeviceInfoRequest(InterfaceC28430b interfaceC28430b, String str, String str2) {
        this.mRequestListener = interfaceC28430b;
        new AsyncTaskC28429a(str, str2).execute(new String[0]);
    }

    public void unInit() {
        this.f108124q.removeCallbacksAndMessages(null);
    }

    private DeviceInfoTools() {
    }

    /* renamed from: b */
    private DeviceInfo m114540b() {
        SharedPreferences sharedPreferences = this.f108122o;
        if (sharedPreferences == null && this.f108127t == null) {
            Log.w(f108107a, "please call init before call this function");
            DeviceInfo deviceInfo = new DeviceInfo(this.f108119l, this.f108120m);
            this.f108127t = deviceInfo;
            return deviceInfo;
        }
        if (sharedPreferences != null && sharedPreferences.getLong("last_save_time", 0L) != 0) {
            this.f108118k = true;
        }
        if (this.f108127t == null) {
            SharedPreferences sharedPreferences2 = this.f108122o;
            if (sharedPreferences2 != null) {
                this.f108127t = new DeviceInfo(sharedPreferences2, this.f108119l, this.f108120m);
            } else {
                this.f108127t = new DeviceInfo(this.f108119l, this.f108120m);
            }
        }
        return this.f108127t;
    }

    public DeviceInfo getDeviceInfo() {
        m114538a();
        StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_DEVICEINFO);
        return this.f108127t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114538a() {
        m114540b();
        if (m114544c() || !this.f108118k) {
            new AsyncTaskC28429a(this.f108119l, this.f108120m).execute(new String[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114539a(DeviceInfo deviceInfo) {
        if (this.f108122o == null) {
            return;
        }
        deviceInfo.saveDeviceInfoForLocal(this.f108123p);
        this.f108123p.putLong("last_save_time", System.currentTimeMillis());
        this.f108123p.commit();
        this.f108118k = true;
    }
}
