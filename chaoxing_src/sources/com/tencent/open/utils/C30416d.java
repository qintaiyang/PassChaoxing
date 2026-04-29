package com.tencent.open.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.log.SLog;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.open.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30416d {

    /* renamed from: c */
    private static String f115792c;

    /* renamed from: a */
    private String f115793a;

    /* renamed from: b */
    private InterfaceC30417e f115794b;

    /* renamed from: d */
    private long f115795d;

    /* renamed from: e */
    private Handler f115796e;

    /* renamed from: f */
    private WeakReference<Activity> f115797f;

    /* renamed from: g */
    private Runnable f115798g = new Runnable() { // from class: com.tencent.open.utils.d.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            boolean zM123202a;
            NBSRunnableInstrumentation.preRunMethod(this);
            SLog.m123122v("AsynLoadImg", "saveFileRunnable:");
            String str = "share_qq_" + C30426n.m123312g(C30416d.this.f115793a) + C19747o.f72588d;
            String str2 = C30416d.f115792c + str;
            File file = new File(str2);
            Message messageObtainMessage = C30416d.this.f115796e.obtainMessage();
            if (file.exists()) {
                messageObtainMessage.arg1 = 0;
                messageObtainMessage.obj = str2;
                SLog.m123122v("AsynLoadImg", "file exists: time:" + (System.currentTimeMillis() - C30416d.this.f115795d));
            } else {
                Bitmap bitmapM123195a = C30416d.m123195a(C30416d.this.f115793a);
                if (bitmapM123195a != null) {
                    zM123202a = C30416d.this.m123202a(bitmapM123195a, str);
                } else {
                    SLog.m123122v("AsynLoadImg", "saveFileRunnable:get bmp fail---");
                    zM123202a = false;
                }
                if (zM123202a) {
                    messageObtainMessage.arg1 = 0;
                    messageObtainMessage.obj = str2;
                } else {
                    messageObtainMessage.arg1 = 1;
                }
                SLog.m123122v("AsynLoadImg", "file not exists: download time:" + (System.currentTimeMillis() - C30416d.this.f115795d));
            }
            C30416d.this.f115796e.sendMessage(messageObtainMessage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    public C30416d(Activity activity) {
        this.f115797f = new WeakReference<>(activity);
        this.f115796e = new Handler(activity.getMainLooper()) { // from class: com.tencent.open.utils.d.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                SLog.m123122v("AsynLoadImg", "handleMessage:" + message.arg1);
                if (message.arg1 == 0) {
                    C30416d.this.f115794b.mo122949a(message.arg1, (String) message.obj);
                } else {
                    C30416d.this.f115794b.mo122949a(message.arg1, (String) null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public void m123201a(String str, InterfaceC30417e interfaceC30417e) {
        SLog.m123122v("AsynLoadImg", "--save---");
        if (str != null && !str.equals("")) {
            if (!C30426n.m123286a()) {
                interfaceC30417e.mo122949a(2, (String) null);
                return;
            }
            if (this.f115797f.get() != null) {
                Activity activity = this.f115797f.get();
                File fileM123315h = C30426n.m123315h(activity, "Images");
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (fileM123315h == null) {
                    SLog.m123116e("AsynLoadImg", "externalImageFile is null");
                    interfaceC30417e.mo122949a(2, (String) null);
                    return;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C30424l.m123258d(activity) ? fileM123315h.getAbsolutePath() : externalStorageDirectory.getAbsolutePath());
                    sb2.append("/tmp/");
                    f115792c = sb2.toString();
                }
            }
            this.f115795d = System.currentTimeMillis();
            this.f115793a = str;
            this.f115794b = interfaceC30417e;
            new Thread(this.f115798g).start();
            return;
        }
        interfaceC30417e.mo122949a(1, (String) null);
    }

    /* renamed from: a */
    public boolean m123202a(Bitmap bitmap, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        String str2 = f115792c;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdir();
                }
                SLog.m123122v("AsynLoadImg", "saveFile:" + str);
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str2 + str)));
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
            bufferedOutputStream.flush();
            try {
                bufferedOutputStream.close();
                return true;
            } catch (IOException e12) {
                e12.printStackTrace();
                return true;
            }
        } catch (IOException e13) {
            e = e13;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            SLog.m123117e("AsynLoadImg", "saveFile bmp fail---", e);
            if (bufferedOutputStream2 == null) {
                return false;
            }
            try {
                bufferedOutputStream2.close();
                return false;
            } catch (IOException e14) {
                e14.printStackTrace();
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static Bitmap m123195a(String str) throws IOException {
        SLog.m123122v("AsynLoadImg", "getbitmap:" + str);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStream);
            inputStream.close();
            SLog.m123122v("AsynLoadImg", "image download finished." + str);
            return bitmapDecodeStream;
        } catch (IOException e11) {
            e11.printStackTrace();
            SLog.m123122v("AsynLoadImg", "getbitmap bmp fail---");
            return null;
        } catch (OutOfMemoryError e12) {
            e12.printStackTrace();
            SLog.m123122v("AsynLoadImg", "getbitmap bmp fail---");
            return null;
        }
    }
}
