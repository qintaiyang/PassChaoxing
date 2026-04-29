package com.hyphenate.cloud;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import anet.channel.request.Request;
import com.fanzhou.document.SpeechInfo;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.adapter.EMARHttpCallback;
import com.hyphenate.cloud.HttpClientController;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EMPrivateConstant;
import com.hyphenate.util.NetUtils;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HttpClientManager {
    private static int HIGH_SPEED_DOWNLOAD_BUF_SIZE = 30720;
    public static String Method_DELETE = "DELETE";
    public static String Method_GET = "GET";
    public static String Method_POST = "POST";
    public static String Method_PUT = "PUT";
    private static final int REQUEST_FAILED_CODE = 408;
    private static final String TAG = "HttpClientManager";
    private static volatile boolean isRetring = false;
    public static final int max_retries_times_on_connection_refused = 3;
    private static final int max_retry_times_on_connection_refused = 20;
    private static final int retriveInterval = 120000;
    private static volatile long retrivedTokenTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: p */
        private final HttpClientController.HttpParams f105667p;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.hyphenate.cloud.HttpClientManager$Builder$a */
        public class C28149a implements HttpCallback {

            /* renamed from: a */
            final /* synthetic */ EMARHttpCallback f105668a;

            public C28149a(EMARHttpCallback eMARHttpCallback) {
                this.f105668a = eMARHttpCallback;
            }

            @Override // com.hyphenate.cloud.HttpCallback
            public void onProgress(long j11, long j12) {
                EMARHttpCallback eMARHttpCallback = this.f105668a;
                if (eMARHttpCallback != null) {
                    eMARHttpCallback.onProgress(j11, j12);
                }
            }

            @Override // com.hyphenate.cloud.HttpCallback
            public void onSuccess(String str) {
            }

            @Override // com.hyphenate.cloud.HttpCallback
            public void onError(int i11, String str) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.hyphenate.cloud.HttpClientManager$Builder$b */
        public class C28150b extends Thread {

            /* renamed from: a */
            final /* synthetic */ HttpCallback f105670a;

            public C28150b(HttpCallback httpCallback) {
                this.f105670a = httpCallback;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Builder.this.executeNormal(this.f105670a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.hyphenate.cloud.HttpClientManager$Builder$c */
        public class C28151c extends Thread {

            /* renamed from: a */
            final /* synthetic */ HttpCallback f105672a;

            public C28151c(HttpCallback httpCallback) {
                this.f105672a = httpCallback;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Builder.this.executeFile(this.f105672a);
            }
        }

        public Builder() {
            this(EMClient.getInstance().getContext());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse executeFile(HttpCallback httpCallback) {
            HttpResponse httpResponse;
            try {
                httpResponse = executePrivate(httpCallback);
            } catch (Exception e11) {
                e = e11;
                httpResponse = null;
            }
            try {
                int i11 = httpResponse.code;
                if (i11 == 401) {
                    if (System.currentTimeMillis() - EMHttpClient.getInstance().chatConfig().m113029y() <= 600000) {
                        if (httpCallback != null) {
                            httpCallback.onError(i11, "unauthorized file");
                        }
                        httpResponse.content = "unauthorized file";
                    }
                    HttpClientController.HttpParams httpParams = this.f105667p;
                    if (httpParams.canRetry && httpParams.mRetryTimes > 0) {
                        String strM113014q = EMHttpClient.getInstance().chatConfig().m113014q();
                        HttpClientController.HttpParams httpParams2 = this.f105667p;
                        httpParams2.mUrl = HttpClientManager.getNewHost(httpParams2.mUrl, strM113014q);
                        this.f105667p.mRetryTimes--;
                        return executeFile(httpCallback);
                    }
                }
                return httpResponse;
            } catch (Exception e12) {
                e = e12;
                String message = e.getMessage() != null ? e.getMessage() : this.f105667p.isUploadFile ? "failed to upload the file" : "failed to download file";
                EMLog.m113211e(HttpClientManager.TAG, "error execute:" + message);
                if (message.toLowerCase().contains(EMPrivateConstant.CONNECTION_REFUSED) && NetUtils.hasNetwork(this.f105667p.mContext)) {
                    HttpClientController.HttpParams httpParams3 = this.f105667p;
                    if (!httpParams3.isDefaultRetry) {
                        httpParams3.isDefaultRetry = true;
                        httpParams3.mRetryTimes = 20;
                        httpParams3.canRetry = true;
                        String strM113014q2 = EMHttpClient.getInstance().chatConfig().m113014q();
                        HttpClientController.HttpParams httpParams4 = this.f105667p;
                        httpParams4.mUrl = HttpClientManager.getNewHost(httpParams4.mUrl, strM113014q2);
                        return executeFile(httpCallback);
                    }
                    if (httpParams3.canRetry && httpParams3.mRetryTimes > 0) {
                        String strM113014q3 = EMHttpClient.getInstance().chatConfig().m113014q();
                        HttpClientController.HttpParams httpParams5 = this.f105667p;
                        httpParams5.mUrl = HttpClientManager.getNewHost(httpParams5.mUrl, strM113014q3);
                        this.f105667p.mRetryTimes--;
                        return executeFile(httpCallback);
                    }
                }
                if (httpResponse == null) {
                    httpResponse = new HttpResponse();
                }
                if (httpResponse.code == 0) {
                    httpResponse.code = 408;
                }
                httpResponse.content = message;
                if (httpCallback != null) {
                    httpCallback.onError(httpResponse.code, message);
                }
                return httpResponse;
            }
        }

        public int execute(StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
            HttpResponse httpResponseExecutePrivate = null;
            try {
                httpResponseExecutePrivate = executePrivate(new C28149a(eMARHttpCallback));
                int i11 = httpResponseExecutePrivate.code;
                if (sb2 != null) {
                    try {
                        sb2.append(httpResponseExecutePrivate.content);
                        return i11;
                    } catch (Exception unused) {
                        EMLog.m113211e(HttpClientManager.TAG, "json parse exception remotefilepath:" + this.f105667p.mUrl);
                    }
                }
                return i11;
            } catch (Exception e11) {
                String message = e11.getMessage() != null ? e11.getMessage() : "failed to upload the files";
                EMLog.m113211e(HttpClientManager.TAG, "error asyncExecute:" + message);
                if (message.toLowerCase().contains(EMPrivateConstant.CONNECTION_REFUSED) && NetUtils.hasNetwork(this.f105667p.mContext)) {
                    HttpClientController.HttpParams httpParams = this.f105667p;
                    if (httpParams.canRetry && httpParams.mRetryTimes > 0) {
                        String strM113014q = EMHttpClient.getInstance().chatConfig().m113014q();
                        HttpClientController.HttpParams httpParams2 = this.f105667p;
                        httpParams2.mUrl = HttpClientManager.getNewHost(httpParams2.mUrl, strM113014q);
                        HttpClientController.HttpParams httpParams3 = this.f105667p;
                        httpParams3.mRetryTimes--;
                        EMLog.m113210d(HttpClientManager.TAG, "重试中。。。");
                        return execute(sb2, eMARHttpCallback);
                    }
                }
                if (sb2 != null) {
                    try {
                        sb2.append(message);
                    } catch (Exception unused2) {
                    }
                }
                if (e11 instanceof IllegalArgumentException) {
                    return -1;
                }
                if (e11 instanceof FileNotFoundException) {
                    return 404;
                }
                if (httpResponseExecutePrivate != null) {
                    return httpResponseExecutePrivate.code;
                }
                EMLog.m113211e(HttpClientManager.TAG, e11.getMessage());
                return 408;
            }
        }

        public Builder setParams(Map<String, String> map) {
            this.f105667p.mParams.putAll(map);
            return this;
        }

        public Builder setUrl(@NonNull String str) {
            this.f105667p.mUrl = str;
            return this;
        }

        public Builder uploadFile(String str) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            httpParams.mRequestMethod = "POST";
            httpParams.mLocalFileUri = str;
            httpParams.isUploadFile = true;
            return this;
        }

        public Builder(Context context) {
            this.f105667p = new HttpClientController.HttpParams(context);
        }

        private void asyncExecuteFile(HttpCallback httpCallback) {
            new C28151c(httpCallback).start();
        }

        private void asyncExecuteNormal(HttpCallback httpCallback) {
            new C28150b(httpCallback).start();
        }

        private HttpResponse executePrivate(HttpCallback httpCallback) throws Exception {
            int i11;
            try {
                HttpClientController httpClientControllerBuild = build();
                HttpURLConnection httpURLConnectionM113092b = httpClientControllerBuild.m113092b();
                boolean z11 = false;
                if (httpURLConnectionM113092b.getDoOutput()) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionM113092b.getOutputStream());
                    httpClientControllerBuild.m113089a(this.f105667p.mParamsString, dataOutputStream);
                    httpClientControllerBuild.m113091a(this.f105667p.mParams, dataOutputStream);
                    try {
                        try {
                            this.f105667p.addFile(httpClientControllerBuild, dataOutputStream, httpCallback);
                        } catch (IOException e11) {
                            if (TextUtils.isEmpty(e11.getMessage()) || !e11.getMessage().contains("Connection reset")) {
                                throw e11;
                            }
                            z11 = true;
                        }
                    } finally {
                        dataOutputStream.close();
                    }
                }
                HttpResponse response = this.f105667p.getResponse(httpClientControllerBuild);
                if (z11 && (i11 = response.code) != 413) {
                    if (httpCallback != null) {
                        httpCallback.onError(i11, "Connection reset but not 413");
                    }
                    response.content = "Connection reset but not 413";
                }
                if (response.code == 401) {
                    EMClient.getInstance().notifyTokenExpired(response.content);
                }
                int i12 = response.code;
                if (i12 == 200) {
                    if (this.f105667p.isDownloadFile) {
                        return download(response, httpCallback);
                    }
                    if (httpCallback != null) {
                        httpCallback.onSuccess(response.content);
                    }
                } else if (httpCallback != null) {
                    httpCallback.onError(i12, response.content);
                }
                return response;
            } catch (IOException e12) {
                EMLog.m113211e(HttpClientManager.TAG, "exception: " + e12.getClass().getSimpleName() + " error message = " + e12.getMessage());
                throw e12;
            } catch (IllegalStateException e13) {
                EMLog.m113211e(HttpClientManager.TAG, "error message = " + e13.getMessage());
                throw e13;
            }
        }

        public void asyncExecute(HttpCallback httpCallback) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            if (httpParams.isUploadFile || httpParams.isDownloadFile) {
                asyncExecuteFile(httpCallback);
            } else {
                asyncExecuteNormal(httpCallback);
            }
        }

        public HttpClientController build() throws IOException {
            HttpClientController httpClientController = new HttpClientController(this.f105667p.mContext);
            this.f105667p.apply(httpClientController);
            return httpClientController;
        }

        public Builder checkAndProcessSSL(boolean z11) {
            this.f105667p.isCheckSSL = z11;
            return this;
        }

        public Builder delete() {
            this.f105667p.mRequestMethod = Request.Method.DELETE;
            return this;
        }

        public Builder downloadFile(String str) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            httpParams.mRequestMethod = "GET";
            httpParams.mDownloadPath = str;
            httpParams.isDownloadFile = true;
            return this;
        }

        public Builder followRedirect(boolean z11) {
            this.f105667p.followRedirect = z11;
            return this;
        }

        public Builder get() {
            this.f105667p.mRequestMethod = "GET";
            return this;
        }

        public Builder isCanRetry(boolean z11) {
            this.f105667p.canRetry = z11;
            return this;
        }

        public Builder offset(long j11) {
            this.f105667p.offset = j11;
            return this;
        }

        public Builder partLength(long j11) {
            this.f105667p.partLength = j11;
            return this;
        }

        public Builder partNum(int i11) {
            this.f105667p.partNum = i11;
            return this;
        }

        public Builder post() {
            this.f105667p.mRequestMethod = "POST";
            return this;
        }

        public Builder put() {
            this.f105667p.mRequestMethod = Request.Method.PUT;
            return this;
        }

        public Builder setConnectTimeout(int i11) {
            this.f105667p.mConnectTimeout = i11;
            return this;
        }

        public Builder setDownloadPath(String str) {
            this.f105667p.mDownloadPath = str;
            return this;
        }

        public Builder setFileKey(String str) {
            this.f105667p.mFileKey = str;
            return this;
        }

        public Builder setFilename(String str) {
            this.f105667p.mFilename = str;
            return this;
        }

        public Builder setHeader(String str, String str2) {
            this.f105667p.mHeaders.put(str, str2);
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.f105667p.mHeaders.putAll(map);
            return this;
        }

        public Builder setLocalFilePath(String str) {
            this.f105667p.mLocalFileUri = str;
            return this;
        }

        public Builder setParam(String str, String str2) {
            this.f105667p.mParams.put(str, str2);
            return this;
        }

        public Builder setParams(String str) {
            this.f105667p.mParamsString = str;
            return this;
        }

        public Builder setReadTimeout(int i11) {
            this.f105667p.mReadTimeout = i11;
            return this;
        }

        public Builder setRequestMethod(@NonNull String str) {
            this.f105667p.mRequestMethod = str;
            return this;
        }

        public Builder setRetryTimes(int i11) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            httpParams.canRetry = true;
            httpParams.mRetryTimes = i11;
            return this;
        }

        public Builder setUrl(@NonNull String str, int i11) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            httpParams.mUrl = str;
            httpParams.mPort = i11;
            return this;
        }

        public Builder withToken(boolean z11) {
            this.f105667p.isNotUseToken = !z11;
            return this;
        }

        private HttpResponse download(HttpResponse httpResponse, HttpCallback httpCallback) throws IllegalStateException, IOException {
            String filePath = EMFileHelper.getInstance().getFilePath(this.f105667p.mDownloadPath);
            if (!TextUtils.isEmpty(filePath)) {
                File file = new File(filePath);
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
            }
            if ((this.f105667p.mDownloadPath.startsWith("content") ? HttpClientManager.onDownloadCompleted(httpResponse, EMFileHelper.getInstance().formatInUri(this.f105667p.mLocalFileUri), httpCallback) : HttpClientManager.onDownloadCompleted(httpResponse, filePath, httpCallback)) <= 0) {
                if (httpCallback != null) {
                    httpCallback.onError(408, "downloaded content size is zero!");
                }
                httpResponse.code = 408;
                httpResponse.content = "downloaded content size is zero!";
                return httpResponse;
            }
            if (httpCallback != null) {
                EMLog.m113211e(HttpClientManager.TAG, "download successfully");
                httpCallback.onSuccess("download successfully");
            }
            return httpResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public HttpResponse executeNormal(HttpCallback httpCallback) {
            HttpResponse httpResponse;
            String message;
            int i11;
            int i12;
            try {
                httpResponse = executePrivate(httpCallback);
            } catch (Exception e11) {
                e = e11;
                httpResponse = null;
            }
            try {
                if (httpResponse.code != 200) {
                    HttpClientController.HttpParams httpParams = this.f105667p;
                    if (httpParams.canRetry && (i12 = httpParams.mRetryTimes) > 0) {
                        httpParams.mRetryTimes = i12 - 1;
                        return executeNormal(httpCallback);
                    }
                }
                return httpResponse;
            } catch (Exception e12) {
                e = e12;
                if (e.getMessage() != null) {
                    message = e.getMessage();
                } else {
                    message = "failed to request";
                }
                EMLog.m113211e(HttpClientManager.TAG, "error execute:" + message);
                HttpClientController.HttpParams httpParams2 = this.f105667p;
                if (httpParams2.canRetry && (i11 = httpParams2.mRetryTimes) > 0) {
                    httpParams2.mRetryTimes = i11 - 1;
                    return executeNormal(httpCallback);
                }
                if (httpResponse == null) {
                    httpResponse = new HttpResponse();
                }
                if (httpResponse.code == 0) {
                    httpResponse.code = 408;
                }
                httpResponse.content = message;
                if (httpCallback != null) {
                    httpCallback.onError(httpResponse.code, message);
                }
                return httpResponse;
            }
        }

        public Builder uploadFile(String str, String str2, String str3) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            httpParams.mRequestMethod = "POST";
            httpParams.mLocalFileUri = str;
            httpParams.mFilename = str2;
            httpParams.mFileKey = str3;
            httpParams.isUploadFile = true;
            return this;
        }

        public HttpResponse execute() {
            return execute(null);
        }

        public HttpResponse execute(HttpCallback httpCallback) {
            HttpClientController.HttpParams httpParams = this.f105667p;
            if (!httpParams.isUploadFile && !httpParams.isDownloadFile) {
                return executeNormal(httpCallback);
            }
            return executeFile(httpCallback);
        }
    }

    public static int downloadFile(String str, String str2, Map<String, String> map, EMARHttpCallback eMARHttpCallback) {
        return new Builder(EMClient.getInstance().getContext()).downloadFile(str2).setConnectTimeout(30000).setUrl(str).setHeaders(map).execute(null, eMARHttpCallback);
    }

    public static HttpResponse httpExecute(String str, Map<String, String> map, String str2, String str3, int i11) throws IOException {
        return new Builder(EMClient.getInstance().getContext()).setRequestMethod(str3).setUrl(str).setConnectTimeout(i11).setHeaders(map).withToken(false).setParams(str2).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long onDownloadCompleted(HttpResponse httpResponse, String str, HttpCallback httpCallback) throws IllegalStateException, IOException {
        long j11 = httpResponse.contentLength;
        InputStream inputStream = httpResponse.inputStream;
        EMLog.m113210d(TAG, "inputStream length = " + inputStream.available());
        File file = new File(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            byte[] bArr = new byte[HIGH_SPEED_DOWNLOAD_BUF_SIZE];
            long j12 = 0;
            int i11 = 0;
            while (true) {
                try {
                    try {
                        int i12 = inputStream.read(bArr);
                        if (i12 == -1) {
                            long length = file.length();
                            fileOutputStream.close();
                            inputStream.close();
                            return length;
                        }
                        j12 += i12;
                        int i13 = (int) ((100 * j12) / j11);
                        EMLog.m113210d(TAG, i13 + "");
                        if (i13 == 100 || i13 > i11 + 5) {
                            if (httpCallback != null) {
                                httpCallback.onProgress(j11, j12);
                            }
                            i11 = i13;
                        }
                        fileOutputStream.write(bArr, 0, i12);
                    } catch (IOException e11) {
                        EMLog.m113211e(TAG, e11.getMessage());
                        throw e11;
                    }
                } catch (Throwable th2) {
                    fileOutputStream.close();
                    inputStream.close();
                    throw th2;
                }
            }
        } catch (IOException e12) {
            EMLog.m113211e(TAG, e12.getMessage());
            inputStream.close();
            throw e12;
        }
    }

    public static Pair<Integer, String> sendRequestWithToken(String str, String str2, String str3) throws HyphenateException {
        HashMap map = new HashMap();
        map.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
        try {
            return sendHttpRequestWithRetryToken(str, map, str2, str3);
        } catch (IOException e11) {
            String string = " send request : " + str + " failed!";
            if (e11.toString() != null) {
                string = e11.toString();
            }
            EMLog.m113210d(TAG, string);
            throw new HyphenateException(1, string);
        }
    }

    public static Pair<Integer, String> sendDeleteRequest(String str, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, null, map, Method_DELETE);
    }

    public static Pair<Integer, String> sendGetRequest(String str, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, null, map, Method_GET);
    }

    public static Pair<Integer, String> sendPostRequest(String str, String str2, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, str2, map, Method_POST);
    }

    public static Pair<Integer, String> sendPutRequest(String str, String str2, Map<String, String> map) throws HyphenateException {
        return sendRequestWithToken(str, str2, map, Method_PUT);
    }

    public static Pair<Integer, String> sendRequest(String str, Map<String, String> map, String str2, String str3) throws HyphenateException, IOException {
        HttpResponse httpResponseExecute = new Builder(EMClient.getInstance().getContext()).setRequestMethod(str3).setUrl(str).setHeaders(map).setParams(str2).execute();
        if (httpResponseExecute != null) {
            return new Pair<>(Integer.valueOf(httpResponseExecute.code), httpResponseExecute.content);
        }
        return null;
    }

    public static int uploadFile(String str, String str2, String str3, Map<String, String> map, StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
        int iExecute = new Builder(EMClient.getInstance().getContext()).uploadFile(str).setUrl(str2).setFilename(str3).setConnectTimeout(30000).setHeaders(map).setHeader("app", EMClient.getInstance().getOptions().getAppKey()).setHeader("id", EMClient.getInstance().getCurrentUser()).execute(sb2, eMARHttpCallback);
        EMLog.m113210d(TAG, "upload code = " + iExecute);
        return iExecute;
    }

    public static int uploadInParts(String str, String str2, int i11, long j11, long j12, Map<String, String> map, StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
        int iExecute = new Builder(EMClient.getInstance().getContext()).uploadFile(str).partNum(i11).partLength(j11).offset(j12).setUrl(str2).setConnectTimeout(30000).setHeaders(map).put().setHeader("app", EMClient.getInstance().getOptions().getAppKey()).setHeader("id", EMClient.getInstance().getCurrentUser()).execute(sb2, eMARHttpCallback);
        EMLog.m113210d(TAG, "uploadInParts code = " + iExecute);
        return iExecute;
    }

    public static String getNewHost(String str, String str2) {
        return HttpClientConfig.getNewHost(str, str2);
    }

    public static Pair<Integer, String> sendHttpRequestWithRetryToken(String str, Map<String, String> map, String str2, String str3) throws HyphenateException, IOException {
        return sendRequest(str, map, str2, str3);
    }

    public static int downloadFile(String str, String str2, Map<String, String> map, StringBuilder sb2, EMARHttpCallback eMARHttpCallback) {
        return new Builder(EMClient.getInstance().getContext()).downloadFile(str2).setConnectTimeout(30000).setUrl(str).setHeaders(map).execute(sb2, eMARHttpCallback);
    }

    public static HttpResponse httpExecute(String str, Map<String, String> map, String str2, String str3) throws IOException {
        return httpExecute(str, map, str2, str3, HttpClientConfig.getTimeout(map) * 1000);
    }

    public static Pair<Integer, String> sendRequestWithToken(String str, String str2, Map<String, String> map, String str3) throws HyphenateException {
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(map.get("Authorization"))) {
            map.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
        }
        try {
            return sendHttpRequestWithRetryToken(str, map, str2, str3);
        } catch (IOException e11) {
            String string = " send request : " + str + " failed!";
            if (e11.toString() != null) {
                string = e11.toString();
            }
            EMLog.m113210d(TAG, string);
            throw new HyphenateException(1, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long onDownloadCompleted(HttpResponse httpResponse, Uri uri, HttpCallback httpCallback) throws Exception {
        long j11 = httpResponse.contentLength;
        InputStream inputStream = httpResponse.inputStream;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(EMClient.getInstance().getContext().getContentResolver().openFileDescriptor(uri, SpeechInfo.WORD).getFileDescriptor());
            byte[] bArr = new byte[HIGH_SPEED_DOWNLOAD_BUF_SIZE];
            long j12 = 0;
            int i11 = 0;
            while (true) {
                try {
                    try {
                        int i12 = inputStream.read(bArr);
                        if (i12 != -1) {
                            j12 += i12;
                            int i13 = (int) ((100 * j12) / j11);
                            EMLog.m113210d(TAG, i13 + "");
                            if (i13 == 100 || i13 > i11 + 5) {
                                if (httpCallback != null) {
                                    httpCallback.onProgress(j11, j12);
                                }
                                i11 = i13;
                            }
                            fileOutputStream.write(bArr, 0, i12);
                            EMLog.m113210d(TAG, "执行写入操作 count = " + i12);
                        } else {
                            EMLog.m113210d(TAG, "download by uri fileExistByUri = " + EMFileHelper.getInstance().isFileExist(uri));
                            long jAvailable = inputStream.available();
                            fileOutputStream.close();
                            inputStream.close();
                            return jAvailable;
                        }
                    } catch (IOException e11) {
                        EMLog.m113211e(TAG, e11.getMessage());
                        throw e11;
                    }
                } catch (Throwable th2) {
                    fileOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th2;
                }
            }
        } catch (Exception e12) {
            EMLog.m113211e(TAG, e12.getMessage());
            inputStream.close();
            throw e12;
        }
    }
}
