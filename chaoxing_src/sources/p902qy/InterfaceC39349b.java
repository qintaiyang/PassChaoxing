package p902qy;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qy.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC39349b {

    /* renamed from: a */
    public static final int f143091a = 0;

    /* renamed from: b */
    public static final int f143092b = 1;

    /* renamed from: a */
    void mo160090a();

    void addHeader(String str, String str2);

    /* renamed from: b */
    Map<String, List<String>> mo160091b();

    /* renamed from: c */
    String mo160092c(String str);

    /* renamed from: d */
    boolean mo160093d(String str) throws ProtocolException;

    /* renamed from: e */
    Map<String, List<String>> mo160094e();

    void execute() throws IOException;

    /* renamed from: f */
    boolean mo160095f(String str, long j11);

    InputStream getInputStream() throws IOException;

    int getResponseCode() throws IOException;
}
