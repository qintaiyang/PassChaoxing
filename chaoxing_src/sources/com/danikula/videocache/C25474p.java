package com.danikula.videocache;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25474p {

    /* renamed from: a */
    public static final int f97077a = 8192;

    /* renamed from: b */
    public static final int f97078b = 16;

    /* renamed from: h */
    public static String m104231h(byte[] bArr, int i11) {
        int iMin = Math.min(16, Math.max(i11, 0));
        String string = Arrays.toString(Arrays.copyOfRange(bArr, 0, iMin));
        if (iMin >= i11) {
            return string;
        }
        return string.substring(0, string.length() - 1) + ", ...]";
    }

    /* renamed from: a */
    public static void m104224a(byte[] bArr, long j11, int i11) {
        C25472n.m104209e(bArr, "Buffer must be not null!");
        boolean z11 = false;
        C25472n.m104207c(j11 >= 0, "Data offset must be positive!");
        if (i11 >= 0 && i11 <= bArr.length) {
            z11 = true;
        }
        C25472n.m104207c(z11, "Length must be in range [0..buffer.length]");
    }

    /* renamed from: b */
    public static String m104225b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b11)));
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static void m104226c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                C25466h.m104142e("Error closing resource", e11);
            }
        }
    }

    /* renamed from: d */
    public static String m104227d(String str) {
        try {
            return m104225b(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: e */
    public static String m104228e(String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("Error decoding url", e11);
        }
    }

    /* renamed from: f */
    public static String m104229f(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("Error encoding url", e11);
        }
    }

    /* renamed from: g */
    public static String m104230g(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }
}
