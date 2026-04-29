package top.zibin.luban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: top.zibin.luban.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7333c {

    /* renamed from: a */
    public InterfaceC7334d f22854a;

    /* renamed from: b */
    public File f22855b;

    /* renamed from: c */
    public int f22856c;

    /* renamed from: d */
    public int f22857d;

    /* renamed from: e */
    public boolean f22858e;

    /* renamed from: a */
    public File m24493a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m24494b();
        Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(this.f22854a.open(), (Rect) null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Checker checker = Checker.SINGLE;
        if (checker.isJPG(this.f22854a.open())) {
            bitmapDecodeStream = m24495c(bitmapDecodeStream, checker.getOrientation(this.f22854a.open()));
        }
        bitmapDecodeStream.compress(this.f22858e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        bitmapDecodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f22855b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f22855b;
    }

    /* renamed from: b */
    public final int m24494b() {
        int i9 = this.f22856c;
        if (i9 % 2 == 1) {
            i9++;
        }
        this.f22856c = i9;
        int i10 = this.f22857d;
        if (i10 % 2 == 1) {
            i10++;
        }
        this.f22857d = i10;
        int iMax = Math.max(i9, i10);
        float fMin = Math.min(this.f22856c, this.f22857d) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d10 = fMin;
            if (d10 > 0.5625d || d10 <= 0.5d) {
                return (int) Math.ceil(iMax / (1280.0d / d10));
            }
            int i11 = iMax / 1280;
            if (i11 == 0) {
                return 1;
            }
            return i11;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax > 4990 && iMax < 10240) {
            return 4;
        }
        int i12 = iMax / 1280;
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    /* renamed from: c */
    public final Bitmap m24495c(Bitmap bitmap, int i9) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i9);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public C7333c(InterfaceC7334d interfaceC7334d, File file, boolean z9) throws IOException {
        this.f22855b = file;
        this.f22854a = interfaceC7334d;
        this.f22858e = z9;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        NBSBitmapFactoryInstrumentation.decodeStream(interfaceC7334d.open(), (Rect) null, options);
        this.f22856c = options.outWidth;
        this.f22857d = options.outHeight;
    }
}
