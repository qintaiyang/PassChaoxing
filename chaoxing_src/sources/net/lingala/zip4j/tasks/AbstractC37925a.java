package net.lingala.zip4j.tasks;

import a80.C0109c;
import a80.C0110d;
import c80.C3161h;
import c80.C3164k;
import d80.C32456j;
import d80.C32459m;
import d80.C32464r;
import e80.C32741a;
import e80.C32743b;
import e80.C32750e0;
import e80.C32760j0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;
import net.lingala.zip4j.tasks.C37936l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37925a<T> extends AbstractC37932h<T> {

    /* renamed from: d */
    public final C32464r f140036d;

    /* renamed from: e */
    public final char[] f140037e;

    /* renamed from: f */
    public final C0110d f140038f;

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return ProgressMonitor.Task.ADD_ENTRY;
    }

    /* renamed from: m */
    public final boolean m156134m(ZipParameters zipParameters) {
        return ZipParameters.SymbolicLinkAction.INCLUDE_LINK_ONLY.equals(zipParameters.m156094n()) || ZipParameters.SymbolicLinkAction.INCLUDE_LINK_AND_LINKED_FILE.equals(zipParameters.m156094n());
    }

    /* renamed from: n */
    public final void m156135n(File file, C3164k c3164k, ZipParameters zipParameters, C3161h c3161h) throws IOException {
        ZipParameters zipParameters2 = new ZipParameters(zipParameters);
        zipParameters2.m156071G(m156143v(zipParameters.m156091k(), file.getName()));
        zipParameters2.m156065A(false);
        zipParameters2.m156105y(CompressionMethod.STORE);
        c3164k.m5336D(zipParameters2);
        c3164k.write(C32750e0.m133152B(file).getBytes());
        m156138q(c3164k, c3161h, file, true);
    }

    /* renamed from: p */
    public final ZipParameters m156137p(ZipParameters zipParameters, File file, ProgressMonitor progressMonitor) throws IOException {
        ZipParameters zipParameters2 = new ZipParameters(zipParameters);
        if (file.isDirectory()) {
            zipParameters2.m156068D(0L);
        } else {
            zipParameters2.m156068D(file.length());
        }
        if (zipParameters.m156092l() <= 0) {
            zipParameters2.m156073I(file.lastModified());
        }
        zipParameters2.m156080P(false);
        if (!C32760j0.m133220j(zipParameters.m156091k())) {
            zipParameters2.m156071G(C32750e0.m133174r(file, zipParameters));
        }
        if (file.isDirectory()) {
            zipParameters2.m156105y(CompressionMethod.STORE);
            zipParameters2.m156066B(EncryptionMethod.NONE);
            zipParameters2.m156065A(false);
            return zipParameters2;
        }
        if (zipParameters2.m156095o() && zipParameters2.m156086f() == EncryptionMethod.ZIP_STANDARD) {
            progressMonitor.m156122p(ProgressMonitor.Task.CALCULATE_CRC);
            zipParameters2.m156067C(C32743b.m133144a(file, progressMonitor));
            progressMonitor.m156122p(ProgressMonitor.Task.ADD_ENTRY);
        }
        if (file.length() == 0) {
            zipParameters2.m156105y(CompressionMethod.STORE);
        }
        return zipParameters2;
    }

    /* renamed from: r */
    public C32464r m156139r() {
        return this.f140036d;
    }

    /* renamed from: s */
    public C3164k m156140s(C3161h c3161h, C32459m c32459m) throws IOException {
        if (this.f140036d.m132265m().exists()) {
            c3161h.m5333v(C0109c.m536f(this.f140036d));
        }
        return new C3164k(c3161h, this.f140037e, c32459m, this.f140036d);
    }

    /* renamed from: t */
    public void m156141t(C32456j c32456j, ProgressMonitor progressMonitor, C32459m c32459m) throws ZipException {
        new C37936l(this.f140036d, this.f140038f, new AbstractC37932h.b(null, false, progressMonitor)).m156187e(new C37936l.a(Collections.singletonList(c32456j.m132129j()), c32459m));
    }

    /* renamed from: u */
    public final List<File> m156142u(List<File> list, ZipParameters zipParameters, ProgressMonitor progressMonitor, C32459m c32459m) throws IOException {
        ArrayList arrayList = new ArrayList(list);
        if (this.f140036d.m132265m().exists()) {
            for (File file : list) {
                if (!C32760j0.m133220j(file.getName())) {
                    arrayList.remove(file);
                }
                C32456j c32456jM533c = C0109c.m533c(this.f140036d, C32750e0.m133174r(file, zipParameters));
                if (c32456jM533c != null) {
                    if (zipParameters.m156097q()) {
                        progressMonitor.m156122p(ProgressMonitor.Task.REMOVE_ENTRY);
                        m156141t(c32456jM533c, progressMonitor, c32459m);
                        m156190j();
                        progressMonitor.m156122p(ProgressMonitor.Task.ADD_ENTRY);
                    } else {
                        arrayList.remove(file);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public final String m156143v(String str, String str2) {
        if (!str.contains("/")) {
            return str2;
        }
        return str.substring(0, str.lastIndexOf("/") + 1) + str2;
    }

    /* renamed from: w */
    public void m156144w(C32456j c32456j, C3161h c3161h) throws IOException {
        this.f140038f.m549l(c32456j, m156139r(), c3161h);
    }

    /* renamed from: x */
    public void m156145x(ZipParameters zipParameters) throws ZipException {
        if (zipParameters == null) {
            throw new ZipException("cannot validate zip parameters");
        }
        if (zipParameters.m156084d() != CompressionMethod.STORE && zipParameters.m156084d() != CompressionMethod.DEFLATE) {
            throw new ZipException("unsupported compression type");
        }
        if (!zipParameters.m156095o()) {
            zipParameters.m156066B(EncryptionMethod.NONE);
        } else {
            if (zipParameters.m156086f() == EncryptionMethod.NONE) {
                throw new ZipException("Encryption method has to be set, when encrypt files flag is set");
            }
            char[] cArr = this.f140037e;
            if (cArr == null || cArr.length <= 0) {
                throw new ZipException("input password is empty or null");
            }
        }
    }

    public AbstractC37925a(C32464r c32464r, char[] cArr, C0110d c0110d, AbstractC37932h.b bVar) {
        super(bVar);
        this.f140036d = c32464r;
        this.f140037e = cArr;
        this.f140038f = c0110d;
    }

    /* renamed from: k */
    public final void m156132k(File file, C3164k c3164k, ZipParameters zipParameters, C3161h c3161h, ProgressMonitor progressMonitor, byte[] bArr) throws IOException {
        c3164k.m5336D(zipParameters);
        if (file.exists() && !file.isDirectory()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    c3164k.write(bArr, 0, i11);
                    progressMonitor.m156130x(i11);
                    m156190j();
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            fileInputStream.close();
        }
        m156138q(c3164k, c3161h, file, false);
    }

    /* renamed from: l */
    public void m156133l(List<File> list, ProgressMonitor progressMonitor, ZipParameters zipParameters, C32459m c32459m) throws IOException {
        C32750e0.m133161e(list, zipParameters.m156094n());
        byte[] bArr = new byte[c32459m.m132210a()];
        List<File> listM156142u = m156142u(list, zipParameters, progressMonitor, c32459m);
        C3161h c3161h = new C3161h(this.f140036d.m132265m(), this.f140036d.m132261g());
        try {
            C3164k c3164kM156140s = m156140s(c3161h, c32459m);
            try {
                for (File file : listM156142u) {
                    m156190j();
                    ZipParameters zipParametersM156137p = m156137p(zipParameters, file, progressMonitor);
                    progressMonitor.m156124r(file.getAbsolutePath());
                    if (C32750e0.m133180x(file) && m156134m(zipParametersM156137p)) {
                        m156135n(file, c3164kM156140s, zipParametersM156137p, c3161h);
                        if (ZipParameters.SymbolicLinkAction.INCLUDE_LINK_ONLY.equals(zipParametersM156137p.m156094n())) {
                        }
                    }
                    ProgressMonitor progressMonitor2 = progressMonitor;
                    m156132k(file, c3164kM156140s, zipParametersM156137p, c3161h, progressMonitor2, bArr);
                    progressMonitor = progressMonitor2;
                }
                if (c3164kM156140s != null) {
                    c3164kM156140s.close();
                }
                c3161h.close();
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: o */
    public long m156136o(List<File> list, ZipParameters zipParameters) throws IOException {
        long length;
        long length2 = 0;
        for (File file : list) {
            if (file.exists()) {
                if (zipParameters.m156095o() && zipParameters.m156086f() == EncryptionMethod.ZIP_STANDARD) {
                    length = file.length() * 2;
                } else {
                    length = file.length();
                }
                length2 += length;
                C32456j c32456jM533c = C0109c.m533c(m156139r(), C32750e0.m133174r(file, zipParameters));
                if (c32456jM533c != null) {
                    length2 += m156139r().m132265m().length() - c32456jM533c.m132123d();
                }
            }
        }
        return length2;
    }

    /* renamed from: q */
    public final void m156138q(C3164k c3164k, C3161h c3161h, File file, boolean z11) throws IOException {
        C32456j c32456jM5340g = c3164k.m5340g();
        byte[] bArrM133167k = C32750e0.m133167k(file);
        if (!z11) {
            bArrM133167k[3] = C32741a.m133142c(bArrM133167k[3], 5);
        }
        c32456jM5340g.m132196W(bArrM133167k);
        m156144w(c32456jM5340g, c3161h);
    }
}
