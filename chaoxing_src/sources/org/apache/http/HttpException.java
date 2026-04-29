package org.apache.http;

import java.lang.reflect.InvocationTargetException;
import org.apache.http.util.ExceptionUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpException extends Exception {
    private static final long serialVersionUID = -5437299376222011036L;

    public HttpException() {
    }

    public HttpException(String str) {
        super(str);
    }

    public HttpException(String str, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(str);
        ExceptionUtils.initCause(this, th2);
    }
}
