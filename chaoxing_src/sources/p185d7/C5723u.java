package p185d7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.utils.C5133d;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutionException;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d7.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5723u {
    @WorkerThread
    /* renamed from: c */
    public static boolean m19237c(Context context, Bitmap bitmap, String str) {
        try {
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(-1);
            paint.setTextSize((int) C5133d.m15540a(context, 10.0f));
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setColor(-1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth((int) C5133d.m15540a(context, 1.0f));
            Rect rect = new Rect();
            paint.getTextBounds(str, 0, str.length(), rect);
            int iM15540a = (int) C5133d.m15540a(context, 12.0f);
            int iM15540a2 = (int) C5133d.m15540a(context, 4.0f);
            int i9 = iM15540a2 * 2;
            float fWidth = rect.width() + i9;
            float fHeight = rect.height() + i9;
            float width = bitmap.getWidth() - iM15540a;
            float height = bitmap.getHeight() - iM15540a;
            float f10 = width - fWidth;
            float f11 = height - fHeight;
            RectF rectF = new RectF(f10, f11, width, height);
            float fM15540a = C5133d.m15540a(context, 4.0f);
            canvas.drawRoundRect(rectF, fM15540a, fM15540a, paint2);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f12 = fontMetrics.descent;
            float f13 = fontMetrics.ascent;
            canvas.drawText(str, f10 + iM15540a2, (f11 + ((fHeight - (f12 - f13)) / 2.0f)) - f13, paint);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    @WorkerThread
    /* renamed from: f */
    public static Uri m19240f(Context context, Uri uri, String str) throws ExecutionException, InterruptedException {
        Bitmap bitmap;
        boolean zM19237c;
        try {
            bitmap = ComponentCallbacks2C4877c.m14084E(context).m14322t().mo14239k(uri).m14250C1().get();
            try {
                zM19237c = m19237c(context, bitmap, "AI生成");
            } catch (Exception unused) {
                zM19237c = false;
                if (bitmap != null) {
                }
                return null;
            }
        } catch (Exception unused2) {
            bitmap = null;
        }
        if (bitmap != null || !zM19237c) {
            return null;
        }
        File file = new File(str);
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    Uri uriFromFile = Uri.fromFile(file);
                    fileOutputStream.close();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    return uriFromFile;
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
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return null;
            }
        } catch (Throwable th3) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th3;
        }
    }

    @MainThread
    /* renamed from: e */
    public static LiveData<Bitmap> m19239e(final Context context, final Uri uri) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: d7.s
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5723u.m19238d(context, uri);
            }
        }).execute(), new l() { // from class: d7.t
            public final Object invoke(Object obj) {
                return (Bitmap) ((AiCallData) obj).getData();
            }
        });
    }

    @MainThread
    /* renamed from: g */
    public static LiveData<Uri> m19241g(final Context context, final Uri uri, final String str) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: d7.q
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5723u.m19240f(context, uri, str);
            }
        }).execute(), new C5720r());
    }

    @WorkerThread
    /* renamed from: d */
    public static Bitmap m19238d(Context context, Uri uri) throws ExecutionException, InterruptedException {
        try {
            Bitmap bitmap = ComponentCallbacks2C4877c.m14084E(context).m14322t().mo14239k(uri).m14250C1().get();
            m19237c(context, bitmap, "AI生成");
            return bitmap;
        } catch (Exception unused) {
            return null;
        }
    }
}
