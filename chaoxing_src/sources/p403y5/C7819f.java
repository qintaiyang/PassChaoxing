package p403y5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.AiEmptyObserver;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import p247j5.C6078d;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p413z5.C7906a;
import p413z5.C7907b;
import p413z5.C7908c;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: y5.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7819f {

    /* renamed from: a */
    public static String f24265a = "firefly_share";

    /* renamed from: b */
    public static String f24266b = "message_to_write_note";

    /* renamed from: c */
    public static String f24267c = "firefly_share_title";

    /* renamed from: d */
    public static String f24268d = "firefly_share_content";

    @WorkerThread
    /* renamed from: e */
    public static boolean m25815e(Context context, List<C7908c> shotList, C7906a compose, File file) {
        Bitmap bitmapDecodeFile;
        String strM25826b = C7820g.m25826b(context, C7820g.f24270b);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(compose.m26123d(), compose.m26122c(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        canvas.drawColor(-657672);
        int iM26120a = compose.m26120a();
        int iM26121b = compose.m26121b();
        for (C7908c c7908c : shotList) {
            File file2 = new File(strM25826b, C7820g.m25829e(c7908c.f24699a));
            if (file2.exists()) {
                if (TextUtils.equals("share_tag", c7908c.f24699a)) {
                    iM26121b = (compose.m26122c() - (compose.m26121b() * 3)) - c7908c.f24702d;
                    bitmapDecodeFile = m25823m(context, c7908c, compose);
                } else {
                    bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file2.getAbsolutePath());
                }
                canvas.drawBitmap(bitmapDecodeFile, iM26120a, iM26121b, paint);
                iM26121b += bitmapDecodeFile.getHeight() + compose.m26121b();
                bitmapDecodeFile.recycle();
            }
        }
        return m25819i(bitmapCreateBitmap, file);
    }

    @WorkerThread
    /* renamed from: i */
    public static boolean m25819i(Bitmap bitmap, File file) {
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (bitmap == null || bitmap.isRecycled()) {
                    return false;
                }
                bitmap.recycle();
                return false;
            }
        } catch (Throwable th3) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th3;
        }
    }

    /* renamed from: j */
    public static void m25820j(final Bitmap bitmap, final File file) {
        C6610a.m21747c(new InterfaceC6612c() { // from class: y5.b
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(C7819f.m25819i(bitmap, file));
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    @WorkerThread
    /* renamed from: k */
    public static String m25821k(List<AbstractC7384m> messageList) {
        StringBuilder sb = new StringBuilder();
        String userName = AiAccountManager.m15657c().m15659d().getUserName();
        for (AbstractC7384m abstractC7384m : messageList) {
            String strMo16174v0 = abstractC7384m.mo16174v0();
            if (!TextUtils.isEmpty(strMo16174v0)) {
                sb.append(abstractC7384m instanceof AbstractC7375d ? userName : "萤火虫");
                sb.append("：");
                sb.append(strMo16174v0);
                sb.append("\n\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: l */
    public static LiveData<String> m25822l(final List<AbstractC7384m> messageList) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: y5.a
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7819f.m25821k(messageList);
            }
        }).execute(), new C6078d());
    }

    /* renamed from: n */
    public static boolean m25824n(File file, String content) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(content.getBytes(StandardCharsets.UTF_8));
                fileOutputStream.close();
                return true;
            } finally {
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    public static LiveData<AiCallData<Boolean>> m25816f(Context context, final List<C7908c> shotList, final C7906a compose, final File file) {
        final Context applicationContext = context.getApplicationContext();
        return C6610a.m21747c(new InterfaceC6612c() { // from class: y5.c
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(C7819f.m25815e(applicationContext, shotList, compose, file));
            }
        }).execute();
    }

    @WorkerThread
    /* renamed from: g */
    public static C7907b m25817g(Context context, List<AbstractC7384m> messageList) {
        String strM25821k = m25821k(messageList);
        File file = new File(C7820g.m25826b(context.getApplicationContext(), null), C7820g.m25828d());
        if (!m25824n(file, strM25821k)) {
            return null;
        }
        C7907b c7907b = new C7907b();
        c7907b.m26131f(UUID.randomUUID().toString());
        c7907b.m26129d(strM25821k);
        c7907b.m26130e(file);
        return c7907b;
    }

    /* renamed from: h */
    public static LiveData<C7907b> m25818h(Context context, final List<AbstractC7384m> messageList) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: y5.d
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7819f.m25817g(applicationContext, messageList);
            }
        }).execute(), new l() { // from class: y5.e
            public final Object invoke(Object obj) {
                return (C7907b) ((AiCallData) obj).getData();
            }
        });
    }

    /* renamed from: m */
    public static Bitmap m25823m(Context context, C7908c shareShot, C7906a compose) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(compose.m26123d() - (compose.m26120a() * 2), shareShot.f24702d + (compose.m26121b() * 3), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-657672);
        Paint paint = new Paint();
        paint.setColor(-1775377);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(3.0f);
        canvas.drawLine(0.0f, compose.m26121b(), compose.m26123d() - (compose.m26120a() * 2), r7 + 3, paint);
        canvas.drawBitmap(NBSBitmapFactoryInstrumentation.decodeFile(new File(C7820g.m25826b(context, C7820g.f24270b), C7820g.m25829e(shareShot.f24699a)).getAbsolutePath()), 0.0f, r7 + compose.m26121b(), paint);
        return bitmapCreateBitmap;
    }
}
