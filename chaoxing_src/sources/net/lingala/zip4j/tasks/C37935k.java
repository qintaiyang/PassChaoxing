package net.lingala.zip4j.tasks;

import a80.C0110d;
import com.alibaba.android.arouter.utils.C3734b;
import d80.C32453g;
import d80.C32456j;
import d80.C32459m;
import d80.C32460n;
import d80.C32461o;
import d80.C32464r;
import e80.C32750e0;
import e80.C32756h0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37935k extends AbstractC37932h<a> {

    /* renamed from: d */
    public final C32464r f140063d;

    /* renamed from: e */
    public final C32756h0 f140064e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.k$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public File f140065b;

        public a(File file, C32459m c32459m) {
            super(c32459m);
            this.f140065b = file;
        }
    }

    /* renamed from: t */
    public final void m156216t(C32464r c32464r, long j11) {
        c32464r.m132276x(false);
        m156213q(c32464r);
        if (c32464r.m132268p()) {
            m156214r(c32464r, j11);
            m156215s(c32464r, j11);
        }
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return ProgressMonitor.Task.MERGE_ZIP_FILES;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) {
        long length = 0;
        if (!this.f140063d.m132267o()) {
            return 0L;
        }
        for (int i11 = 0; i11 <= this.f140063d.m132259e().m132165d(); i11++) {
            length += m156210n(this.f140063d, i11).length();
        }
        return length;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[Catch: all -> 0x00a1, SYNTHETIC, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:32:0x0099, B:47:0x00ba, B:46:0x00b7, B:43:0x00b2), top: B:78:0x0099, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #11 {all -> 0x004e, blocks: (B:12:0x0035, B:20:0x0059, B:15:0x004a), top: B:98:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile;
        Throwable th3;
        int i11;
        int i12;
        List<C32456j> list;
        long j11;
        if (!this.f140063d.m132267o()) {
            ZipException zipException = new ZipException("archive not a split zip file");
            progressMonitor.m156108b(zipException);
            throw zipException;
        }
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(aVar.f140065b);
            try {
                int iM132165d = this.f140063d.m132259e().m132165d();
                if (iM132165d <= 0) {
                    throw new ZipException("zip archive not a split zip file");
                }
                long j12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i13 <= iM132165d) {
                    try {
                        RandomAccessFile randomAccessFileM156208l = m156208l(this.f140063d, i13);
                        try {
                            long length = randomAccessFileM156208l.length();
                            if (i13 == 0) {
                                try {
                                    if (this.f140064e.m133188c(randomAccessFileM156208l) == HeaderSignature.SPLIT_ZIP.getValue()) {
                                        i11 = 4;
                                        i12 = 4;
                                        if (i13 == iM132165d) {
                                            length = this.f140063d.m132259e().m132168g();
                                        }
                                        long j13 = length;
                                        long j14 = i11;
                                        try {
                                            C32750e0.m133163g(randomAccessFileM156208l, fileOutputStream2, j14, j13, progressMonitor, aVar.f140042a.m132210a());
                                            randomAccessFile = randomAccessFileM156208l;
                                            fileOutputStream = fileOutputStream2;
                                            j12 += j13 - j14;
                                            try {
                                                List<C32456j> listM132151b = this.f140063d.m132256b().m132151b();
                                                int i15 = i13;
                                                if (i13 == 0) {
                                                    list = listM132151b;
                                                    j11 = 0;
                                                } else {
                                                    list = listM132151b;
                                                    j11 = j12;
                                                }
                                                int i16 = i12;
                                                m156211o(list, j11, i15, i16);
                                                m156190j();
                                                try {
                                                    randomAccessFile.close();
                                                    i13 = i15 + 1;
                                                    i14 = i16;
                                                    fileOutputStream2 = fileOutputStream;
                                                } catch (Throwable th4) {
                                                    th2 = th4;
                                                    fileOutputStream2 = fileOutputStream;
                                                    try {
                                                        fileOutputStream2.close();
                                                        throw th2;
                                                    } catch (Throwable th5) {
                                                        th2.addSuppressed(th5);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th3 = th;
                                                if (randomAccessFile != null) {
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            randomAccessFile = randomAccessFileM156208l;
                                            fileOutputStream = fileOutputStream2;
                                        }
                                    } else {
                                        randomAccessFileM156208l.seek(0L);
                                        i12 = i14;
                                        i11 = 0;
                                        if (i13 == iM132165d) {
                                        }
                                        long j132 = length;
                                        long j142 = i11;
                                        C32750e0.m133163g(randomAccessFileM156208l, fileOutputStream2, j142, j132, progressMonitor, aVar.f140042a.m132210a());
                                        randomAccessFile = randomAccessFileM156208l;
                                        fileOutputStream = fileOutputStream2;
                                        j12 += j132 - j142;
                                        List<C32456j> listM132151b2 = this.f140063d.m132256b().m132151b();
                                        int i152 = i13;
                                        if (i13 == 0) {
                                        }
                                        int i162 = i12;
                                        m156211o(list, j11, i152, i162);
                                        m156190j();
                                        randomAccessFile.close();
                                        i13 = i152 + 1;
                                        i14 = i162;
                                        fileOutputStream2 = fileOutputStream;
                                    }
                                } catch (Throwable th8) {
                                    th3 = th8;
                                    fileOutputStream = fileOutputStream2;
                                    randomAccessFile = randomAccessFileM156208l;
                                }
                            } else {
                                i12 = i14;
                                i11 = 0;
                                if (i13 == iM132165d) {
                                }
                                long j1322 = length;
                                long j1422 = i11;
                                C32750e0.m133163g(randomAccessFileM156208l, fileOutputStream2, j1422, j1322, progressMonitor, aVar.f140042a.m132210a());
                                randomAccessFile = randomAccessFileM156208l;
                                fileOutputStream = fileOutputStream2;
                                j12 += j1322 - j1422;
                                List<C32456j> listM132151b22 = this.f140063d.m132256b().m132151b();
                                int i1522 = i13;
                                if (i13 == 0) {
                                }
                                int i1622 = i12;
                                m156211o(list, j11, i1522, i1622);
                                m156190j();
                                randomAccessFile.close();
                                i13 = i1522 + 1;
                                i14 = i1622;
                                fileOutputStream2 = fileOutputStream;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            fileOutputStream = fileOutputStream2;
                            randomAccessFile = randomAccessFileM156208l;
                        }
                        if (randomAccessFile != null) {
                            throw th3;
                        }
                        try {
                            randomAccessFile.close();
                            throw th3;
                        } catch (Throwable th10) {
                            th3.addSuppressed(th10);
                            throw th3;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        th2 = th;
                        fileOutputStream2.close();
                        throw th2;
                    }
                }
                FileOutputStream fileOutputStream3 = fileOutputStream2;
                try {
                    try {
                        m156212p(this.f140063d, j12, fileOutputStream3, aVar.f140042a.m132211b());
                        progressMonitor.m156107a();
                        fileOutputStream3.close();
                    } catch (Throwable th12) {
                        th = th12;
                        fileOutputStream2 = fileOutputStream3;
                        th2 = th;
                        fileOutputStream2.close();
                        throw th2;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    fileOutputStream2 = fileOutputStream3;
                }
            } catch (Throwable th14) {
                th = th14;
            }
        } catch (CloneNotSupportedException e11) {
            throw new ZipException(e11);
        }
    }

    public C37935k(C32464r c32464r, AbstractC37932h.b bVar) {
        super(bVar);
        this.f140064e = new C32756h0();
        this.f140063d = c32464r;
    }

    /* renamed from: l */
    public final RandomAccessFile m156208l(C32464r c32464r, int i11) throws FileNotFoundException {
        return new RandomAccessFile(m156210n(c32464r, i11), RandomAccessFileMode.READ.getValue());
    }

    /* renamed from: n */
    public final File m156210n(C32464r c32464r, int i11) {
        String str;
        if (i11 == c32464r.m132259e().m132165d()) {
            return c32464r.m132265m();
        }
        if (i11 >= 9) {
            str = ".z";
        } else {
            str = ".z0";
        }
        return new File(c32464r.m132265m().getPath().substring(0, c32464r.m132265m().getPath().lastIndexOf(C3734b.f7400h)) + str + (i11 + 1));
    }

    /* renamed from: o */
    public final void m156211o(List<C32456j> list, long j11, int i11, int i12) {
        for (C32456j c32456j : list) {
            if (c32456j.m132188O() == i11) {
                c32456j.m132200a0((c32456j.m132193T() + j11) - i12);
                c32456j.m132195V(0);
            }
        }
    }

    /* renamed from: p */
    public final void m156212p(C32464r c32464r, long j11, OutputStream outputStream, Charset charset) throws Throwable {
        C32464r c32464r2 = (C32464r) c32464r.clone();
        c32464r2.m132259e().m132176o(j11);
        m156216t(c32464r2, j11);
        new C0110d().m542e(c32464r2, outputStream, charset);
    }

    /* renamed from: q */
    public final void m156213q(C32464r c32464r) {
        int size = c32464r.m132256b().m132151b().size();
        C32453g c32453gM132259e = c32464r.m132259e();
        c32453gM132259e.m132173l(0);
        c32453gM132259e.m132174m(0);
        c32453gM132259e.m132178q(size);
        c32453gM132259e.m132179r(size);
    }

    /* renamed from: r */
    public final void m156214r(C32464r c32464r, long j11) {
        if (c32464r.m132263k() == null) {
            return;
        }
        C32460n c32460nM132263k = c32464r.m132263k();
        c32460nM132263k.m132216f(0);
        c32460nM132263k.m132217g(c32460nM132263k.m132214d() + j11);
        c32460nM132263k.m132218h(1);
    }

    /* renamed from: s */
    public final void m156215s(C32464r c32464r, long j11) {
        if (c32464r.m132264l() == null) {
            return;
        }
        C32461o c32461oM132264l = c32464r.m132264l();
        c32461oM132264l.m132230n(0);
        c32461oM132264l.m132231o(0);
        c32461oM132264l.m132236t(c32464r.m132259e().m132170i());
        c32461oM132264l.m132232p(c32461oM132264l.m132222f() + j11);
    }
}
