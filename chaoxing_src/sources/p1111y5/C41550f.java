package p1111y5;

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
import p1146z5.C41874a;
import p1146z5.C41875b;
import p1146z5.C41876c;
import p674j5.C35052d;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: y5.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41550f {

    /* renamed from: a */
    public static String f150943a = "firefly_share";

    /* renamed from: b */
    public static String f150944b = "message_to_write_note";

    /* renamed from: c */
    public static String f150945c = "firefly_share_title";

    /* renamed from: d */
    public static String f150946d = "firefly_share_content";

    @WorkerThread
    /* renamed from: e */
    public static boolean m168098e(Context context, List<C41876c> shotList, C41874a compose, File file) {
        Bitmap bitmapDecodeFile;
        String strM168109b = C41551g.m168109b(context, C41551g.f150948b);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(compose.m169311d(), compose.m169310c(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        canvas.drawColor(-657672);
        int iM169308a = compose.m169308a();
        int iM169309b = compose.m169309b();
        for (C41876c c41876c : shotList) {
            File file2 = new File(strM168109b, C41551g.m168112e(c41876c.f151976a));
            if (file2.exists()) {
                if (TextUtils.equals("share_tag", c41876c.f151976a)) {
                    iM169309b = (compose.m169310c() - (compose.m169309b() * 3)) - c41876c.f151979d;
                    bitmapDecodeFile = m168106m(context, c41876c, compose);
                } else {
                    bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file2.getAbsolutePath());
                }
                canvas.drawBitmap(bitmapDecodeFile, iM169308a, iM169309b, paint);
                iM169309b += bitmapDecodeFile.getHeight() + compose.m169309b();
                bitmapDecodeFile.recycle();
            }
        }
        return m168102i(bitmapCreateBitmap, file);
    }

    @WorkerThread
    /* renamed from: i */
    public static boolean m168102i(Bitmap bitmap, File file) {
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
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (bitmap == null || bitmap.isRecycled()) {
                    return false;
                }
                bitmap.recycle();
                return false;
            }
        } catch (Throwable th4) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th4;
        }
    }

    /* renamed from: j */
    public static void m168103j(final Bitmap bitmap, final File file) {
        C38902a.m158854c(new InterfaceC38904c() { // from class: y5.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(C41550f.m168102i(bitmap, file));
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    @WorkerThread
    /* renamed from: k */
    public static String m168104k(List<AbstractC40454m> messageList) {
        StringBuilder sb2 = new StringBuilder();
        String userName = AiAccountManager.m18917c().m18919d().getUserName();
        for (AbstractC40454m abstractC40454m : messageList) {
            String strMo19434v0 = abstractC40454m.mo19434v0();
            if (!TextUtils.isEmpty(strMo19434v0)) {
                sb2.append(abstractC40454m instanceof AbstractC40445d ? userName : "萤火虫");
                sb2.append("：");
                sb2.append(strMo19434v0);
                sb2.append("\n\n");
            }
        }
        return sb2.toString();
    }

    /* renamed from: l */
    public static LiveData<String> m168105l(final List<AbstractC40454m> messageList) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: y5.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41550f.m168104k(messageList);
            }
        }).execute(), new C35052d());
    }

    /* renamed from: n */
    public static boolean m168107n(File file, String content) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(content.getBytes(StandardCharsets.UTF_8));
                fileOutputStream.close();
                return true;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    public static LiveData<AiCallData<Boolean>> m168099f(Context context, final List<C41876c> shotList, final C41874a compose, final File file) {
        final Context applicationContext = context.getApplicationContext();
        return C38902a.m158854c(new InterfaceC38904c() { // from class: y5.c
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(C41550f.m168098e(applicationContext, shotList, compose, file));
            }
        }).execute();
    }

    @WorkerThread
    /* renamed from: g */
    public static C41875b m168100g(Context context, List<AbstractC40454m> messageList) {
        String strM168104k = m168104k(messageList);
        File file = new File(C41551g.m168109b(context.getApplicationContext(), null), C41551g.m168111d());
        if (!m168107n(file, strM168104k)) {
            return null;
        }
        C41875b c41875b = new C41875b();
        c41875b.m169319f(UUID.randomUUID().toString());
        c41875b.m169317d(strM168104k);
        c41875b.m169318e(file);
        return c41875b;
    }

    /* renamed from: h */
    public static LiveData<C41875b> m168101h(Context context, final List<AbstractC40454m> messageList) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: y5.d
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41550f.m168100g(applicationContext, messageList);
            }
        }).execute(), new InterfaceC39210l() { // from class: y5.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (C41875b) ((AiCallData) obj).getData();
            }
        });
    }

    /* renamed from: m */
    public static Bitmap m168106m(Context context, C41876c shareShot, C41874a compose) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(compose.m169311d() - (compose.m169308a() * 2), shareShot.f151979d + (compose.m169309b() * 3), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-657672);
        Paint paint = new Paint();
        paint.setColor(-1775377);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(3.0f);
        canvas.drawLine(0.0f, compose.m169309b(), compose.m169311d() - (compose.m169308a() * 2), r7 + 3, paint);
        canvas.drawBitmap(NBSBitmapFactoryInstrumentation.decodeFile(new File(C41551g.m168109b(context, C41551g.f150948b), C41551g.m168112e(shareShot.f151976a)).getAbsolutePath()), 0.0f, r7 + compose.m169309b(), paint);
        return bitmapCreateBitmap;
    }
}
