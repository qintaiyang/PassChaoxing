package com.liulishuo.okdownload.core.connection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.connection.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC28831a {

    /* renamed from: a */
    public static final int f108487a = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.connection.a$a */
    public interface a {
        /* renamed from: a */
        String mo115097a();

        @Nullable
        /* renamed from: b */
        Map<String, List<String>> mo115098b();

        @Nullable
        /* renamed from: c */
        String mo115099c(String str);

        InputStream getInputStream() throws IOException;

        int getResponseCode() throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.connection.a$b */
    public interface b {
        InterfaceC28831a create(String str) throws IOException;
    }

    void addHeader(String str, String str2);

    /* renamed from: d */
    boolean mo115100d(@NonNull String str) throws ProtocolException;

    /* renamed from: e */
    Map<String, List<String>> mo115101e();

    a execute() throws IOException;

    /* renamed from: f */
    String mo115102f(String str);

    void release();
}
