package com.huawei.hms.mlsdk.common;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Pair;
import com.huawei.hms.p317ml.common.utils.ImageConvertUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MLFrame {
    public static final int SCREEN_FIRST_QUADRANT = 0;
    public static final int SCREEN_FOURTH_QUADRANT = 3;
    public static final int SCREEN_SECOND_QUADRANT = 1;
    public static final int SCREEN_THIRD_QUADRANT = 2;
    private Bitmap bitmap;
    private ByteBuffer byteBuffer;
    private byte[] bytes;
    private volatile Boolean frameInit;
    private Property property;
    private int recMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Creator {
        private MLFrame frame = new MLFrame();

        public MLFrame create() {
            if (this.frame.byteBuffer == null && this.frame.bitmap == null) {
                throw new IllegalStateException("Failed to create image instance, both bitmap and byteBuffer data are not specified.");
            }
            return this.frame;
        }

        public Creator setFramePropertyExt(Property.Ext ext) {
            this.frame.acquireProperty().ext = ext;
            return this;
        }

        public Creator setItemIdentity(int i11) {
            this.frame.acquireProperty().itemIdentity = i11;
            return this;
        }

        public Creator setQuadrant(int i11) {
            this.frame.acquireProperty().quadrant = i11;
            return this;
        }

        public Creator setTimestamp(long j11) {
            this.frame.acquireProperty().timestamp = j11;
            return this;
        }

        public Creator writeByteBufferData(ByteBuffer byteBuffer, int i11, int i12, int i13) {
            if (byteBuffer == null) {
                throw new IllegalArgumentException("Parameter： data is not specified");
            }
            if (byteBuffer.capacity() < i11 * i12) {
                throw new IllegalArgumentException("Not enough capacity for image data size.");
            }
            if (i13 != 17 && i13 != 16 && i13 != 842094169) {
                throw new IllegalArgumentException("Parameter formatType:" + i13 + " is not supported");
            }
            this.frame.byteBuffer = byteBuffer;
            Property propertyAcquireProperty = this.frame.acquireProperty();
            if (propertyAcquireProperty != null) {
                propertyAcquireProperty.formatType = i13;
                propertyAcquireProperty.width = i11;
                propertyAcquireProperty.height = i12;
            }
            return this;
        }

        public Creator setBitmap(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            this.frame.bitmap = bitmap;
            Property propertyAcquireProperty = this.frame.acquireProperty();
            propertyAcquireProperty.width = width;
            propertyAcquireProperty.height = height;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Property {
        public static final int IMAGE_FORMAT_NV21 = 17;
        public static final int IMAGE_FORMAT_YV12 = 842094169;
        public static final int SCREEN_FIRST_QUADRANT = 0;
        public static final int SCREEN_FOURTH_QUADRANT = 3;
        public static final int SCREEN_SECOND_QUADRANT = 1;
        public static final int SCREEN_THIRD_QUADRANT = 2;
        private Ext ext;
        private int formatType;
        private int height;
        private int itemIdentity;
        private int quadrant;
        private long timestamp;
        private int width;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Creator {
            private Ext ext;
            private int formatType;
            private int height;
            private int itemIdentity;
            private int quadrant;
            private long timestamp;
            private int width;

            public Creator setTimestamp(int i11) {
                this.timestamp = i11;
                return this;
            }

            public Property create() {
                return new Property(this.width, this.height, this.quadrant, this.formatType, this.itemIdentity, this.timestamp, this.ext);
            }

            public Creator setExt(Ext ext) {
                this.ext = ext;
                return this;
            }

            public Creator setFormatType(int i11) {
                this.formatType = i11;
                return this;
            }

            public Creator setHeight(int i11) {
                this.height = i11;
                return this;
            }

            public Creator setItemIdentity(int i11) {
                this.itemIdentity = i11;
                return this;
            }

            public Creator setQuadrant(int i11) {
                this.quadrant = i11;
                return this;
            }

            public Creator setWidth(int i11) {
                this.width = i11;
                return this;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Ext {
            private int lensId;
            private int maxZoom;
            private Rect rect;
            private int zoom;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static class Creator {
                private int maxZoom;
                private Rect rect;
                private int lensId = 0;
                private int zoom = 0;

                public Ext build() {
                    return new Ext(this.lensId, this.zoom, this.maxZoom, this.rect);
                }

                public Creator setLensId(int i11) {
                    this.lensId = i11;
                    return this;
                }

                public Creator setMaxZoom(int i11) {
                    this.maxZoom = i11;
                    return this;
                }

                public Creator setRect(Rect rect) {
                    this.rect = rect;
                    return this;
                }

                public Creator setZoom(int i11) {
                    this.zoom = i11;
                    return this;
                }
            }

            private Ext(int i11, int i12, int i13, Rect rect) {
                this.lensId = i11;
                this.zoom = i12;
                this.maxZoom = i13;
                this.rect = rect;
            }

            public int getLensId() {
                return this.lensId;
            }

            public int getMaxZoom() {
                return this.maxZoom;
            }

            public Rect getRect() {
                return this.rect;
            }

            public int getZoom() {
                return this.zoom;
            }
        }

        public Property() {
            this.quadrant = 0;
            this.formatType = -1;
            this.itemIdentity = -1;
            this.ext = new Ext.Creator().build();
        }

        public Ext getExt() {
            return this.ext;
        }

        public int getFormatType() {
            return this.formatType;
        }

        public int getHeight() {
            return this.height;
        }

        public int getItemIdentity() {
            return this.itemIdentity;
        }

        public int getQuadrant() {
            return this.quadrant;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public int getWidth() {
            return this.width;
        }

        public void resetWidthAndHeight() {
            if (this.quadrant % 2 != 0) {
                int i11 = this.width;
                this.width = this.height;
                this.height = i11;
            }
            this.quadrant = 0;
        }

        public Property(Property property) {
            this.quadrant = 0;
            this.formatType = -1;
            this.itemIdentity = -1;
            this.width = property.getWidth();
            this.height = property.getHeight();
            this.formatType = property.getFormatType();
            this.quadrant = property.getQuadrant();
            this.itemIdentity = property.getItemIdentity();
            this.timestamp = property.getTimestamp();
            this.ext = property.getExt();
        }

        private Property(int i11, int i12, int i13, int i14, int i15, long j11, Ext ext) {
            this.width = i11;
            this.height = i12;
            this.quadrant = i13;
            this.formatType = i14;
            this.itemIdentity = i15;
            this.timestamp = j11;
            this.ext = ext;
        }
    }

    public MLFrame() {
        this.frameInit = Boolean.FALSE;
        this.property = new Property();
        this.byteBuffer = null;
        this.bitmap = null;
    }

    public final synchronized MLFrame getFrame(boolean z11, boolean z12) {
        try {
            if (this.frameInit.booleanValue()) {
                return this;
            }
            if (!z11 && this.byteBuffer != null) {
                int formatType = this.property.getFormatType();
                if (z12 && formatType != 17) {
                    if (formatType == 842094169) {
                        this.byteBuffer = ByteBuffer.wrap(ImageConvertUtils.byteToNv21(ImageConvertUtils.buffer2Byte(this.byteBuffer)));
                    }
                    Property.Creator creator = new Property.Creator();
                    creator.setFormatType(17).setWidth(this.property.getWidth()).setHeight(this.property.getHeight()).setQuadrant(this.property.getQuadrant());
                    this.property = creator.create();
                    this.frameInit = Boolean.TRUE;
                    return this;
                }
                this.frameInit = Boolean.TRUE;
                return this;
            }
            this.bitmap = getPreviewBitmap();
            this.property = new Creator().setBitmap(readBitmap()).create().property;
            this.frameInit = Boolean.TRUE;
            return this;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static MLFrame fromBitmap(Bitmap bitmap) {
        return new MLFrame(bitmap);
    }

    public static MLFrame fromByteArray(byte[] bArr, Property property) {
        return new MLFrame(bArr, property);
    }

    public static MLFrame fromByteBuffer(ByteBuffer byteBuffer, Property property) {
        return new MLFrame(byteBuffer, property);
    }

    public static MLFrame fromFilePath(Context context, Uri uri) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Parameter context is mandatory");
        }
        if (uri == null) {
            throw new IllegalArgumentException("Parameter uri is mandatory");
        }
        Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
        if (bitmap != null) {
            return new MLFrame(bitmap);
        }
        throw new NullPointerException("Failed to load bitmap from uri");
    }

    private Pair<Integer, Integer> getPreviewSize() {
        Property property = this.property;
        if (property == null) {
            return null;
        }
        if (property.getItemIdentity() == -1) {
            return Pair.create(Integer.valueOf(wrapBitmap().getWidth()), Integer.valueOf(wrapBitmap().getHeight()));
        }
        boolean z11 = true;
        if (this.property.getQuadrant() != 1 && this.property.getQuadrant() != 3) {
            z11 = false;
        }
        Property property2 = this.property;
        return Pair.create(Integer.valueOf(z11 ? property2.getHeight() : property2.getWidth()), Integer.valueOf(z11 ? this.property.getWidth() : this.property.getHeight()));
    }

    public static Bitmap rotate(Bitmap bitmap, int i11) {
        if (i11 < 0 || i11 > 3) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Invalid quadrant: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i11 * 90);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private final Bitmap wrapBitmap() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            return bitmap;
        }
        if (this.property != null) {
            try {
                byte[] bArrWrapJpeg = wrapJpeg(false);
                Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrWrapJpeg, 0, bArrWrapJpeg.length);
                if (this.property.getQuadrant() != 0) {
                    bitmapDecodeByteArray = rotate(bitmapDecodeByteArray, this.property.getQuadrant());
                }
                this.bitmap = bitmapDecodeByteArray;
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.bitmap;
    }

    public ByteBuffer acquireGrayByteBuffer() {
        ByteBuffer byteBuffer = this.byteBuffer;
        if (byteBuffer != null && this.property != null) {
            ImageConvertUtils.nv21ToGray(byteBuffer.array(), this.property.width, this.property.height);
        }
        return this.byteBuffer;
    }

    public Property acquireProperty() {
        return this.property;
    }

    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }

    public Bitmap getPreviewBitmap() {
        if (this.bytes == null && this.byteBuffer == null && this.bitmap == null) {
            throw new IllegalStateException("At least one of bytes, byteBuffer or bitmap should be not null");
        }
        return wrapBitmap();
    }

    public int getRecMode() {
        return this.recMode;
    }

    public final void initialize() {
        ByteBuffer byteBuffer = this.byteBuffer;
        if (byteBuffer != null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
            byteBuffer.rewind();
            byteBufferAllocate.put(byteBuffer);
            byteBuffer.rewind();
            byteBufferAllocate.flip();
            this.byteBuffer = byteBufferAllocate;
        }
    }

    public Bitmap readBitmap() {
        return this.bitmap;
    }

    public void setRecMode(int i11) {
        this.recMode = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] wrapJpeg(boolean z11) throws IOException {
        byte[] bArrNv21ToJpeg;
        byte[] bArr = this.bytes;
        if (bArr != null) {
            return bArr;
        }
        if (this.byteBuffer != null) {
            int formatType = this.property.getFormatType();
            if (!isSupportedYuvFormat(formatType)) {
                throw new IllegalStateException("Only support NV21 or YV12");
            }
            if (!z11 || this.property.getQuadrant() == 0) {
                byte[] bArrBuffer2Byte = ImageConvertUtils.buffer2Byte(this.byteBuffer);
                if (842094169 == formatType) {
                    bArrBuffer2Byte = ImageConvertUtils.byteToNv21(bArrBuffer2Byte);
                }
                bArrNv21ToJpeg = ImageConvertUtils.nv21ToJpeg(bArrBuffer2Byte, this.property.getWidth(), this.property.getHeight());
                if (this.property.getQuadrant() == 0) {
                    this.bytes = bArrNv21ToJpeg;
                }
            } else {
                bArrNv21ToJpeg = null;
            }
        }
        if (bArrNv21ToJpeg != null) {
            return bArrNv21ToJpeg;
        }
        byte[] bArrBitmap2Jpeg = ImageConvertUtils.bitmap2Jpeg(wrapBitmap(), 100);
        this.bytes = bArrBitmap2Jpeg;
        return bArrBitmap2Jpeg;
    }

    @TargetApi(19)
    public static MLFrame fromMediaImage(Image image, int i11) {
        MLFrame mLFrame;
        Image.Plane plane;
        int format = image.getFormat();
        if (format != 256 && format != 35) {
            throw new IllegalArgumentException("Unsupported format: " + image.getFormat() + ", Only JPEG and YUV_420_888 are supported");
        }
        if (format == 256) {
            Image.Plane[] planes = image.getPlanes();
            if (planes != null && planes.length == 1 && (plane = planes[0]) != null && plane.getBuffer() != null) {
                ByteBuffer buffer = planes[0].getBuffer();
                int iRemaining = buffer.remaining();
                byte[] bArr = new byte[iRemaining];
                buffer.get(bArr);
                if (i11 != 0) {
                    mLFrame = new MLFrame(rotate(NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, iRemaining), i11));
                } else {
                    mLFrame = new MLFrame(bArr);
                }
            } else {
                mLFrame = null;
            }
        } else {
            Property.Creator creator = new Property.Creator();
            creator.setFormatType(17).setWidth(image.getWidth()).setHeight(image.getHeight()).setQuadrant(i11);
            mLFrame = new MLFrame(ImageConvertUtils.getDataFromImage(image, 2), creator.create());
        }
        if (mLFrame != null) {
            return mLFrame;
        }
        throw new IllegalStateException("Failed to create frame from media image.");
    }

    private boolean isSupportedYuvFormat(int i11) {
        if (i11 != 842094169 && i11 != 17) {
            return false;
        }
        return true;
    }

    public final Pair<byte[], Float> create(int i11, int i12) throws IOException {
        byte[] bArrBitmap2Jpeg;
        if (getPreviewSize() == null) {
            return null;
        }
        int iIntValue = ((Integer) getPreviewSize().first).intValue();
        int iIntValue2 = ((Integer) getPreviewSize().second).intValue();
        float fMin = Math.min(i11 / iIntValue, i12 / iIntValue2);
        float f11 = 1.0f;
        if (fMin >= 1.0f) {
            bArrBitmap2Jpeg = wrapJpeg(true);
        } else {
            Matrix matrix = new Matrix();
            matrix.postScale(fMin, fMin);
            f11 = fMin;
            bArrBitmap2Jpeg = ImageConvertUtils.bitmap2Jpeg(Bitmap.createBitmap(wrapBitmap(), 0, 0, iIntValue, iIntValue2, matrix, true), 100);
        }
        return Pair.create(bArrBitmap2Jpeg, Float.valueOf(f11));
    }

    private MLFrame(ByteBuffer byteBuffer, Property property) {
        this.frameInit = Boolean.FALSE;
        this.byteBuffer = byteBuffer;
        this.property = property == null ? new Property() : property;
    }

    private MLFrame(byte[] bArr, Property property) {
        this(ByteBuffer.wrap(bArr), property);
    }

    private MLFrame(Bitmap bitmap) {
        this.frameInit = Boolean.FALSE;
        this.bitmap = bitmap;
    }

    private MLFrame(Bitmap bitmap, Property property) {
        this.frameInit = Boolean.FALSE;
        this.bitmap = bitmap;
        this.property = property == null ? new Property() : property;
    }

    private MLFrame(byte[] bArr) {
        this.frameInit = Boolean.FALSE;
        this.bytes = bArr;
    }
}
