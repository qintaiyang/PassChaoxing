package com.networkbench.agent.impl.logtrack;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.logtrack.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29530i extends SendLogRunnable {

    /* renamed from: f */
    private static final String f111452f = "SendLogDefaultRunnable";

    /* renamed from: c */
    private final Map<String, String> f111453c = new HashMap();

    /* renamed from: d */
    private String f111454d;

    /* renamed from: e */
    private SendLogCallback f111455e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.i$a */
    public class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }

        public a() {
        }
    }

    /* renamed from: a */
    public void m118755a(String str) {
        this.f111454d = str;
    }

    /* renamed from: a */
    public void m118756a(Map<String, String> map) {
        this.f111453c.clear();
        if (map != null) {
            this.f111453c.putAll(map);
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.SendLogRunnable
    public void sendLog(File file) throws Throwable {
        m118752a(file, this.f111453c, this.f111454d);
        finish();
        if (file.getName().contains(C29531j.f111457a)) {
            file.delete();
        }
    }

    /* renamed from: a */
    public void m118754a(SendLogCallback sendLogCallback) {
        this.f111455e = sendLogCallback;
    }

    /* renamed from: a */
    private void m118752a(File file, Map<String, String> map, String str) throws Throwable {
        try {
            m118753a(str, new FileInputStream(file), map);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0160, code lost:
    
        if (r9 != 0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0162, code lost:
    
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x018a, code lost:
    
        if (r9 != 0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01ae, code lost:
    
        if (r9 != 0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x01d2, code lost:
    
        if (r9 != 0) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m118753a(String str, InputStream e11, Map<String, String> map) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Object obj;
        OutputStream outputStream;
        Object obj2;
        OutputStream outputStream2;
        Object obj3;
        OutputStream outputStream3;
        Object obj4;
        OutputStream outputStream4;
        ?? r62;
        InputStream inputStream2;
        InputStream inputStream3;
        InputStream inputStream4;
        InputStream inputStream5;
        InputStream inputStream6;
        InputStream inputStream7;
        byte[] byteArray;
        ?? responseCode = 2048;
        byte[] bArr = new byte[2048];
        OutputStream outputStream5 = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        byte[] bArr2 = null;
        InputStream inputStream8 = null;
        outputStream5 = null;
        int i11 = -1;
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
            } catch (Throwable th2) {
                th = th2;
                outputStream5 = responseCode;
                inputStream = r62;
                httpURLConnection = str;
                inputStream2 = e11;
            }
        } catch (MalformedURLException e12) {
            e = e12;
            obj4 = null;
            outputStream4 = null;
        } catch (ProtocolException e13) {
            e = e13;
            obj3 = null;
            outputStream3 = null;
        } catch (IOException e14) {
            e = e14;
            obj2 = null;
            outputStream2 = null;
        } catch (Exception e15) {
            e = e15;
            obj = null;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            inputStream = null;
            inputStream2 = e11;
        }
        try {
            if (str instanceof HttpsURLConnection) {
                ((HttpsURLConnection) str).setHostnameVerifier(new a());
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                str.addRequestProperty(entry.getKey(), entry.getValue());
            }
            str.setReadTimeout(15000);
            str.setConnectTimeout(15000);
            str.setDoInput(true);
            str.setDoOutput(true);
            str.setRequestMethod("POST");
            OutputStream outputStream6 = str.getOutputStream();
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
                    while (true) {
                        try {
                            int i12 = e11.read(bArr);
                            if (i12 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i12);
                            }
                        } finally {
                            byteArrayOutputStream.close();
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    outputStream6.write(byteArray2);
                    outputStream6.flush();
                    responseCode = str.getResponseCode();
                    try {
                        if (responseCode / 100 == 2) {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            inputStream3 = str.getInputStream();
                            while (true) {
                                try {
                                    int i13 = inputStream3.read(bArr);
                                    if (i13 == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream2.write(bArr, 0, i13);
                                    }
                                } catch (MalformedURLException e16) {
                                    e = e16;
                                    i11 = responseCode;
                                    inputStream7 = inputStream3;
                                    outputStream4 = outputStream6;
                                    e = e;
                                    r62 = inputStream7;
                                    str = str;
                                    e.printStackTrace();
                                    if (outputStream4 != null) {
                                        try {
                                            outputStream4.close();
                                        } catch (IOException e17) {
                                            e17.printStackTrace();
                                        }
                                    }
                                    if (r62 != null) {
                                        try {
                                            r62.close();
                                        } catch (IOException e18) {
                                            e18.printStackTrace();
                                        }
                                    }
                                    if (e11 != 0) {
                                        try {
                                            e11.close();
                                        } catch (IOException e19) {
                                            e11 = e19;
                                            e11.printStackTrace();
                                        }
                                    }
                                } catch (ProtocolException e21) {
                                    e = e21;
                                    i11 = responseCode;
                                    inputStream6 = inputStream3;
                                    outputStream3 = outputStream6;
                                    e = e;
                                    r62 = inputStream6;
                                    str = str;
                                    e.printStackTrace();
                                    if (outputStream3 != null) {
                                        try {
                                            outputStream3.close();
                                        } catch (IOException e22) {
                                            e22.printStackTrace();
                                        }
                                    }
                                    if (r62 != null) {
                                        try {
                                            r62.close();
                                        } catch (IOException e23) {
                                            e23.printStackTrace();
                                        }
                                    }
                                    if (e11 != 0) {
                                        try {
                                            e11.close();
                                        } catch (IOException e24) {
                                            e11 = e24;
                                            e11.printStackTrace();
                                        }
                                    }
                                } catch (IOException e25) {
                                    e = e25;
                                    i11 = responseCode;
                                    inputStream5 = inputStream3;
                                    outputStream2 = outputStream6;
                                    e = e;
                                    r62 = inputStream5;
                                    str = str;
                                    e.printStackTrace();
                                    if (outputStream2 != null) {
                                        try {
                                            outputStream2.close();
                                        } catch (IOException e26) {
                                            e26.printStackTrace();
                                        }
                                    }
                                    if (r62 != null) {
                                        try {
                                            r62.close();
                                        } catch (IOException e27) {
                                            e27.printStackTrace();
                                        }
                                    }
                                    if (e11 != 0) {
                                        try {
                                            e11.close();
                                        } catch (IOException e28) {
                                            e11 = e28;
                                            e11.printStackTrace();
                                        }
                                    }
                                } catch (Exception e29) {
                                    e = e29;
                                    i11 = responseCode;
                                    inputStream4 = inputStream3;
                                    outputStream = outputStream6;
                                    e = e;
                                    r62 = inputStream4;
                                    str = str;
                                    e.printStackTrace();
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException e31) {
                                            e31.printStackTrace();
                                        }
                                    }
                                    if (r62 != null) {
                                        try {
                                            r62.close();
                                        } catch (IOException e32) {
                                            e32.printStackTrace();
                                        }
                                    }
                                    if (e11 != 0) {
                                        try {
                                            e11.close();
                                        } catch (IOException e33) {
                                            e11 = e33;
                                            e11.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    outputStream5 = outputStream6;
                                    th = th;
                                    inputStream = inputStream3;
                                    httpURLConnection = str;
                                    inputStream2 = e11;
                                    if (outputStream5 != null) {
                                        try {
                                            outputStream5.close();
                                        } catch (IOException e34) {
                                            e34.printStackTrace();
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e35) {
                                            e35.printStackTrace();
                                        }
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException e36) {
                                            e36.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                    throw th;
                                }
                            }
                            byteArray = byteArrayOutputStream2.toByteArray();
                            inputStream8 = inputStream3;
                        } else {
                            byteArray = null;
                        }
                        try {
                            outputStream6.close();
                        } catch (IOException e37) {
                            e37.printStackTrace();
                        }
                        if (inputStream8 != null) {
                            try {
                                inputStream8.close();
                            } catch (IOException e38) {
                                e38.printStackTrace();
                            }
                        }
                        try {
                            e11.close();
                        } catch (IOException e39) {
                            e39.printStackTrace();
                        }
                        bArr2 = byteArray;
                    } catch (MalformedURLException e41) {
                        e = e41;
                        i11 = responseCode;
                        inputStream7 = null;
                    } catch (ProtocolException e42) {
                        e = e42;
                        i11 = responseCode;
                        inputStream6 = null;
                    } catch (IOException e43) {
                        e = e43;
                        i11 = responseCode;
                        inputStream5 = null;
                    } catch (Exception e44) {
                        e = e44;
                        i11 = responseCode;
                        inputStream4 = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStream3 = null;
                }
            } catch (MalformedURLException e45) {
                outputStream4 = outputStream6;
                e = e45;
                r62 = null;
                str = str;
            } catch (ProtocolException e46) {
                outputStream3 = outputStream6;
                e = e46;
                r62 = null;
                str = str;
            } catch (IOException e47) {
                outputStream2 = outputStream6;
                e = e47;
                r62 = null;
                str = str;
            } catch (Exception e48) {
                outputStream = outputStream6;
                e = e48;
                r62 = null;
                str = str;
            }
        } catch (MalformedURLException e49) {
            e = e49;
            outputStream4 = null;
            obj4 = str;
            r62 = outputStream4;
            str = obj4;
            e.printStackTrace();
            if (outputStream4 != null) {
            }
            if (r62 != null) {
            }
            if (e11 != 0) {
            }
        } catch (ProtocolException e51) {
            e = e51;
            outputStream3 = null;
            obj3 = str;
            r62 = outputStream3;
            str = obj3;
            e.printStackTrace();
            if (outputStream3 != null) {
            }
            if (r62 != null) {
            }
            if (e11 != 0) {
            }
        } catch (IOException e52) {
            e = e52;
            outputStream2 = null;
            obj2 = str;
            r62 = outputStream2;
            str = obj2;
            e.printStackTrace();
            if (outputStream2 != null) {
            }
            if (r62 != null) {
            }
            if (e11 != 0) {
            }
        } catch (Exception e53) {
            e = e53;
            outputStream = null;
            obj = str;
            r62 = outputStream;
            str = obj;
            e.printStackTrace();
            if (outputStream != null) {
            }
            if (r62 != null) {
            }
            if (e11 != 0) {
            }
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            httpURLConnection = str;
            inputStream2 = e11;
        }
        str.disconnect();
        i11 = responseCode;
        if (Logan.f111339c) {
            Log.d(f111452f, "log send completed, http statusCode : " + i11);
        }
        SendLogCallback sendLogCallback = this.f111455e;
        if (sendLogCallback != null) {
            sendLogCallback.onLogSendCompleted(i11, bArr2);
        }
    }
}
