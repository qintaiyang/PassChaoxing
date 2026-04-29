package com.chaoxing.reader.document;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BitmapData {
    private static final int DATA_TYPE_BITMAP = 0;
    private static final int DATA_TYPE_BYTES = 1;
    public static final String TAG = "BitmapData";
    private Bitmap mBitmap;
    private byte[] mBitmapData;
    public BitmapFactory.Options mBitmapOptions;
    private int dataType = 1;
    public PointF maxSize = new PointF(-1.0f, -1.0f);

    private byte[] bitmapToData(Bitmap bitmap) throws IOException {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        bitmap.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e11) {
            C6335d.m22919d().mo22908e("BitmapData", "bitmapToData-OutputStream close error:", e11);
            return byteArray;
        }
    }

    private Bitmap decodeBitmapByArray(byte[] imgData) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int length = imgData.length;
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inPurgeable = true;
        options.inMutable = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        System.gc();
        this.mBitmap = NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
        System.gc();
        return this.mBitmap;
    }

    private BitmapFactory.Options getBitmapOptions(byte[] imgData) {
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

    public void clearData() {
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mBitmap.recycle();
            this.mBitmap = null;
        }
        this.mBitmapData = null;
    }

    public Bitmap getBitmap() {
        if (this.dataType == 0) {
            return this.mBitmap;
        }
        byte[] bArr = this.mBitmapData;
        if (bArr != null) {
            return decodeBitmapByArray(bArr);
        }
        Bitmap bitmap = this.mBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return this.mBitmap;
    }

    public byte[] getBitmapData() {
        return this.dataType == 1 ? this.mBitmapData : bitmapToData(this.mBitmap);
    }

    public boolean isEmpty() {
        return this.dataType == 1 ? this.mBitmapData == null : this.mBitmap == null;
    }

    public boolean isStoreBytes() {
        return this.dataType == 1;
    }

    public void saveAsBitmapData() {
        Bitmap bitmap;
        if (this.dataType != 0 || (bitmap = this.mBitmap) == null) {
            return;
        }
        setBitmapData(bitmapToData(bitmap));
    }

    public void setBitmap(Bitmap mBitmap) {
        this.mBitmap = mBitmap;
        this.dataType = 0;
        this.mBitmapData = null;
    }

    public void setBitmapData(byte[] mBitmapData) {
        this.mBitmapData = mBitmapData;
        this.dataType = 1;
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mBitmap = null;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BitmapData [dataType=");
        sb2.append(this.dataType);
        sb2.append(", mBitmapDataLength=");
        byte[] bArr = this.mBitmapData;
        sb2.append(bArr == null ? "0" : String.valueOf(bArr.length));
        sb2.append(", maxSize=");
        sb2.append(this.maxSize.x);
        sb2.append(",");
        sb2.append(this.maxSize.y);
        sb2.append("]");
        return sb2.toString();
    }
}
