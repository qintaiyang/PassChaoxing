package net.lingala.zip4j.tasks;

import a80.C0109c;
import a80.C0110d;
import c80.C3161h;
import c80.C3164k;
import d80.C32456j;
import d80.C32459m;
import d80.C32464r;
import e80.C32760j0;
import java.io.IOException;
import java.io.InputStream;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37931g extends AbstractC37925a<a> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.g$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public final InputStream f140047b;

        /* renamed from: c */
        public final ZipParameters f140048c;

        public a(InputStream inputStream, ZipParameters zipParameters, C32459m c32459m) {
            super(c32459m);
            this.f140047b = inputStream;
            this.f140048c = zipParameters;
        }
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) {
        return 0L;
    }

    public C37931g(C32464r c32464r, char[] cArr, C0110d c0110d, AbstractC37932h.b bVar) {
        super(c32464r, cArr, c0110d, bVar);
    }

    /* renamed from: A */
    public final void m156179A(C32464r c32464r, C32459m c32459m, String str, ProgressMonitor progressMonitor) throws ZipException {
        C32456j c32456jM533c = C0109c.m533c(c32464r, str);
        if (c32456jM533c != null) {
            m156141t(c32456jM533c, progressMonitor, c32459m);
        }
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws IOException {
        m156145x(aVar.f140048c);
        if (C32760j0.m133220j(aVar.f140048c.m156091k())) {
            m156179A(m156139r(), aVar.f140042a, aVar.f140048c.m156091k(), progressMonitor);
            aVar.f140048c.m156080P(true);
            if (aVar.f140048c.m156084d().equals(CompressionMethod.STORE)) {
                aVar.f140048c.m156068D(0L);
            }
            C3161h c3161h = new C3161h(m156139r().m132265m(), m156139r().m132261g());
            try {
                C3164k c3164kM156140s = m156140s(c3161h, aVar.f140042a);
                try {
                    byte[] bArr = new byte[aVar.f140042a.m132210a()];
                    ZipParameters zipParameters = aVar.f140048c;
                    c3164kM156140s.m5336D(zipParameters);
                    if (!zipParameters.m156091k().endsWith("/") && !zipParameters.m156091k().endsWith("\\")) {
                        while (true) {
                            int i11 = aVar.f140047b.read(bArr);
                            if (i11 == -1) {
                                break;
                            } else {
                                c3164kM156140s.write(bArr, 0, i11);
                            }
                        }
                    }
                    C32456j c32456jM5340g = c3164kM156140s.m5340g();
                    if (CompressionMethod.STORE.equals(C32760j0.m133219i(c32456jM5340g))) {
                        m156144w(c32456jM5340g, c3161h);
                    }
                    c3164kM156140s.close();
                    c3161h.close();
                    return;
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    c3161h.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        throw new ZipException("fileNameInZip has to be set in zipParameters when adding stream");
    }
}
