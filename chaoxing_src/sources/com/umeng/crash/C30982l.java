package com.umeng.crash;

import android.content.Context;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPOutputStream;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.crash.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30982l {
    /* renamed from: a */
    public static void m126556a(Context context, String str) {
        for (File file : C30981k.m126550b()) {
            m126557a(context, str, file, false);
        }
    }

    /* renamed from: a */
    public static void m126557a(Context context, String str, File file, boolean z11) {
        try {
            if (!C30980j.m126539a(context, file)) {
                UCrash.m126512a().mo126528b("UCrash.Upload", "not send. limit skipped!");
                return;
            }
            if (z11 && !UMFrUtils.isOnline(context)) {
                UCrash.m126512a().mo126528b("UCrash.Upload", "not send. no network!");
                return;
            }
            UCrash.m126512a().mo126526a("UCrash.Upload", "send file: " + file.getName());
            if (m126558a(str, file, z11)) {
                C30980j.m126540b(context, file);
                file.delete();
            }
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Upload", "upload failed", th2);
        }
    }

    /* renamed from: a */
    private static boolean m126558a(String str, File file, boolean z11) throws Exception {
        int i11;
        int i12;
        FileInputStream fileInputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        UCrash.m126512a().mo126528b("UCrash.Upload", "upload to " + str + "\n" + file.getName() + ", file size: " + file.length());
        if (file.length() < 256) {
            UCrash.m126512a().mo126530d("UCrash.Upload", "file length < 256B, ignored");
            file.delete();
            return false;
        }
        if (file.length() > 819200) {
            UCrash.m126512a().mo126530d("UCrash.Upload", "file length > 800K, ignored");
            file.delete();
            return false;
        }
        String str2 = C30973c.m126519a().f119509b;
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
        try {
            httpURLConnection.setDoInput(false);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            if (z11) {
                i11 = 1000;
                i12 = 3000;
            } else {
                i11 = 10000;
                i12 = 30000;
            }
            httpURLConnection.setConnectTimeout(i11);
            httpURLConnection.setReadTimeout(i12);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "close");
            httpURLConnection.setRequestProperty(SocializeProtocolConstants.PROTOCOL_KEY_AK, str2);
            httpURLConnection.setRequestProperty("ts", String.valueOf(jCurrentTimeMillis));
            httpURLConnection.setRequestProperty("sign", UMUtils.MD5(str2 + "7EC2papS9acZxgIb" + jCurrentTimeMillis));
            httpURLConnection.setRequestProperty("Content-Type", ConfigurationName.MULTI_PART.concat("----WebKitFormBoundaryP0Rfzlf32iRoMhmb"));
            DataOutputStream dataOutputStream = null;
            try {
                DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream2.writeBytes(C33144d.f127409i + "----WebKitFormBoundaryP0Rfzlf32iRoMhmb\r\n");
                    dataOutputStream2.writeBytes("Content-Disposition: form-data; name=\"file\";filename=\"" + file.getName() + "\"\r\n");
                    dataOutputStream2.writeBytes("\r\n");
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i13 = fileInputStream.read(bArr);
                        if (i13 <= 0) {
                            break;
                        }
                        dataOutputStream2.write(bArr, 0, i13);
                    }
                    dataOutputStream2.writeBytes("\r\n");
                    dataOutputStream2.writeBytes(C33144d.f127409i + "----WebKitFormBoundaryP0Rfzlf32iRoMhmb" + C33144d.f127409i + "\r\n");
                    dataOutputStream2.flush();
                    C30981k.m126543a((Closeable) dataOutputStream2);
                    C30981k.m126543a(fileInputStream);
                    int responseCode = httpURLConnection.getResponseCode();
                    UCrash.m126512a().mo126528b("UCrash.Upload", "resp code: ".concat(String.valueOf(responseCode)));
                    return responseCode == 200;
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = dataOutputStream2;
                    C30981k.m126543a((Closeable) dataOutputStream);
                    C30981k.m126543a(fileInputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        } finally {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th5) {
                UCrash.m126512a().mo126527a("UCrash.Upload", "disconnect failed", th5);
            }
            UCrash.m126512a().mo126526a("UCrash.Upload", "upload cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        }
    }

    /* renamed from: a */
    public static File m126555a(File file) {
        FileInputStream fileInputStream;
        Throwable th2;
        GZIPOutputStream gZIPOutputStream;
        C30981k.m126546a(file.getPath());
        File file2 = new File(file.getParent(), file.getName() + ".gz");
        try {
            fileInputStream = new FileInputStream(file);
            try {
                gZIPOutputStream = new GZIPOutputStream(new FileOutputStream(file2, false));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 <= 0) {
                            break;
                        }
                        gZIPOutputStream.write(bArr, 0, i11);
                    }
                    gZIPOutputStream.finish();
                    UCrash.m126512a().mo126528b("UCrash.Upload", "zip success, file: " + file2.getName());
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        UCrash.m126512a().mo126527a("UCrash.Upload", "zip failed, file: " + file2.getName(), th2);
                        return file2;
                    } finally {
                        C30981k.m126543a((Closeable) gZIPOutputStream);
                        C30981k.m126543a(fileInputStream);
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                gZIPOutputStream = null;
            }
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            gZIPOutputStream = null;
        }
        return file2;
    }
}
