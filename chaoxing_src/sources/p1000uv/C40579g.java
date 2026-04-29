package p1000uv;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40579g extends DefaultHandler {

    /* renamed from: a */
    public String f148031a;

    /* renamed from: b */
    public String f148032b;

    /* renamed from: c */
    public String f148033c;

    /* renamed from: a */
    public String m165121a() {
        return this.f148031a;
    }

    /* renamed from: b */
    public void m165122b(String searchxmlUrl) {
        this.f148031a = searchxmlUrl;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        String str;
        if (localName.equals("Url") && (str = this.f148032b) != null && this.f148033c != null && str.contains("application/atom+xml")) {
            this.f148031a = this.f148033c;
        }
        this.f148032b = null;
        this.f148033c = null;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if (localName.equals("Url")) {
            this.f148032b = attributes.getValue("type");
            this.f148033c = attributes.getValue("template");
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) throws SAXException {
        super.characters(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        super.endDocument();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        super.startDocument();
    }
}
