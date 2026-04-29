package com.baidu.speech.utils.auth;

import com.baidu.speech.utils.LogUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RangeFileAsyncHttpResponseHandler extends FileAsyncHttpResponseHandler {
    public static final String HEADER_CONTENT_RANGE = "Content-Range";
    private static final String TAG = "RangeFileAsyncHttpRH";
    private boolean append;
    private long current;

    public byte[] getResponseData(HttpResponseEntity httpResponseEntity) throws IOException {
        if (httpResponseEntity != null) {
            try {
                InputStream content = httpResponseEntity.getContent();
                long contentLength = httpResponseEntity.getContentLength();
                FileOutputStream fileOutputStream = new FileOutputStream(getTargetFile(), this.append);
                if (content != null) {
                    try {
                        byte[] bArr = new byte[4096];
                        int i11 = 0;
                        while (true) {
                            int i12 = content.read(bArr);
                            if (i12 == -1 || Thread.currentThread().isInterrupted()) {
                                break;
                            }
                            i11 += i12;
                            fileOutputStream.write(bArr, 0, i12);
                            onProgress(i11, contentLength);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return new byte[0];
    }

    public void updateRequestHeaders(HttpURLConnection httpURLConnection) {
        if (this.file.exists() && this.file.canWrite()) {
            this.current = this.file.length();
        }
        if (this.current > 0) {
            this.append = true;
            httpURLConnection.setRequestProperty("Range", "bytes=" + this.current + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        }
    }

    public RangeFileAsyncHttpResponseHandler(File file) {
        super(file);
        this.current = 0L;
        this.append = false;
    }

    @Override // com.baidu.speech.utils.auth.ResponseHandler, com.baidu.speech.utils.auth.ResponseHandlerInterface
    public void sendResponseMessage(HttpResponseEntity httpResponseEntity) {
        if (!Thread.currentThread().isInterrupted()) {
            int responseCode = httpResponseEntity.getResponseCode();
            Map<String, List<String>> header = httpResponseEntity.getHeader();
            if (responseCode == 416) {
                if (!Thread.currentThread().isInterrupted()) {
                    onFailure(responseCode, header, null, null);
                    return;
                }
                return;
            }
            if (responseCode > 300) {
                if (!Thread.currentThread().isInterrupted()) {
                    onFailure(responseCode, header, new Exception("response failed "), null);
                }
            } else if (!Thread.currentThread().isInterrupted()) {
                List<String> list = header.get("Content-Range");
                if (list == null) {
                    this.append = false;
                    this.current = 0L;
                } else {
                    LogUtil.m16931v(TAG, " HEADER_CONTENT_RANGE: " + ((Object) list.get(0)));
                }
                onSuccess(responseCode, header, httpResponseEntity.getContentType(), getResponseData(httpResponseEntity));
            }
        }
    }
}
