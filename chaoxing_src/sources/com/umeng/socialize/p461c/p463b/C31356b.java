package com.umeng.socialize.p461c.p463b;

import com.chaoxing.mobile.C19747o;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.DefaultClass;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.c.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31356b {

    /* renamed from: a */
    private static final C31356b f120656a = new C31356b();

    /* renamed from: a */
    public static C31356b m127102a() {
        return f120656a;
    }

    /* renamed from: a */
    public byte[] m127103a(File file) {
        FileInputStream fileInputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                fileInputStream.close();
                                byteArrayOutputStream.close();
                                return byteArray;
                            } catch (IOException e11) {
                                SLog.error(UmengText.IMAGE.CLOSE, e11);
                                return byteArray;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        SLog.error(UmengText.IMAGE.READ_IMAGE_ERROR, th2);
                        if (fileInputStream != null) {
                            try {
                            } catch (IOException e12) {
                                return DefaultClass.getBytes();
                            }
                        }
                        return DefaultClass.getBytes();
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e122) {
                                SLog.error(UmengText.IMAGE.CLOSE, e122);
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: b */
    public File m127104b() throws IOException {
        File file = new File(m127105c(), m127106d());
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        return file;
    }

    private C31356b() {
    }

    /* renamed from: c */
    public File m127105c() {
        File file = new File(ContextUtil.getContext().getExternalFilesDir(null), C31357c.f120657a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: d */
    public String m127106d() {
        return SocializeUtils.hexdigest(String.valueOf(System.currentTimeMillis())) + C19747o.f72588d;
    }
}
