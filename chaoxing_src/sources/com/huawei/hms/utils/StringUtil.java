package com.huawei.hms.utils;

import com.huawei.hms.framework.common.ExceptionCode;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StringUtil {

    /* renamed from: a */
    private static final Pattern f105164a = Pattern.compile("(^([0-9]{1,2}\\.){2}[0-9]{1,2}$)|(^([0-9]{1,2}\\.){3}[0-9]{1,3}$)");

    public static String addByteForNum(String str, int i11, char c11) {
        if (str == null) {
            str = "";
        }
        int length = str.length();
        if (length == i11) {
            return str;
        }
        if (length > i11) {
            return str.substring(length - i11);
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (length < i11) {
            stringBuffer.append(c11);
            length++;
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public static boolean checkVersion(String str) {
        return f105164a.matcher(str).find();
    }

    public static String objDesc(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj.getClass().getName() + '@' + Integer.toHexString(obj.hashCode());
    }

    private StringUtil() {
    }

    public static int convertVersion2Integer(String str) {
        if (!checkVersion(str)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 3) {
            return 0;
        }
        int i11 = (Integer.parseInt(strArrSplit[0]) * ExceptionCode.CRASH_EXCEPTION) + (Integer.parseInt(strArrSplit[1]) * 100000) + (Integer.parseInt(strArrSplit[2]) * 1000);
        if (strArrSplit.length == 4) {
            return i11 + Integer.parseInt(strArrSplit[3]);
        }
        return i11;
    }
}
