package p929rq;

import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.router.reader.bean.CBookOnline;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39599g {

    /* renamed from: b */
    public CBook f143729b;

    /* renamed from: d */
    public boolean f143731d;

    /* renamed from: e */
    public int f143732e;

    /* renamed from: f */
    public int f143733f;

    /* renamed from: g */
    public int f143734g;

    /* renamed from: h */
    public C39597e f143735h;

    /* renamed from: j */
    public List<C39600h> f143737j;

    /* renamed from: k */
    public int f143738k;

    /* renamed from: l */
    public int f143739l;

    /* renamed from: m */
    public File f143740m;

    /* renamed from: n */
    public String f143741n;

    /* renamed from: o */
    public String f143742o;

    /* renamed from: p */
    public File f143743p;

    /* renamed from: q */
    public String f143744q;

    /* renamed from: r */
    public int f143745r;

    /* renamed from: s */
    public int[] f143746s;

    /* renamed from: t */
    public int[] f143747t;

    /* renamed from: u */
    public String f143748u;

    /* renamed from: i */
    public int f143736i = -1;

    /* renamed from: a */
    public Book f143728a = new Book();

    /* renamed from: c */
    public CBookOnline f143730c = new CBookOnline();

    /* renamed from: A */
    public void m160701A(int bookReadType) {
        this.f143734g = bookReadType;
    }

    /* renamed from: B */
    public void m160702B(int bookType) {
        this.f143733f = bookType;
    }

    /* renamed from: C */
    public void m160703C(CBookOnline cBookOnline) {
        this.f143730c = cBookOnline;
    }

    /* renamed from: D */
    public void m160704D(C39597e currentPage) {
        this.f143735h = currentPage;
    }

    /* renamed from: E */
    public void m160705E(int currentPosition) {
        this.f143736i = currentPosition;
    }

    /* renamed from: F */
    public void m160706F(String extraUserName) {
        this.f143748u = extraUserName;
    }

    /* renamed from: G */
    public void m160707G(File homeFolder) {
        this.f143740m = homeFolder;
    }

    /* renamed from: H */
    public void m160708H(File infoRuleFile) {
        this.f143743p = infoRuleFile;
    }

    /* renamed from: I */
    public void m160709I(int[] libBindingNums) {
        this.f143747t = libBindingNums;
    }

    /* renamed from: J */
    public void m160710J(int[] libIds) {
        this.f143746s = libIds;
    }

    /* renamed from: K */
    public void m160711K(boolean onlineReading) {
        this.f143731d = onlineReading;
    }

    /* renamed from: L */
    public void m160712L(int pageNums) {
        this.f143739l = pageNums;
    }

    /* renamed from: M */
    public void m160713M(List<C39600h> pageTypeInfo) {
        this.f143737j = pageTypeInfo;
    }

    /* renamed from: N */
    public void m160714N(String pdfCachePath) {
        this.f143742o = pdfCachePath;
    }

    /* renamed from: O */
    public void m160715O(int startPage) {
        this.f143738k = startPage;
    }

    /* renamed from: P */
    public void m160716P(int uniqueId) {
        this.f143732e = uniqueId;
    }

    /* renamed from: Q */
    public void m160717Q(String username) {
        this.f143744q = username;
    }

    /* renamed from: R */
    public void m160718R(CBook cBook) {
        this.f143729b = cBook;
    }

    /* renamed from: a */
    public void m160719a(File homeFolder) {
        this.f143740m = homeFolder;
        this.f143741n = homeFolder.getAbsolutePath();
        File file = new File(homeFolder, "pdf_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f143742o = file.getAbsolutePath();
    }

    /* renamed from: b */
    public int m160720b() {
        return this.f143745r;
    }

    /* renamed from: c */
    public Book m160721c() {
        return this.f143728a;
    }

    /* renamed from: d */
    public String m160722d() {
        return this.f143741n;
    }

    /* renamed from: e */
    public int m160723e() {
        return this.f143734g;
    }

    /* renamed from: f */
    public int m160724f() {
        return this.f143733f;
    }

    /* renamed from: g */
    public CBookOnline m160725g() {
        return this.f143730c;
    }

    /* renamed from: h */
    public C39597e m160726h() {
        return this.f143735h;
    }

    /* renamed from: i */
    public int m160727i() {
        return this.f143736i;
    }

    /* renamed from: j */
    public String m160728j() {
        return this.f143748u;
    }

    /* renamed from: k */
    public File m160729k() {
        return this.f143740m;
    }

    /* renamed from: l */
    public File m160730l() {
        return this.f143743p;
    }

    /* renamed from: m */
    public int[] m160731m() {
        return this.f143747t;
    }

    /* renamed from: n */
    public int[] m160732n() {
        return this.f143746s;
    }

    /* renamed from: o */
    public int m160733o() {
        return this.f143739l;
    }

    /* renamed from: p */
    public List<C39600h> m160734p() {
        return this.f143737j;
    }

    /* renamed from: q */
    public String m160735q() {
        return this.f143742o;
    }

    /* renamed from: r */
    public String m160736r() {
        return this.f143731d ? this.f143730c.getSsId() : this.f143728a.getSsId();
    }

    /* renamed from: s */
    public int m160737s() {
        return this.f143738k;
    }

    /* renamed from: t */
    public int m160738t() {
        return this.f143732e;
    }

    /* renamed from: u */
    public String m160739u() {
        return this.f143744q;
    }

    /* renamed from: v */
    public CBook m160740v() {
        return this.f143729b;
    }

    /* renamed from: w */
    public boolean m160741w() {
        return this.f143731d;
    }

    /* renamed from: x */
    public void m160742x(int bindingType) {
        this.f143745r = bindingType;
    }

    /* renamed from: y */
    public void m160743y(Book book) {
        this.f143728a = book;
    }

    /* renamed from: z */
    public void m160744z(String homePath) {
        this.f143741n = homePath;
    }
}
