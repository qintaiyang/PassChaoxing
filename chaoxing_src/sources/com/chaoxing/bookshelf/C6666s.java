package com.chaoxing.bookshelf;

import com.chaoxing.document.Book;
import com.umeng.analytics.pro.C30836f;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6666s extends DefaultHandler {

    /* renamed from: a */
    public Book f20715a = new Book();

    /* renamed from: b */
    public StringBuffer f20716b = new StringBuffer();

    /* renamed from: a */
    public Book m24309a() {
        return this.f20715a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f20716b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        if (localName.equals("ssid")) {
            this.f20715a.setSsid(this.f20716b.toString().replace("\n", ""));
        } else if (localName.equals("title")) {
            this.f20715a.setTitle(this.f20716b.toString());
        } else if (localName.equals("creator")) {
            this.f20715a.setAuthor(this.f20716b.toString());
        } else if (localName.equals("publisher")) {
            this.f20715a.setPublisher(this.f20716b.toString());
        } else if (localName.equals("date")) {
            this.f20715a.setPublishdate(this.f20716b.toString());
        } else if (localName.equals(C30836f.f118393t)) {
            this.f20715a.setPageNum(Integer.valueOf(this.f20716b.toString().replace("\n", "")).intValue());
        }
        this.f20716b.setLength(0);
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
