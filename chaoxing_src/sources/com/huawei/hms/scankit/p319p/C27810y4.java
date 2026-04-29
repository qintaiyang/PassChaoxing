package com.huawei.hms.scankit.p319p;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27810y4 {

    /* renamed from: a */
    private static byte[] f104946a;

    /* renamed from: b */
    private static byte[] f104947b;

    /* renamed from: c */
    private static byte[] f104948c;

    /* renamed from: a */
    public static byte[] m112421a() {
        return f104947b;
    }

    /* renamed from: b */
    public static byte[] m112423b() {
        return f104948c;
    }

    /* renamed from: c */
    public static void m112424c(Context context, String str) throws IOException {
        C27718o4.m111794d("MsModel", "load model...." + str);
        if (f104946a != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
        } catch (IOException unused) {
            C27718o4.m111792b("MsModel", "loadModel inputStream.close() IOException");
        }
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    C27718o4.m111794d("MsModel", "inputStream" + inputStreamOpen);
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    f104946a = bArr;
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                            C27718o4.m111792b("MsModel", "loadModel inputStream.close() IOException");
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused3) {
                C27718o4.m111792b("MsModel", "loadModel IOException");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Exception unused4) {
            C27718o4.m111792b("MsModel", "loadModel Exception");
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
        }
    }

    /* renamed from: a */
    public static void m112420a(Context context, String str) throws IOException {
        C27718o4.m111794d("MsModel", "load angle model...." + str);
        if (f104947b != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
        } catch (IOException unused) {
            C27718o4.m111792b("MsModel", "loadAngleModel inputStream.close() IOException");
        }
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    C27718o4.m111794d("MsModel", "3inputStream" + inputStreamOpen);
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    f104947b = bArr;
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                            C27718o4.m111792b("MsModel", "loadAngleModel inputStream.close() IOException");
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused3) {
                C27718o4.m111792b("MsModel", "loadAngleModel IOException");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Exception unused4) {
            C27718o4.m111792b("MsModel", "loadAngleModel Exception");
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
        }
    }

    /* renamed from: b */
    public static void m112422b(Context context, String str) throws IOException {
        C27718o4.m111794d("MsModel", "load corner model...." + str);
        if (f104948c != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
        } catch (IOException unused) {
            C27718o4.m111792b("MsModel", "loadConerModel inputStream.close() IOException");
        }
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    C27718o4.m111794d("MsModel", "4inputStream" + inputStreamOpen);
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    f104948c = bArr;
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                            C27718o4.m111792b("MsModel", "loadConerModel inputStream.close() IOException");
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused3) {
                C27718o4.m111792b("MsModel", "loadConerModel IOException");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Exception unused4) {
            C27718o4.m111792b("MsModel", "loadConerModel Exception");
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
        }
    }

    /* renamed from: c */
    public static byte[] m112425c() {
        return f104946a;
    }
}
