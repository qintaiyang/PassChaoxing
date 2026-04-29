package com.efs.sdk.net.p287a.p288a;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.net.p287a.C25695a;
import com.efs.sdk.net.p287a.C25706c;
import com.efs.sdk.net.p287a.p288a.InterfaceC25701f;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25697b {

    /* renamed from: a */
    Map<String, Long> f98297a = new HashMap();

    /* renamed from: a */
    public static long m105097a(InterfaceC25701f.b bVar) {
        try {
            if (bVar.mo105081d() != null) {
                return r2.length;
            }
            return 0L;
        } catch (IOException | OutOfMemoryError e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    public static InputStream m105099a(String str, String str2, String str3, InputStream inputStream) throws IOException {
        Log.m104359i("NetTrace-Interceptor", "save interpret response stream");
        C25706c c25706cM105093a = C25695a.m105091a().m105093a(str);
        c25706cM105093a.f98326j = str2;
        if (str2 != null && (str2.contains("text") || str2.contains("json"))) {
            ByteArrayOutputStream byteArrayOutputStreamM105098a = m105098a(inputStream, c25706cM105093a, str3);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamM105098a.toByteArray());
            try {
                byteArrayOutputStreamM105098a.close();
                return byteArrayInputStream;
            } catch (IOException e11) {
                Log.m104355e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(e11)));
                return byteArrayInputStream;
            }
        }
        c25706cM105093a.f98329m = 0L;
        return inputStream;
    }

    /* renamed from: a */
    private static ByteArrayOutputStream m105098a(InputStream inputStream, C25706c c25706c, String str) throws IOException {
        BufferedReader bufferedReader;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            } catch (IOException e11) {
                Log.m104355e("NetTrace-Interceptor", "parse and save body, e is ".concat(String.valueOf(e11)));
            }
        }
        byteArrayOutputStream.flush();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        if ("gzip".equals(str)) {
            bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(byteArrayInputStream)));
        } else {
            bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream));
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line + '\n');
        }
        String string = sb2.toString();
        try {
            if (NetManager.getNetConfigManager().getNetResponseBodyCollectState() && string.getBytes().length < 10240 && (c25706c.f98326j.contains("application/json") || c25706c.f98326j.contains("application/x-www-form-urlencoded") || c25706c.f98326j.contains("text/plain"))) {
                c25706c.f98327k = string;
            }
        } catch (Throwable unused) {
        }
        c25706c.f98329m = string.getBytes().length;
        return byteArrayOutputStream;
    }
}
