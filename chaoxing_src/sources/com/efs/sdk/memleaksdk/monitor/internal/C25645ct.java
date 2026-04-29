package com.efs.sdk.memleaksdk.monitor.internal;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ct */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25645ct {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public static final Charset f98087a;

    @NotNull
    /* renamed from: a */
    public static final String m104863a(@NotNull String lastSegment, char c11) {
        C35645f0.m144276p(lastSegment, "$this$lastSegment");
        int iM150149X3 = C36680l0.m150149X3(lastSegment, c11, 0, false, 6, null);
        if (iM150149X3 == -1) {
            return lastSegment;
        }
        String strSubstring = lastSegment.substring(iM150149X3 + 1);
        C35645f0.m144275o(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        C35645f0.m144275o(charsetForName, "Charset.forName(\"UTF-8\")");
        f98087a = charsetForName;
    }

    @NotNull
    /* renamed from: b */
    public static final byte[] m104865b(@NotNull String getBytes) {
        C35645f0.m144276p(getBytes, "$this$getBytes");
        byte[] bytes = getBytes.getBytes(f98087a);
        C35645f0.m144275o(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @NotNull
    /* renamed from: a */
    public static final String m104862a(@NotNull String createSHA1Hash) {
        C35645f0.m144276p(createSHA1Hash, "$this$createSHA1Hash");
        return m104864a(createSHA1Hash, "SHA-1");
    }

    /* renamed from: a */
    private static final String m104864a(String str, String str2) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(m104865b(str));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(Integer.toHexString(b11 & 255));
            }
            String string = sb2.toString();
            C35645f0.m144275o(string, "hexString.toString()");
            return string;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError("Unable to construct MessageDigest for " + str2);
        }
    }
}
