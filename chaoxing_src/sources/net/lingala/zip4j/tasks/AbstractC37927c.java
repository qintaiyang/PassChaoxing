package net.lingala.zip4j.tasks;

import a80.C0109c;
import d80.C32456j;
import d80.C32464r;
import e80.C32750e0;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37927c<T> extends AbstractC37932h<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.c$a */
    public class a implements Comparator<C32456j> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C32456j c32456j, C32456j c32456j2) {
            if (c32456j.m132129j().equals(c32456j2.m132129j())) {
                return 0;
            }
            if (c32456j.m132193T() < c32456j2.m132193T()) {
                return -1;
            }
            return 1;
        }
    }

    /* renamed from: n */
    public final int m156160n(List<C32456j> list, C32456j c32456j) throws ZipException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).equals(c32456j)) {
                return i11;
            }
        }
        throw new ZipException("Could not find file header in list of central directory file headers");
    }

    /* renamed from: k */
    public void m156157k(boolean z11, File file, File file2) throws ZipException {
        if (z11) {
            m156163q(file, file2);
        } else if (!file2.delete()) {
            throw new ZipException("Could not delete temporary file");
        }
    }

    /* renamed from: l */
    public List<C32456j> m156158l(List<C32456j> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    /* renamed from: m */
    public long m156159m(RandomAccessFile randomAccessFile, OutputStream outputStream, long j11, long j12, ProgressMonitor progressMonitor, int i11) throws InterruptedException, IOException {
        C32750e0.m133163g(randomAccessFile, outputStream, j11, j11 + j12, progressMonitor, i11);
        return j12;
    }

    /* renamed from: p */
    public File m156162p(String str) {
        SecureRandom secureRandom = new SecureRandom();
        File file = new File(str + secureRandom.nextInt(10000));
        while (file.exists()) {
            file = new File(str + secureRandom.nextInt(10000));
        }
        return file;
    }

    public AbstractC37927c(AbstractC37932h.b bVar) {
        super(bVar);
    }

    /* renamed from: o */
    public long m156161o(List<C32456j> list, C32456j c32456j, C32464r c32464r) throws ZipException {
        int iM156160n = m156160n(list, c32456j);
        if (iM156160n == list.size() - 1) {
            return C0109c.m536f(c32464r);
        }
        return list.get(iM156160n + 1).m132193T();
    }

    /* renamed from: q */
    public final void m156163q(File file, File file2) throws ZipException {
        if (file.delete()) {
            if (file2.renameTo(file)) {
                return;
            } else {
                throw new ZipException("cannot rename modified zip file");
            }
        }
        throw new ZipException("cannot delete old zip file");
    }

    /* renamed from: r */
    public void m156164r(List<C32456j> list, C32464r c32464r, C32456j c32456j, long j11) throws ZipException {
        int iM156160n = m156160n(list, c32456j);
        if (iM156160n == -1) {
            throw new ZipException("Could not locate modified file header in zipModel");
        }
        while (true) {
            iM156160n++;
            if (iM156160n < list.size()) {
                C32456j c32456j2 = list.get(iM156160n);
                c32456j2.m132200a0(c32456j2.m132193T() + j11);
                if (c32464r.m132268p() && c32456j2.m132136q() != null && c32456j2.m132136q().m132241e() != -1) {
                    c32456j2.m132136q().m132246j(c32456j2.m132136q().m132241e() + j11);
                }
            } else {
                return;
            }
        }
    }
}
