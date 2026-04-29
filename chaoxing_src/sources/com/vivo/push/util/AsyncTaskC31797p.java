package com.vivo.push.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.C31766t;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.p486f.C31702u;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AsyncTaskC31797p extends AsyncTask<String, Void, List<Bitmap>> {

    /* renamed from: a */
    private Context f121678a;

    /* renamed from: b */
    private InsideNotificationItem f121679b;

    /* renamed from: c */
    private long f121680c;

    /* renamed from: d */
    private boolean f121681d;

    /* renamed from: f */
    private NotifyArriveCallbackByUser f121683f;

    /* renamed from: g */
    private C31702u.a f121684g;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: e */
    private int f121682e = 0;

    public AsyncTaskC31797p(Context context, InsideNotificationItem insideNotificationItem, long j11, boolean z11, C31702u.a aVar, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        this.f121678a = context;
        this.f121679b = insideNotificationItem;
        this.f121680c = j11;
        this.f121681d = z11;
        this.f121684g = aVar;
        this.f121683f = notifyArriveCallbackByUser;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[EXC_TOP_SPLITTER, PHI: r5
  0x0097: PHI (r5v5 java.io.InputStream) = (r5v4 java.io.InputStream), (r5v6 java.io.InputStream) binds: [B:26:0x0095, B:31:0x00a2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<Bitmap> m128113a(String... strArr) throws Throwable {
        InputStream inputStream;
        Bitmap bitmapDecodeStream;
        this.f121682e = this.f121679b.getNotifyDisplayStatus();
        InputStream inputStream2 = null;
        if (!this.f121681d) {
            C31802u.m128151d("ImageDownTask", "bitmap is not display by forbid net");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 2; i11++) {
            String str = strArr[i11];
            C31802u.m128151d("ImageDownTask", "imgUrl=" + str + " i=" + i11);
            if (!TextUtils.isEmpty(str)) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    C31802u.m128148c("ImageDownTask", "code=".concat(String.valueOf(responseCode)));
                    if (responseCode == 200) {
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            try {
                                bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStream);
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream2 = inputStream;
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (MalformedURLException unused2) {
                            C31802u.m128134a("ImageDownTask", "MalformedURLException");
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused3) {
                                }
                            }
                            bitmapDecodeStream = null;
                            arrayList.add(bitmapDecodeStream);
                        } catch (IOException unused4) {
                            C31802u.m128134a("ImageDownTask", "IOException");
                            if (inputStream != null) {
                            }
                            bitmapDecodeStream = null;
                            arrayList.add(bitmapDecodeStream);
                        }
                    } else {
                        inputStream = null;
                        bitmapDecodeStream = null;
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                } catch (MalformedURLException unused6) {
                    inputStream = null;
                } catch (IOException unused7) {
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                arrayList.add(bitmapDecodeStream);
            } else if (i11 == 0) {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(List<Bitmap> list) {
        List<Bitmap> list2 = list;
        super.onPostExecute(list2);
        C31802u.m128148c("ImageDownTask", "onPostExecute");
        C31766t.m128012c(new RunnableC31798q(this, list2));
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ List<Bitmap> doInBackground(String[] strArr) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        List<Bitmap> listM128113a = m128113a(strArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return listM128113a;
    }
}
