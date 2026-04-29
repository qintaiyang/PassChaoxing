package io.agora.utils;

import android.os.AsyncTask;
import android.util.Base64;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
class HttpAsyncTask extends AsyncTask<HttpAsyncTaskParam, Void, Void> {
    private static final int SIZE_FOR_CALLBACK = 16384;
    private long nativeHandle;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    private static native int nativeNotifyResponse(long handle, int status, int errorCode, byte[] body, int size, Map<String, String> headers);

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Void doInBackground(HttpAsyncTaskParam[] params) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidDoInBackground2;
    }

    public HttpAsyncTask(long nativeHandle) {
        this.nativeHandle = nativeHandle;
    }

    private int notifyNativeResponse(int status, int errorCode, byte[] body, Map<String, String> headers) {
        int length;
        int i11;
        int i12;
        byte[] bArr;
        Map<String, String> map;
        long j11 = this.nativeHandle;
        if (body != null) {
            length = body.length;
            i12 = errorCode;
            bArr = body;
            map = headers;
            i11 = status;
        } else {
            length = 0;
            i11 = status;
            i12 = errorCode;
            bArr = body;
            map = headers;
        }
        return nativeNotifyResponse(j11, i11, i12, bArr, length, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Void doInBackground2(HttpAsyncTaskParam... httpAsyncTaskParamArr) throws Throwable {
        String str;
        ?? r92;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        byte[] byteArray;
        DataInputStream dataInputStream;
        byte[] byteArray2;
        String str2;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (httpAsyncTaskParamArr.length >= 1) {
            HttpAsyncTaskParam httpAsyncTaskParam = httpAsyncTaskParamArr[0];
            try {
                URL url = new URL(httpAsyncTaskParam.fullUrl);
                Proxy proxy = httpAsyncTaskParam.httpProxy;
                HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy != null ? NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxy)) : NBSInstrumentation.openConnection(url.openConnection()));
                HashMap<String, String> map = httpAsyncTaskParam.headers;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                String str3 = httpAsyncTaskParam.user;
                if (str3 != null && !str3.isEmpty() && (str2 = httpAsyncTaskParam.pass) != null && !str2.isEmpty()) {
                    String strEncodeToString = Base64.encodeToString((httpAsyncTaskParam.user + Constants.COLON_SEPARATOR + httpAsyncTaskParam.pass).getBytes(), 0);
                    StringBuilder sb2 = new StringBuilder();
                    str = "Basic ";
                    sb2.append("Basic ");
                    sb2.append(strEncodeToString);
                    httpURLConnection.setRequestProperty("Authorization", sb2.toString());
                }
                String str4 = httpAsyncTaskParam.agent;
                if (str4 != null && !str4.isEmpty()) {
                    httpURLConnection.setRequestProperty("User-Agent", httpAsyncTaskParam.agent);
                }
                httpURLConnection.setRequestMethod(httpAsyncTaskParam.method);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setInstanceFollowRedirects(false);
                int i11 = httpAsyncTaskParam.timeout_millsec;
                if (i11 > 0) {
                    httpURLConnection.setConnectTimeout(i11);
                    httpURLConnection.setReadTimeout(httpAsyncTaskParam.timeout_millsec);
                }
                if ("POST".equals(httpAsyncTaskParam.method)) {
                    httpURLConnection.setDoOutput(true);
                }
                if (httpAsyncTaskParam.body != null) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(httpAsyncTaskParam.body);
                    dataOutputStream.flush();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                HashMap map2 = new HashMap();
                if (headerFields != null) {
                    str = str;
                    for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                        String key = entry2.getKey();
                        String str5 = entry2.getValue().get(0);
                        String str6 = key;
                        if (key == null) {
                            str6 = "";
                        }
                        if (str5 == null) {
                            str5 = "";
                        }
                        map2.put(str6, str5);
                        str = str6;
                    }
                }
                Log.i("HttpAsyncTask", "resp code: " + responseCode);
                if (responseCode / 100 == 2 || responseCode / 100 == 3) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        bArr = new byte[4096];
                    } catch (Throwable th2) {
                        th = th2;
                        r92 = str;
                    }
                    try {
                        dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                        byteArray = null;
                        while (true) {
                            try {
                                int i12 = dataInputStream.read(bArr);
                                if (i12 <= 0) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i12);
                                if (byteArrayOutputStream.size() >= 16384) {
                                    byteArray = byteArrayOutputStream.toByteArray();
                                    if (notifyNativeResponse(responseCode, 0, byteArray, map2) != 0) {
                                        break;
                                    }
                                    byteArrayOutputStream.reset();
                                }
                            } catch (Exception e11) {
                                e = e11;
                                Log.e("HttpAsyncTask", "got exception " + e.toString());
                                if (dataInputStream != null) {
                                    dataInputStream.close();
                                }
                                byteArray2 = byteArray;
                                responseCode = 404;
                                notifyNativeResponse(responseCode, 1, byteArray2, map2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return null;
                            }
                        }
                        byteArray2 = byteArrayOutputStream.toByteArray();
                        dataInputStream.close();
                    } catch (Exception e12) {
                        e = e12;
                        byteArray = null;
                        dataInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        r92 = 0;
                        if (r92 != 0) {
                            r92.close();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th;
                    }
                } else {
                    String responseMessage = httpURLConnection.getResponseMessage();
                    byteArray2 = responseMessage != null ? responseMessage.getBytes() : null;
                }
                notifyNativeResponse(responseCode, 1, byteArray2, map2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (Exception unused) {
            }
        }
        notifyNativeResponse(404, 1, null, null);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
