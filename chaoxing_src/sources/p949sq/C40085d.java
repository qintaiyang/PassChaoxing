package p949sq;

import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.reader.pdz.document.BookMeta;
import com.chaoxing.util.PdgParserEx;
import com.chaoxing.util.pdzParser;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p967tq.C40341d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sq.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40085d {

    /* renamed from: d */
    public static volatile C40085d f146088d;

    /* renamed from: a */
    public pdzParser f146089a;

    /* renamed from: b */
    public PdgParserEx f146090b;

    /* renamed from: c */
    public MuPDFCore f146091c;

    /* renamed from: b */
    public synchronized MuPDFCore m162950b(String path) {
        if (this.f146091c == null) {
            try {
                this.f146091c = new MuPDFCore(path);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return this.f146091c;
    }

    /* renamed from: c */
    public synchronized pdzParser m162951c() {
        try {
            if (this.f146089a == null) {
                this.f146089a = new pdzParser();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f146089a;
    }

    /* renamed from: d */
    public synchronized PdgParserEx m162952d() {
        try {
            if (this.f146090b == null) {
                this.f146090b = new PdgParserEx();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f146090b;
    }

    /* renamed from: a */
    public static C40085d m162949a() {
        if (f146088d == null) {
            synchronized (C40085d.class) {
                try {
                    if (f146088d == null) {
                        f146088d = new C40085d();
                    }
                } finally {
                }
            }
        }
        return f146088d;
    }

    /* renamed from: f */
    public void m162954f() {
        pdzParser pdzparser = this.f146089a;
        if (pdzparser != null) {
            pdzparser.EndPdf();
            this.f146089a = null;
        }
        PdgParserEx pdgParserEx = this.f146090b;
        if (pdgParserEx != null) {
            pdgParserEx.Clear();
            this.f146090b = null;
        }
        MuPDFCore muPDFCore = this.f146091c;
        if (muPDFCore != null) {
            muPDFCore.onDestroy();
            this.f146091c = null;
        }
        f146088d = null;
    }

    /* renamed from: e */
    public BookMeta m162953e(String bookPath) throws SAXException, IOException {
        String metaDataEx = m162949a().m162952d().getMetaDataEx(bookPath);
        if (metaDataEx != null && metaDataEx.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C40341d c40341d = new C40341d();
                xMLReader.setContentHandler(c40341d);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(metaDataEx.getBytes())));
                return c40341d.m163796a();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }
}
