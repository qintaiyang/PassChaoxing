package p929rq;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@SuppressLint({"NewApi"})
/* renamed from: rq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39593a {

    /* renamed from: f */
    public static final String f143680f = "BitmapData";

    /* renamed from: g */
    public static final int f143681g = 0;

    /* renamed from: h */
    public static final int f143682h = 1;

    /* renamed from: b */
    public Bitmap f143684b;

    /* renamed from: c */
    public byte[] f143685c;

    /* renamed from: d */
    public BitmapFactory.Options f143686d;

    /* renamed from: a */
    public int f143683a = 1;

    /* renamed from: e */
    public PointF f143687e = new PointF(-1.0f, -1.0f);

    /* renamed from: a */
    public final byte[] m160618a(Bitmap bitmap) throws IOException {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        bitmap.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e11) {
            Log.e("BitmapData", "bitmapToData-OutputStream close error:" + e11.toString());
            return byteArray;
        }
    }

    /* renamed from: b */
    public void m160619b() {
        Bitmap bitmap = this.f143684b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f143684b.recycle();
            this.f143684b = null;
        }
        this.f143685c = null;
    }

    /* renamed from: c */
    public final Bitmap m160620c(byte[] imgData) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int length = imgData.length;
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inPurgeable = true;
        options.inMutable = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        System.gc();
        this.f143684b = NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
        System.gc();
        return this.f143684b;
    }

    /* renamed from: d */
    public Bitmap m160621d() {
        if (this.f143683a == 0) {
            return this.f143684b;
        }
        byte[] bArr = this.f143685c;
        if (bArr != null) {
            return m160620c(bArr);
        }
        Bitmap bitmap = this.f143684b;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return this.f143684b;
    }

    /* renamed from: e */
    public byte[] m160622e() {
        return this.f143683a == 1 ? this.f143685c : m160618a(this.f143684b);
    }

    /* renamed from: f */
    public final BitmapFactory.Options m160623f(byte[] imgData) {
        if (imgData == null) {
            return null;
        }
        int length = imgData.length;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inDither = false;
        options.inPurgeable = true;
        options.inMutable = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
        return options;
    }

    /* renamed from: g */
    public boolean m160624g() {
        return this.f143683a == 1 ? this.f143685c == null : this.f143684b == null;
    }

    /* renamed from: h */
    public boolean m160625h() {
        return this.f143683a == 1;
    }

    /* renamed from: i */
    public void m160626i() {
        Bitmap bitmap;
        if (this.f143683a != 0 || (bitmap = this.f143684b) == null) {
            return;
        }
        m160628k(m160618a(bitmap));
    }

    /* renamed from: j */
    public void m160627j(Bitmap mBitmap) {
        this.f143684b = mBitmap;
        this.f143683a = 0;
        this.f143685c = null;
    }

    /* renamed from: k */
    public void m160628k(byte[] mBitmapData) {
        this.f143685c = mBitmapData;
        this.f143683a = 1;
        Bitmap bitmap = this.f143684b;
        if (bitmap != null) {
            bitmap.recycle();
            this.f143684b = null;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BitmapData [dataType=");
        sb2.append(this.f143683a);
        sb2.append(", mBitmapDataLength=");
        byte[] bArr = this.f143685c;
        sb2.append(bArr == null ? "0" : String.valueOf(bArr.length));
        sb2.append(", maxSize=");
        sb2.append(this.f143687e.x);
        sb2.append(",");
        sb2.append(this.f143687e.y);
        sb2.append("]");
        return sb2.toString();
    }
}
