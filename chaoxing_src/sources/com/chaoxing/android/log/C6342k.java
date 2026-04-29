package com.chaoxing.android.log;

import com.chaoxing.android.log.LogCipher;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6342k implements InterfaceC6345n {

    /* renamed from: c */
    public static final Map<String, BufferedWriter> f19538c = new HashMap();

    /* renamed from: d */
    public static HeaderLog f19539d;

    /* renamed from: a */
    public String f19540a;

    /* renamed from: b */
    public HeaderLog f19541b;

    /* renamed from: b */
    private BufferedWriter m22973b(String str) throws IOException {
        BufferedWriter bufferedWriter;
        Map<String, BufferedWriter> map = f19538c;
        BufferedWriter bufferedWriter2 = map.get(str);
        if (bufferedWriter2 != null) {
            return bufferedWriter2;
        }
        synchronized (C6339h.class) {
            try {
                bufferedWriter = map.get(str);
                if (bufferedWriter == null) {
                    bufferedWriter = new BufferedWriter(new FileWriter(str, true));
                    map.put(str, bufferedWriter);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bufferedWriter;
    }

    @Override // com.chaoxing.android.log.InterfaceC6345n
    /* renamed from: a */
    public void mo22969a(InterfaceC6344m interfaceC6344m, Log log) {
        if (interfaceC6344m instanceof C6338g) {
            m22974c((C6338g) interfaceC6344m, log, this.f19541b);
        }
    }

    /* renamed from: c */
    public final void m22974c(C6338g c6338g, Log log, HeaderLog headerLog) {
        File file;
        String str;
        try {
            File file2 = c6338g.f19520d;
            File file3 = new File(file2, c6338g.f19521e);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file3.length() >= 1073741824) {
                file = new File(c6338g.f19520d, c6338g.f19521e);
            } else {
                BufferedWriter bufferedWriterM22973b = m22973b(file3.getAbsolutePath());
                if (headerLog == null && file3.length() == 0) {
                    headerLog = f19539d;
                }
                if (headerLog != null) {
                    if (file3.length() > 0) {
                        bufferedWriterM22973b.write("\n\n");
                    }
                    bufferedWriterM22973b.write(headerLog.string());
                    bufferedWriterM22973b.flush();
                }
                String bytes_Base64 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS", Locale.US).format(new Date()) + "\n" + log.string();
                if (!c6338g.f19519c && (str = this.f19540a) != null) {
                    bytes_Base64 = LogCipher.m22891a(str).mo22898a(new LogCipher.Plaintext(bytes_Base64)).gzip().getBytes_Base64(2);
                }
                if (file3.length() > 0) {
                    bufferedWriterM22973b.write("\n");
                }
                bufferedWriterM22973b.write(bytes_Base64);
                bufferedWriterM22973b.flush();
                file = new File(c6338g.f19520d, c6338g.f19521e);
            }
        } catch (Exception unused) {
            file = new File(c6338g.f19520d, c6338g.f19521e);
        } catch (Throwable th2) {
            C6355x.m23021c(new File(c6338g.f19520d, c6338g.f19521e), c6338g.f19522f, 60);
            throw th2;
        }
        C6355x.m23021c(file, c6338g.f19522f, 60);
    }

    public C6342k(String str, HeaderLog headerLog) {
        this.f19540a = str;
        this.f19541b = headerLog;
        if (f19539d == null) {
            f19539d = headerLog;
        }
    }
}
