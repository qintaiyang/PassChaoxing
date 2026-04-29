package p507d7;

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
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.utils.C5659d;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutionException;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d7.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32434u {
    @WorkerThread
    /* renamed from: c */
    public static boolean m132072c(Context context, Bitmap bitmap, String str) {
        try {
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(-1);
            paint.setTextSize((int) C5659d.m18810a(context, 10.0f));
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setColor(-1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth((int) C5659d.m18810a(context, 1.0f));
            Rect rect = new Rect();
            paint.getTextBounds(str, 0, str.length(), rect);
            int iM18810a = (int) C5659d.m18810a(context, 12.0f);
            int iM18810a2 = (int) C5659d.m18810a(context, 4.0f);
            int i11 = iM18810a2 * 2;
            float fWidth = rect.width() + i11;
            float fHeight = rect.height() + i11;
            float width = bitmap.getWidth() - iM18810a;
            float height = bitmap.getHeight() - iM18810a;
            float f11 = width - fWidth;
            float f12 = height - fHeight;
            RectF rectF = new RectF(f11, f12, width, height);
            float fM18810a = C5659d.m18810a(context, 4.0f);
            canvas.drawRoundRect(rectF, fM18810a, fM18810a, paint2);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f13 = fontMetrics.descent;
            float f14 = fontMetrics.ascent;
            canvas.drawText(str, f11 + iM18810a2, (f12 + ((fHeight - (f13 - f14)) / 2.0f)) - f14, paint);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @WorkerThread
    /* renamed from: f */
    public static Uri m132075f(Context context, Uri uri, String str) throws ExecutionException, InterruptedException {
        Bitmap bitmap;
        boolean zM132072c;
        try {
            bitmap = ComponentCallbacks2C5403c.m17354E(context).mo17592t().mo17509k(uri).m17520C1().get();
            try {
                zM132072c = m132072c(context, bitmap, "AI生成");
            } catch (Exception unused) {
                zM132072c = false;
                if (bitmap != null) {
                }
                return null;
            }
        } catch (Exception unused2) {
            bitmap = null;
        }
        if (bitmap != null || !zM132072c) {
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
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return null;
            }
        } catch (Throwable th4) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            throw th4;
        }
    }

    @MainThread
    /* renamed from: e */
    public static LiveData<Bitmap> m132074e(final Context context, final Uri uri) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: d7.s
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C32434u.m132073d(context, uri);
            }
        }).execute(), new InterfaceC39210l() { // from class: d7.t
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (Bitmap) ((AiCallData) obj).getData();
            }
        });
    }

    @MainThread
    /* renamed from: g */
    public static LiveData<Uri> m132076g(final Context context, final Uri uri, final String str) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: d7.q
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C32434u.m132075f(context, uri, str);
            }
        }).execute(), new C32431r());
    }

    @WorkerThread
    /* renamed from: d */
    public static Bitmap m132073d(Context context, Uri uri) throws ExecutionException, InterruptedException {
        try {
            Bitmap bitmap = ComponentCallbacks2C5403c.m17354E(context).mo17592t().mo17509k(uri).m17520C1().get();
            m132072c(context, bitmap, "AI生成");
            return bitmap;
        } catch (Exception unused) {
            return null;
        }
    }
}
