package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.file.C25457b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25465g extends C25473o {

    /* renamed from: m */
    public static final float f97022m = 0.2f;

    /* renamed from: j */
    public final C25469k f97023j;

    /* renamed from: k */
    public final C25457b f97024k;

    /* renamed from: l */
    public InterfaceC25453d f97025l;

    @Override // com.danikula.videocache.C25473o
    /* renamed from: g */
    public void mo104130g(int i11) {
        InterfaceC25453d interfaceC25453d = this.f97025l;
        if (interfaceC25453d != null) {
            interfaceC25453d.onCacheAvailable(this.f97024k.f97016b, this.f97023j.m104193e(), i11);
        }
    }

    /* renamed from: p */
    public final String m104131p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: q */
    public final boolean m104132q(C25455f c25455f) throws ProxyCacheException {
        long length = this.f97023j.length();
        return (((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) && c25455f.f97013c && ((float) c25455f.f97012b) > ((float) this.f97024k.available()) + (((float) length) * 0.2f)) ? false : true;
    }

    /* renamed from: r */
    public final String m104133r(C25455f c25455f) throws IOException, ProxyCacheException {
        String strM104192d = this.f97023j.m104192d();
        boolean zIsEmpty = TextUtils.isEmpty(strM104192d);
        long jAvailable = this.f97024k.isCompleted() ? this.f97024k.available() : this.f97023j.length();
        boolean z11 = jAvailable >= 0;
        boolean z12 = c25455f.f97013c;
        long j11 = z12 ? jAvailable - c25455f.f97012b : jAvailable;
        boolean z13 = z11 && z12;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c25455f.f97013c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb2.append("Accept-Ranges: bytes\n");
        sb2.append(z11 ? m104131p("Content-Length: %d\n", Long.valueOf(j11)) : "");
        sb2.append(z13 ? m104131p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c25455f.f97012b), Long.valueOf(jAvailable - 1), Long.valueOf(jAvailable)) : "");
        sb2.append(zIsEmpty ? "" : m104131p("Content-Type: %s\n", strM104192d));
        sb2.append("\n");
        return sb2.toString();
    }

    /* renamed from: s */
    public void m104134s(C25455f c25455f, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m104133r(c25455f).getBytes(StandardCharsets.UTF_8));
        long j11 = c25455f.f97012b;
        if (m104132q(c25455f)) {
            m104136u(bufferedOutputStream, j11);
        } else {
            m104137v(bufferedOutputStream, j11);
        }
    }

    /* renamed from: t */
    public void m104135t(InterfaceC25453d interfaceC25453d) {
        this.f97025l = interfaceC25453d;
    }

    /* renamed from: u */
    public final void m104136u(OutputStream outputStream, long j11) throws IOException, ProxyCacheException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iM104218j = m104218j(bArr, j11, 8192);
            if (iM104218j == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, iM104218j);
                j11 += iM104218j;
            }
        }
    }

    /* renamed from: v */
    public final void m104137v(OutputStream outputStream, long j11) throws IOException, ProxyCacheException {
        C25469k c25469k = new C25469k(this.f97023j);
        try {
            c25469k.mo104109a(j11);
            byte[] bArr = new byte[8192];
            while (true) {
                int i11 = c25469k.read(bArr);
                if (i11 == -1) {
                    outputStream.flush();
                    c25469k.close();
                    return;
                }
                outputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            c25469k.close();
            throw th2;
        }
    }

    public C25465g(C25469k c25469k, C25457b c25457b) {
        super(c25469k, c25457b);
        this.f97024k = c25457b;
        this.f97023j = c25469k;
    }
}
