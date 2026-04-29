package net.lingala.zip4j.tasks;

import a80.C0110d;
import d80.C32459m;
import d80.C32464r;
import e80.C32750e0;
import java.io.File;
import java.io.IOException;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37930f extends AbstractC37925a<a> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.f$a */
    public static class a extends AbstractC37928d {

        /* renamed from: b */
        public final File f140045b;

        /* renamed from: c */
        public final ZipParameters f140046c;

        public a(File file, ZipParameters zipParameters, C32459m c32459m) {
            super(c32459m);
            this.f140045b = file;
            this.f140046c = zipParameters;
        }
    }

    public C37930f(C32464r c32464r, char[] cArr, C0110d c0110d, AbstractC37932h.b bVar) {
        super(c32464r, cArr, c0110d, bVar);
    }

    /* renamed from: A */
    public final List<File> m156173A(a aVar) throws ZipException {
        List<File> listM133170n = C32750e0.m133170n(aVar.f140045b, aVar.f140046c);
        if (aVar.f140046c.m156096p()) {
            listM133170n.add(aVar.f140045b);
        }
        return listM133170n;
    }

    /* renamed from: B */
    public final void m156174B(a aVar) throws IOException {
        String canonicalPath;
        File file = aVar.f140045b;
        if (!aVar.f140046c.m156096p() || file.getCanonicalFile().getParentFile() == null) {
            canonicalPath = file.getCanonicalPath();
        } else {
            canonicalPath = file.getCanonicalFile().getParentFile().getCanonicalPath();
        }
        aVar.f140046c.m156106z(canonicalPath);
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public long mo156167d(a aVar) throws ZipException {
        List<File> listM156173A = m156173A(aVar);
        if (aVar.f140046c.m156096p()) {
            listM156173A.add(aVar.f140045b);
        }
        return m156136o(listM156173A, aVar.f140046c);
    }

    @Override // net.lingala.zip4j.tasks.AbstractC37932h
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo156168f(a aVar, ProgressMonitor progressMonitor) throws IOException {
        List<File> listM156173A = m156173A(aVar);
        m156174B(aVar);
        m156133l(listM156173A, progressMonitor, aVar.f140046c, aVar.f140042a);
    }
}
