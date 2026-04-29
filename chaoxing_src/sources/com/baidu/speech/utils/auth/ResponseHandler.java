package com.baidu.speech.utils.auth;

import com.baidu.speech.utils.LogUtil;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class ResponseHandler implements ResponseHandlerInterface {
    private static final String TAG = "TtsResponseHandler";
    private URI requestURI = null;

    public abstract void onFailure(int i11, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2);

    public abstract void onSuccess(int i11, Map<String, List<String>> map, String str, byte[] bArr);

    @Override // com.baidu.speech.utils.auth.ResponseHandlerInterface
    public void sendErrorMessage(int i11, Map<String, List<String>> map, String str, Exception exc) {
        onFailure(i11, map, str, null, exc);
    }

    public URI getRequestURI() {
        return this.requestURI;
    }

    @Override // com.baidu.speech.utils.auth.ResponseHandlerInterface
    public void setRequestURI(URI uri) {
        this.requestURI = uri;
    }

    @Override // com.baidu.speech.utils.auth.ResponseHandlerInterface
    public void sendResponseMessage(HttpResponseEntity httpResponseEntity) throws IllegalStateException, IOException {
        if (!Thread.currentThread().isInterrupted()) {
            LogUtil.m16921d(TAG, "response: " + httpResponseEntity.getResponseCode());
            int responseCode = httpResponseEntity.getResponseCode();
            Map<String, List<String>> header = httpResponseEntity.getHeader();
            String contentType = httpResponseEntity.getContentType();
            try {
                InputStream content = httpResponseEntity.getContent();
                if (responseCode == 200) {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(content);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = bufferedInputStream.read(bArr);
                        if (i11 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i11);
                        } else {
                            bufferedInputStream.close();
                            onSuccess(responseCode, header, contentType, byteArrayOutputStream.toByteArray());
                            return;
                        }
                    }
                } else {
                    LogUtil.m16921d(TAG, "request fail statusCode: " + responseCode);
                    onFailure(responseCode, header, httpResponseEntity.getContentType(), null, null);
                }
            } catch (IOException e11) {
                if (!Thread.currentThread().isInterrupted()) {
                    e11.printStackTrace();
                    onFailure(responseCode, httpResponseEntity.getHeader(), httpResponseEntity.getContentType(), null, e11);
                }
            }
        }
    }
}
