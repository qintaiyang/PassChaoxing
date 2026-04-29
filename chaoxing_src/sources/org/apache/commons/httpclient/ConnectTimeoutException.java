package org.apache.commons.httpclient;

import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.httpclient.util.ExceptionUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ConnectTimeoutException extends InterruptedIOException {
    public ConnectTimeoutException() {
    }

    public ConnectTimeoutException(String str) {
        super(str);
    }

    public ConnectTimeoutException(String str, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(str);
        ExceptionUtil.initCause(this, th2);
    }
}
