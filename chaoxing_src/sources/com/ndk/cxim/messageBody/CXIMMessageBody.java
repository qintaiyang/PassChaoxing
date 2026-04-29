package com.ndk.cxim.messageBody;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.ndk.cxim.CXIMClient;
import com.ndk.cxim.CXIMConfig;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMMessageBody implements Serializable {
    protected long messageBodyObj;
    public int messageBodyType;

    public boolean CopyFile(String oldPath, String newPath) throws IOException {
        try {
            if (!new File(oldPath).exists()) {
                return true;
            }
            FileInputStream fileInputStream = new FileInputStream(oldPath);
            FileOutputStream fileOutputStream = new FileOutputStream(newPath);
            byte[] bArr = new byte[1444];
            int i11 = 0;
            while (true) {
                int i12 = fileInputStream.read(bArr);
                if (i12 == -1) {
                    try {
                        fileInputStream.close();
                        fileOutputStream.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return true;
                    }
                }
                i11 += i12;
                System.out.println(i11);
                fileOutputStream.write(bArr, 0, i12);
            }
        } catch (Exception e12) {
            C6335d.m22919d().mo22903b("cxim", "=======copy file error\n", e12);
            return false;
        }
    }

    public native int GetMessageBodyTypeObj(long messageBodyObj);

    private Bitmap createThumbnail(String origImagePath, int pixelWidth, int pixelHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i11 = 1;
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        NBSBitmapFactoryInstrumentation.decodeFile(origImagePath, options);
        options.inJustDecodeBounds = false;
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i12 > i13 && i12 > pixelWidth) {
            i11 = i12 / pixelWidth;
        } else if (i12 < i13 && i13 > pixelHeight) {
            i11 = i13 / pixelHeight;
        }
        options.inSampleSize = i11;
        return NBSBitmapFactoryInstrumentation.decodeFile(origImagePath, options);
    }

    public int GetMessageBodyType() {
        return GetMessageBodyTypeObj(this.messageBodyObj);
    }

    public String getFileName(String pathandname) {
        int iLastIndexOf = pathandname.lastIndexOf("/");
        int length = pathandname.length();
        if (iLastIndexOf == -1 || length == -1) {
            return null;
        }
        return pathandname.substring(iLastIndexOf + 1, length);
    }

    public CXIMMessageBody(int messageBodyType) {
        this.messageBodyType = messageBodyType;
    }

    private String getThumbnailPath(String origImagePath) {
        String[] strArrSplit = getFileName(origImagePath).split("\\.");
        return String.format("%supload/%s", CXIMClient.getInstance().config.fileDir, strArrSplit[0] + "_s." + strArrSplit[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String storeThumbnail(String origImagePath, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream;
        String thumbnailPath = getThumbnailPath(origImagePath);
        boolean zCompress = false;
        String strSubstring = thumbnailPath.substring(0, thumbnailPath.lastIndexOf("/"));
        File file = new File(strSubstring);
        if (!file.exists() && !file.isDirectory()) {
            file.mkdirs();
        }
        File file2 = new File(strSubstring + "/" + getFileName(thumbnailPath));
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file2.getAbsolutePath());
                try {
                    try {
                        zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                        fileOutputStream.flush();
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        }
                        if (zCompress) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e14) {
                e14.printStackTrace();
            }
        } catch (Exception e15) {
            e = e15;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream2 != null) {
            }
            throw th;
        }
        fileOutputStream.close();
        if (zCompress) {
            return null;
        }
        return thumbnailPath;
    }

    public String SaveAs(String fileLocalPath) {
        String fileName = getFileName(fileLocalPath);
        if (fileName == null) {
            return null;
        }
        CXIMConfig cXIMConfig = CXIMClient.getInstance().config;
        String str = String.format("upload/%s", fileName);
        C6335d.m22919d().mo22909i("cxim", "=======config.fileDir is : " + cXIMConfig.fileDir);
        String str2 = String.format("%supload/%s", cXIMConfig.fileDir, fileName);
        if (!new File(str2).exists() && !CopyFile(fileLocalPath, str2)) {
            return null;
        }
        return str;
    }

    public String saveAsThumbnail(String origImagePath, int pixelWidth, int pixelHeight) {
        if (TextUtils.isEmpty(origImagePath) || !new File(origImagePath).exists()) {
            return null;
        }
        return storeThumbnail(origImagePath, createThumbnail(origImagePath, pixelWidth, pixelHeight));
    }
}
