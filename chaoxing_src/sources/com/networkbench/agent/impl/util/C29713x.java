package com.networkbench.agent.impl.util;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29713x {

    /* renamed from: a */
    public static final String f112365a = " \r\n\t\u3000   ";

    /* renamed from: b */
    private static final Pattern f112366b = Pattern.compile("(.*)\\{(\\d+),(\\d+)\\}(.*)");

    /* renamed from: a */
    public static boolean m120070a(String str) {
        return Pattern.compile("^[a-zA-Z0-9\\-\\.]+\\.(com|org|net|mil|edu|COM|ORG|NET|MIL|EDU)$").matcher(str).matches();
    }

    /* renamed from: b */
    public static String m120072b(String str) {
        return m120069a(str, true, true, f112365a);
    }

    /* renamed from: c */
    public static boolean m120074c(String str) {
        return m120077e(str).length() == 0;
    }

    /* renamed from: b */
    public static boolean m120073b(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    /* renamed from: c */
    public static String[] m120075c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return str.split(str2);
    }

    /* renamed from: e */
    public static String m120077e(String str) {
        return str == null ? "" : str;
    }

    private C29713x() {
    }

    /* renamed from: d */
    public static boolean m120076d(String str) {
        String strM120077e = m120077e(str);
        int length = strM120077e.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!Character.isWhitespace(strM120077e.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String m120069a(String str, boolean z11, boolean z12, String str2) {
        if (str == null) {
            return null;
        }
        int length = str.length() - 1;
        int i11 = 0;
        while (z11 && i11 <= length && str2.indexOf(str.charAt(i11)) >= 0) {
            i11++;
        }
        while (z12 && length >= i11 && str2.indexOf(str.charAt(length)) >= 0) {
            length--;
        }
        return str.substring(i11, length + 1);
    }

    /* renamed from: a */
    public static boolean m120071a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    public static String m120067a(Serializable serializable) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(serializable);
        objectOutputStream.close();
        return new String(C29703n.m119807a(byteArrayOutputStream.toByteArray()));
    }

    /* renamed from: a */
    public static String m120068a(String str, int i11) {
        if (str == null) {
            return "";
        }
        return str.length() > i11 ? str.substring(0, i11) : str;
    }
}
