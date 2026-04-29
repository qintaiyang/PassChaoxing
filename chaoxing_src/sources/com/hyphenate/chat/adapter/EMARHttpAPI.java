package com.hyphenate.chat.adapter;

import android.text.TextUtils;
import com.hyphenate.cloud.HttpClientManager;
import com.hyphenate.cloud.HttpResponse;
import com.hyphenate.util.EMLog;
import java.io.IOException;
import java.util.Map;
import org.apache.http.conn.ConnectTimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMARHttpAPI {
    public static int REQUEST_FAILED_CODE = 408;
    public static final String TAG = "EMARHttpAPI";

    public static int download(String str, String str2, Map<String, String> map, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str2)) {
            return 400;
        }
        return HttpClientManager.downloadFile(str, str2, map, eMARHttpCallback);
    }

    public static int httpExecute(String str, Map<String, String> map, String str2, String str3, StringBuilder sb2) {
        int i11 = REQUEST_FAILED_CODE;
        try {
            HttpResponse httpResponse_httpExecute = _httpExecute(str, map, str2, str3);
            sb2.append(httpResponse_httpExecute.content);
            int i12 = httpResponse_httpExecute.code;
            i11 = i12 == 408 ? 301 : i12;
            EMLog.m113210d(TAG, "httpExecute code: " + i11);
            return i11;
        } catch (ConnectTimeoutException unused) {
            EMLog.m113211e(TAG, "ConnectTimeoutException");
            EMLog.m113211e(TAG, "can't catch exceptions");
            return i11;
        } catch (Exception e11) {
            EMLog.m113211e(TAG, e11.getClass().getSimpleName() + ": " + e11.getMessage());
            e11.printStackTrace();
            EMLog.m113211e(TAG, "can't catch exceptions");
            return i11;
        }
    }

    private static HttpResponse _httpExecute(String str, Map<String, String> map, String str2, String str3) throws IOException {
        return HttpClientManager.httpExecute(str, map, str2, str3);
    }

    public static int download(String str, String str2, Map<String, String> map, StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str2)) {
            return 400;
        }
        return HttpClientManager.downloadFile(str, str2, map, sb2, eMARHttpCallback);
    }

    public static int upload(String str, String str2, String str3, Map<String, String> map, StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str)) {
            return 400;
        }
        return HttpClientManager.uploadFile(str, str2, str3, map, sb2, eMARHttpCallback);
    }

    public static int uploadInParts(String str, String str2, int i11, long j11, long j12, Map<String, String> map, StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str)) {
            return 110;
        }
        return HttpClientManager.uploadInParts(str, str2, i11, j11, j12, map, sb2, eMARHttpCallback);
    }
}
