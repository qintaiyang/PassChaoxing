package p967tq;

import com.chaoxing.reader.pdz.document.BookMeta;
import com.umeng.analytics.pro.C30836f;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tq.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40341d extends DefaultHandler {

    /* renamed from: a */
    public BookMeta f146966a = new BookMeta();

    /* renamed from: b */
    public StringBuffer f146967b = new StringBuffer();

    /* renamed from: a */
    public BookMeta m163796a() {
        return this.f146966a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f146967b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        String strReplace = this.f146967b.toString().replace("\n", "");
        if (localName.equals("ssid")) {
            this.f146966a.setSsid(strReplace);
        } else if (localName.equals("title")) {
            this.f146966a.setTitle(strReplace);
        } else if (localName.equals("creator")) {
            this.f146966a.setAuthor(strReplace);
        } else if (localName.equals("publisher")) {
            this.f146966a.setPublisher(strReplace);
        } else if (localName.equals("date")) {
            this.f146966a.setPublishdate(strReplace);
        } else if (localName.equals(C30836f.f118393t) && !strReplace.equals("")) {
            this.f146966a.setPageNum(Integer.valueOf(strReplace).intValue());
        }
        this.f146967b.setLength(0);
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
