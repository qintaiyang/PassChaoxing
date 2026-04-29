package com.umeng.socialize.net.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.Config;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import l70.AbstractC37394d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SocializeNetUtils {
    private static final String TAG = "SocializeNetUtils";

    public static String convertStreamToString(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line + AbstractC37394d.f137973M);
                    }
                } catch (IOException e11) {
                    SLog.error(UmengText.NET.TOOL, e11);
                }
                try {
                    break;
                } catch (IOException e12) {
                }
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e122) {
                    SLog.error(UmengText.NET.TOOL, e122);
                }
            }
        }
        return sb2.toString();
    }

    public static Bundle decodeUrl(String str) {
        Bundle bundle = new Bundle();
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                try {
                    bundle.putString(URLDecoder.decode(strArrSplit[0], "UTF-8"), URLDecoder.decode(strArrSplit[1], "UTF-8"));
                } catch (UnsupportedEncodingException e11) {
                    SLog.error(UmengText.NET.TOOL, e11);
                }
            }
        }
        return bundle;
    }

    public static boolean isConSpeCharacters(String str) {
        return str.replaceAll("[一-龥]*[a-z]*[A-Z]*\\d*-*_*\\s*", "").length() != 0;
    }

    public static boolean isSelfAppkey(String str) {
        return str.equals("5126ff896c738f2bfa000438") && !ContextUtil.getPackageName().equals("com.umeng.soexample");
    }

    public static Bundle parseUri(String str) {
        try {
            return decodeUrl(new URI(str).getQuery());
        } catch (Exception e11) {
            SLog.error(UmengText.NET.TOOL, e11);
            return new Bundle();
        }
    }

    public static Bundle parseUrl(String str) {
        try {
            URL url = new URL(str);
            Bundle bundleDecodeUrl = decodeUrl(url.getQuery());
            bundleDecodeUrl.putAll(decodeUrl(url.getRef()));
            return bundleDecodeUrl;
        } catch (MalformedURLException e11) {
            SLog.error(UmengText.NET.TOOL, e11);
            return new Bundle();
        }
    }

    public static String request(String str) throws IOException {
        try {
            URLConnection uRLConnectionOpenConnection = NBSInstrumentation.openConnection(new URL(str).openConnection());
            if (uRLConnectionOpenConnection != null) {
                uRLConnectionOpenConnection.connect();
                InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                if (inputStream != null) {
                    return convertStreamToString(inputStream);
                }
            }
            return "";
        } catch (Exception e11) {
            SLog.error(UmengText.NET.TOOL, e11);
            return "";
        }
    }

    public static boolean startWithHttp(String str) {
        return str.startsWith("http://") || str.startsWith("https://");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] getNetData(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setConnectTimeout(Config.connectionTimeOut);
                httpURLConnection.setReadTimeout(Config.readSocketTimeOut);
                if (httpURLConnection.getResponseCode() == 301) {
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (headerField.equals(str)) {
                        SLog.m127187E(UmengText.NET.NET_AGAIN_ERROR);
                        return null;
                    }
                    return getNetData(headerField);
                }
                inputStream = httpURLConnection.getInputStream();
                try {
                    try {
                        SLog.m127188I(UmengText.IMAGE.IMAGEURL + str);
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i11 = inputStream.read(bArr);
                            if (i11 != -1) {
                                byteArrayOutputStream2.write(bArr, 0, i11);
                            } else {
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                try {
                                    try {
                                        try {
                                            inputStream.close();
                                            byteArrayOutputStream2.close();
                                            return byteArray;
                                        } catch (IOException e11) {
                                            SLog.error(UmengText.NET.TOOL, e11);
                                            byteArrayOutputStream2.close();
                                            return byteArray;
                                        }
                                    } catch (IOException e12) {
                                        SLog.error(UmengText.NET.CLOSE, e12);
                                        return byteArray;
                                    }
                                } finally {
                                    try {
                                        byteArrayOutputStream2.close();
                                    } catch (IOException e13) {
                                        SLog.error(UmengText.NET.CLOSE, e13);
                                    }
                                }
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        byteArrayOutputStream2 = byteArrayOutputStream2;
                        SLog.error(UmengText.NET.IMAGEDOWN, e);
                        try {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    byteArrayOutputStream2 = byteArrayOutputStream2;
                                } catch (IOException e15) {
                                    SLog.error(UmengText.NET.TOOL, e15);
                                    byteArrayOutputStream2 = byteArrayOutputStream2;
                                    if (byteArrayOutputStream2 != null) {
                                    }
                                }
                                if (byteArrayOutputStream2 != null) {
                                    try {
                                        byteArrayOutputStream2.close();
                                        byteArrayOutputStream2 = byteArrayOutputStream2;
                                    } catch (IOException e16) {
                                        String str2 = UmengText.NET.CLOSE;
                                        SLog.error(str2, e16);
                                        byteArrayOutputStream2 = str2;
                                    }
                                }
                            }
                            return null;
                        } catch (Throwable th2) {
                            if (byteArrayOutputStream2 != null) {
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = inputStream;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (inputStream2 != null) {
                        try {
                            try {
                                inputStream2.close();
                                if (byteArrayOutputStream != null) {
                                }
                            } catch (IOException e17) {
                                SLog.error(UmengText.NET.TOOL, e17);
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e18) {
                                        SLog.error(UmengText.NET.CLOSE, e18);
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e19) {
                                    SLog.error(UmengText.NET.CLOSE, e19);
                                }
                            }
                            throw th4;
                        }
                    }
                    throw th;
                }
            } catch (Exception e21) {
                e = e21;
                inputStream = null;
                byteArrayOutputStream2 = byteArrayOutputStream2;
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        } catch (Exception e22) {
            e = e22;
            byteArrayOutputStream2 = null;
            inputStream = null;
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream = null;
        }
    }
}
