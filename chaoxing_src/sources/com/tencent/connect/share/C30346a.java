package com.tencent.connect.share;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.InterfaceC30417e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.connect.share.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30346a {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final boolean m122961b(String str, int i11, int i12) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        } catch (OutOfMemoryError e11) {
            SLog.m123117e("openSDK_LOG.AsynScaleCompressImage", "isBitMapNeedToCompress exception:", e11);
        }
        int i13 = options.outWidth;
        int i14 = options.outHeight;
        if (options.mCancel || i13 == -1 || i14 == -1) {
            return false;
        }
        int i15 = i13 > i14 ? i13 : i14;
        if (i13 >= i14) {
            i13 = i14;
        }
        SLog.m123114d("openSDK_LOG.AsynScaleCompressImage", "longSide=" + i15 + "shortSide=" + i13);
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return i15 > i12 || i13 > i11;
    }

    /* renamed from: a */
    public static final void m122958a(final Context context, final String str, final InterfaceC30417e interfaceC30417e) {
        SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage()");
        if (TextUtils.isEmpty(str)) {
            interfaceC30417e.mo122949a(1, (String) null);
        } else if (!C30426n.m123286a()) {
            interfaceC30417e.mo122949a(2, (String) null);
        } else {
            final Handler handler = new Handler(context.getMainLooper()) { // from class: com.tencent.connect.share.a.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int i11 = message.what;
                    if (i11 != 101) {
                        if (i11 != 102) {
                            super.handleMessage(message);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } else {
                            interfaceC30417e.mo122949a(message.arg1, (String) null);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    }
                    interfaceC30417e.mo122950a(0, (ArrayList<String>) message.obj);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
            new Thread(new Runnable() { // from class: com.tencent.connect.share.a.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    String str2;
                    String string;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        Bitmap bitmapM122956a = C30346a.m122956a(str, 840);
                        if (bitmapM122956a != null) {
                            File fileM123214a = C30420h.m123214a("Images");
                            String str3 = null;
                            if (fileM123214a != null) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(fileM123214a.getAbsolutePath());
                                String str4 = File.separator;
                                sb2.append(str4);
                                sb2.append(Constants.QQ_SHARE_TEMP_DIR);
                                sb2.append(str4);
                                string = sb2.toString();
                                str2 = null;
                            } else {
                                File fileM123217c = C30420h.m123217c();
                                if (fileM123217c == null) {
                                    SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() getCacheDir = null,return error");
                                    Message messageObtainMessage = handler.obtainMessage();
                                    messageObtainMessage.arg1 = 102;
                                    handler.sendMessage(messageObtainMessage);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                String absolutePath = fileM123217c.getAbsolutePath();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(absolutePath);
                                String str5 = File.separator;
                                sb3.append(str5);
                                sb3.append(Constants.QQ_SHARE_TEMP_DIR);
                                sb3.append(str5);
                                String string2 = sb3.toString();
                                SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() use cache dir=" + string2);
                                str2 = absolutePath;
                                string = string2;
                            }
                            String str6 = "share2qq_temp" + C30426n.m123312g(str) + C19747o.f72588d;
                            String str7 = str;
                            if (C30346a.m122961b(str7, 840, 840)) {
                                SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() out of bound,compress!");
                                String strM122957a = C30346a.m122957a(bitmapM122956a, string, str6);
                                if (!TextUtils.isEmpty(strM122957a)) {
                                    str7 = strM122957a;
                                }
                            } else {
                                SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() not out of bound,not compress!");
                            }
                            boolean zM123322m = C30426n.m123322m(str7);
                            SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() check file isAppSpecificDir=" + zM123322m);
                            ArrayList arrayList = new ArrayList(2);
                            if (zM123322m) {
                                str3 = str7;
                            } else if (TextUtils.isEmpty(str2)) {
                                String str8 = string + str6;
                                boolean zM123288a = C30426n.m123288a(context, str7, str8);
                                SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() sd permission not denied. copy to app sepcific:" + str8 + ",isSuccess=" + zM123288a);
                                if (zM123288a) {
                                    str3 = str8;
                                }
                            }
                            arrayList.add(str7);
                            arrayList.add(str3);
                            if (arrayList.size() >= 2 && (arrayList.get(0) != null || arrayList.get(1) != null)) {
                                SLog.m123118i("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() return success ! destFilePath=[" + ((String) arrayList.get(0)) + "," + ((String) arrayList.get(1)) + "]");
                                Message messageObtainMessage2 = handler.obtainMessage(101);
                                messageObtainMessage2.obj = arrayList;
                                handler.sendMessage(messageObtainMessage2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        }
                    } catch (Exception e11) {
                        SLog.m123117e("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage runnable exception e:", e11);
                    }
                    SLog.m123114d("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage() return failed!");
                    Message messageObtainMessage3 = handler.obtainMessage(102);
                    messageObtainMessage3.arg1 = 3;
                    handler.sendMessage(messageObtainMessage3);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }).start();
        }
    }

    /* renamed from: a */
    private static Bitmap m122955a(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= height) {
            width = height;
        }
        float f11 = i11 / width;
        matrix.postScale(f11, f11);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: b */
    private static int m122960b(BitmapFactory.Options options, int i11, int i12) {
        int iMin;
        double d11 = options.outWidth;
        double d12 = options.outHeight;
        int iCeil = i12 == -1 ? 1 : (int) Math.ceil(Math.sqrt((d11 * d12) / i12));
        if (i11 == -1) {
            iMin = 128;
        } else {
            double d13 = i11;
            iMin = (int) Math.min(Math.floor(d11 / d13), Math.floor(d12 / d13));
        }
        if (iMin >= iCeil) {
            if (i12 == -1 && i11 == -1) {
                return 1;
            }
            if (i11 != -1) {
                return iMin;
            }
        }
        return iCeil;
    }

    /* renamed from: a */
    public static final String m122957a(Bitmap bitmap, String str, String str2) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        String string = stringBuffer.toString();
        File file2 = new File(string);
        if (file2.exists()) {
            file2.delete();
        }
        if (bitmap == null) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmap.recycle();
            return string;
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        } catch (IOException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bitmap m122956a(String str, int i11) {
        Bitmap bitmapDecodeFile;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        } catch (OutOfMemoryError e11) {
            SLog.m123117e("openSDK_LOG.AsynScaleCompressImage", "scaleBitmap exception1:", e11);
        }
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (options.mCancel || i12 == -1 || i13 == -1) {
            return null;
        }
        if (i12 <= i13) {
            i12 = i13;
        }
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        if (i12 > i11) {
            options.inSampleSize = m122954a(options, -1, i11 * i11);
        }
        options.inJustDecodeBounds = false;
        try {
            bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        } catch (Exception e12) {
            SLog.m123117e("openSDK_LOG.AsynScaleCompressImage", "scaleBitmap exception2:", e12);
            bitmapDecodeFile = null;
            if (bitmapDecodeFile == null) {
            }
        } catch (OutOfMemoryError e13) {
            SLog.m123117e("openSDK_LOG.AsynScaleCompressImage", "scaleBitmap OutOfMemoryError:", e13);
            bitmapDecodeFile = null;
            if (bitmapDecodeFile == null) {
            }
        }
        if (bitmapDecodeFile == null) {
            SLog.m123116e("openSDK_LOG.AsynScaleCompressImage", "scaleBitmap return null");
            return null;
        }
        int i14 = options.outWidth;
        int i15 = options.outHeight;
        if (i14 <= i15) {
            i14 = i15;
        }
        return i14 > i11 ? m122955a(bitmapDecodeFile, i11) : bitmapDecodeFile;
    }

    /* renamed from: a */
    public static final int m122954a(BitmapFactory.Options options, int i11, int i12) {
        int iM122960b = m122960b(options, i11, i12);
        if (iM122960b > 8) {
            return ((iM122960b + 7) / 8) * 8;
        }
        int i13 = 1;
        while (i13 < iM122960b) {
            i13 <<= 1;
        }
        return i13;
    }
}
