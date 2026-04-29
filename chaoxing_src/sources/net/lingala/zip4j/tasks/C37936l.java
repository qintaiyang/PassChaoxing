package net.lingala.zip4j.tasks;

import a80.C0109c;
import a80.C0110d;
import c80.C3161h;
import d80.C32453g;
import d80.C32456j;
import d80.C32459m;
import d80.C32464r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37936l extends AbstractC37927c<a> {

    /* renamed from: d */
    public final C32464r f140066d;

    /* renamed from: e */
    public final C0110d f140067e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.l$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public final List<String> f140068b;

        public a(List<String> list, C32459m c32459m) {
            super(c32459m);
            this.f140068b = list;
        }
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: g */
    public ProgressMonitor.Task mo156131g() {
        return ProgressMonitor.Task.REMOVE_ENTRY;
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) {
        return this.f140066d.m132265m().length();
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws IOException {
        if (this.f140066d.m132267o()) {
            throw new ZipException("This is a split archive. Zip file format does not allow updating split/spanned files");
        }
        List<String> listM156220u = m156220u(aVar.f140068b);
        if (listM156220u.isEmpty()) {
            return;
        }
        File fileM156162p = m156162p(this.f140066d.m132265m().getPath());
        try {
            C3161h c3161h = new C3161h(fileM156162p);
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f140066d.m132265m(), RandomAccessFileMode.READ.getValue());
                try {
                    List<C32456j> listM156158l = m156158l(this.f140066d.m132256b().m132151b());
                    long jM156159m = 0;
                    for (C32456j c32456j : listM156158l) {
                        long jM156161o = m156161o(listM156158l, c32456j, this.f140066d) - c3161h.mo5316g();
                        if (m156222w(c32456j, listM156220u)) {
                            m156223x(listM156158l, c32456j, jM156161o);
                            if (!this.f140066d.m132256b().m132151b().remove(c32456j)) {
                                throw new ZipException("Could not remove entry from list of central directory headers");
                            }
                            jM156159m += jM156161o;
                        } else {
                            jM156159m += super.m156159m(randomAccessFile, c3161h, jM156159m, jM156161o, progressMonitor, aVar.f140042a.m132210a());
                        }
                        m156190j();
                    }
                    this.f140067e.m541d(this.f140066d, c3161h, aVar.f140042a.m132211b());
                    randomAccessFile.close();
                    c3161h.close();
                    m156157k(true, this.f140066d.m132265m(), fileM156162p);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            m156157k(false, this.f140066d.m132265m(), fileM156162p);
            throw th2;
        }
    }

    /* renamed from: u */
    public final List<String> m156220u(List<String> list) throws ZipException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (C0109c.m533c(this.f140066d, str) != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public final long m156221v(long j11) {
        if (j11 != Long.MIN_VALUE) {
            return -j11;
        }
        throw new ArithmeticException("long overflow");
    }

    /* renamed from: x */
    public final void m156223x(List<C32456j> list, C32456j c32456j, long j11) throws ZipException {
        m156164r(list, this.f140066d, c32456j, m156221v(j11));
        C32453g c32453gM132259e = this.f140066d.m132259e();
        c32453gM132259e.m132176o(c32453gM132259e.m132168g() - j11);
        c32453gM132259e.m132178q(c32453gM132259e.m132170i() - 1);
        if (c32453gM132259e.m132171j() > 0) {
            c32453gM132259e.m132179r(c32453gM132259e.m132171j() - 1);
        }
        if (this.f140066d.m132268p()) {
            this.f140066d.m132264l().m132232p(this.f140066d.m132264l().m132222f() - j11);
            this.f140066d.m132264l().m132236t(this.f140066d.m132264l().m132225i() - 1);
            this.f140066d.m132263k().m132217g(this.f140066d.m132263k().m132214d() - j11);
        }
    }

    public C37936l(C32464r c32464r, C0110d c0110d, AbstractC37932h.b bVar) {
        super(bVar);
        this.f140066d = c32464r;
        this.f140067e = c0110d;
    }

    /* renamed from: w */
    public final boolean m156222w(C32456j c32456j, List<String> list) {
        for (String str : list) {
            if ((str.endsWith("/") && c32456j.m132129j().startsWith(str)) || c32456j.m132129j().equals(str)) {
                return true;
            }
        }
        return false;
    }
}
