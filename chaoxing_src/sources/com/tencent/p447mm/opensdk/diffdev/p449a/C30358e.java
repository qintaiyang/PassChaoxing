package com.tencent.p447mm.opensdk.diffdev.p449a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.p447mm.opensdk.utils.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

@NBSInstrumented
/* renamed from: com.tencent.mm.opensdk.diffdev.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30358e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0253 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v50, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m122971a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream2;
        HttpURLConnection httpURLConnection2;
        ByteArrayOutputStream byteArrayOutputStream3;
        HttpURLConnection httpURLConnection3;
        ByteArrayOutputStream byteArrayOutputStream4;
        ByteArrayOutputStream byteArrayOutputStream5;
        ByteArrayOutputStream byteArrayOutputStream6;
        ByteArrayOutputStream byteArrayOutputStream7;
        HttpURLConnection httpURLConnection4;
        ?? r42;
        HttpURLConnection httpURLConnection5;
        ?? r43;
        HttpURLConnection httpURLConnection6;
        ?? r44;
        HttpURLConnection httpURLConnection7 = null;
        if (str != 0) {
            try {
                if (str.length() != 0) {
                    try {
                        str = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                    } catch (MalformedURLException e11) {
                        e = e11;
                        httpURLConnection3 = null;
                        byteArrayOutputStream4 = null;
                    } catch (IOException e12) {
                        e = e12;
                        httpURLConnection2 = null;
                        byteArrayOutputStream3 = null;
                    } catch (Exception e13) {
                        e = e13;
                        httpURLConnection = null;
                        byteArrayOutputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        byteArrayOutputStream = null;
                        if (httpURLConnection7 != null) {
                            try {
                                httpURLConnection7.disconnect();
                            } catch (Throwable th3) {
                                Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th3.getMessage());
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th4.getMessage());
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Throwable th5) {
                            Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th5.getMessage());
                            throw th;
                        }
                    }
                    try {
                        if (str == 0) {
                            Log.m122979e("MicroMsg.SDK.NetUtil", "open connection failed.");
                            if (str != 0) {
                                try {
                                    str.disconnect();
                                } catch (Throwable th6) {
                                    Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th6.getMessage());
                                }
                            }
                            return null;
                        }
                        str.setRequestMethod("GET");
                        str.setConnectTimeout(60000);
                        str.setReadTimeout(60000);
                        if (str.getResponseCode() >= 300) {
                            Log.m122979e("MicroMsg.SDK.NetUtil", "httpURLConnectionGet 300");
                            try {
                                str.disconnect();
                            } catch (Throwable th7) {
                                Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th7.getMessage());
                            }
                            return null;
                        }
                        InputStream inputStream2 = str.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream8 = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i11 = inputStream2.read(bArr);
                                    if (i11 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream8.write(bArr, 0, i11);
                                }
                                byte[] byteArray = byteArrayOutputStream8.toByteArray();
                                Log.m122978d("MicroMsg.SDK.NetUtil", "httpGet end");
                                try {
                                    str.disconnect();
                                } catch (Throwable th8) {
                                    Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th8.getMessage());
                                }
                                try {
                                    inputStream2.close();
                                } catch (Throwable th9) {
                                    Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th9.getMessage());
                                }
                                try {
                                    byteArrayOutputStream8.close();
                                } catch (Throwable th10) {
                                    Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th10.getMessage());
                                }
                                return byteArray;
                            } catch (MalformedURLException e14) {
                                r44 = inputStream2;
                                e = e14;
                                byteArrayOutputStream7 = byteArrayOutputStream8;
                                httpURLConnection6 = str;
                                Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                                if (httpURLConnection6 != null) {
                                    try {
                                        httpURLConnection6.disconnect();
                                    } catch (Throwable th11) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th11.getMessage());
                                    }
                                }
                                if (r44 != 0) {
                                    try {
                                        r44.close();
                                    } catch (Throwable th12) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th12.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream7 != null) {
                                    try {
                                        byteArrayOutputStream7.close();
                                    } catch (Throwable th13) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th13.getMessage());
                                    }
                                }
                                return null;
                            } catch (IOException e15) {
                                r43 = inputStream2;
                                e = e15;
                                byteArrayOutputStream6 = byteArrayOutputStream8;
                                httpURLConnection5 = str;
                                Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                                if (httpURLConnection5 != null) {
                                    try {
                                        httpURLConnection5.disconnect();
                                    } catch (Throwable th14) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th14.getMessage());
                                    }
                                }
                                if (r43 != 0) {
                                    try {
                                        r43.close();
                                    } catch (Throwable th15) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th15.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream6 != null) {
                                    try {
                                        byteArrayOutputStream6.close();
                                    } catch (Throwable th16) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th16.getMessage());
                                    }
                                }
                                return null;
                            } catch (Exception e16) {
                                r42 = inputStream2;
                                e = e16;
                                byteArrayOutputStream5 = byteArrayOutputStream8;
                                httpURLConnection4 = str;
                                Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                                if (httpURLConnection4 != null) {
                                    try {
                                        httpURLConnection4.disconnect();
                                    } catch (Throwable th17) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th17.getMessage());
                                    }
                                }
                                if (r42 != 0) {
                                    try {
                                        r42.close();
                                    } catch (Throwable th18) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th18.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream5 != null) {
                                    try {
                                        byteArrayOutputStream5.close();
                                    } catch (Throwable th19) {
                                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th19.getMessage());
                                    }
                                }
                                return null;
                            } catch (Throwable th20) {
                                byteArrayOutputStream = byteArrayOutputStream8;
                                inputStream = inputStream2;
                                th = th20;
                                httpURLConnection7 = str;
                                if (httpURLConnection7 != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                            }
                        } catch (MalformedURLException e17) {
                            r44 = inputStream2;
                            e = e17;
                            byteArrayOutputStream7 = null;
                            httpURLConnection6 = str;
                        } catch (IOException e18) {
                            r43 = inputStream2;
                            e = e18;
                            byteArrayOutputStream6 = null;
                            httpURLConnection5 = str;
                        } catch (Exception e19) {
                            r42 = inputStream2;
                            e = e19;
                            byteArrayOutputStream5 = null;
                            httpURLConnection4 = str;
                        } catch (Throwable th21) {
                            inputStream = inputStream2;
                            th = th21;
                            byteArrayOutputStream = null;
                        }
                    } catch (MalformedURLException e21) {
                        e = e21;
                        byteArrayOutputStream4 = null;
                        httpURLConnection3 = str;
                        byteArrayOutputStream7 = byteArrayOutputStream4;
                        r44 = byteArrayOutputStream4;
                        httpURLConnection6 = httpURLConnection3;
                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                        if (httpURLConnection6 != null) {
                        }
                        if (r44 != 0) {
                        }
                        if (byteArrayOutputStream7 != null) {
                        }
                        return null;
                    } catch (IOException e22) {
                        e = e22;
                        byteArrayOutputStream3 = null;
                        httpURLConnection2 = str;
                        byteArrayOutputStream6 = byteArrayOutputStream3;
                        r43 = byteArrayOutputStream3;
                        httpURLConnection5 = httpURLConnection2;
                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                        if (httpURLConnection5 != null) {
                        }
                        if (r43 != 0) {
                        }
                        if (byteArrayOutputStream6 != null) {
                        }
                        return null;
                    } catch (Exception e23) {
                        e = e23;
                        byteArrayOutputStream2 = null;
                        httpURLConnection = str;
                        byteArrayOutputStream5 = byteArrayOutputStream2;
                        r42 = byteArrayOutputStream2;
                        httpURLConnection4 = httpURLConnection;
                        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                        if (httpURLConnection4 != null) {
                        }
                        if (r42 != 0) {
                        }
                        if (byteArrayOutputStream5 != null) {
                        }
                        return null;
                    } catch (Throwable th22) {
                        th = th22;
                        inputStream = null;
                        byteArrayOutputStream = null;
                    }
                }
            } catch (Throwable th23) {
                th = th23;
            }
        }
        Log.m122979e("MicroMsg.SDK.NetUtil", "httpGet, url is null");
        return null;
    }
}
