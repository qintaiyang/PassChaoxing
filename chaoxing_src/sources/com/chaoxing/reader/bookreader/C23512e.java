package com.chaoxing.reader.bookreader;

import android.app.Activity;
import android.content.Intent;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.InterfaceC6758b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.C6827b;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.document.PdgInfo;
import com.chaoxing.document.ULibInfo;
import com.chaoxing.document.bookCert;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.reader.C23726n;
import com.chaoxing.reader.bookreader.C23518k;
import com.chaoxing.reader.document.BookCertInfo;
import com.chaoxing.reader.document.BookPagesInfo;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.PageTypeInfo;
import com.chaoxing.reader.document.PageWordInfo;
import com.chaoxing.reader.util.C23875a0;
import com.chaoxing.reader.util.C23876b;
import com.chaoxing.reader.util.C23878c;
import com.chaoxing.reader.util.C23895t;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.util.EpubParser;
import com.chaoxing.util.PdgParserEx;
import com.chaoxing.util.pdzParser;
import com.chaoxing.widget.Login;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p584ft.C33150j;
import p584ft.C33156p;
import p584ft.C33157q;
import p584ft.C33158r;
import p584ft.C33159s;
import p584ft.C33161u;
import p584ft.C33163w;
import p584ft.C33164x;
import p622hc.C33621c;
import p994uo.C40550a;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23512e {

    /* renamed from: T */
    public static final String f87379T = "com.chaoxing.reader.bookreader.e";

    /* renamed from: U */
    public static PdgParserEx f87380U;

    /* renamed from: V */
    public static pdzParser f87381V;

    /* renamed from: W */
    public static EpubParser f87382W;

    /* renamed from: X */
    public static MuPDFCore f87383X;

    /* renamed from: A */
    public int f87384A;

    /* renamed from: B */
    public String f87385B;

    /* renamed from: C */
    public HashMap<Integer, PageTypeInfo> f87386C;

    /* renamed from: E */
    public C23518k f87388E;

    /* renamed from: F */
    public Book f87389F;

    /* renamed from: G */
    public bookCert f87390G;

    /* renamed from: H */
    public String f87391H;

    /* renamed from: I */
    public String f87392I;

    /* renamed from: J */
    public int[] f87393J;

    /* renamed from: K */
    public int[] f87394K;

    /* renamed from: L */
    public Handler f87395L;

    /* renamed from: M */
    public C33621c f87396M;

    /* renamed from: N */
    public C6827b f87397N;

    /* renamed from: O */
    public Map<String, Object> f87398O;

    /* renamed from: P */
    public int f87399P;

    /* renamed from: Q */
    public int f87400Q;

    /* renamed from: S */
    public C23511d f87402S;

    /* renamed from: a */
    public Activity f87403a;

    /* renamed from: i */
    public String f87411i;

    /* renamed from: j */
    public String f87412j;

    /* renamed from: k */
    public HashMap<Integer, Integer> f87413k;

    /* renamed from: l */
    public InterfaceC6831d f87414l;

    /* renamed from: m */
    public String f87415m;

    /* renamed from: n */
    public C23876b f87416n;

    /* renamed from: o */
    public File f87417o;

    /* renamed from: p */
    public String f87418p;

    /* renamed from: q */
    public String f87419q;

    /* renamed from: r */
    public String f87420r;

    /* renamed from: s */
    public String f87421s;

    /* renamed from: t */
    public int f87422t;

    /* renamed from: u */
    public PathResponse f87423u;

    /* renamed from: v */
    public PdgInfo f87424v;

    /* renamed from: w */
    public File f87425w;

    /* renamed from: x */
    public int f87426x;

    /* renamed from: y */
    public PageInfo f87427y;

    /* renamed from: z */
    public PageInfo f87428z;

    /* renamed from: b */
    public String f87404b = "";

    /* renamed from: c */
    public String f87405c = "";

    /* renamed from: d */
    public boolean f87406d = false;

    /* renamed from: e */
    public int f87407e = 0;

    /* renamed from: f */
    public int f87408f = 0;

    /* renamed from: g */
    public int f87409g = 0;

    /* renamed from: h */
    public int f87410h = 0;

    /* renamed from: D */
    public int f87387D = 0;

    /* renamed from: R */
    public int f87401R = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.bookreader.e$a */
    public class a extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.bookreader.e$a$a, reason: collision with other inner class name */
        public class RunnableC42171a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42171a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23512e.this.m94741x();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.bookreader.e$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23512e.this.m94741x();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            try {
                File file = new File(C23512e.this.f87417o, "online_cache");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, C23512e.this.f87423u.getSSId());
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                C23512e.this.f87425w = new File(file2, "InfoRule.dat");
                C23512e c23512e = C23512e.this;
                c23512e.f87416n.m97029y1(c23512e.f87425w);
                if (!C23512e.this.f87425w.exists()) {
                    C23512e.this.f87425w.createNewFile();
                } else if (C23512e.this.f87425w.length() > 0) {
                    C23512e.this.f87395L.post(new RunnableC42171a());
                    return;
                }
                new C33150j().m134627d(C23512e.this.m94724g(), String.format("%s%s", C23512e.this.f87423u.getBookUrl().substring(0, C23512e.this.f87423u.getBookUrl().lastIndexOf("/") + 1), "InfoRule.dat"), C23512e.this.f87425w);
                C23512e.this.f87395L.post(new b());
            } catch (IOException | Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.bookreader.e$b */
    public class b implements FilenameFilter {
        public b() {
        }

        /* renamed from: a */
        public boolean m94744a(String filename) {
            if (filename.toLowerCase().endsWith(BookFormat.FORMAT_PDG)) {
                return true;
            }
            return false;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String filename) {
            return m94744a(filename);
        }
    }

    /* renamed from: E */
    public final int m94705E(String userName) throws SAXException, IOException {
        if (userName == null || userName.length() <= 0) {
            return 0;
        }
        String strM96873p = C23875a0.m96873p(userName, this.f87391H);
        if (strM96873p == null) {
            Intent intent = new Intent();
            intent.setClass(this.f87403a, Login.class);
            intent.putExtra(C40550a.f147934l, 1);
            intent.putExtra(C41199a.f149530c, userName);
            intent.putExtra("fromType", this.f87384A);
            intent.putExtra("ssid", Integer.parseInt(this.f87412j));
            this.f87403a.startActivity(intent);
            this.f87403a.finish();
            return 0;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33158r c33158r = new C33158r();
            xMLReader.setContentHandler(c33158r);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(strM96873p.getBytes())));
            new ArrayList();
            ArrayList<ULibInfo> arrayList = c33158r.f127482a;
            int size = arrayList.size();
            this.f87393J = new int[size];
            this.f87394K = new int[size];
            for (int i11 = 0; i11 < size; i11++) {
                ULibInfo uLibInfo = arrayList.get(i11);
                this.f87393J[i11] = uLibInfo.f21425id;
                this.f87394K[i11] = uLibInfo.bindnum;
            }
        } catch (Exception unused) {
        }
        return 1;
    }

    /* renamed from: G */
    public final void m94707G() {
        this.f87409g = 1;
        PathResponse pathResponse = (PathResponse) this.f87403a.getIntent().getExtras().getSerializable("resdata");
        this.f87423u = pathResponse;
        this.f87412j = pathResponse.getSSId();
        this.f87426x = this.f87423u.getStartPage();
        this.f87422t = this.f87423u.getPages();
        this.f87385B = this.f87423u.getBookName();
        this.f87416n.m96966d1(this.f87423u.getBookName());
        if (this.f87423u.getMediaType().equalsIgnoreCase("book/pdfpdg")) {
            this.f87410h = 51;
            m94728k();
        } else {
            this.f87410h = 50;
        }
        this.f87416n.m96900E1(this.f87423u);
        this.f87416n.m96897D1(f87380U);
        this.f87416n.m96906G1(f87381V);
        this.f87416n.m96924M1(C23875a0.m96865h());
    }

    /* renamed from: O */
    public final boolean m94715O(String metaDataXml) throws SAXException, IOException {
        if (metaDataXml != null && metaDataXml.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C33164x c33164x = new C33164x();
                xMLReader.setContentHandler(c33164x);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(metaDataXml.getBytes())));
                this.f87389F = new Book();
                this.f87389F = c33164x.m134760a();
                if (this.f87390G != null) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: l */
    public final void m94729l(Bundle bundle) {
        this.f87409g = 2;
        String string = bundle.getString("title");
        this.f87423u = (PathResponse) bundle.getSerializable("resdata");
        this.f87426x = bundle.getInt("startPage", 1);
        this.f87412j = this.f87423u.getSSId();
        int pages = (this.f87426x + this.f87423u.getPages()) - 1;
        this.f87422t = pages;
        this.f87385B = string;
        this.f87416n.m96978h1(pages);
        this.f87416n.m96918K1(this.f87426x);
        this.f87416n.m96900E1(this.f87423u);
        this.f87416n.m96897D1(f87380U);
        this.f87416n.m96906G1(f87381V);
        this.f87416n.m96924M1(C23875a0.m96865h());
        this.f87416n.m96912I1(this.f87409g);
        this.f87416n.m96972f1(this.f87410h);
        this.f87416n.m97026x1(this.f87417o);
    }

    /* renamed from: n */
    public final String m94731n(String bookPath) {
        String str;
        String cert;
        int[] iArr = {0};
        int[] iArr2 = {0};
        int i11 = this.f87410h;
        if (i11 == 1 || i11 == 5) {
            str = bookPath;
            cert = f87380U.getCert(str, "0", this.f87391H);
        } else if (i11 == 2) {
            cert = f87381V.getCert(bookPath, "", "0", this.f87391H);
            str = bookPath;
            f87381V.StartPdf(str, "", "", iArr, iArr2, "");
        } else {
            str = bookPath;
            cert = null;
        }
        if (cert == null || cert.length() <= 0) {
            return null;
        }
        if (cert.indexOf("ver=") == 0) {
            C33157q c33157q = new C33157q();
            c33157q.m134697b(cert);
            String strM134696a = c33157q.m134696a("un");
            String strM134696a2 = c33157q.m134696a("type");
            if ((strM134696a2 != null ? Integer.parseInt(strM134696a2) : -1) == 3) {
                String strM96872o = C23875a0.m96872o(strM134696a, this.f87391H);
                if (strM96872o == null) {
                    Intent intent = new Intent();
                    intent.setClass(this.f87403a, Login.class);
                    intent.putExtra(C40550a.f147934l, 1);
                    intent.putExtra(C41199a.f149530c, strM134696a);
                    intent.putExtra("fromType", this.f87384A);
                    intent.putExtra("ssid", Integer.parseInt(this.f87412j));
                    this.f87403a.startActivity(intent);
                    this.f87403a.finish();
                    return cert;
                }
                int i12 = this.f87410h;
                if (i12 == 1) {
                    return f87380U.getCert(str, strM96872o, this.f87391H);
                }
                if (i12 == 2) {
                    String cert2 = f87381V.getCert(str, "", strM96872o, this.f87391H);
                    f87381V.StartPdf(str, "", "", iArr, iArr2, "");
                    return cert2;
                }
            }
        }
        return cert;
    }

    /* renamed from: s */
    public final boolean m94736s() {
        int[] pageInfo;
        if (this.f87409g == 0) {
            int i11 = this.f87410h;
            if (i11 == 101 || i11 == 102) {
                if (this.f87422t > 0) {
                    this.f87413k.put(6, Integer.valueOf(this.f87422t));
                }
            } else if (i11 == 50) {
                this.f87413k = this.f87424v.pageInfo;
            } else if (i11 == 51) {
                if (this.f87425w.exists()) {
                    int[] pdgPageInfo = f87381V.getPdgPageInfo(this.f87425w.getAbsolutePath());
                    int length = pdgPageInfo.length;
                    for (int i12 = 1; i12 < length; i12++) {
                        this.f87413k.put(Integer.valueOf(i12), Integer.valueOf(pdgPageInfo[i12]));
                    }
                    this.f87422t = this.f87413k.get(6).intValue();
                }
            } else if (i11 == 1) {
                int[] pageInfo2 = f87380U.getPageInfo();
                if (pageInfo2 != null) {
                    this.f87426x = pageInfo2[0] - 1;
                    int length2 = pageInfo2.length;
                    for (int i13 = 1; i13 < length2; i13++) {
                        this.f87413k.put(Integer.valueOf(i13), Integer.valueOf(pageInfo2[i13]));
                    }
                }
            } else if (i11 == 2 && (pageInfo = f87381V.getPageInfo()) != null) {
                int length3 = pageInfo.length;
                for (int i14 = 1; i14 < length3; i14++) {
                    this.f87413k.put(Integer.valueOf(i14), Integer.valueOf(pageInfo[i14]));
                }
            }
        } else if (this.f87410h == 50) {
            this.f87413k = this.f87423u.pageInfo;
        }
        return true;
    }

    /* renamed from: A */
    public final void m94701A() {
        if (f87380U == null) {
            f87380U = new PdgParserEx();
        }
        if (f87381V == null) {
            f87381V = new pdzParser();
        }
        f87382W = EpubParser.getInstance(this.f87403a);
    }

    /* renamed from: B */
    public boolean m94702B() {
        int i11 = this.f87410h;
        return i11 == 101 || i11 == 102;
    }

    /* renamed from: C */
    public boolean m94703C() {
        return this.f87409g != 0;
    }

    /* renamed from: D */
    public boolean m94704D() {
        int i11 = this.f87410h;
        return i11 == 51 || i11 == 2 || i11 == 100;
    }

    /* renamed from: F */
    public final void m94706F(String bookPath) {
        this.f87411i = bookPath;
        this.f87410h = 100;
        try {
            if (f87383X == null) {
                f87383X = new MuPDFCore(bookPath);
            }
            this.f87422t = f87383X.countPages();
            this.f87416n.m96888A1(f87383X);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public boolean m94708H() throws NoSuchAlgorithmException {
        this.f87416n.m96933P1(this.f87399P, this.f87400Q);
        Intent intent = this.f87403a.getIntent();
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("extra_user_name");
        this.f87404b = stringExtra;
        if (stringExtra != null && stringExtra.length() > 0) {
            this.f87406d = true;
            C33159s.m134698a();
        }
        this.f87407e = intent.getIntExtra("page_type", 0);
        this.f87408f = intent.getIntExtra("page_no", 0);
        C23875a0.m96853A(this.f87406d);
        C23875a0.m96854B(this.f87404b);
        this.f87405c = intent.getStringExtra("extra_cloud_svr");
        if ("android.intent.action.VIEW".equals(action)) {
            this.f87409g = 0;
            String strReplaceAll = Uri.decode(intent.getDataString()).replaceAll("file://", "");
            this.f87411i = strReplaceAll;
            if (strReplaceAll.endsWith(BookFormat.FORMAT_PDF) || strReplaceAll.endsWith(".PDF")) {
                File file = new File(strReplaceAll);
                try {
                    new PdfRenderer(this.f87403a.getContentResolver().openFileDescriptor(Uri.fromFile(file), "r"));
                    String strM134743x = C33161u.m134743x(file);
                    this.f87412j = strM134743x;
                    if (!C6782k.m24737l(strM134743x)) {
                        Book book = new Book();
                        book.setBookType(2);
                        book.setSsid(this.f87412j);
                        book.setTitle(file.getName());
                        book.setBookPath(strReplaceAll);
                        this.f87414l.insertIfNotExist(book);
                        C6827b c6827b = this.f87397N;
                        if (c6827b != null) {
                            this.f87398O = c6827b.m25003i(this.f87412j);
                        }
                    }
                    m94710J(strReplaceAll, null);
                } catch (Exception unused) {
                    return false;
                }
            } else if (strReplaceAll.endsWith(BookFormat.FORMAT_EPUB)) {
                this.f87410h = 101;
                File file2 = new File(strReplaceAll);
                String strM134743x2 = C33161u.m134743x(file2);
                this.f87412j = strM134743x2;
                if (!C6782k.m24737l(strM134743x2)) {
                    Book book2 = new Book();
                    book2.setBookType(1);
                    book2.setSsid(this.f87412j);
                    book2.setTitle(file2.getName());
                    book2.setBookPath(strReplaceAll);
                    this.f87414l.insertIfNotExist(book2);
                    C6827b c6827b2 = this.f87397N;
                    if (c6827b2 != null) {
                        this.f87398O = c6827b2.m25003i(this.f87412j);
                    }
                }
                m94709I(strReplaceAll);
            } else if (strReplaceAll.endsWith(BookFormat.FORMAT_TXT)) {
                this.f87410h = 102;
                File file3 = new File(strReplaceAll);
                String strM134743x3 = C33161u.m134743x(file3);
                this.f87412j = strM134743x3;
                if (!C6782k.m24737l(strM134743x3)) {
                    Book book3 = new Book();
                    book3.setBookType(4);
                    book3.setSsid(this.f87412j);
                    book3.setTitle(file3.getName());
                    book3.setBookPath(strReplaceAll);
                    this.f87414l.insertIfNotExist(book3);
                    C6827b c6827b3 = this.f87397N;
                    if (c6827b3 != null) {
                        this.f87398O = c6827b3.m25003i(this.f87412j);
                    }
                }
                m94709I(strReplaceAll);
            } else if (strReplaceAll.endsWith(BookFormat.FORMAT_PDZX)) {
                this.f87410h = 5;
                Book bookM95877b = new C23726n().m95877b(strReplaceAll);
                if (bookM95877b != null) {
                    this.f87412j = bookM95877b.getSsid();
                }
                if (!C6782k.m24737l(this.f87412j)) {
                    Book book4 = new Book();
                    book4.setBookType(5);
                    book4.setSsid(this.f87412j);
                    book4.setTitle(bookM95877b.getTitle());
                    book4.setBookPath(strReplaceAll);
                    this.f87414l.insertIfNotExist(book4);
                    C6827b c6827b4 = this.f87397N;
                    if (c6827b4 != null) {
                        this.f87398O = c6827b4.m25003i(this.f87412j);
                    }
                }
                if (!m94714N(strReplaceAll)) {
                    return false;
                }
            } else {
                Book bookM95877b2 = new C23726n().m95877b(strReplaceAll);
                if (bookM95877b2 != null) {
                    this.f87412j = bookM95877b2.getSsid();
                }
                if (!C6782k.m24737l(this.f87412j)) {
                    Book book5 = new Book();
                    book5.setBookType(0);
                    book5.setSsid(this.f87412j);
                    book5.setTitle(bookM95877b2.getTitle());
                    book5.setBookPath(strReplaceAll);
                    this.f87414l.insertIfNotExist(book5);
                    C6827b c6827b5 = this.f87397N;
                    if (c6827b5 != null) {
                        this.f87398O = c6827b5.m25003i(this.f87412j);
                    }
                }
                if (!m94712L(strReplaceAll)) {
                    return false;
                }
            }
            m94736s();
        } else {
            Bundle extras = this.f87403a.getIntent().getExtras();
            int i11 = extras.getInt("fromType", 0);
            this.f87409g = 0;
            this.f87384A = i11;
            if (i11 == 2) {
                String string = extras.getString("extInfo");
                this.f87409g = 0;
                String string2 = extras.getString("ssid");
                this.f87412j = string2;
                Book book6 = this.f87414l.get(string2, SqliteBookDao.BOOK_SIMPLE_INFO_MAPPER);
                if (book6 == null) {
                    this.f87412j = null;
                    return false;
                }
                int i12 = book6.bookType;
                if (i12 == 0) {
                    if (!m94712L(string)) {
                        return false;
                    }
                } else if (i12 == 2) {
                    m94710J(string, book6.getTitle());
                } else if (i12 == 3) {
                    this.f87385B = book6.getTitle();
                    this.f87416n.m96966d1(book6.getTitle());
                    m94711K(string);
                } else if (i12 == 1 || i12 == 4) {
                    m94716P(book6, string);
                } else if (i12 == 5) {
                    book6.setBookPath(string);
                    if (!m94738u(book6)) {
                        return false;
                    }
                }
            } else if (i11 == 1) {
                m94707G();
            } else if (i11 == 3) {
                m94729l(extras);
            } else {
                this.f87409g = 0;
                String string3 = extras.getString("ssid");
                this.f87412j = string3;
                Book book7 = this.f87414l.get(string3, SqliteBookDao.BOOK_SIMPLE_INFO_MAPPER);
                if (book7 == null) {
                    this.f87412j = null;
                    return false;
                }
                File fileM134740u = C33161u.m134740u(this.f87417o, book7);
                int i13 = book7.bookType;
                if (i13 == 0) {
                    if (!m94712L(fileM134740u.getAbsolutePath())) {
                        return false;
                    }
                } else if (i13 == 2) {
                    m94710J(fileM134740u.getAbsolutePath(), book7.getTitle());
                } else if (i13 == 3) {
                    String absolutePath = fileM134740u.getAbsolutePath();
                    this.f87385B = book7.getTitle();
                    this.f87416n.m96966d1(book7.getTitle());
                    m94711K(absolutePath);
                } else if (i13 == 1 || i13 == 4) {
                    m94716P(book7, fileM134740u.getAbsolutePath());
                } else if (i13 == 5) {
                    book7.setBookPath(fileM134740u.getAbsolutePath());
                    if (!m94738u(book7)) {
                        return false;
                    }
                }
            }
            m94736s();
        }
        if (this.f87426x < 1) {
            this.f87426x = 1;
        }
        this.f87416n.m96918K1(this.f87426x);
        m94742y();
        this.f87416n.m96978h1(this.f87422t);
        this.f87416n.m96912I1(this.f87409g);
        this.f87416n.m96972f1(this.f87410h);
        this.f87416n.m97026x1(this.f87417o);
        this.f87428z.pageNo = this.f87426x;
        this.f87402S.m94684k(m94702B());
        m94733p();
        return true;
    }

    /* renamed from: I */
    public final void m94709I(String bookPath) throws NoSuchAlgorithmException {
        this.f87416n.m97017u1(bookPath);
        f87382W.setFontSize(this.f87387D);
        f87382W.setZoomRatio(this.f87387D);
        f87382W.setFontTitle(this.f87418p);
        f87382W.setFontTitleEng(this.f87420r);
        f87382W.setFontFilePath(this.f87419q);
        f87382W.setFontFilePathEng(this.f87421s);
        f87382W.setBackgroundColor(0, 0, 255);
        String strM106658d = this.f87412j;
        if (strM106658d == null || "".equals(strM106658d.trim())) {
            strM106658d = C26104j.m106658d(bookPath);
        }
        String str = this.f87417o.getAbsolutePath() + "/" + strM106658d + "/";
        this.f87421s = str;
        if (m94722e(str) == 0) {
            C6335d.m22919d().mo22905d("PDGPARSER", "epub cachePath:" + str);
            f87382W.setCurrentBookRecordPath(str);
        } else {
            C6335d.m22919d().mo22907e(f87379T, "create epub cachePath error, path:" + str);
        }
        C23518k.a aVarM94812a = this.f87388E.m94812a();
        f87382W.setMargin((int) C6514d.m23592a(this.f87403a, aVarM94812a.f87504a), (int) C6514d.m23592a(this.f87403a, aVarM94812a.f87505b), (int) C6514d.m23592a(this.f87403a, aVarM94812a.f87506c), (int) C6514d.m23592a(this.f87403a, aVarM94812a.f87507d));
        f87382W.setOutputWidth(this.f87399P);
        f87382W.setOutputHeight(this.f87400Q);
        this.f87426x = 1;
        this.f87416n.m97014t1(f87382W);
    }

    /* renamed from: J */
    public final void m94710J(String bookPath, String bookTitle) {
        C33156p.m134658I(this.f87403a);
        if (new File(bookPath).exists()) {
            if (bookTitle != null) {
                this.f87385B = bookTitle;
            } else {
                this.f87385B = bookPath.substring(bookPath.lastIndexOf("/") + 1);
            }
            this.f87416n.m96963c1("");
            this.f87416n.m97017u1(bookPath);
            this.f87416n.m96897D1(f87380U);
            this.f87416n.m96906G1(f87381V);
            m94706F(bookPath);
        }
    }

    /* renamed from: K */
    public final void m94711K(String bookPath) {
        C33156p.m134659J(this.f87403a);
        this.f87415m = bookPath;
        m94737t(bookPath);
        String strM94739v = m94739v(bookPath);
        if (strM94739v != null) {
            if (m94705E(strM94739v) != 1) {
                return;
            }
            this.f87416n.m96960b1(1);
            this.f87416n.m97032z1(this.f87393J, this.f87394K);
            String strM94730m = m94730m(strM94739v);
            String strM96874q = C23875a0.m96874q(strM94739v, this.f87391H);
            f87380U.setBindingInfo(strM94730m);
            f87380U.setDid(this.f87391H);
            f87380U.setUserName(strM96874q);
            f87381V.setBindingInfo(strM94730m);
            f87381V.setDid(this.f87391H);
            f87381V.setUserName(strM96874q);
        }
        int i11 = this.f87410h;
        if (i11 == 51) {
            this.f87416n.m97029y1(this.f87425w);
            m94736s();
        } else if (i11 == 50) {
            PdgInfo pdgInfo = this.f87424v;
            int i12 = pdgInfo.startPage;
            this.f87426x = i12;
            this.f87422t = (pdgInfo.endPage - i12) + 1;
        }
        this.f87416n.m97017u1(bookPath);
        this.f87416n.m96897D1(f87380U);
        this.f87416n.m96906G1(f87381V);
    }

    /* renamed from: L */
    public final boolean m94712L(String bookPath) {
        C33156p.m134659J(this.f87403a);
        File file = new File(bookPath);
        if (!file.exists()) {
            C6518a.m23605j(this.f87403a, C25727R.string.file_not_exists).m23623s();
            return false;
        }
        this.f87415m = file.getParent();
        int bookType = f87380U.getBookType(bookPath);
        this.f87410h = bookType;
        if (bookType == 4) {
            return m94713M(bookPath);
        }
        if (!m94723f(bookPath)) {
            C6518a.m23605j(this.f87403a, C25727R.string.open_book_error).m23623s();
            return false;
        }
        m94734q();
        Book book = this.f87389F;
        if (book == null || book.getPageNum() <= 0) {
            return true;
        }
        this.f87422t = this.f87389F.getPageNum();
        String str = this.f87389F.title;
        this.f87385B = str;
        this.f87416n.m96966d1(str);
        this.f87416n.m97017u1(bookPath);
        this.f87416n.m96897D1(f87380U);
        this.f87416n.m96906G1(f87381V);
        this.f87416n.m96963c1(this.f87390G.getBookKey());
        return true;
    }

    /* renamed from: M */
    public final boolean m94713M(String bookPath) {
        String strM97035c;
        BookCertInfo certEx = f87380U.getCertEx(bookPath, "1", "5110309462", "1", "1", "com/chaoxing/reader/document/BookCertInfo");
        C23878c c23878c = new C23878c();
        if (!c23878c.m97037e(certEx)) {
            return false;
        }
        if (c23878c.m97036d(certEx) != 0 || (strM97035c = c23878c.m97035c()) == null) {
            return true;
        }
        m94735r(bookPath);
        String str = this.f87392I + "/" + new File(bookPath).getName() + BookFormat.FORMAT_PDF;
        f87380U.getOutputFileEx(bookPath, str, strM97035c);
        m94710J(str, null);
        return true;
    }

    /* renamed from: P */
    public final void m94716P(Book book, String bookPath) throws NoSuchAlgorithmException {
        String str = this.f87412j;
        if (str != null) {
            this.f87398O = this.f87397N.m25003i(str);
        }
        this.f87409g = 0;
        this.f87410h = 101;
        int i11 = book.bookType;
        if (i11 == 4) {
            C33156p.m134660K(this.f87403a);
            this.f87410h = 102;
        } else if (i11 == 1) {
            C33156p.m134657H(this.f87403a);
            this.f87410h = 101;
        }
        this.f87385B = book.getTitle();
        this.f87416n.m96966d1(book.getTitle());
        int iM94732o = m94732o("fontSize");
        if (iM94732o > 0) {
            this.f87387D = iM94732o;
        }
        m94709I(bookPath);
    }

    /* renamed from: Q */
    public PageInfo m94717Q() {
        if (this.f87412j == null) {
            return null;
        }
        PageInfo pageInfo = this.f87428z;
        if (pageInfo.mBookPageInfo == null && (pageInfo = this.f87427y) == null) {
            pageInfo = null;
        }
        C23508a c23508a = pageInfo != null ? pageInfo.mBookPageInfo : null;
        if (c23508a != null) {
            if (m94702B()) {
                this.f87387D = f87382W.getFontSize();
                this.f87419q = f87382W.getFontFilePath();
                PageWordInfo pageWordInfo = c23508a.f87321b.pageWordsInfo;
                this.f87397N.m25012r(this.f87412j, 6, c23508a.f87324e.pageNo, this.f87387D, this.f87419q, pageWordInfo != null ? pageWordInfo.getFirstWordRecord() : "");
                return pageInfo;
            }
            C6827b c6827b = this.f87397N;
            String str = this.f87412j;
            PageInfo pageInfo2 = this.f87428z;
            c6827b.m25012r(str, pageInfo2.pageType, pageInfo2.pageNo, 0, "", "");
        }
        return pageInfo;
    }

    /* renamed from: R */
    public void m94718R(File homeFolder) {
        this.f87417o = homeFolder;
        File file = new File(homeFolder, "pdf_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f87419q = homeFolder.getAbsolutePath() + "/resources/fonts/fzxh_GBK.ttf";
        this.f87421s = homeFolder.getAbsolutePath() + "/resources/fonts/fzxh_GBK.ttf";
        String absolutePath = file.getAbsolutePath();
        this.f87392I = absolutePath;
        this.f87416n.m96903F1(absolutePath);
        this.f87416n.m97020v1(this.f87419q);
    }

    /* renamed from: S */
    public void m94719S() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f87403a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.f87399P = displayMetrics.widthPixels;
        this.f87400Q = displayMetrics.heightPixels;
    }

    /* renamed from: c */
    public boolean m94720c(String title, PageInfo pi2) {
        return this.f87397N.m25009o(this.f87412j, title, pi2.pageType, pi2.pageNo, null, 0, null, null) >= 0;
    }

    /* renamed from: e */
    public final int m94722e(String filePath) {
        if (filePath == "") {
            return -1;
        }
        File file = new File(filePath);
        return ((file.exists() && file.isDirectory()) || file.mkdir()) ? 0 : -3;
    }

    /* renamed from: g */
    public InterfaceC6758b m94724g() {
        while (!this.f87396M.isReady()) {
        }
        return this.f87396M;
    }

    /* renamed from: i */
    public boolean m94726i(PageInfo pi2) {
        return this.f87397N.m24997c(this.f87412j, pi2.pageType, pi2.pageNo);
    }

    /* renamed from: j */
    public final void m94727j() {
        int i11 = this.f87410h;
        if ((i11 == 51 || i11 == 2 || i11 == 100) && this.f87392I != null) {
            for (File file : new File(this.f87392I).listFiles()) {
                file.delete();
            }
        }
    }

    /* renamed from: k */
    public final void m94728k() {
        new a().start();
    }

    /* renamed from: m */
    public final String m94730m(String userName) {
        return C23875a0.m96863f(userName, this.f87391H);
    }

    /* renamed from: o */
    public final int m94732o(String key) {
        return this.f87403a.getSharedPreferences("ss_Config", 0).getInt(key, 0);
    }

    /* renamed from: p */
    public void m94733p() {
        int iIntValue;
        BookPagesInfo bookPagesInfo;
        int i11;
        int i12;
        int i13 = this.f87407e;
        if (i13 > 0 && (i12 = this.f87408f) > 0) {
            this.f87428z = new PageInfo(i13, i12);
            return;
        }
        if (this.f87412j == null) {
            C6335d.m22919d().mo22905d("goto-Page", "default-bookmark: ssid or book mark is null");
            return;
        }
        Map<String, Object> mapM25003i = this.f87398O;
        if (!m94702B()) {
            mapM25003i = this.f87397N.m25003i(this.f87412j);
        }
        if (mapM25003i.size() > 0) {
            int iIntValue2 = ((Integer) mapM25003i.get("pageNo")).intValue();
            iIntValue = ((Integer) mapM25003i.get("pageType")).intValue();
            int i14 = this.f87410h;
            if (i14 != 101 && i14 != 102 && iIntValue == 6 && (iIntValue2 < (i11 = this.f87426x) || iIntValue2 > this.f87422t)) {
                iIntValue2 = i11;
            }
            this.f87428z = new PageInfo(iIntValue, iIntValue2);
        } else {
            iIntValue = 6;
        }
        m94702B();
        if (iIntValue > 0) {
        }
        if (m94702B()) {
            String str = (String) mapM25003i.get("readRecord");
            if (str == null || str.equals("")) {
                bookPagesInfo = null;
            } else {
                bookPagesInfo = new BookPagesInfo();
                bookPagesInfo.setRecord(str);
            }
            PageInfo pageInfo = new PageInfo(6, 1);
            this.f87428z = pageInfo;
            pageInfo.bookPagesInfo = bookPagesInfo;
        }
    }

    /* renamed from: q */
    public final boolean m94734q() {
        String metaData;
        int i11 = this.f87410h;
        if (i11 == 1) {
            metaData = f87380U.getMetaData();
        } else {
            if (i11 != 2) {
                return false;
            }
            metaData = f87381V.getMetaData();
        }
        return m94715O(metaData);
    }

    /* renamed from: r */
    public final boolean m94735r(String bookPath) {
        String metaDataEx = f87380U.getMetaDataEx(bookPath);
        if (metaDataEx == null || metaDataEx.length() < 4) {
            return false;
        }
        return m94715O(metaDataEx);
    }

    /* renamed from: t */
    public final void m94737t(String pdgPath) {
        File[] fileArrListFiles = new File(pdgPath).listFiles(new b());
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (int i11 = 0; i11 <= 9; i11++) {
            sparseIntArray.put(i11, 0);
            sparseIntArray2.put(i11, 0);
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            int iM97236a = C23895t.m97236a(name);
            this.f87410h = iM97236a;
            if (iM97236a == 51) {
                break;
            }
            int iM97239d = C23895t.m97239d(name);
            int iM97238c = C23895t.m97238c(name);
            if (iM97239d > 0 && iM97239d <= 9) {
                this.f87424v.pageInfo.put(Integer.valueOf(iM97239d), Integer.valueOf(this.f87424v.pageInfo.get(Integer.valueOf(iM97239d)).intValue() + 1));
                int i12 = sparseIntArray.get(iM97239d);
                if (i12 > iM97238c || i12 == 0) {
                    sparseIntArray.put(iM97239d, iM97238c);
                }
                if (sparseIntArray2.get(iM97239d) < iM97238c) {
                    sparseIntArray2.put(iM97239d, iM97238c);
                }
            }
        }
        int i13 = this.f87410h;
        if (i13 != 50) {
            if (i13 == 51) {
                this.f87425w = new File(pdgPath, "InfoRule.dat");
            }
        } else {
            this.f87424v.startPage = sparseIntArray.get(6);
            this.f87424v.endPage = sparseIntArray2.get(6);
        }
    }

    /* renamed from: v */
    public final String m94739v(String bookPath) {
        int i11 = this.f87410h;
        return f87380U.getBindingInfo(bookPath + "/" + (i11 == 50 ? C23895t.m97237b(6, this.f87424v.startPage, 0) : i11 == 51 ? f87381V.getPdgFileName(this.f87425w.getAbsolutePath(), 6, 1) : null));
    }

    /* renamed from: w */
    public boolean m94740w(PageInfo pi2) {
        String str = this.f87412j;
        if (str == null || pi2 == null) {
            return false;
        }
        return this.f87397N.m25000f(str, pi2.pageType, pi2.pageNo);
    }

    /* renamed from: x */
    public void m94741x() {
        File file;
        if (this.f87409g == 1 && this.f87410h == 51 && (file = this.f87425w) != null && file.exists()) {
            int[] pdgPageInfo = f87381V.getPdgPageInfo(this.f87425w.getAbsolutePath());
            if (pdgPageInfo == null) {
                C6518a.m23605j(this.f87403a, C25727R.string.open_book_error).m23623s();
                this.f87403a.finish();
                return;
            }
            int length = pdgPageInfo.length;
            for (int i11 = 1; i11 < length; i11++) {
                Integer num = this.f87423u.pageInfo.get(Integer.valueOf(i11));
                int i12 = pdgPageInfo[i11];
                if (num == null && i12 > 0) {
                    i12 = 0;
                }
                this.f87413k.put(Integer.valueOf(i11), Integer.valueOf(i12));
            }
            this.f87422t = this.f87413k.get(6).intValue();
        }
    }

    /* renamed from: y */
    public final void m94742y() {
        if (this.f87422t > 0) {
            this.f87413k.put(6, Integer.valueOf(this.f87422t));
        }
        int i11 = 1;
        while (i11 <= 9) {
            Integer num = this.f87413k.get(Integer.valueOf(i11));
            int iIntValue = num != null ? num.intValue() : 0;
            int i12 = i11 == 6 ? this.f87426x : 1;
            PageTypeInfo pageTypeInfo = new PageTypeInfo();
            pageTypeInfo.mPageType = i11;
            pageTypeInfo.mStartPage = i12;
            pageTypeInfo.mTotalPage = iIntValue;
            this.f87386C.put(Integer.valueOf(i11), pageTypeInfo);
            i11++;
        }
    }

    public C23512e(Activity mActivity) {
        this.f87403a = mActivity;
        m94743z();
    }

    /* renamed from: N */
    public final boolean m94714N(String bookPath) throws NoSuchAlgorithmException {
        if (!m94723f(bookPath)) {
            C6518a.m23605j(this.f87403a, C25727R.string.open_book_error).m23623s();
            return false;
        }
        String bookKey = this.f87390G.getBookKey();
        String string = this.f87417o.toString();
        String str = string + "/pdzx_temp";
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(string + "/pdzx_temp.epub");
        if (file2.exists()) {
            file2.delete();
        }
        f87380U.getOutputFile(bookPath, str, bookKey);
        C6335d.m22919d().mo22905d(f87379T, "epubPath:" + str);
        this.f87410h = 101;
        m94709I(str);
        return true;
    }

    /* renamed from: d */
    public void m94721d() {
        m94719S();
    }

    /* renamed from: f */
    public final boolean m94723f(String bookPath) throws SAXException, IOException {
        bookCert bookcertM134759a;
        String strM94731n = m94731n(bookPath);
        if (strM94731n == null) {
            return false;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33163w c33163w = new C33163w();
            xMLReader.setContentHandler(c33163w);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(strM94731n.getBytes())));
            this.f87390G = new bookCert();
            bookcertM134759a = c33163w.m134759a();
            this.f87390G = bookcertM134759a;
        } catch (Exception unused) {
        }
        if (bookcertM134759a == null || C6782k.m24737l(bookcertM134759a.getBookKey())) {
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public void m94725h() {
        if (m94702B()) {
            f87382W.closeBook();
        } else {
            pdzParser pdzparser = f87381V;
            if (pdzparser != null) {
                pdzparser.EndPdf();
            }
        }
        m94727j();
        File file = new File(this.f87417o, "pdzx_temp");
        if (file.exists()) {
            file.delete();
        }
        MuPDFCore muPDFCore = f87383X;
        if (muPDFCore != null) {
            muPDFCore.onDestroy();
            f87383X = null;
        }
    }

    /* renamed from: u */
    public final boolean m94738u(Book book) throws NoSuchAlgorithmException {
        String bookPath = book.getBookPath();
        this.f87410h = f87380U.getBookType(bookPath);
        if (!m94723f(bookPath)) {
            C6518a.m23605j(this.f87403a, C25727R.string.open_book_error).m23623s();
            return false;
        }
        String bookKey = this.f87390G.getBookKey();
        String str = this.f87417o.toString() + "/pdzx_temp";
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        f87380U.getOutputFile(bookPath, str, bookKey);
        book.setBookPath(str);
        m94716P(book, str);
        return true;
    }

    /* renamed from: z */
    public final void m94743z() {
        m94719S();
        this.f87388E = new C23518k(this.f87403a);
        this.f87402S = new C23511d(this.f87403a);
        this.f87428z = new PageInfo(6, 1);
        m94701A();
        this.f87395L = new Handler();
        this.f87397N = new C6827b(this.f87403a);
        this.f87413k = new HashMap<>();
        this.f87386C = new HashMap<>();
        this.f87407e = 0;
        this.f87408f = 0;
        this.f87418p = "默认细黑体";
        this.f87420r = "新罗马字体";
        int iM94675b = this.f87402S.m94675b("fontSize", 0);
        this.f87387D = iM94675b;
        if (iM94675b <= 10 && iM94675b >= -1) {
            return;
        }
        this.f87402S.m94689p(2);
        this.f87416n.m96936Q1();
    }
}
