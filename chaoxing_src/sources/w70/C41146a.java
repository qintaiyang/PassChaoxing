package w70;

import a80.C0108b;
import a80.C0109c;
import a80.C0110d;
import b80.C2911g;
import b80.C2915k;
import d80.C32456j;
import d80.C32458l;
import d80.C32459m;
import d80.C32464r;
import e80.C32750e0;
import e80.C32752f0;
import e80.C32756h0;
import e80.C32758i0;
import e80.C32760j0;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AbstractC37932h;
import net.lingala.zip4j.tasks.C37929e;
import net.lingala.zip4j.tasks.C37930f;
import net.lingala.zip4j.tasks.C37931g;
import net.lingala.zip4j.tasks.C37933i;
import net.lingala.zip4j.tasks.C37934j;
import net.lingala.zip4j.tasks.C37935k;
import net.lingala.zip4j.tasks.C37936l;
import net.lingala.zip4j.tasks.C37937m;
import net.lingala.zip4j.tasks.C37938n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41146a implements Closeable {

    /* renamed from: a */
    public File f149415a;

    /* renamed from: b */
    public C32464r f149416b;

    /* renamed from: c */
    public boolean f149417c;

    /* renamed from: d */
    public ProgressMonitor f149418d;

    /* renamed from: e */
    public boolean f149419e;

    /* renamed from: f */
    public char[] f149420f;

    /* renamed from: g */
    public C0110d f149421g;

    /* renamed from: h */
    public Charset f149422h;

    /* renamed from: i */
    public ThreadFactory f149423i;

    /* renamed from: j */
    public ExecutorService f149424j;

    /* renamed from: k */
    public int f149425k;

    /* renamed from: l */
    public List<InputStream> f149426l;

    /* renamed from: m */
    public boolean f149427m;

    public C41146a(String str) {
        this(new File(str), (char[]) null);
    }

    /* renamed from: q0 */
    public void m166486q0(C32456j c32456j, String str, C32458l c32458l) throws IOException {
        m166488s0(c32456j, str, null, c32458l);
    }

    /* renamed from: u0 */
    public void m166490u0(String str, String str2, C32458l c32458l) throws IOException {
        m166493w0(str, str2, null, c32458l);
    }

    public C41146a(String str, char[] cArr) {
        this(new File(str), cArr);
    }

    /* renamed from: A0 */
    public ExecutorService m166440A0() {
        return this.f149424j;
    }

    /* renamed from: B0 */
    public File m166441B0() {
        return this.f149415a;
    }

    /* renamed from: D */
    public void m166443D(InputStream inputStream, ZipParameters zipParameters) throws IOException {
        if (inputStream == null) {
            throw new ZipException("inputstream is null, cannot add file to zip");
        }
        if (zipParameters == null) {
            throw new ZipException("zip parameters are null");
        }
        m166466Z0(false);
        m166455O0();
        if (this.f149416b == null) {
            throw new ZipException("internal error: zip model is null");
        }
        if (this.f149415a.exists() && this.f149416b.m132267o()) {
            throw new ZipException("Zip file already exists. Zip file format does not allow updating split/spanned files");
        }
        new C37931g(this.f149416b, this.f149420f, this.f149421g, m166471c0()).m156187e(new C37931g.a(inputStream, zipParameters, m166473f0()));
    }

    /* renamed from: E0 */
    public C2915k m166445E0(C32456j c32456j) throws IOException {
        if (c32456j == null) {
            throw new ZipException("FileHeader is null, cannot get InputStream");
        }
        m166455O0();
        C32464r c32464r = this.f149416b;
        if (c32464r == null) {
            throw new ZipException("zip model is null, cannot get inputstream");
        }
        C2915k c2915kM133209c = C32758i0.m133209c(c32464r, c32456j, this.f149420f);
        this.f149426l.add(c2915kM133209c);
        return c2915kM133209c;
    }

    /* renamed from: F0 */
    public ProgressMonitor m166446F0() {
        return this.f149418d;
    }

    /* renamed from: H0 */
    public final RandomAccessFile m166448H0() throws IOException {
        if (!C32750e0.m133179w(this.f149415a)) {
            return new RandomAccessFile(this.f149415a, RandomAccessFileMode.READ.getValue());
        }
        C2911g c2911g = new C2911g(this.f149415a, RandomAccessFileMode.READ.getValue(), C32750e0.m133164h(this.f149415a));
        c2911g.m4058g();
        return c2911g;
    }

    /* renamed from: I0 */
    public boolean m166449I0() throws IOException {
        if (this.f149416b == null) {
            m166455O0();
            if (this.f149416b == null) {
                throw new ZipException("Zip Model is null");
            }
        }
        if (this.f149416b.m132256b() == null || this.f149416b.m132256b().m132151b() == null) {
            throw new ZipException("invalid zip file");
        }
        Iterator<C32456j> it = this.f149416b.m132256b().m132151b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C32456j next = it.next();
            if (next != null && next.m132139t()) {
                this.f149417c = true;
                break;
            }
        }
        return this.f149417c;
    }

    /* renamed from: J0 */
    public boolean m166450J0() {
        return this.f149419e;
    }

    /* renamed from: K0 */
    public boolean m166451K0() throws IOException {
        if (this.f149416b == null) {
            m166455O0();
            if (this.f149416b == null) {
                throw new ZipException("Zip Model is null");
            }
        }
        return this.f149416b.m132267o();
    }

    /* renamed from: L0 */
    public boolean m166452L0() {
        return this.f149427m;
    }

    /* renamed from: M0 */
    public boolean m166453M0() {
        if (!this.f149415a.exists()) {
            return false;
        }
        try {
            m166455O0();
            if (this.f149416b.m132267o()) {
                return m166472c1(m166447G0());
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: N0 */
    public void m166454N0(File file) throws IOException {
        if (file == null) {
            throw new ZipException("outputZipFile is null, cannot merge split files");
        }
        if (file.exists()) {
            throw new ZipException("output Zip File already exists");
        }
        m166455O0();
        C32464r c32464r = this.f149416b;
        if (c32464r == null) {
            throw new ZipException("zip model is null, corrupt zip file?");
        }
        new C37935k(c32464r, m166471c0()).m156187e(new C37935k.a(file, m166473f0()));
    }

    /* renamed from: O0 */
    public final void m166455O0() throws IOException {
        if (this.f149416b != null) {
            return;
        }
        if (!this.f149415a.exists()) {
            m166477i0();
            return;
        }
        if (!this.f149415a.canRead()) {
            throw new ZipException("no read access for the input zip file");
        }
        try {
            RandomAccessFile randomAccessFileM166448H0 = m166448H0();
            try {
                C32464r c32464rM514h = new C0108b().m514h(randomAccessFileM166448H0, m166473f0());
                this.f149416b = c32464rM514h;
                c32464rM514h.m132254D(this.f149415a);
                if (randomAccessFileM166448H0 != null) {
                    randomAccessFileM166448H0.close();
                }
            } finally {
            }
        } catch (ZipException e11) {
            throw e11;
        } catch (IOException e12) {
            throw new ZipException(e12);
        }
    }

    /* renamed from: P0 */
    public void m166456P0(C32456j c32456j) throws IOException {
        if (c32456j == null) {
            throw new ZipException("input file header is null, cannot remove file");
        }
        m166457Q0(c32456j.m132129j());
    }

    /* renamed from: R0 */
    public void m166458R0(List<String> list) throws IOException {
        if (list == null) {
            throw new ZipException("fileNames list is null");
        }
        if (list.isEmpty()) {
            return;
        }
        if (this.f149416b == null) {
            m166455O0();
        }
        if (this.f149416b.m132267o()) {
            throw new ZipException("Zip file format does not allow updating split/spanned files");
        }
        new C37936l(this.f149416b, this.f149421g, m166471c0()).m156187e(new C37936l.a(list, m166473f0()));
    }

    /* renamed from: S0 */
    public void m166459S0(C32456j c32456j, String str) throws IOException {
        if (c32456j == null) {
            throw new ZipException("File header is null");
        }
        m166460T0(c32456j.m132129j(), str);
    }

    /* renamed from: U0 */
    public void m166461U0(Map<String, String> map) throws IOException {
        if (map == null) {
            throw new ZipException("fileNamesMap is null");
        }
        if (map.size() == 0) {
            return;
        }
        m166455O0();
        if (this.f149416b.m132267o()) {
            throw new ZipException("Zip file format does not allow updating split/spanned files");
        }
        new C37937m(this.f149416b, this.f149421g, new C32756h0(), m166471c0()).m156187e(new C37937m.a(map, m166473f0()));
    }

    /* renamed from: V0 */
    public void m166462V0(int i11) {
        if (i11 < 512) {
            throw new IllegalArgumentException("Buffer size cannot be less than 512 bytes");
        }
        this.f149425k = i11;
    }

    /* renamed from: W0 */
    public void m166463W0(Charset charset) throws IllegalArgumentException {
        if (charset == null) {
            throw new IllegalArgumentException("charset cannot be null");
        }
        this.f149422h = charset;
    }

    /* renamed from: X0 */
    public void m166464X0(String str) throws IOException {
        if (str == null) {
            throw new ZipException("input comment is null, cannot update zip file");
        }
        if (!this.f149415a.exists()) {
            throw new ZipException("zip file does not exist, cannot set comment for zip file");
        }
        m166455O0();
        C32464r c32464r = this.f149416b;
        if (c32464r == null) {
            throw new ZipException("zipModel is null, cannot update zip file");
        }
        if (c32464r.m132259e() == null) {
            throw new ZipException("end of central directory is null, cannot set comment");
        }
        new C37938n(this.f149416b, m166471c0()).m156187e(new C37938n.a(str, m166473f0()));
    }

    /* renamed from: Y0 */
    public void m166465Y0(char[] cArr) {
        this.f149420f = cArr;
    }

    /* renamed from: Z0 */
    public void m166466Z0(boolean z11) {
        this.f149419e = z11;
    }

    /* renamed from: a1 */
    public void m166468a1(ThreadFactory threadFactory) {
        this.f149423i = threadFactory;
    }

    /* renamed from: b1 */
    public void m166470b1(boolean z11) {
        this.f149427m = z11;
    }

    /* renamed from: c0 */
    public final AbstractC37932h.b m166471c0() {
        if (this.f149419e) {
            if (this.f149423i == null) {
                this.f149423i = Executors.defaultThreadFactory();
            }
            this.f149424j = Executors.newSingleThreadExecutor(this.f149423i);
        }
        return new AbstractC37932h.b(this.f149424j, this.f149419e, this.f149418d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Iterator<InputStream> it = this.f149426l.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.f149426l.clear();
    }

    /* renamed from: f0 */
    public final C32459m m166473f0() {
        return new C32459m(this.f149422h, this.f149425k, this.f149427m);
    }

    /* renamed from: g */
    public void m166474g(String str) throws IOException {
        m166475h(str, new ZipParameters());
    }

    /* renamed from: i */
    public void m166476i(List<File> list) throws IOException {
        m166478j(list, new ZipParameters());
    }

    /* renamed from: i0 */
    public final void m166477i0() {
        C32464r c32464r = new C32464r();
        this.f149416b = c32464r;
        c32464r.m132254D(this.f149415a);
    }

    /* renamed from: j */
    public void m166478j(List<File> list, ZipParameters zipParameters) throws IOException {
        if (list == null || list.size() == 0) {
            throw new ZipException("input file List is null or empty");
        }
        if (zipParameters == null) {
            throw new ZipException("input parameters are null");
        }
        m166455O0();
        if (this.f149416b == null) {
            throw new ZipException("internal error: zip model is null");
        }
        if (this.f149415a.exists() && this.f149416b.m132267o()) {
            throw new ZipException("Zip file already exists. Zip file format does not allow updating split/spanned files");
        }
        new C37929e(this.f149416b, this.f149420f, this.f149421g, m166471c0()).m156187e(new C37929e.a(list, zipParameters, m166473f0()));
    }

    /* renamed from: l0 */
    public void m166479l0(List<File> list, ZipParameters zipParameters, boolean z11, long j11) throws ZipException {
        if (this.f149415a.exists()) {
            throw new ZipException("zip file: " + this.f149415a + " already exists. To add files to existing zip file use addFile method");
        }
        if (list == null || list.size() == 0) {
            throw new ZipException("input file List is null, cannot create zip file");
        }
        m166477i0();
        this.f149416b.m132276x(z11);
        this.f149416b.m132277y(j11);
        new C37929e(this.f149416b, this.f149420f, this.f149421g, m166471c0()).m156187e(new C37929e.a(list, zipParameters, m166473f0()));
    }

    /* renamed from: m0 */
    public void m166480m0(File file, ZipParameters zipParameters, boolean z11, long j11) throws IOException {
        if (file == null) {
            throw new ZipException("folderToAdd is null, cannot create zip file from folder");
        }
        if (zipParameters == null) {
            throw new ZipException("input parameters are null, cannot create zip file from folder");
        }
        if (this.f149415a.exists()) {
            throw new ZipException("zip file: " + this.f149415a + " already exists. To add files to existing zip file use addFolder method");
        }
        m166477i0();
        this.f149416b.m132276x(z11);
        if (z11) {
            this.f149416b.m132277y(j11);
        }
        m166491v(file, zipParameters, false);
    }

    /* renamed from: n0 */
    public void m166481n0(String str) throws IOException {
        m166482o0(str, new C32458l());
    }

    /* renamed from: p */
    public void m166483p(File file) throws IOException {
        m166485q(file, new ZipParameters());
    }

    /* renamed from: p0 */
    public void m166484p0(C32456j c32456j, String str) throws IOException {
        m166488s0(c32456j, str, null, new C32458l());
    }

    /* renamed from: q */
    public void m166485q(File file, ZipParameters zipParameters) throws IOException {
        if (file == null) {
            throw new ZipException("input path is null, cannot add folder to zip file");
        }
        if (!file.exists()) {
            throw new ZipException("folder does not exist");
        }
        if (!file.isDirectory()) {
            throw new ZipException("input folder is not a directory");
        }
        if (!file.canRead()) {
            throw new ZipException("cannot read input folder");
        }
        if (zipParameters == null) {
            throw new ZipException("input parameters are null, cannot add folder to zip file");
        }
        m166491v(file, zipParameters, true);
    }

    /* renamed from: r0 */
    public void m166487r0(C32456j c32456j, String str, String str2) throws IOException {
        m166488s0(c32456j, str, str2, new C32458l());
    }

    /* renamed from: s0 */
    public void m166488s0(C32456j c32456j, String str, String str2, C32458l c32458l) throws IOException {
        if (c32456j == null) {
            throw new ZipException("input file header is null, cannot extract file");
        }
        m166493w0(c32456j.m132129j(), str, str2, c32458l);
    }

    /* renamed from: t0 */
    public void m166489t0(String str, String str2) throws IOException {
        m166493w0(str, str2, null, new C32458l());
    }

    public String toString() {
        return this.f149415a.toString();
    }

    /* renamed from: v0 */
    public void m166492v0(String str, String str2, String str3) throws IOException {
        m166493w0(str, str2, str3, new C32458l());
    }

    /* renamed from: x0 */
    public int m166494x0() {
        return this.f149425k;
    }

    /* renamed from: y0 */
    public Charset m166495y0() {
        Charset charset = this.f149422h;
        return charset == null ? C32752f0.f126359w : charset;
    }

    /* renamed from: z0 */
    public String m166496z0() throws IOException {
        if (!this.f149415a.exists()) {
            throw new ZipException("zip file does not exist, cannot read comment");
        }
        m166455O0();
        C32464r c32464r = this.f149416b;
        if (c32464r == null) {
            throw new ZipException("zip model is null, cannot read comment");
        }
        if (c32464r.m132259e() != null) {
            return this.f149416b.m132259e().m132164c();
        }
        throw new ZipException("end of central directory record is null, cannot read comment");
    }

    public C41146a(File file) {
        this(file, (char[]) null);
    }

    /* renamed from: C0 */
    public C32456j m166442C0(String str) throws IOException {
        if (C32760j0.m133220j(str)) {
            m166455O0();
            C32464r c32464r = this.f149416b;
            if (c32464r != null && c32464r.m132256b() != null) {
                return C0109c.m533c(this.f149416b, str);
            }
            return null;
        }
        throw new ZipException("input file name is emtpy or null, cannot get FileHeader");
    }

    /* renamed from: D0 */
    public List<C32456j> m166444D0() throws IOException {
        m166455O0();
        C32464r c32464r = this.f149416b;
        if (c32464r != null && c32464r.m132256b() != null) {
            return this.f149416b.m132256b().m132151b();
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: G0 */
    public List<File> m166447G0() throws IOException {
        m166455O0();
        return C32750e0.m133175s(this.f149416b);
    }

    /* renamed from: Q0 */
    public void m166457Q0(String str) throws IOException {
        if (C32760j0.m133220j(str)) {
            m166458R0(Collections.singletonList(str));
            return;
        }
        throw new ZipException("file name is empty or null, cannot remove file");
    }

    /* renamed from: T0 */
    public void m166460T0(String str, String str2) throws IOException {
        if (C32760j0.m133220j(str)) {
            if (C32760j0.m133220j(str2)) {
                m166461U0(Collections.singletonMap(str, str2));
                return;
            }
            throw new ZipException("newFileName is null or empty");
        }
        throw new ZipException("file name to be changed is null or empty");
    }

    /* renamed from: a */
    public void m166467a(File file) throws IOException {
        m166478j(Collections.singletonList(file), new ZipParameters());
    }

    /* renamed from: b */
    public void m166469b(File file, ZipParameters zipParameters) throws IOException {
        m166478j(Collections.singletonList(file), zipParameters);
    }

    /* renamed from: c1 */
    public final boolean m166472c1(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().exists()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public void m166475h(String str, ZipParameters zipParameters) throws IOException {
        if (C32760j0.m133220j(str)) {
            m166478j(Collections.singletonList(new File(str)), zipParameters);
            return;
        }
        throw new ZipException("file to add is null or empty");
    }

    /* renamed from: o0 */
    public void m166482o0(String str, C32458l c32458l) throws IOException {
        if (C32760j0.m133220j(str)) {
            if (C32760j0.m133214d(new File(str))) {
                if (this.f149416b == null) {
                    m166455O0();
                }
                C32464r c32464r = this.f149416b;
                if (c32464r != null) {
                    new C37933i(c32464r, this.f149420f, c32458l, m166471c0()).m156187e(new C37933i.a(str, m166473f0()));
                    return;
                }
                throw new ZipException("Internal error occurred when extracting zip file");
            }
            throw new ZipException("invalid output path");
        }
        throw new ZipException("output path is null or invalid");
    }

    /* renamed from: v */
    public final void m166491v(File file, ZipParameters zipParameters, boolean z11) throws IOException {
        m166455O0();
        C32464r c32464r = this.f149416b;
        if (c32464r != null) {
            if (z11 && c32464r.m132267o()) {
                throw new ZipException("This is a split archive. Zip file format does not allow updating split/spanned files");
            }
            new C37930f(this.f149416b, this.f149420f, this.f149421g, m166471c0()).m156187e(new C37930f.a(file, zipParameters, m166473f0()));
            return;
        }
        throw new ZipException("internal error: zip model is null");
    }

    /* renamed from: w0 */
    public void m166493w0(String str, String str2, String str3, C32458l c32458l) throws IOException {
        if (C32760j0.m133220j(str)) {
            if (C32760j0.m133220j(str2)) {
                if (c32458l == null) {
                    c32458l = new C32458l();
                }
                m166455O0();
                new C37934j(this.f149416b, this.f149420f, c32458l, m166471c0()).m156187e(new C37934j.a(str2, str, str3, m166473f0()));
                return;
            }
            throw new ZipException("destination path is empty or null, cannot extract file");
        }
        throw new ZipException("file to extract is null or empty, cannot extract file");
    }

    public C41146a(File file, char[] cArr) {
        this.f149421g = new C0110d();
        this.f149422h = null;
        this.f149425k = 4096;
        this.f149426l = new ArrayList();
        this.f149427m = true;
        if (file != null) {
            this.f149415a = file;
            this.f149420f = cArr;
            this.f149419e = false;
            this.f149418d = new ProgressMonitor();
            return;
        }
        throw new IllegalArgumentException("input zip file parameter is null");
    }
}
