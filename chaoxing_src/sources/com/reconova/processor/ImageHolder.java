package com.reconova.processor;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageHolder {
    public static final int RGBA8888_TYPE = 1;
    public static final int YUVSP420_TYPE = 0;
    private int height;
    private byte[] imageData;
    private int type;
    private int width;
    private int width16;
    private float time_interval = -1.0f;
    private int ratio = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class BitmapUtils {
        public static Bitmap createBitmap(String str) {
            int i11;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(str, options);
            int i12 = options.outWidth;
            if (i12 >= 4800 || (i11 = options.outHeight) >= 4800) {
                options.inSampleSize = 8;
            } else if (i12 >= 3600 || i11 >= 3600 || i12 >= 2400 || i11 >= 2400) {
                options.inSampleSize = 4;
            } else if (i12 >= 1200 || i11 >= 1200) {
                options.inSampleSize = 2;
            } else {
                options.inSampleSize = 1;
            }
            options.inJustDecodeBounds = false;
            try {
                return NBSBitmapFactoryInstrumentation.decodeFile(str, options);
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                return null;
            }
        }

        private BitmapUtils() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String getRealPathFromURI(Uri uri, Context context) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            cursorQuery.moveToFirst();
            return cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
        }
    }

    public void release() {
        this.imageData = null;
    }

    public static byte[] allocateBGR888(ImageHolder imageHolder) {
        int i11 = imageHolder.width16 * 3 * imageHolder.height;
        int i12 = imageHolder.ratio;
        return new byte[i11 / (i12 * i12)];
    }

    public static byte[] allocateGray8(ImageHolder imageHolder) {
        int i11 = imageHolder.width16 * imageHolder.height;
        int i12 = imageHolder.ratio;
        return new byte[i11 / (i12 * i12)];
    }

    private void generateWidth() {
        this.width16 = ((this.width + 15) >> 4) << 4;
    }

    public int getHeight() {
        return this.height / this.ratio;
    }

    public byte[] getImageData() {
        return this.imageData;
    }

    public int getImageType() {
        return this.type;
    }

    public int getOriginalHeight() {
        return this.height;
    }

    public int getOriginalWidth() {
        return this.width;
    }

    public int getRatio() {
        return this.ratio;
    }

    public float getTime_interval() {
        return this.time_interval;
    }

    public int getWidth() {
        return this.width / this.ratio;
    }

    public int getWidth16() {
        return this.width16 / this.ratio;
    }

    public void setImageData(byte[] bArr) {
        this.imageData = bArr;
    }

    public void setImageType(int i11) {
        this.type = i11;
    }

    public void setRatio(int i11) {
        this.ratio = i11;
    }

    public void setSize(int i11, int i12) {
        this.width = i11;
        this.height = i12;
        generateWidth();
    }

    public void setTimeInterval(float f11) {
        this.time_interval = f11;
    }

    public boolean verifyCapacityOfBGR888(byte[] bArr) {
        return bArr.length >= (this.width16 * 3) * this.height;
    }

    public boolean verifyCapacityOfGray8(byte[] bArr) {
        return bArr.length >= (this.width16 * 3) * this.height;
    }

    public ImageHolder(byte[] bArr, int i11, int i12, int i13) {
        this.imageData = bArr;
        this.width = i11;
        this.height = i12;
        this.type = i13;
        generateWidth();
    }

    public static ImageHolder createFromBitmap(Bitmap bitmap) {
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        byte[] bArr = new byte[width * height * 4];
        bitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
        return new ImageHolder(bArr, width, height, 1);
    }

    public static ImageHolder createFromImagePath(String str) {
        Bitmap bitmapCreateBitmap = BitmapUtils.createBitmap(str);
        if (bitmapCreateBitmap == null) {
            return null;
        }
        int height = bitmapCreateBitmap.getHeight();
        int width = bitmapCreateBitmap.getWidth();
        byte[] bArr = new byte[width * height * 4];
        bitmapCreateBitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
        ImageHolder imageHolder = new ImageHolder(bArr, width, height, 1);
        bitmapCreateBitmap.recycle();
        return imageHolder;
    }

    public static ImageHolder createFromUri(Uri uri, Context context) {
        return createFromImagePath(BitmapUtils.getRealPathFromURI(uri, context));
    }
}
