package org.slf4j.impl;

import android.util.Log;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MarkerIgnoringBase;
import org.slf4j.helpers.MessageFormatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class AndroidLoggerAdapter extends MarkerIgnoringBase {
    private static final long serialVersionUID = -1227274521521287937L;

    @Override // org.slf4j.Logger
    public void debug(String str) {
        log(3, str, null);
    }

    @Override // org.slf4j.Logger
    public void error(String str) {
        log(6, str, null);
    }

    @Override // org.slf4j.Logger
    public void info(String str) {
        log(4, str, null);
    }

    @Override // org.slf4j.Logger
    public boolean isDebugEnabled() {
        return isLoggable(3);
    }

    @Override // org.slf4j.Logger
    public boolean isErrorEnabled() {
        return isLoggable(6);
    }

    @Override // org.slf4j.Logger
    public boolean isInfoEnabled() {
        return isLoggable(4);
    }

    @Override // org.slf4j.Logger
    public boolean isTraceEnabled() {
        return isLoggable(2);
    }

    @Override // org.slf4j.Logger
    public boolean isWarnEnabled() {
        return isLoggable(5);
    }

    @Override // org.slf4j.Logger
    public void trace(String str) {
        log(2, str, null);
    }

    @Override // org.slf4j.Logger
    public void warn(String str) {
        log(5, str, null);
    }

    private boolean isLoggable(int i11) {
        return Log.isLoggable(this.name, i11);
    }

    private void logInternal(int i11, String str, Throwable th2) {
        if (th2 != null) {
            str = str + '\n' + Log.getStackTraceString(th2);
        }
        Log.println(i11, this.name, str);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj) {
        formatAndLog(3, str, obj);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj) {
        formatAndLog(6, str, obj);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj) {
        formatAndLog(4, str, obj);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj) {
        formatAndLog(2, str, obj);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj) {
        formatAndLog(5, str, obj);
    }

    public AndroidLoggerAdapter(String str) {
        this.name = str;
    }

    private void formatAndLog(int i11, String str, Object... objArr) {
        if (isLoggable(i11)) {
            FormattingTuple formattingTupleArrayFormat = MessageFormatter.arrayFormat(str, objArr);
            logInternal(i11, formattingTupleArrayFormat.getMessage(), formattingTupleArrayFormat.getThrowable());
        }
    }

    private void log(int i11, String str, Throwable th2) {
        if (isLoggable(i11)) {
            logInternal(i11, str, th2);
        }
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object obj, Object obj2) {
        formatAndLog(3, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object obj, Object obj2) {
        formatAndLog(6, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object obj, Object obj2) {
        formatAndLog(4, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object obj, Object obj2) {
        formatAndLog(2, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object obj, Object obj2) {
        formatAndLog(5, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Object... objArr) {
        formatAndLog(3, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Object... objArr) {
        formatAndLog(6, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Object... objArr) {
        formatAndLog(4, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Object... objArr) {
        formatAndLog(2, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Object... objArr) {
        formatAndLog(5, str, objArr);
    }

    @Override // org.slf4j.Logger
    public void debug(String str, Throwable th2) {
        log(2, str, th2);
    }

    @Override // org.slf4j.Logger
    public void error(String str, Throwable th2) {
        log(6, str, th2);
    }

    @Override // org.slf4j.Logger
    public void info(String str, Throwable th2) {
        log(4, str, th2);
    }

    @Override // org.slf4j.Logger
    public void trace(String str, Throwable th2) {
        log(2, str, th2);
    }

    @Override // org.slf4j.Logger
    public void warn(String str, Throwable th2) {
        log(5, str, th2);
    }
}
