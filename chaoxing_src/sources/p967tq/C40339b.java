package p967tq;

import android.text.TextUtils;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;
import p522dr.C32644a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40339b extends DefaultHandler {

    /* renamed from: a */
    public C32644a f146962a = new C32644a();

    /* renamed from: b */
    public StringBuffer f146963b = new StringBuffer();

    /* renamed from: a */
    public C32644a m163789a() {
        return this.f146962a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f146963b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        if (localName.equals("certexpdate")) {
            this.f146962a.m132669s(this.f146963b.toString());
        } else if (localName.equals("username")) {
            this.f146962a.m132650B(this.f146963b.toString());
        } else if (localName.equals("password")) {
            this.f146962a.m132672v(this.f146963b.toString());
        } else if (localName.equals("useraccount")) {
            this.f146962a.m132676z(this.f146963b.toString());
        } else if (localName.equals("userexpdate")) {
            this.f146962a.m132649A(this.f146963b.toString());
        } else if (localName.equals("bookkey")) {
            this.f146962a.m132666p(this.f146963b.toString());
        } else if (localName.equals("auth")) {
            this.f146962a.m132665o(this.f146963b.toString());
        } else if (localName.equals("reserve")) {
            this.f146962a.m132675y(this.f146963b.toString());
        }
        this.f146963b.setLength(0);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        if (localName.equals("copy")) {
            String value = atts.getValue("cancopy");
            if (value != null && !TextUtils.isEmpty(value)) {
                this.f146962a.m132667q(Integer.valueOf(value).intValue());
            }
            String value2 = atts.getValue("copylimit");
            if (value2 != null) {
                this.f146962a.m132670t(value2);
            }
            String value3 = atts.getValue("copyrange");
            if (value3 != null) {
                this.f146962a.m132671u(value3);
                return;
            }
            return;
        }
        if (localName.equals("print")) {
            String value4 = atts.getValue("canprint");
            if (value4 != null && !TextUtils.isEmpty(value4)) {
                this.f146962a.m132668r(Integer.valueOf(value4).intValue());
            }
            String value5 = atts.getValue("printlimit");
            if (value5 != null) {
                this.f146962a.m132673w(value5);
            }
            String value6 = atts.getValue("printrange");
            if (value6 != null) {
                this.f146962a.m132674x(value6);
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
