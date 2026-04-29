package p584ft;

import com.chaoxing.core.util.C6782k;
import com.chaoxing.document.bookCert;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33163w extends DefaultHandler {

    /* renamed from: a */
    public bookCert f127503a = new bookCert();

    /* renamed from: b */
    public StringBuffer f127504b = new StringBuffer();

    /* renamed from: a */
    public bookCert m134759a() {
        return this.f127503a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f127504b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        if (localName.equals("certexpdate")) {
            this.f127503a.setCertExpdate(this.f127504b.toString());
        } else if (localName.equals("username")) {
            this.f127503a.setUserName(this.f127504b.toString());
        } else if (localName.equals("password")) {
            this.f127503a.setPassword(this.f127504b.toString());
        } else if (localName.equals("useraccount")) {
            this.f127503a.setUserAccount(this.f127504b.toString());
        } else if (localName.equals("userexpdate")) {
            this.f127503a.setUserExpdate(this.f127504b.toString());
        } else if (localName.equals("bookkey")) {
            this.f127503a.setBookKey(this.f127504b.toString());
        } else if (localName.equals("auth")) {
            this.f127503a.setAuth(this.f127504b.toString());
        } else if (localName.equals("reserve")) {
            this.f127503a.setReserve(this.f127504b.toString());
        }
        this.f127504b.setLength(0);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        if (localName.equals("copy")) {
            String value = atts.getValue("cancopy");
            if (value != null && !C6782k.m24737l(value)) {
                this.f127503a.setCanCopy(Integer.valueOf(value).intValue());
            }
            String value2 = atts.getValue("copylimit");
            if (value2 != null) {
                this.f127503a.setCopyLimit(value2);
            }
            String value3 = atts.getValue("copyrange");
            if (value3 != null) {
                this.f127503a.setCopyRange(value3);
                return;
            }
            return;
        }
        if (localName.equals("print")) {
            String value4 = atts.getValue("canprint");
            if (value4 != null && !C6782k.m24737l(value4)) {
                this.f127503a.setCanPrint(Integer.valueOf(value4).intValue());
            }
            String value5 = atts.getValue("printlimit");
            if (value5 != null) {
                this.f127503a.setPrintLimit(value5);
            }
            String value6 = atts.getValue("printrange");
            if (value6 != null) {
                this.f127503a.setPrintRange(value6);
            }
        }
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
}
