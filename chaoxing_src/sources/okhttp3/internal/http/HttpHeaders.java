package okhttp3.internal.http;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.encoding.Base64;
import kotlin.text.C36670g0;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.ByteString;
import okio.C38223l;
import org.apache.http.message.BasicHeaderValueFormatter;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "HttpHeaders")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HttpHeaders {

    @NotNull
    private static final ByteString QUOTED_STRING_DELIMITERS;

    @NotNull
    private static final ByteString TOKEN_DELIMITERS;

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00be, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00be, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void readChallengeHeader(C38223l c38223l, List<Challenge> list) throws EOFException {
        String token;
        int iSkipAll;
        LinkedHashMap linkedHashMap;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipCommasAndWhitespace(c38223l);
                    token2 = readToken(c38223l);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipCommasAndWhitespace = skipCommasAndWhitespace(c38223l);
                token = readToken(c38223l);
                if (token == null) {
                    if (c38223l.mo157153d0()) {
                        list.add(new Challenge(token2, (Map<String, String>) C35391k1.m142667z()));
                        return;
                    }
                    return;
                }
                iSkipAll = Util.skipAll(c38223l, Base64.f133528k);
                boolean zSkipCommasAndWhitespace2 = skipCommasAndWhitespace(c38223l);
                if (zSkipCommasAndWhitespace || (!zSkipCommasAndWhitespace2 && !c38223l.mo157153d0())) {
                    linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = iSkipAll + Util.skipAll(c38223l, Base64.f133528k);
                    while (true) {
                        if (token == null) {
                            token = readToken(c38223l);
                            if (!skipCommasAndWhitespace(c38223l)) {
                                iSkipAll2 = Util.skipAll(c38223l, Base64.f133528k);
                                if (iSkipAll2 == 0) {
                                    if (iSkipAll2 > 1 || skipCommasAndWhitespace(c38223l)) {
                                        return;
                                    }
                                    String quotedString = startsWith(c38223l, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT) ? readQuotedString(c38223l) : readToken(c38223l);
                                    if (quotedString == null || ((String) linkedHashMap.put(token, quotedString)) != null) {
                                        return;
                                    }
                                    if (!skipCommasAndWhitespace(c38223l) && !c38223l.mo157153d0()) {
                                        return;
                                    } else {
                                        token = null;
                                    }
                                }
                            }
                        } else if (iSkipAll2 == 0) {
                            break;
                        }
                    }
                }
                list.add(new Challenge(token2, linkedHashMap));
                token2 = token;
            }
            Map mapSingletonMap = Collections.singletonMap(null, token + C36670g0.m149940v2("=", iSkipAll));
            C35645f0.m144275o(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
            list.add(new Challenge(token2, (Map<String, String>) mapSingletonMap));
        }
    }

    private static final boolean skipCommasAndWhitespace(C38223l c38223l) throws EOFException {
        boolean z11 = false;
        while (!c38223l.mo157153d0()) {
            byte bM157685s0 = c38223l.m157685s0(0L);
            if (bM157685s0 == 44) {
                c38223l.readByte();
                z11 = true;
            } else {
                if (bM157685s0 != 32 && bM157685s0 != 9) {
                    break;
                }
                c38223l.readByte();
            }
        }
        return z11;
    }

    static {
        ByteString.C38177a c38177a = ByteString.Companion;
        QUOTED_STRING_DELIMITERS = c38177a.m157183l(BasicHeaderValueFormatter.UNSAFE_CHARS);
        TOKEN_DELIMITERS = c38177a.m157183l("\t ,=");
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "No longer supported", replaceWith = @InterfaceC36765z0(expression = "response.promisesBody()", imports = {}))
    public static final boolean hasBody(@NotNull Response response) {
        C35645f0.m144276p(response, "response");
        return promisesBody(response);
    }

    @NotNull
    public static final List<Challenge> parseChallenges(@NotNull Headers headers, @NotNull String headerName) {
        C35645f0.m144276p(headers, "<this>");
        C35645f0.m144276p(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (C36670g0.m149920c2(headerName, headers.name(i11), true)) {
                try {
                    readChallengeHeader(new C38223l().mo157238V(headers.value(i11)), arrayList);
                } catch (EOFException e11) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e11);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(@NotNull Response response) {
        C35645f0.m144276p(response, "<this>");
        if (C35645f0.m144267g(response.request().method(), "HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && Util.headersContentLength(response) == -1 && !C36670g0.m149920c2("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    private static final String readToken(C38223l c38223l) {
        long jMo157156f = c38223l.mo157156f(TOKEN_DELIMITERS);
        if (jMo157156f == -1) {
            jMo157156f = c38223l.size();
        }
        if (jMo157156f != 0) {
            return c38223l.mo157166y(jMo157156f);
        }
        return null;
    }

    public static final void receiveHeaders(@NotNull CookieJar cookieJar, @NotNull HttpUrl url, @NotNull Headers headers) {
        C35645f0.m144276p(cookieJar, "<this>");
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(headers, "headers");
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.Companion.parseAll(url, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(url, all);
    }

    private static final String readQuotedString(C38223l c38223l) throws EOFException {
        if (c38223l.readByte() == 34) {
            C38223l c38223l2 = new C38223l();
            while (true) {
                long jMo157156f = c38223l.mo157156f(QUOTED_STRING_DELIMITERS);
                if (jMo157156f == -1) {
                    return null;
                }
                if (c38223l.m157685s0(jMo157156f) == 34) {
                    c38223l2.write(c38223l, jMo157156f);
                    c38223l.readByte();
                    return c38223l2.mo157140K();
                }
                if (c38223l.size() == jMo157156f + 1) {
                    return null;
                }
                c38223l2.write(c38223l, jMo157156f);
                c38223l.readByte();
                c38223l2.write(c38223l, 1L);
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    private static final boolean startsWith(C38223l c38223l, byte b11) {
        if (!c38223l.mo157153d0() && c38223l.m157685s0(0L) == b11) {
            return true;
        }
        return false;
    }
}
