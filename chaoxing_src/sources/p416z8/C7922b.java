package p416z8;

import a5.b;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.chaoxing.aicore.data.AiAgentImage;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p342s4.C7183e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: z8.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7922b {
    /* renamed from: b */
    public static AiAgentImage m26259b(byte[] bArr, String str, String str2) {
        Throwable th;
        Bitmap bitmapDecodeByteArray;
        try {
            bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable th2) {
            th = th2;
            bitmapDecodeByteArray = null;
        }
        try {
            if (bitmapDecodeByteArray.getWidth() > bitmapDecodeByteArray.getHeight()) {
                Matrix matrix = new Matrix();
                matrix.postRotate(90.0f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                bitmapDecodeByteArray.recycle();
                bitmapDecodeByteArray = bitmapCreateBitmap;
            }
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str2);
            boolean zM26260c = m26260c(bitmapDecodeByteArray, file2, Bitmap.CompressFormat.JPEG, 100);
            bitmapDecodeByteArray.recycle();
            if (zM26260c) {
                AiAgentImage aiAgentImage = new AiAgentImage();
                aiAgentImage.setWidth(width);
                aiAgentImage.setHeight(height);
                aiAgentImage.setLocalUri(Uri.fromFile(file2).toString());
                aiAgentImage.setMimeType(C7183e.f22580h);
                aiAgentImage.setName(file2.getName());
                aiAgentImage.setLength(file2.length());
                return aiAgentImage;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                th.printStackTrace();
                if (bitmapDecodeByteArray != null) {
                    bitmapDecodeByteArray.recycle();
                }
                return null;
            } finally {
            }
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m26260c(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, int i9) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || bitmap.isRecycled() || file == null || compressFormat == null) {
            return false;
        }
        if (i9 <= 0 || i9 > 100) {
            i9 = 100;
        }
        if (!(file.exists() ? file.delete() : true)) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (!(!parentFile.exists() ? parentFile.mkdirs() : true)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            bitmap.compress(compressFormat, i9, fileOutputStream);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e11) {
                e11.printStackTrace();
                return true;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AiAgentImage m26258a(Uri uri, Rect rect, int i9, String str, String str2) throws Throwable {
        Throwable th;
        Bitmap bitmapCreateBitmap;
        Exception exc;
        Bitmap bitmapDecodeFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Throwable th2;
        int width;
        int height;
        File file;
        boolean zM26260c;
        Bitmap bitmap = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = b.f().g().getContentResolver().openFileDescriptor(uri, "r");
            try {
                bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    int i10 = rect.left;
                    int i11 = rect.top;
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    Matrix matrix = new Matrix();
                    matrix.setRotate(i9);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFileDescriptor, i10, i11, iWidth, iHeight, matrix, true);
                    try {
                        bitmapDecodeFileDescriptor.recycle();
                        try {
                            width = bitmapCreateBitmap.getWidth();
                            height = bitmapCreateBitmap.getHeight();
                            File file2 = new File(str);
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            file = new File(file2, str2);
                            zM26260c = m26260c(bitmapCreateBitmap, file, Bitmap.CompressFormat.JPEG, 100);
                            bitmapCreateBitmap.recycle();
                        } catch (Throwable th3) {
                            th2 = th3;
                            bitmapDecodeFileDescriptor = null;
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    throw th2;
                                } catch (Throwable th4) {
                                    try {
                                        try {
                                            th2.addSuppressed(th4);
                                            throw th2;
                                        } catch (Exception e10) {
                                            exc = e10;
                                            exc.printStackTrace();
                                            if (bitmapDecodeFileDescriptor != null) {
                                            }
                                            if (bitmapCreateBitmap != null) {
                                            }
                                            return null;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        bitmap = bitmapDecodeFileDescriptor;
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                        }
                                        if (bitmapCreateBitmap == null) {
                                            bitmapCreateBitmap.recycle();
                                            throw th;
                                        }
                                        throw th;
                                    }
                                }
                            }
                            throw th2;
                            exc = e10;
                            exc.printStackTrace();
                            if (bitmapDecodeFileDescriptor != null) {
                                bitmapDecodeFileDescriptor.recycle();
                            }
                            if (bitmapCreateBitmap != null) {
                                bitmapCreateBitmap.recycle();
                            }
                            return null;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    bitmapCreateBitmap = null;
                }
            } catch (Throwable th8) {
                th2 = th8;
                bitmapCreateBitmap = null;
                bitmapDecodeFileDescriptor = null;
            }
        } catch (Exception e11) {
            exc = e11;
            bitmapCreateBitmap = null;
            bitmapDecodeFileDescriptor = null;
        } catch (Throwable th9) {
            th = th9;
            bitmapCreateBitmap = null;
            if (bitmap != null) {
            }
            if (bitmapCreateBitmap == null) {
            }
        }
        if (zM26260c) {
            AiAgentImage aiAgentImage = new AiAgentImage();
            aiAgentImage.setWidth(width);
            aiAgentImage.setHeight(height);
            aiAgentImage.setLocalUri(Uri.fromFile(file).toString());
            aiAgentImage.setMimeType(C7183e.f22580h);
            aiAgentImage.setName(file.getName());
            aiAgentImage.setLength(file.length());
            parcelFileDescriptorOpenFileDescriptor.close();
            return aiAgentImage;
        }
        parcelFileDescriptorOpenFileDescriptor.close();
        return null;
    }
}
