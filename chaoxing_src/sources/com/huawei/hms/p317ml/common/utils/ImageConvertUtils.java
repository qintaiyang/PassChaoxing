package com.huawei.hms.p317ml.common.utils;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ImageConvertUtils {
    public static final int INDEX_PLANE_U = 1;
    public static final int INDEX_PLANE_V = 2;
    public static final int INDEX_PLANE_Y = 0;
    private static final ImageConvertUtils INSTANCE = new ImageConvertUtils();
    public static final int YUV_FORMAT_I420 = 1;
    public static final int YUV_FORMAT_NV21 = 2;

    public static byte[] byteToNv21(byte[] bArr) {
        int length = bArr.length;
        int i11 = (length * 2) / 3;
        int i12 = length - i11;
        int i13 = length / 6;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 % 2 == 0) {
                bArr2[i11 + i14] = bArr[(i14 / 2) + i11];
            } else {
                bArr2[i11 + i14] = bArr[i11 + i13 + (i14 / 2)];
            }
        }
        return bArr2;
    }

    private static void checkFormat(Image image, int i11) {
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("only support YUV_FORMAT_I420 and YUV_FORMAT_NV21");
        }
        if (isImageFormatSupported(image)) {
            return;
        }
        throw new RuntimeException("can't convert Image to byte array, format " + image.getFormat());
    }

    private static int getOutputStride(int i11, int i12) {
        return (i11 == 0 || i12 == 1) ? 1 : 2;
    }

    public static byte[] nv21ToJpeg(byte[] bArr, int i11, int i12) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                new YuvImage(bArr, 17, i11, i12, null).compressToJpeg(new Rect(0, 0, i11, i12), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (IOException unused) {
            return new byte[0];
        }
    }

    private static byte[] argbToNv21(int[] iArr, int i11, int i12) {
        int i13 = i11 * i12;
        int i14 = (i13 * 3) / 2;
        byte[] bArr = new byte[i14];
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < i12; i17++) {
            int i18 = 0;
            while (i18 < i11) {
                int i19 = iArr[i16];
                int i21 = (16711680 & i19) >> 16;
                int i22 = (65280 & i19) >> 8;
                int i23 = 255;
                int i24 = i19 & 255;
                int i25 = (((((i21 * 66) + (i22 * InterfaceC32369r.f125233q0)) + (i24 * 25)) + 128) >> 8) + 16;
                int i26 = (((((i21 * (-38)) - (i22 * 74)) + (i24 * 112)) + 128) >> 8) + 128;
                int i27 = (((((i21 * 112) - (i22 * 94)) - (i24 * 18)) + 128) >> 8) + 128;
                int i28 = i15 + 1;
                if (i25 < 0) {
                    i25 = 0;
                } else if (i25 > 255) {
                    i25 = 255;
                }
                bArr[i15] = (byte) i25;
                if (i17 % 2 == 0 && i16 % 2 == 0 && i13 < i14 - 2) {
                    int i29 = i13 + 1;
                    if (i27 < 0) {
                        i27 = 0;
                    } else if (i27 > 255) {
                        i27 = 255;
                    }
                    bArr[i13] = (byte) i27;
                    i13 += 2;
                    if (i26 < 0) {
                        i23 = 0;
                    } else if (i26 <= 255) {
                        i23 = i26;
                    }
                    bArr[i29] = (byte) i23;
                }
                i16++;
                i18++;
                i15 = i28;
            }
        }
        return bArr;
    }

    public static byte[] bitmap2Jpeg(Bitmap bitmap, int i11) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i11, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (IOException unused) {
            return new byte[0];
        }
    }

    public static byte[] bitmapToNv21(Bitmap bitmap, int i11, int i12) {
        if (bitmap == null || bitmap.getWidth() < i11 || bitmap.getHeight() < i12) {
            return new byte[0];
        }
        int[] iArr = new int[i11 * i12];
        bitmap.getPixels(iArr, 0, i11, 0, 0, i11, i12);
        return argbToNv21(iArr, i11, i12);
    }

    private static int getChannelOffset(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        if (i11 != 1) {
            if (i12 == 1) {
                return (int) (i13 * 1.25d);
            }
        } else if (i12 != 1) {
            return i13 + 1;
        }
        return i13;
    }

    @TargetApi(21)
    public static byte[] getDataFromImage(Image image, int i11) {
        int i12;
        byte[] bArr;
        int i13 = i11;
        checkFormat(image, i11);
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i14 = iWidth * iHeight;
        byte[] bArr2 = new byte[(ImageFormat.getBitsPerPixel(format) * i14) / 8];
        byte[] bArr3 = new byte[planes[0].getRowStride()];
        int i15 = 0;
        while (i15 < planes.length) {
            ByteBuffer buffer = planes[i15].getBuffer();
            int rowStride = planes[i15].getRowStride();
            int pixelStride = planes[i15].getPixelStride();
            int channelOffset = getChannelOffset(i15, i13, i14);
            int outputStride = getOutputStride(i15, i13);
            int i16 = i15 == 0 ? 0 : 1;
            int i17 = iWidth >> i16;
            int i18 = iHeight >> i16;
            buffer.position(((cropRect.top >> i16) * rowStride) + ((cropRect.left >> i16) * pixelStride));
            int i19 = 0;
            while (i19 < i18) {
                Rect rect = cropRect;
                if (pixelStride == 1 && outputStride == 1) {
                    buffer.get(bArr2, channelOffset, i17);
                    channelOffset += i17;
                    bArr = bArr2;
                    i12 = i17;
                } else {
                    i12 = ((i17 - 1) * pixelStride) + 1;
                    bArr = bArr2;
                    buffer.get(bArr3, 0, i12);
                    for (int i21 = 0; i21 < i17; i21++) {
                        bArr[channelOffset] = bArr3[i21 * pixelStride];
                        channelOffset += outputStride;
                    }
                }
                if (i19 < i18 - 1) {
                    buffer.position((buffer.position() + rowStride) - i12);
                }
                i19++;
                cropRect = rect;
                bArr2 = bArr;
            }
            i15++;
            i13 = i11;
        }
        return bArr2;
    }

    public static ImageConvertUtils getInstance() {
        return INSTANCE;
    }

    public static byte[] nv21ToGray(byte[] bArr, int i11, int i12) {
        int i13 = i11 * i12;
        int i14 = i13 / 2;
        byte[] bArr2 = new byte[i14];
        Arrays.fill(bArr2, Byte.MIN_VALUE);
        System.arraycopy(bArr2, 0, bArr, i13, i14);
        return bArr;
    }

    private ImageConvertUtils() {
    }

    public static byte[] buffer2Byte(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return bArr;
    }

    private static boolean isImageFormatSupported(Image image) {
        int format = image.getFormat();
        if (format != 35 && format != 17 && format != 842094169) {
            return false;
        }
        return true;
    }

    public static byte[] yuv2Buffer(Image image) {
        Image.Plane[] planes = image.getPlanes();
        ByteBuffer buffer = planes[0].getBuffer();
        ByteBuffer buffer2 = planes[1].getBuffer();
        ByteBuffer buffer3 = planes[2].getBuffer();
        int iRemaining = buffer.remaining();
        int iRemaining2 = buffer2.remaining();
        int iRemaining3 = buffer3.remaining();
        int i11 = iRemaining + iRemaining2 + iRemaining3;
        byte[] bArr = new byte[i11];
        buffer.get(bArr, 0, iRemaining);
        buffer3.get(bArr, iRemaining, iRemaining3);
        buffer2.get(bArr, i11 - iRemaining2, iRemaining2);
        return bArr;
    }
}
