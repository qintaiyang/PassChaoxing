package com.networkbench.agent.impl.kshark.internal;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class StringsKt {

    @InterfaceC38922g
    @NotNull
    public static final Charset UTF_8;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        C35645f0.m144268h(charsetForName, "Charset.forName(\"UTF-8\")");
        UTF_8 = charsetForName;
    }

    @NotNull
    public static final String createSHA1Hash(@NotNull String createSHA1Hash) {
        C35645f0.m144277q(createSHA1Hash, "$this$createSHA1Hash");
        return createHash(createSHA1Hash, "SHA-1");
    }

    @NotNull
    public static final byte[] getBytes(@NotNull String getBytes) {
        C35645f0.m144277q(getBytes, "$this$getBytes");
        byte[] bytes = getBytes.getBytes(UTF_8);
        C35645f0.m144268h(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @NotNull
    public static final String lastSegment(@NotNull String lastSegment, char c11) {
        C35645f0.m144277q(lastSegment, "$this$lastSegment");
        int iM150149X3 = C36680l0.m150149X3(lastSegment, c11, 0, false, 6, null);
        if (iM150149X3 == -1) {
            return lastSegment;
        }
        String strSubstring = lastSegment.substring(iM150149X3 + 1);
        C35645f0.m144268h(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    private static final String createHash(String str, String str2) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(getBytes(str));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(Integer.toHexString(b11 & 255));
            }
            String string = sb2.toString();
            C35645f0.m144268h(string, "hexString.toString()");
            return string;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError("Unable to construct MessageDigest for " + str2);
        }
    }
}
