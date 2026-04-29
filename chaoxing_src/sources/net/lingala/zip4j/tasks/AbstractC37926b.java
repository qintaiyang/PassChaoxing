package net.lingala.zip4j.tasks;

import b80.C2915k;
import d80.C32456j;
import d80.C32457k;
import d80.C32458l;
import d80.C32464r;
import e80.C32741a;
import e80.C32752f0;
import e80.C32758i0;
import e80.C32760j0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.regex.Matcher;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37926b<T> extends AbstractC37932h<T> {

    /* renamed from: d */
    public final C32464r f140039d;

    /* renamed from: e */
    public final C32458l f140040e;

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return ProgressMonitor.Task.EXTRACT_ENTRY;
    }

    /* renamed from: m */
    public final void m156148m(C2915k c2915k, C32456j c32456j, File file, ProgressMonitor progressMonitor) throws IOException {
        String str = new String(m156154s(c2915k, c32456j, progressMonitor));
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            throw new ZipException("Could not create parent directories");
        }
        try {
            Files.createSymbolicLink(file.toPath(), Paths.get(str, new String[0]), new FileAttribute[0]);
        } catch (NoSuchMethodError unused) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public final String m156151p(String str) {
        return str.replaceAll(":\\\\", "_").replaceAll("[/\\\\]", Matcher.quoteReplacement(C32752f0.f126355s));
    }

    /* renamed from: q */
    public C32464r m156152q() {
        return this.f140039d;
    }

    /* renamed from: t */
    public final void m156155t(C2915k c2915k, File file, ProgressMonitor progressMonitor, byte[] bArr) throws Exception {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                try {
                    int i11 = c2915k.read(bArr);
                    if (i11 == -1) {
                        fileOutputStream.close();
                        return;
                    } else {
                        fileOutputStream.write(bArr, 0, i11);
                        progressMonitor.m156130x(i11);
                        m156190j();
                    }
                } finally {
                }
            }
        } catch (Exception e11) {
            if (file.exists()) {
                file.delete();
            }
            throw e11;
        }
    }

    public AbstractC37926b(C32464r c32464r, C32458l c32458l, AbstractC37932h.b bVar) {
        super(bVar);
        this.f140039d = c32464r;
        this.f140040e = c32458l;
    }

    /* renamed from: k */
    public final void m156146k(File file, String str, C32456j c32456j) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        if (file.isDirectory()) {
            String str2 = C32752f0.f126355s;
            if (!canonicalPath.endsWith(str2)) {
                canonicalPath = canonicalPath + str2;
            }
        }
        String canonicalPath2 = new File(str).getCanonicalPath();
        String str3 = C32752f0.f126355s;
        if (!canonicalPath2.endsWith(str3)) {
            canonicalPath2 = canonicalPath2 + str3;
        }
        if (canonicalPath.startsWith(canonicalPath2)) {
            return;
        }
        throw new ZipException("illegal file name that breaks out of the target directory: " + c32456j.m132129j());
    }

    /* renamed from: l */
    public final void m156147l(File file) throws ZipException {
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            throw new ZipException("Unable to create parent directories: " + file.getParentFile());
        }
    }

    /* renamed from: n */
    public final File m156149n(C32456j c32456j, String str, String str2) {
        String strM132129j = c32456j.m132129j();
        if (!C32760j0.m133220j(str2)) {
            str2 = strM132129j;
        }
        return new File(str, m156151p(str2));
    }

    /* renamed from: o */
    public void m156150o(C2915k c2915k, C32456j c32456j, String str, String str2, ProgressMonitor progressMonitor, byte[] bArr) throws Exception {
        if (m156153r(c32456j) && !this.f140040e.m132208a()) {
            return;
        }
        String str3 = C32752f0.f126355s;
        if (!str.endsWith(str3)) {
            str = str + str3;
        }
        File fileM156149n = m156149n(c32456j, str, str2);
        progressMonitor.m156124r(fileM156149n.getAbsolutePath());
        m156146k(fileM156149n, str, c32456j);
        m156156u(c2915k, c32456j);
        if (c32456j.m132138s()) {
            if (!fileM156149n.exists() && !fileM156149n.mkdirs()) {
                throw new ZipException("Could not create directory: " + fileM156149n);
            }
        } else if (m156153r(c32456j)) {
            m156148m(c2915k, c32456j, fileM156149n, progressMonitor);
        } else {
            m156147l(fileM156149n);
            m156155t(c2915k, fileM156149n, progressMonitor, bArr);
        }
        C32758i0.m133207a(c32456j, fileM156149n);
    }

    /* renamed from: r */
    public final boolean m156153r(C32456j c32456j) {
        byte[] bArrM132189P = c32456j.m132189P();
        if (bArrM132189P != null && bArrM132189P.length >= 4) {
            return C32741a.m133140a(bArrM132189P[3], 5);
        }
        return false;
    }

    /* renamed from: s */
    public final byte[] m156154s(C2915k c2915k, C32456j c32456j, ProgressMonitor progressMonitor) throws InterruptedException, IOException {
        int iM132134o = (int) c32456j.m132134o();
        byte[] bArr = new byte[iM132134o];
        if (c2915k.read(bArr) == iM132134o) {
            progressMonitor.m156130x(iM132134o);
            return bArr;
        }
        throw new ZipException("Could not read complete entry");
    }

    /* renamed from: u */
    public final void m156156u(C2915k c2915k, C32456j c32456j) throws IOException {
        if (!C32741a.m133140a(c32456j.m132131l()[0], 6)) {
            C32457k c32457kM4064D = c2915k.m4064D(c32456j, false);
            if (c32457kM4064D != null) {
                if (c32456j.m132129j().equals(c32457kM4064D.m132129j())) {
                    return;
                } else {
                    throw new ZipException("File header and local file header mismatch");
                }
            } else {
                throw new ZipException("Could not read corresponding local file header for file header: " + c32456j.m132129j());
            }
        }
        throw new ZipException("Entry with name " + c32456j.m132129j() + " is encrypted with Strong Encryption. Zip4j does not support Strong Encryption, as this is patented.");
    }
}
