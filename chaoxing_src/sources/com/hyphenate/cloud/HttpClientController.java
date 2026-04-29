package com.hyphenate.cloud;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import anet.channel.request.Request;
import com.hyphenate.chat.EMClient;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.apache.http.HttpHeaders;
import org.apache.http.protocol.HTTP;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class HttpClientController {

    /* renamed from: e */
    private static final String f105655e = "HttpClientController";

    /* renamed from: f */
    private static final String[] f105656f = {"GET", "POST", "HEAD", Request.Method.OPTION, Request.Method.PUT, Request.Method.DELETE, "TRACE"};

    /* renamed from: g */
    private static int f105657g = 60000;

    /* renamed from: h */
    private static int f105658h = 60000;

    /* renamed from: i */
    private static final String f105659i = UUID.randomUUID().toString();

    /* renamed from: j */
    private static final String f105660j = "--";

    /* renamed from: k */
    private static final String f105661k = "\r\n";

    /* renamed from: l */
    private static final String f105662l = "Android";

    /* renamed from: a */
    private final Context f105663a;

    /* renamed from: b */
    private URL f105664b;

    /* renamed from: c */
    private HttpURLConnection f105665c;

    /* renamed from: d */
    private boolean f105666d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HttpParams {
        public boolean canRetry;
        public boolean isCheckSSL;
        public boolean isDefaultRetry;
        public boolean isDownloadFile;
        public boolean isNotUseToken;
        public boolean isTokenExceeded;
        public boolean isUploadFile;
        public int mConnectTimeout;
        public final Context mContext;
        public String mDownloadPath;
        public String mFileKey;
        public String mFilename;
        public String mLocalFileUri;
        public String mParamsString;
        public int mReadTimeout;
        public String mRequestMethod;
        public int mRetryTimes;
        public String mUrl;
        public long offset;
        public long partLength;
        public int mPort = -1;
        public boolean followRedirect = true;
        public Map<String, String> mHeaders = new HashMap();
        public Map<String, String> mParams = new HashMap();
        public int partNum = -1;

        public void addFile(HttpClientController httpClientController, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
            if (this.isUploadFile) {
                if (this.partNum != -1) {
                    EMLog.m113211e(HttpClientController.f105655e, "upload part file");
                    httpClientController.m113075a(EMFileHelper.getInstance().formatInUri(this.mLocalFileUri), this.partNum, this.partLength, this.offset, outputStream, httpCallback);
                } else {
                    EMLog.m113211e(HttpClientController.f105655e, "upload normal file");
                    httpClientController.m113088a(this.mFileKey, EMFileHelper.getInstance().formatInUri(this.mLocalFileUri), this.mFilename, outputStream, httpCallback);
                }
            }
        }

        public void apply(HttpClientController httpClientController) throws IOException {
            int i11 = this.mPort;
            if (i11 != -1) {
                httpClientController.m113087a(this.mUrl, i11);
            } else {
                httpClientController.m113096c(this.mUrl);
            }
            httpClientController.m113094b(this.mRequestMethod);
            if ("GET".equalsIgnoreCase(this.mRequestMethod)) {
                httpClientController.m113102j();
            } else if (Request.Method.DELETE.equalsIgnoreCase(this.mRequestMethod)) {
                httpClientController.m113101i();
            } else {
                httpClientController.m113103k();
            }
            httpClientController.m113085a(this.mConnectTimeout);
            httpClientController.m113093b(this.mReadTimeout);
            httpClientController.m113100h();
            if (!this.isNotUseToken) {
                httpClientController.m113104l();
            }
            httpClientController.m113095b(this.followRedirect);
            if (this.isUploadFile) {
                httpClientController.m113105m();
                httpClientController.m113106n();
            }
            if (this.isDownloadFile) {
                if (TextUtils.isEmpty(this.mDownloadPath)) {
                    throw new FileNotFoundException("file download path is empty");
                }
                checkDownloadProperty();
            }
            httpClientController.m113078a(this.mUrl);
            checkToken();
            httpClientController.m113090a(this.mHeaders);
        }

        public void checkDownloadProperty() {
            if (this.isDownloadFile) {
                this.mHeaders.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
                this.mHeaders.put(HttpHeaders.ACCEPT, "application/octet-stream");
            }
        }

        public void checkToken() {
            if (this.mHeaders.keySet().contains("Authorization") && TextUtils.isEmpty(this.mHeaders.get("Authorization"))) {
                this.mHeaders.put("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
            }
        }

        public HttpResponse getExceptionResponse(HttpClientController httpClientController, IOException iOException) throws IOException {
            if (httpClientController != null) {
                return httpClientController.m113084a(iOException);
            }
            return null;
        }

        public HttpResponse getResponse(HttpClientController httpClientController) throws IOException {
            return this.isDownloadFile ? httpClientController.m113097d() : httpClientController.m113098e();
        }

        public HttpParams(Context context) {
            this.mContext = context;
        }

        public String getRedirectionUrl(HttpClientController httpClientController) {
            return httpClientController.m113083g();
        }
    }

    /* renamed from: a */
    private void m113079a(boolean z11) throws IllegalStateException {
    }

    /* renamed from: b */
    public void m113094b(String str) throws ProtocolException {
        this.f105665c.setRequestMethod(str);
    }

    /* renamed from: c */
    public void m113096c(String str) throws IOException {
        m113087a(str, -1);
    }

    /* renamed from: c */
    private String m113082c() {
        return "\r\n--" + f105659i + "--\r\n";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public String m113083g() {
        return this.f105665c.getHeaderField("Location");
    }

    /* renamed from: b */
    public void m113093b(int i11) {
        if (i11 <= 0) {
            i11 = f105658h;
        }
        this.f105665c.setReadTimeout(i11);
    }

    /* renamed from: d */
    public HttpResponse m113097d() throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        httpResponse.code = this.f105665c.getResponseCode();
        httpResponse.contentLength = this.f105665c.getContentLength();
        InputStream errorStream = this.f105665c.getErrorStream();
        httpResponse.errorStream = errorStream;
        if (httpResponse.code != 200) {
            httpResponse.content = m113072a(errorStream);
        }
        try {
            httpResponse.inputStream = this.f105665c.getInputStream();
        } catch (IOException e11) {
            try {
                if (!TextUtils.isEmpty(httpResponse.content)) {
                    JSONObject jSONObject = new JSONObject(httpResponse.content);
                    if (jSONObject.has("error_description")) {
                        String string = jSONObject.getString("error_description");
                        if (e11.getClass().getSimpleName().equals("FileNotFoundException")) {
                            throw new FileNotFoundException(string);
                        }
                        throw e11;
                    }
                }
            } catch (JSONException e12) {
                throw new RuntimeException(e12);
            }
        }
        m113080a(false, httpResponse);
        return httpResponse;
    }

    /* renamed from: e */
    public HttpResponse m113098e() throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        int responseCode = this.f105665c.getResponseCode();
        httpResponse.code = responseCode;
        if (responseCode == 200) {
            httpResponse.contentLength = this.f105665c.getContentLength();
            InputStream inputStream = this.f105665c.getInputStream();
            httpResponse.inputStream = inputStream;
            httpResponse.content = m113072a(inputStream);
        } else {
            InputStream errorStream = this.f105665c.getErrorStream();
            httpResponse.errorStream = errorStream;
            httpResponse.content = m113072a(errorStream);
        }
        m113080a(false, httpResponse);
        return httpResponse;
    }

    /* renamed from: f */
    public HttpURLConnection m113099f() {
        return this.f105665c;
    }

    /* renamed from: h */
    public void m113100h() {
        this.f105665c.setRequestProperty("User-agent", HttpClientConfig.getDefaultUserAgent());
        this.f105665c.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
    }

    /* renamed from: i */
    public void m113101i() {
        this.f105665c.setDoOutput(true);
        this.f105665c.setDoInput(true);
        this.f105665c.setUseCaches(false);
    }

    /* renamed from: j */
    public void m113102j() {
        this.f105665c.setDoInput(true);
    }

    /* renamed from: k */
    public void m113103k() {
        this.f105665c.setDoOutput(true);
        this.f105665c.setDoInput(true);
        this.f105665c.setUseCaches(false);
    }

    /* renamed from: l */
    public void m113104l() {
        this.f105665c.setRequestProperty("Authorization", "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
    }

    /* renamed from: m */
    public void m113105m() {
        this.f105665c.setRequestProperty("Charset", "UTF-8");
        this.f105665c.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + f105659i);
    }

    /* renamed from: n */
    public void m113106n() {
        this.f105665c.setChunkedStreamingMode(0);
    }

    public HttpClientController(Context context) {
        this.f105663a = context;
    }

    /* renamed from: b */
    public void m113095b(boolean z11) {
        this.f105665c.setInstanceFollowRedirects(z11);
    }

    /* renamed from: b */
    public HttpURLConnection m113092b() throws IllegalStateException, IOException {
        m113079a(false);
        this.f105665c.connect();
        return this.f105665c;
    }

    /* renamed from: a */
    public void m113087a(String str, int i11) throws IOException {
        URL url = new URL(HttpClientConfig.processUrl(HttpClientConfig.getFileRemoteUrl(str)));
        String protocol = url.getProtocol();
        int port = url.getPort();
        if (port != -1) {
            i11 = port;
        }
        URL url2 = new URL(protocol, url.getHost(), i11, url.getFile());
        this.f105664b = url2;
        this.f105665c = (HttpURLConnection) NBSInstrumentation.openConnection(url2.openConnection());
    }

    /* renamed from: b */
    private String m113081b(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : map.keySet()) {
            stringBuffer.append("--");
            stringBuffer.append(f105659i);
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Disposition: form-data; name=\"" + str + "\"");
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Type: text/plain");
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Length: " + map.get(str).length());
            stringBuffer.append("\r\n");
            stringBuffer.append("\r\n");
            stringBuffer.append(map.get(str));
            stringBuffer.append("\r\n");
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m113085a(int i11) {
        if (i11 <= 0) {
            i11 = f105657g;
        }
        this.f105665c.setConnectTimeout(i11);
    }

    /* renamed from: a */
    public void m113090a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f105665c.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: a */
    public void m113091a(Map<String, String> map, OutputStream outputStream) throws IOException {
        if (map == null || map.size() <= 0) {
            return;
        }
        String strM113081b = m113081b(map);
        if (TextUtils.isEmpty(strM113081b)) {
            return;
        }
        outputStream.write(strM113081b.getBytes());
        outputStream.flush();
    }

    /* renamed from: a */
    public void m113089a(String str, OutputStream outputStream) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        outputStream.write(str.getBytes());
        outputStream.flush();
    }

    /* renamed from: a */
    public void m113086a(Uri uri, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        m113088a("file", uri, null, outputStream, httpCallback);
    }

    /* renamed from: a */
    public void m113088a(String str, Uri uri, String str2, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        if (TextUtils.isEmpty(str)) {
            str = "file";
        }
        String str3 = str;
        if (EMFileHelper.getInstance().isFileExist(uri)) {
            String filename = EMFileHelper.getInstance().getFilename(uri);
            String fileMimeType = EMFileHelper.getInstance().getFileMimeType(uri);
            long fileLength = EMFileHelper.getInstance().getFileLength(uri);
            String str4 = !TextUtils.isEmpty(str2) ? str2 : filename;
            String filePath = EMFileHelper.getInstance().getFilePath(uri);
            InputStream inputStreamOpenInputStream = null;
            try {
                if (!TextUtils.isEmpty(filePath) && new File(filePath).exists()) {
                    inputStreamOpenInputStream = new FileInputStream(new File(filePath));
                } else {
                    inputStreamOpenInputStream = this.f105663a.getContentResolver().openInputStream(uri);
                }
                long jAvailable = inputStreamOpenInputStream.available();
                long j11 = jAvailable > fileLength ? jAvailable : fileLength;
                long j12 = j11;
                outputStream.write(m113074a(str3, str4, fileMimeType, j11).getBytes());
                byte[] bArr = new byte[2048];
                long j13 = 0;
                while (true) {
                    int i11 = inputStreamOpenInputStream.read(bArr);
                    if (i11 != -1) {
                        outputStream.write(bArr, 0, i11);
                        j13 += i11;
                        if (j13 > j12) {
                            j13 = j12;
                        }
                        if (httpCallback != null) {
                            httpCallback.onProgress(j12, j13);
                        }
                    } else {
                        inputStreamOpenInputStream.close();
                        outputStream.write(m113082c().getBytes());
                        outputStream.flush();
                        return;
                    }
                }
            } finally {
            }
        } else {
            throw new FileNotFoundException("file not exist");
        }
    }

    /* renamed from: a */
    private void m113080a(boolean z11, HttpResponse httpResponse) {
        if (this.f105665c == null || httpResponse == null || z11) {
            return;
        }
        String str = f105655e;
        EMLog.m113210d(str, "response code: " + httpResponse.code);
        if (httpResponse.code != 200) {
            EMLog.m113210d(str, "error message: " + httpResponse.content);
        }
    }

    /* renamed from: a */
    public HttpResponse m113084a(Exception exc) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        HttpURLConnection httpURLConnection = this.f105665c;
        if (httpURLConnection != null) {
            httpResponse.code = httpURLConnection.getResponseCode();
            httpResponse.contentLength = this.f105665c.getContentLength();
            httpResponse.errorStream = this.f105665c.getErrorStream();
            this.f105665c.disconnect();
        }
        httpResponse.exception = exc;
        return httpResponse;
    }

    /* renamed from: a */
    private String m113072a(InputStream inputStream) throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line + "\n");
                } else {
                    return sb2.toString();
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m113074a(String str, String str2, String str3, long j11) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\r\n");
        stringBuffer.append("--");
        stringBuffer.append(f105659i);
        stringBuffer.append("\r\n");
        stringBuffer.append("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"");
        stringBuffer.append("\r\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Content-Type: ");
        sb2.append(str3);
        stringBuffer.append(sb2.toString());
        stringBuffer.append("\r\n");
        stringBuffer.append("Content-Length: " + j11);
        stringBuffer.append("\r\n");
        stringBuffer.append("\r\n");
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113078a(String str) {
        HttpClientConfig.checkAndProcessSSL(str, this.f105665c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113075a(Uri uri, int i11, long j11, long j12, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        InputStream inputStreamOpenInputStream;
        if (!EMFileHelper.getInstance().isFileExist(uri)) {
            throw new FileNotFoundException("file not exist");
        }
        if (i11 > 0 && j11 >= 0 && j12 >= 0) {
            String filePath = EMFileHelper.getInstance().getFilePath(uri);
            InputStream inputStream = null;
            try {
                if (!TextUtils.isEmpty(filePath) && new File(filePath).exists()) {
                    inputStreamOpenInputStream = new FileInputStream(new File(filePath));
                } else {
                    inputStreamOpenInputStream = this.f105663a.getContentResolver().openInputStream(uri);
                }
                InputStream inputStream2 = inputStreamOpenInputStream;
                if (inputStream2 == null) {
                    throw new IOException("can't open file input stream");
                }
                if (j12 <= inputStream2.available()) {
                    outputStream.write(m113073a("blob", i11, j11).getBytes());
                    byte[] bArr = new byte[2048];
                    while (j12 > 0) {
                        long jSkip = inputStream2.skip(j12);
                        if (jSkip == 0) {
                            break;
                        } else {
                            j12 -= jSkip;
                        }
                    }
                    long j13 = j11;
                    do {
                        int i12 = inputStream2.read(bArr, 0, (int) Math.min(2048, j13));
                        if (i12 == -1) {
                            break;
                        }
                        outputStream.write(bArr, 0, i12);
                        j13 -= i12;
                        if (httpCallback != null) {
                            httpCallback.onProgress(j11, j11 - j13);
                        }
                    } while (j13 != 0);
                    inputStream2.close();
                    outputStream.write(m113082c().getBytes());
                    outputStream.flush();
                    return;
                }
                throw new IllegalArgumentException("the upload  part file start position is greater than the file size");
            } catch (Throwable th2) {
                if (0 != 0) {
                    inputStream.close();
                }
                throw th2;
            }
        }
        throw new IllegalArgumentException("the upload part file params is invalid");
    }

    /* renamed from: a */
    private String m113073a(String str, int i11, long j11) throws UnsupportedEncodingException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\r\n");
        stringBuffer.append("--");
        String str2 = f105659i;
        stringBuffer.append(str2);
        stringBuffer.append("\r\n");
        stringBuffer.append("Content-Disposition: form-data; name=\"part_number\"");
        stringBuffer.append("\r\n");
        stringBuffer.append("\r\n");
        stringBuffer.append(i11);
        stringBuffer.append("\r\n");
        stringBuffer.append("--");
        stringBuffer.append(str2);
        stringBuffer.append("\r\n");
        stringBuffer.append("Content-Disposition: form-data; name=\"part_file\"; filename=\"" + str + "\"");
        stringBuffer.append("\r\n");
        stringBuffer.append("Content-Type: application/octet-stream");
        stringBuffer.append("\r\n");
        stringBuffer.append("\r\n");
        return stringBuffer.toString();
    }
}
