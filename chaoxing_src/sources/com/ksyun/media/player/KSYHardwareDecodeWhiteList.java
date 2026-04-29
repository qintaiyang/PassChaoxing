package com.ksyun.media.player;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ksyun.media.player.p330e.C28266a;
import com.ksyun.media.player.p330e.C28267b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYHardwareDecodeWhiteList {
    public static final int KSY_STATUS_CONNECTING = 11;
    public static final int KSY_STATUS_FAIL = 13;
    public static final int KSY_STATUS_IDLE = 10;
    public static final int KSY_STATUS_OK = 12;

    /* renamed from: a */
    private static KSYHardwareDecodeWhiteList f106178a;

    /* renamed from: e */
    private String f106182e;

    /* renamed from: f */
    private String f106183f;

    /* renamed from: g */
    private Context f106184g;

    /* renamed from: b */
    private final String f106179b = "http://sdk.ks-live.com:8989/api/CanHWDecode/2017-01-01";

    /* renamed from: c */
    private boolean f106180c = false;

    /* renamed from: d */
    private boolean f106181d = false;

    /* renamed from: h */
    private int f106185h = 10;

    /* renamed from: i */
    private AsyncTaskC28216a f106186i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.player.KSYHardwareDecodeWhiteList$a */
    public class AsyncTaskC28216a extends AsyncTask<String, Void, String> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private AsyncTaskC28216a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.net.HttpURLConnection] */
        /* renamed from: a */
        public String m113456a(String... strArr) throws Throwable {
            BufferedReader bufferedReader;
            Throwable th2;
            ?? r62;
            HttpURLConnection httpURLConnection;
            BufferedReader bufferedReader2;
            HttpURLConnection httpURLConnection2;
            String string;
            String str = strArr[0];
            BufferedReader bufferedReader3 = null;
            try {
                try {
                    httpURLConnection2 = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                } catch (Throwable th3) {
                    th2 = th3;
                    r62 = str;
                }
            } catch (MalformedURLException e11) {
                e = e11;
                httpURLConnection = null;
                bufferedReader2 = null;
            } catch (IOException e12) {
                e = e12;
                httpURLConnection = null;
                bufferedReader2 = null;
            } catch (Throwable th4) {
                bufferedReader = null;
                th2 = th4;
                r62 = 0;
            }
            try {
                httpURLConnection2.setConnectTimeout(3000);
                httpURLConnection2.setReadTimeout(3000);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                String strM113649a = C28267b.m113649a(KSYHardwareDecodeWhiteList.this.f106184g);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                outputStream.write(strM113649a.getBytes());
                outputStream.flush();
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode == 200) {
                    StringBuilder sb2 = new StringBuilder();
                    bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        } catch (MalformedURLException e13) {
                            e = e13;
                            httpURLConnection = httpURLConnection2;
                            e.printStackTrace();
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (httpURLConnection == null) {
                                return null;
                            }
                            httpURLConnection.disconnect();
                            return null;
                        } catch (IOException e15) {
                            e = e15;
                            httpURLConnection = httpURLConnection2;
                            e.printStackTrace();
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (httpURLConnection == null) {
                                return null;
                            }
                            httpURLConnection.disconnect();
                            return null;
                        }
                    }
                    string = sb2.toString();
                    bufferedReader3 = bufferedReader2;
                } else {
                    if (responseCode >= 400) {
                        KSYHardwareDecodeWhiteList.this.f106185h = 13;
                    }
                    string = null;
                }
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                }
                httpURLConnection2.disconnect();
                return string;
            } catch (MalformedURLException e18) {
                e = e18;
                bufferedReader2 = null;
                httpURLConnection = httpURLConnection2;
            } catch (IOException e19) {
                e = e19;
                bufferedReader2 = null;
                httpURLConnection = httpURLConnection2;
            } catch (Throwable th5) {
                bufferedReader = null;
                th2 = th5;
                r62 = httpURLConnection2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e21) {
                        e21.printStackTrace();
                    }
                }
                if (r62 == 0) {
                    throw th2;
                }
                r62.disconnect();
                throw th2;
            }
        }

        @Override // android.os.AsyncTask
        public /* synthetic */ String doInBackground(String[] strArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM113456a = m113456a(strArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM113456a;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            KSYHardwareDecodeWhiteList.this.m113455a(str);
        }
    }

    public static KSYHardwareDecodeWhiteList getInstance() {
        if (f106178a == null) {
            synchronized (KSYHardwareDecodeWhiteList.class) {
                try {
                    if (f106178a == null) {
                        f106178a = new KSYHardwareDecodeWhiteList();
                    }
                } finally {
                }
            }
        }
        return f106178a;
    }

    public int getCurrentStatus() {
        return this.f106185h;
    }

    public void init(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("The input argument CONTEXT can't be null!");
        }
        if (this.f106185h != 10) {
            return;
        }
        this.f106184g = context.getApplicationContext();
        long jM113642a = C28266a.m113642a(context, C28266a.f106662f, 0L);
        long jM113642a2 = C28266a.m113642a(context, C28266a.f106663g, 0L);
        if (jM113642a > 0 && jM113642a2 > 0 && System.currentTimeMillis() - jM113642a2 < jM113642a) {
            this.f106180c = C28266a.m113644a(context, C28266a.f106658b, false);
            this.f106181d = C28266a.m113644a(context, C28266a.f106659c, false);
            this.f106185h = 12;
        } else if (this.f106186i == null) {
            AsyncTaskC28216a asyncTaskC28216a = new AsyncTaskC28216a();
            this.f106186i = asyncTaskC28216a;
            asyncTaskC28216a.execute("http://sdk.ks-live.com:8989/api/CanHWDecode/2017-01-01");
            this.f106185h = 11;
        }
    }

    public boolean supportHardwareDecodeH264() {
        if (this.f106185h == 12) {
            return this.f106180c;
        }
        throw new IllegalStateException("This can only be called when the status is KSY_STATUS_OK");
    }

    public boolean supportHardwareDecodeH265() {
        if (this.f106185h == 12) {
            return this.f106181d;
        }
        throw new IllegalStateException("This can only be called when the status is KSY_STATUS_OK");
    }

    private KSYHardwareDecodeWhiteList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113455a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f106185h = 13;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).getString(C28267b.f106664a));
            if (jSONObject.getInt(C28267b.f106665b) != 0) {
                this.f106185h = 13;
                return;
            }
            long j11 = jSONObject.getInt(C28267b.f106666c) * 1000;
            this.f106182e = jSONObject.getString(C28267b.f106667d);
            this.f106183f = jSONObject.getString(C28267b.f106668e);
            if (!TextUtils.isEmpty(this.f106182e)) {
                this.f106180c = true;
                C28266a.m113646b(this.f106184g, C28266a.f106660d, this.f106182e);
            }
            if (!TextUtils.isEmpty(this.f106183f)) {
                this.f106181d = true;
                C28266a.m113646b(this.f106184g, C28266a.f106661e, this.f106183f);
            }
            C28266a.m113647b(this.f106184g, C28266a.f106658b, this.f106180c);
            C28266a.m113647b(this.f106184g, C28266a.f106659c, this.f106181d);
            C28266a.m113645b(this.f106184g, C28266a.f106662f, j11);
            C28266a.m113645b(this.f106184g, C28266a.f106663g, System.currentTimeMillis());
            this.f106185h = 12;
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
