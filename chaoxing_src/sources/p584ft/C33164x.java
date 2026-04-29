package p584ft;

import com.chaoxing.document.Book;
import com.umeng.analytics.pro.C30836f;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33164x extends DefaultHandler {

    /* renamed from: a */
    public Book f127505a = new Book();

    /* renamed from: b */
    public StringBuffer f127506b = new StringBuffer();

    /* renamed from: a */
    public Book m134760a() {
        return this.f127505a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f127506b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        String strReplace = this.f127506b.toString().replace("\n", "");
        if (localName.equals("ssid")) {
            this.f127505a.setSsid(strReplace);
        } else if (localName.equals("title")) {
            this.f127505a.setTitle(strReplace);
        } else if (localName.equals("creator")) {
            this.f127505a.setAuthor(strReplace);
        } else if (localName.equals("publisher")) {
            this.f127505a.setPublisher(strReplace);
        } else if (localName.equals("date")) {
            this.f127505a.setPublishdate(strReplace);
        } else if (localName.equals(C30836f.f118393t) && !strReplace.equals("")) {
            this.f127505a.setPageNum(Integer.valueOf(strReplace).intValue());
        }
        this.f127506b.setLength(0);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void error(SAXParseException e11) {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException e11) {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
    }
}
