package com.panoramagl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.ios.structs.CGSize;
import com.panoramagl.utils.PLUtils;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLImage implements PLIImage {
    private Bitmap mBitmap;
    private int mHeight;
    private boolean mIsLoaded;
    private boolean mIsRecycled;
    private int mWidth;

    public PLImage() {
        this.mBitmap = null;
        this.mHeight = 0;
        this.mWidth = 0;
        this.mIsLoaded = false;
        this.mIsRecycled = false;
    }

    public static PLIImage joinImagesHorizontally(PLIImage pLIImage, PLIImage pLIImage2) {
        if (pLIImage == null || !pLIImage.isValid() || pLIImage2 == null || !pLIImage2.isValid()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(pLIImage.getWidth() + pLIImage2.getWidth(), pLIImage.getHeight() > pLIImage2.getHeight() ? pLIImage.getHeight() : pLIImage2.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(pLIImage.getBitmap(), 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(pLIImage2.getBitmap(), pLIImage.getWidth(), 0.0f, (Paint) null);
        canvas.save();
        return new PLImage(bitmapCreateBitmap, false);
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage assign(Bitmap bitmap, boolean z11) {
        deleteImage();
        createWithBitmap(bitmap, z11);
        return this;
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage crop(CGRect cGRect) {
        return crop(cGRect.f113211x, cGRect.f113212y, cGRect.width, cGRect.height);
    }

    @Override // com.panoramagl.PLIImage
    public Bitmap getSubImage(CGRect cGRect) {
        return getSubImage(cGRect.f113211x, cGRect.f113212y, cGRect.width, cGRect.height);
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage mirrorHorizontally() {
        return mirror(true, false);
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage mirrorVertically() {
        return mirror(false, true);
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage rotate(int i11) {
        if (i11 % 90 != 0) {
            return this;
        }
        Matrix matrix = new Matrix();
        matrix.preRotate(i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mBitmap, 0, 0, this.mWidth, this.mHeight, matrix, true);
        deleteImage();
        createWithBitmap(bitmapCreateBitmap, false);
        return this;
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage scale(CGSize cGSize) {
        return scale(cGSize.width, cGSize.height);
    }

    @Override // com.panoramagl.PLIImage
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public PLIImage m170502clone() {
        return new PLImage(this.mBitmap, true);
    }

    @Override // com.panoramagl.PLIImage
    public Bitmap cloneBitmap() {
        return Bitmap.createBitmap(this.mBitmap);
    }

    public void createWithBuffer(byte[] bArr) {
        if (bArr != null) {
            Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
            this.mBitmap = bitmapDecodeByteArray;
            this.mWidth = bitmapDecodeByteArray.getWidth();
            this.mHeight = this.mBitmap.getHeight();
            this.mIsRecycled = false;
            this.mIsLoaded = true;
        }
    }

    public void createWithPath(String str, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        this.mBitmap = bitmapDecodeFile;
        this.mWidth = bitmapDecodeFile.getWidth();
        this.mHeight = this.mBitmap.getHeight();
        this.mIsRecycled = false;
        this.mIsLoaded = true;
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage crop(int i11, int i12, int i13, int i14) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, this.mBitmap.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(this.mBitmap, new Rect(i11, i12, i11 + i13, i12 + i14), new Rect(0, 0, i13, i14), (Paint) null);
        deleteImage();
        createWithBitmap(bitmapCreateBitmap, false);
        return this;
    }

    public void deleteImage() {
        if (this.mBitmap != null) {
            if (PLUtils.getAndroidVersion() < 3.0f && !this.mBitmap.isRecycled()) {
                this.mBitmap.recycle();
            }
            this.mBitmap = null;
            this.mIsRecycled = true;
            this.mIsLoaded = false;
        }
    }

    @Override // com.panoramagl.PLIImage
    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    @Override // com.panoramagl.PLIImage
    public int getCount() {
        return this.mWidth * this.mHeight * 4;
    }

    @Override // com.panoramagl.PLIImage
    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.panoramagl.PLIImage
    public CGRect getRect() {
        return CGRect.CGRectMake(0, 0, this.mWidth, this.mHeight);
    }

    @Override // com.panoramagl.PLIImage
    public CGSize getSize() {
        return CGSize.CGSizeMake(this.mWidth, this.mHeight);
    }

    @Override // com.panoramagl.PLIImage
    public Bitmap getSubImage(int i11, int i12, int i13, int i14) {
        int[] iArr = new int[i13 * i14];
        this.mBitmap.getPixels(iArr, 0, i13, i11, i12, i13, i14);
        return Bitmap.createBitmap(iArr, 0, i13, i13, i14, this.mBitmap.getConfig());
    }

    @Override // com.panoramagl.PLIImage
    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.panoramagl.PLIImage
    public boolean isLoaded() {
        return this.mIsLoaded;
    }

    @Override // com.panoramagl.PLIImage
    public boolean isRecycled() {
        return this.mIsRecycled;
    }

    @Override // com.panoramagl.PLIImage
    public boolean isValid() {
        Bitmap bitmap = this.mBitmap;
        return (bitmap == null || bitmap.isRecycled()) ? false : true;
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage mirror(boolean z11, boolean z12) {
        Matrix matrix = new Matrix();
        matrix.preScale(z11 ? -1.0f : 1.0f, z12 ? -1.0f : 1.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mBitmap, 0, 0, this.mWidth, this.mHeight, matrix, false);
        deleteImage();
        createWithBitmap(bitmapCreateBitmap, false);
        return this;
    }

    @Override // com.panoramagl.PLIImage
    public void recycle() {
        if (this.mIsRecycled) {
            return;
        }
        deleteImage();
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage scale(int i11, int i12) {
        if (i11 >= 0 && i12 >= 0 && ((i11 != 0 || i12 != 0) && (i11 != this.mWidth || i12 != this.mHeight))) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.mBitmap, i11, i12, true);
            deleteImage();
            createWithBitmap(bitmapCreateScaledBitmap, false);
        }
        return this;
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage assign(PLIImage pLIImage, boolean z11) {
        deleteImage();
        createWithBitmap(pLIImage.getBitmap(), z11);
        return this;
    }

    public void createWithBitmap(Bitmap bitmap, boolean z11) {
        this.mWidth = bitmap.getWidth();
        this.mHeight = bitmap.getHeight();
        if (z11) {
            bitmap = Bitmap.createBitmap(bitmap);
        }
        this.mBitmap = bitmap;
        this.mIsRecycled = false;
        this.mIsLoaded = true;
    }

    public void createWithSize(int i11, int i12) {
        deleteImage();
        createWithBitmap(Bitmap.createBitmap((Bitmap) null, 0, 0, i11, i12), false);
    }

    @Override // com.panoramagl.PLIImage
    public boolean equals(PLIImage pLIImage) {
        if (pLIImage.getBitmap() == this.mBitmap) {
            return true;
        }
        if (pLIImage.getBitmap() == null || this.mBitmap == null || pLIImage.getHeight() != this.mHeight || pLIImage.getWidth() != this.mWidth) {
            return false;
        }
        ByteBuffer bits = pLIImage.getBits();
        ByteBuffer bits2 = getBits();
        for (int i11 = 0; i11 < getCount(); i11++) {
            if (bits.get() != bits2.get()) {
                return false;
            }
        }
        return true;
    }

    public void finalize() throws Throwable {
        deleteImage();
        super.finalize();
    }

    @Override // com.panoramagl.PLIImage
    public ByteBuffer getBits() {
        if (isValid()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap;
    }

    public PLImage(Bitmap bitmap) {
        this(bitmap, true);
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage assign(byte[] bArr, boolean z11) {
        deleteImage();
        createWithBuffer(bArr);
        return this;
    }

    public PLImage(Bitmap bitmap, boolean z11) {
        createWithBitmap(bitmap, z11);
    }

    public static PLIImage crop(PLIImage pLIImage, int i11, int i12, int i13, int i14) {
        Bitmap bitmap = pLIImage.getBitmap();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, bitmap.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, new Rect(i11, i12, i11 + i13, i12 + i14), new Rect(0, 0, i13, i14), (Paint) null);
        return new PLImage(bitmapCreateBitmap, false);
    }

    @Override // com.panoramagl.PLIImage
    public PLIImage rotate(float f11, float f12, float f13) {
        Matrix matrix = new Matrix();
        matrix.preRotate(f11, f12, f13);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mBitmap, 0, 0, this.mWidth, this.mHeight, matrix, true);
        deleteImage();
        createWithBitmap(bitmapCreateBitmap, false);
        return this;
    }

    public PLImage(CGSize cGSize) {
        this(cGSize.width, cGSize.height);
    }

    public PLImage(int i11, int i12) {
        createWithSize(i11, i12);
    }

    public PLImage(String str) {
        createWithPath(str, Bitmap.Config.ARGB_8888);
    }

    public PLImage(String str, Bitmap.Config config) {
        createWithPath(str, config);
    }

    public PLImage(byte[] bArr) {
        createWithBuffer(bArr);
    }
}
