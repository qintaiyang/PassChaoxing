package org.slf4j.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class AndroidLoggerFactory implements ILoggerFactory {
    static final String ANONYMOUS_TAG = "null";
    static final int TAG_MAX_LENGTH = 23;
    private final ConcurrentMap<String, Logger> loggerMap = new ConcurrentHashMap();

    public static String loggerNameToTag(String str) {
        if (str == null) {
            return ANONYMOUS_TAG;
        }
        int length = str.length();
        if (length <= 23) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(26);
        int i11 = 0;
        int length2 = 0;
        do {
            int iIndexOf = str.indexOf(46, i11);
            if (iIndexOf == -1) {
                int i12 = length - i11;
                if (length2 == 0 || length2 + i12 > 23) {
                    return getSimpleName(str);
                }
                sb2.append((CharSequence) str, i11, length);
                return sb2.toString();
            }
            sb2.append(str.charAt(i11));
            if (iIndexOf - i11 > 1) {
                sb2.append('*');
            }
            sb2.append('.');
            i11 = iIndexOf + 1;
            length2 = sb2.length();
        } while (length2 <= 23);
        return getSimpleName(str);
    }

    private static String getSimpleName(String str) {
        int length = str.length();
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            int i11 = iLastIndexOf + 1;
            if (length - i11 <= 23) {
                return str.substring(i11);
            }
        }
        return '*' + str.substring(length - 22);
    }

    @Override // org.slf4j.ILoggerFactory
    public Logger getLogger(String str) {
        String strLoggerNameToTag = loggerNameToTag(str);
        Logger logger = this.loggerMap.get(strLoggerNameToTag);
        if (logger == null) {
            AndroidLoggerAdapter androidLoggerAdapter = new AndroidLoggerAdapter(strLoggerNameToTag);
            Logger loggerPutIfAbsent = this.loggerMap.putIfAbsent(strLoggerNameToTag, androidLoggerAdapter);
            if (loggerPutIfAbsent == null) {
                return androidLoggerAdapter;
            }
            return loggerPutIfAbsent;
        }
        return logger;
    }
}
