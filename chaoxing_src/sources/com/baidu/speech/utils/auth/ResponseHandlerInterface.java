package com.baidu.speech.utils.auth;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface ResponseHandlerInterface {
    void sendErrorMessage(int i11, Map<String, List<String>> map, String str, Exception exc);

    void sendResponseMessage(HttpResponseEntity httpResponseEntity) throws IOException;

    void setRequestURI(URI uri);
}
