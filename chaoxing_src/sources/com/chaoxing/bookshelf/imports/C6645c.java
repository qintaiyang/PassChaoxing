package com.chaoxing.bookshelf.imports;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.document.bookCert;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.util.EpubParser;
import com.chaoxing.util.PdgParserEx;
import com.fanzhou.util.C26111q;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import javax.xml.parsers.SAXParserFactory;
import mm.C37784b;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p584ft.C33161u;
import p584ft.C33163w;
import p878q9.C39258a;
import sa.C40036a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.imports.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6645c {

    /* renamed from: a */
    public Context f20620a;

    /* renamed from: c */
    public InterfaceC6834g f20622c;

    /* renamed from: b */
    public String f20621b = "99036245";

    /* renamed from: d */
    public String f20623d = C37784b.m155439e();

    /* renamed from: b */
    public final Bitmap m24100b(byte[] imgData) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int length = imgData.length;
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inPurgeable = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
    }

    /* renamed from: c */
    public final String m24101c(PdgParserEx parser, String bookPath) {
        String cert = parser.getCert(bookPath, "0", this.f20623d);
        if (cert == null || cert.length() <= 0) {
            return null;
        }
        return cert;
    }

    /* renamed from: e */
    public final Book m24103e(File pdzxFile) {
        Book bookM24185b = new C6653k().m24185b(pdzxFile.getAbsolutePath());
        if (bookM24185b != null) {
            bookM24185b.setBookType(5);
            bookM24185b.setBookPath(pdzxFile.getAbsolutePath());
            bookM24185b.setCompleted(1);
            bookM24185b.book_source = 2;
            bookM24185b.setCover(pdzxFile.getParent() + "/Cover.jpg");
        }
        return bookM24185b;
    }

    /* renamed from: f */
    public final String m24104f(String bookPath) throws SAXException, IOException {
        PdgParserEx pdgParserEx = new PdgParserEx();
        bookCert bookcertM24099a = m24099a(pdgParserEx, bookPath);
        if (bookcertM24099a == null) {
            return null;
        }
        String bookKey = bookcertM24099a.getBookKey();
        String absolutePath = new File(C39258a.m159705g(this.f20620a, C39258a.f142641e, new String[0]).getDirectory(), "/pdzx_temp.epub").getAbsolutePath();
        File file = new File(absolutePath);
        if (file.exists()) {
            file.delete();
        }
        pdgParserEx.getOutputFile(bookPath, absolutePath, bookKey);
        return absolutePath;
    }

    /* renamed from: g */
    public void m24105g(int bookRawId) throws SAXException, IOException {
        if (!this.f20622c.isExist(this.f20621b) && m24106h(bookRawId)) {
            File fileM134741v = C33161u.m134741v(C6606a.m24016a(this.f20620a).getDirectory(), this.f20621b, 5);
            if (fileM134741v.exists()) {
                Book bookM24103e = m24103e(fileM134741v);
                try {
                    String strM106704k = C26111q.m106704k(fileM134741v);
                    if (bookM24103e != null) {
                        bookM24103e.md5 = strM106704k;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (!C33161u.m134745z(this.f20620a, this.f20621b).exists()) {
                    m24102d(bookM24103e, fileM134741v);
                }
                if (bookM24103e != null) {
                    this.f20622c.insert(bookM24103e);
                }
            }
        }
    }

    /* renamed from: h */
    public final boolean m24106h(int bookRawId) {
        File file = new File(C6606a.m24016a(this.f20620a).getDirectory(), this.f20621b);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (new File(file, this.f20621b + BookFormat.FORMAT_PDZX).exists()) {
            return true;
        }
        return C26119y.m106953v0(this.f20620a.getResources().openRawResource(bookRawId), file.getAbsolutePath());
    }

    public C6645c(Context context) {
        this.f20620a = context;
        this.f20622c = new C6619i(context);
    }

    /* renamed from: a */
    public final bookCert m24099a(PdgParserEx parser, String bookPath) throws SAXException, IOException {
        bookCert bookcertM134759a;
        String strM24101c = m24101c(parser, bookPath);
        if (strM24101c == null) {
            return null;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33163w c33163w = new C33163w();
            xMLReader.setContentHandler(c33163w);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(strM24101c.getBytes())));
            new bookCert();
            bookcertM134759a = c33163w.m134759a();
        } catch (Exception unused) {
        }
        if (bookcertM134759a == null || C26115u.m106829l(bookcertM134759a.getBookKey())) {
            return null;
        }
        return bookcertM134759a;
    }

    /* renamed from: d */
    public final void m24102d(Book book, File bookFile) throws SAXException, IOException {
        Bitmap bitmapM24100b;
        String strM24104f = m24104f(bookFile.getAbsolutePath());
        if (strM24104f != null) {
            byte[] bArr = EpubParser.getInstance(this.f20620a).getBookInfo(strM24104f, "com/chaoxing/document/Book").coverData;
            if (bArr != null) {
                bitmapM24100b = m24100b(bArr);
            } else {
                bitmapM24100b = null;
            }
            if (bitmapM24100b != null) {
                C40036a.m162737c(C33161u.m134735p(this.f20620a, book), "Cover.jpg", bitmapM24100b);
            }
            File file = new File(strM24104f);
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
