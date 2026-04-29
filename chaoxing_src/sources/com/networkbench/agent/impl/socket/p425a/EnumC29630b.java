package com.networkbench.agent.impl.socket.p425a;

import java.text.ParseException;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum EnumC29630b {
    OK(0, null),
    ASSERTION_ERROR(1, "java.lang.AssertionError"),
    BIND_EXCEPTION(2, "java.net.BindException"),
    CLASS_NOT_FOUND_EXCEPTION(3, "java.lang.ClassNotFoundException"),
    ERROR(4, "java.lang.Error"),
    IO_EXCEPTION(5, "java.io.IOException"),
    ILLEGAL_ARGUMENT_EXCEPTION(6, "java.lang.IllegalArgumentException"),
    ILLEGAL_STATE_EXCEPTION(7, "java.lang.IllegalStateException"),
    INDEX_OUT_OF_BOUNDS_EXCEPTION(8, "java.lang.IndexOutOfBoundsException"),
    MALFORMED_URL_EXCEPTION(9, "java.net.MalformedURLException"),
    NO_SUCH_PROVIDER_EXCEPTION(10, "java.security.NoSuchProviderException"),
    NULL_POINTER_EXCEPTION(11, "java.lang.NullPointerException"),
    PROTOCOL_EXCEPTION(12, "java.net.ProtocolException"),
    SECURITY_EXCEPTION(13, "java.lang.SecurityException"),
    SOCKET_EXCEPTION(14, "java.net.SocketException"),
    SOCKET_TIMEOUT_EXCEPTION(15, "java.net.SocketTimeoutException"),
    SSL_PEER_UNVERIFIED_EXCEPTION(16, "javax.net.ssl.SSLPeerUnverifiedException"),
    STRING_INDEX_OUT_OF_BOUNDS_EXCEPTION(17, "java.lang.StringIndexOutOfBoundsException"),
    UNKNOWN_HOST_EXCEPTION(18, "java.net.UnknownHostException"),
    UNKNOWN_SERVICE_EXCEPTION(19, "java.net.UnknownServiceException"),
    UNSUPPORTED_OPERATION_EXCEPTION(20, "java.lang.UnsupportedOperationException"),
    URI_SYNTAX_EXCEPTION(21, "java.net.URISyntaxException"),
    CONNECT_EXCEPTION(22, "java.net.ConnectException"),
    SSL_EXCEPTION(23, "javax.net.ssl.SSLException"),
    SSL_HANDSHAKE_EXCEPTION(24, "javax.net.ssl.SSLHandshakeException"),
    SSL_KEY_EXCEPTION(25, "javax.net.ssl.SSLKeyException"),
    SSL_PROTOCOL_EXCEPTION(26, "javax.net.ssl.SSLProtocolException"),
    UNDEFINED_EXCEPTION(-1, "__UNKNOWN__");


    /* renamed from: C */
    private static HashMap<String, EnumC29630b> f111893C;

    /* renamed from: D */
    private int f111921D;

    /* renamed from: E */
    private String f111922E;

    /* renamed from: a */
    public int m119152a() {
        return this.f111921D;
    }

    /* renamed from: a */
    public static EnumC29630b m119150a(Throwable th2) {
        if (f111893C == null) {
            m119151c();
        }
        EnumC29630b enumC29630b = f111893C.get(th2 != null ? th2.getClass().getName() : null);
        return enumC29630b == null ? UNDEFINED_EXCEPTION : enumC29630b;
    }

    /* renamed from: c */
    private static synchronized void m119151c() {
        try {
            if (f111893C != null) {
                return;
            }
            HashMap<String, EnumC29630b> map = new HashMap<>();
            for (EnumC29630b enumC29630b : values()) {
                map.put(enumC29630b.f111922E, enumC29630b);
            }
            f111893C = map;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public String m119153b() {
        return this.f111922E;
    }

    EnumC29630b(int i11, String str) {
        this.f111921D = i11;
        this.f111922E = str;
    }

    /* renamed from: a */
    public static EnumC29630b m119149a(int i11) throws ParseException {
        for (EnumC29630b enumC29630b : values()) {
            if (enumC29630b.m119152a() == i11) {
                return enumC29630b;
            }
        }
        throw new ParseException("Unknown status code: " + Integer.toString(i11), 0);
    }
}
