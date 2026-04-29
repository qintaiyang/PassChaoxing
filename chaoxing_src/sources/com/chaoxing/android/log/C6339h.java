package com.chaoxing.android.log;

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
/* renamed from: com.chaoxing.android.log.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6339h implements InterfaceC6345n {

    /* renamed from: a */
    public static final Map<String, BufferedWriter> f19535a = new HashMap();

    @Override // com.chaoxing.android.log.InterfaceC6345n
    /* renamed from: a */
    public void mo22969a(InterfaceC6344m interfaceC6344m, Log log) {
        if (interfaceC6344m instanceof C6338g) {
            m22971c((C6338g) interfaceC6344m, log);
        }
    }

    /* renamed from: b */
    public final BufferedWriter m22970b(String str) throws IOException {
        BufferedWriter bufferedWriter;
        Map<String, BufferedWriter> map = f19535a;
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

    /* renamed from: c */
    public final void m22971c(C6338g c6338g, Log log) {
        File file;
        try {
            File file2 = c6338g.f19520d;
            File file3 = new File(file2, c6338g.f19521e);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file3.length() >= 1073741824) {
                file = new File(c6338g.f19520d, c6338g.f19521e);
            } else {
                BufferedWriter bufferedWriterM22970b = m22970b(file3.getAbsolutePath());
                String str = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS", Locale.US).format(new Date()) + "\n" + log.string();
                if (file3.length() > 0) {
                    bufferedWriterM22970b.write("\n");
                }
                bufferedWriterM22970b.write(str);
                bufferedWriterM22970b.flush();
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
}
