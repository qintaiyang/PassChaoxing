package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.entity.UInAppMessage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.c3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AsyncTaskC31058c3 extends AsyncTask {

    /* renamed from: d */
    public static final String f119833d = "com.umeng.message.proguard.c3";

    /* renamed from: a */
    public InterfaceC31057c2 f119834a;

    /* renamed from: b */
    public final String f119835b;

    /* renamed from: c */
    public final BitmapFactory.Options f119836c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public final Bitmap m126684a(String str) throws IOException {
        Bitmap bitmapDecodeStream;
        String str2 = f119833d;
        UMLog.mutlInfo(str2, 2, "Downloading image start");
        URLConnection uRLConnectionOpenConnection = NBSInstrumentation.openConnection(new URL(str).openConnection());
        uRLConnectionOpenConnection.connect();
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        if (this.f119836c == null) {
            bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStream);
        } else {
            UMLog.mutlInfo(str2, 2, "decode options");
            bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStream, null, this.f119836c);
        }
        inputStream.close();
        UMLog.mutlInfo(str2, 2, "Downloading image finish");
        return bitmapDecodeStream;
    }

    /* renamed from: b */
    public final Bitmap m126686b(String str) {
        Bitmap bitmapDecodeFile = null;
        try {
            bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(this.f119835b + (str.hashCode() + ""));
            UMLog.mutlInfo(f119833d, 2, "load from local");
            return bitmapDecodeFile;
        } catch (Exception e11) {
            e11.printStackTrace();
            return bitmapDecodeFile;
        }
    }

    public AsyncTaskC31058c3(Activity activity, UInAppMessage uInAppMessage) {
        this.f119835b = AbstractC31273v9.m126863a(activity, uInAppMessage.msg_id);
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int i11 = displayMetrics.widthPixels;
            int i12 = displayMetrics.heightPixels;
            BitmapFactory.Options options = new BitmapFactory.Options();
            this.f119836c = options;
            int i13 = uInAppMessage.height;
            int i14 = uInAppMessage.width;
            int i15 = 1;
            if (i13 > i12 || i14 > i11) {
                int i16 = i13 / 2;
                int i17 = i14 / 2;
                while (i16 / i15 >= i12 && i17 / i15 >= i11) {
                    i15 *= 2;
                }
            }
            options.inSampleSize = i15;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap[] bitmapArr = (Bitmap[]) obj;
        super.onPostExecute(bitmapArr);
        for (Bitmap bitmap : bitmapArr) {
            if (bitmap == null) {
                return;
            }
        }
        InterfaceC31057c2 interfaceC31057c2 = this.f119834a;
        if (interfaceC31057c2 != null) {
            interfaceC31057c2.mo126663a(bitmapArr);
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String[] strArr = (String[]) objArr;
        Bitmap[] bitmapArr = new Bitmap[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            try {
                if (!new File(this.f119835b, strArr[i11].hashCode() + "").exists()) {
                    Bitmap bitmapM126686b = m126686b(strArr[i11]);
                    bitmapArr[i11] = bitmapM126686b;
                    if (bitmapM126686b == null) {
                        Bitmap bitmapM126684a = m126684a(strArr[i11]);
                        bitmapArr[i11] = bitmapM126684a;
                        m126685a(bitmapM126684a, strArr[i11]);
                    }
                } else {
                    bitmapArr[i11] = m126686b(strArr[i11]);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bitmapArr;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bitmapArr;
    }

    /* renamed from: a */
    public final void m126685a(Bitmap bitmap, String str) throws IOException {
        if (bitmap == null) {
            return;
        }
        boolean zCompress = false;
        try {
            File file = new File(this.f119835b);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f119835b, str.hashCode() + ""));
            zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        UMLog.mutlInfo(f119833d, 2, "store bitmap" + zCompress);
    }
}
