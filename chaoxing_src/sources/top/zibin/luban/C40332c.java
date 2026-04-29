package top.zibin.luban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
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
public class C40332c {

    /* renamed from: a */
    public InterfaceC40333d f146918a;

    /* renamed from: b */
    public File f146919b;

    /* renamed from: c */
    public int f146920c;

    /* renamed from: d */
    public int f146921d;

    /* renamed from: e */
    public boolean f146922e;

    /* renamed from: a */
    public File m163738a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m163739b();
        Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(this.f146918a.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Checker checker = Checker.SINGLE;
        if (checker.isJPG(this.f146918a.open())) {
            bitmapDecodeStream = m163740c(bitmapDecodeStream, checker.getOrientation(this.f146918a.open()));
        }
        bitmapDecodeStream.compress(this.f146922e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        bitmapDecodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f146919b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f146919b;
    }

    /* renamed from: b */
    public final int m163739b() {
        int i11 = this.f146920c;
        if (i11 % 2 == 1) {
            i11++;
        }
        this.f146920c = i11;
        int i12 = this.f146921d;
        if (i12 % 2 == 1) {
            i12++;
        }
        this.f146921d = i12;
        int iMax = Math.max(i11, i12);
        float fMin = Math.min(this.f146920c, this.f146921d) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d11 = fMin;
            if (d11 > 0.5625d || d11 <= 0.5d) {
                return (int) Math.ceil(iMax / (1280.0d / d11));
            }
            int i13 = iMax / 1280;
            if (i13 == 0) {
                return 1;
            }
            return i13;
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
        int i14 = iMax / 1280;
        if (i14 == 0) {
            return 1;
        }
        return i14;
    }

    /* renamed from: c */
    public final Bitmap m163740c(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public C40332c(InterfaceC40333d interfaceC40333d, File file, boolean z11) throws IOException {
        this.f146919b = file;
        this.f146918a = interfaceC40333d;
        this.f146922e = z11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        NBSBitmapFactoryInstrumentation.decodeStream(interfaceC40333d.open(), null, options);
        this.f146920c = options.outWidth;
        this.f146921d = options.outHeight;
    }
}
