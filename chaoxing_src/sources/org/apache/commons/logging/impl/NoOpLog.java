package org.apache.commons.logging.impl;

import java.io.Serializable;
import org.apache.commons.logging.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NoOpLog implements Log, Serializable {
    public NoOpLog() {
    }

    @Override // org.apache.commons.logging.Log
    public void debug(Object obj) {
    }

    @Override // org.apache.commons.logging.Log
    public void error(Object obj) {
    }

    @Override // org.apache.commons.logging.Log
    public void fatal(Object obj) {
    }

    @Override // org.apache.commons.logging.Log
    public void info(Object obj) {
    }

    @Override // org.apache.commons.logging.Log
    public final boolean isDebugEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.Log
    public final boolean isErrorEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.Log
    public final boolean isFatalEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.Log
    public final boolean isInfoEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.Log
    public final boolean isTraceEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.Log
    public final boolean isWarnEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.Log
    public void trace(Object obj) {
    }

    @Override // org.apache.commons.logging.Log
    public void warn(Object obj) {
    }

    public NoOpLog(String str) {
    }

    @Override // org.apache.commons.logging.Log
    public void debug(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.Log
    public void error(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.Log
    public void fatal(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.Log
    public void info(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.Log
    public void trace(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.Log
    public void warn(Object obj, Throwable th2) {
    }
}
