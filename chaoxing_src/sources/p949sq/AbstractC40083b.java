package p949sq;

import android.text.TextUtils;
import com.chaoxing.reader.pdz.document.BookMeta;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p522dr.C32644a;
import p929rq.C39599g;
import p967tq.C40339b;
import p967tq.C40341d;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC40083b {

    /* renamed from: a */
    public C39599g f146081a;

    /* renamed from: a */
    public boolean mo162935a() {
        return false;
    }

    /* renamed from: c */
    public boolean mo162937c() {
        return false;
    }

    /* renamed from: d */
    public boolean mo162938d() {
        return false;
    }

    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        return null;
    }

    /* renamed from: g */
    public BookMeta m162941g(String bookMetaXml) throws SAXException, IOException {
        if (bookMetaXml != null && bookMetaXml.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C40341d c40341d = new C40341d();
                xMLReader.setContentHandler(c40341d);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(bookMetaXml.getBytes())));
                return c40341d.m163796a();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: h */
    public abstract C40086e mo162942h();

    /* renamed from: b */
    public boolean m162936b() {
        if (TextUtils.isEmpty(this.f146081a.m160721c().getBookPath())) {
            return false;
        }
        return new File(this.f146081a.m160721c().getBookPath()).exists();
    }

    public AbstractC40083b(C39599g bookStorage) {
        this.f146081a = bookStorage;
    }

    /* renamed from: f */
    public C32644a m162940f(String bookCertXml) throws SAXException, IOException {
        C32644a c32644aM163789a;
        if (TextUtils.isEmpty(bookCertXml)) {
            return null;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C40339b c40339b = new C40339b();
            xMLReader.setContentHandler(c40339b);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(bookCertXml.getBytes())));
            c32644aM163789a = c40339b.m163789a();
        } catch (Exception e11) {
            e11.printStackTrace();
            c32644aM163789a = null;
        }
        if (c32644aM163789a == null || TextUtils.isEmpty(c32644aM163789a.m132652b())) {
            return null;
        }
        return c32644aM163789a;
    }
}
