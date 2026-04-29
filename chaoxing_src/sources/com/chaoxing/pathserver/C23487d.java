package com.chaoxing.pathserver;

import com.chaoxing.router.reader.bean.BookFormat;
import com.umeng.analytics.pro.C30836f;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;
import p501d1.C32362k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pathserver.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23487d extends DefaultHandler {

    /* renamed from: a */
    public boolean f86968a = false;

    /* renamed from: b */
    public PathResponse f86969b = new PathResponse();

    /* renamed from: c */
    public StringBuffer f86970c = new StringBuffer();

    /* renamed from: a */
    public final void m94269a(String type, String pages) throws NumberFormatException {
        if (type == null || type.length() == 0) {
            return;
        }
        int i11 = Integer.parseInt(pages);
        int size = this.f86969b.pageType.size();
        if (type.equalsIgnoreCase("cover")) {
            this.f86969b.pageType.put(Integer.valueOf(size), 1);
            this.f86969b.pageInfo.put(1, Integer.valueOf(i11));
        }
        if (type.equalsIgnoreCase("title-page")) {
            this.f86969b.pageType.put(Integer.valueOf(size), 2);
            this.f86969b.pageInfo.put(2, Integer.valueOf(i11));
        }
        if (type.equalsIgnoreCase("copyright-page")) {
            this.f86969b.pageType.put(Integer.valueOf(size), 3);
            this.f86969b.pageInfo.put(3, Integer.valueOf(i11));
        }
        if (type.equalsIgnoreCase("preface")) {
            this.f86969b.pageType.put(Integer.valueOf(size), 4);
            this.f86969b.pageInfo.put(4, Integer.valueOf(i11));
        }
        if (type.equalsIgnoreCase("toc")) {
            this.f86969b.pageType.put(Integer.valueOf(size), 5);
            this.f86969b.pageInfo.put(5, Integer.valueOf(i11));
        }
        if (type.equalsIgnoreCase("text")) {
            this.f86969b.pageType.put(Integer.valueOf(size), 6);
            this.f86969b.pageInfo.put(6, Integer.valueOf(i11));
        }
        type.equalsIgnoreCase("att");
        type.equalsIgnoreCase("bac");
    }

    /* renamed from: b */
    public PathResponse m94270b() {
        return this.f86969b;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f86970c.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        if (localName.equals(C32362k.f125012a)) {
            this.f86969b.setErrorCode(Integer.valueOf(this.f86970c.toString().replace("\n", "")).intValue());
        } else if (localName.equals("Message")) {
            this.f86969b.setErrorMsg(this.f86970c.toString());
        } else if (localName.equals("Title")) {
            this.f86969b.setBookName(this.f86970c.toString());
        } else if (localName.equals("Creator")) {
            this.f86969b.setAuthor(this.f86970c.toString());
        } else if (localName.equals("SSID")) {
            this.f86969b.setSSId(this.f86970c.toString());
        } else if (localName.equals("Publisher")) {
            this.f86969b.setPublisher(this.f86970c.toString());
        } else if (localName.equals("Date")) {
            this.f86969b.setPublishDate(this.f86970c.toString());
        } else if (localName.equals("Pages")) {
            this.f86969b.setPages(Integer.valueOf(this.f86970c.toString().replace("\n", "")).intValue());
        } else if (localName.equals("MediaType")) {
            this.f86969b.setMediaType(this.f86970c.toString());
        } else if (localName.equals("Auth")) {
            this.f86969b.setBookAuth(this.f86970c.toString());
        }
        this.f86970c.setLength(0);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException, NumberFormatException {
        String strSubstring;
        int i11;
        int i12 = 1;
        if (localName.equals("Error")) {
            this.f86968a = true;
            return;
        }
        if (localName.equals("Url")) {
            this.f86969b.setBookUrl(atts.getValue("herf"));
            return;
        }
        if (localName.equals("ZipUrl")) {
            this.f86969b.setPdzUrl(atts.getValue("href"));
            return;
        }
        if (localName.equals("Reference")) {
            String value = atts.getValue("Type");
            if (value.compareToIgnoreCase("text") == 0) {
                String value2 = atts.getValue("href");
                if (value2 != null && value2.length() > 0 && value2.startsWith("0") && value2.endsWith(BookFormat.FORMAT_PDG) && (strSubstring = value2.substring(0, value2.length() - 4)) != null && strSubstring.length() > 0 && (i11 = Integer.parseInt(strSubstring)) > 0) {
                    i12 = i11;
                }
                this.f86969b.setStartPage(i12);
            }
            m94269a(value, atts.getValue(C30836f.f118393t));
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void error(SAXParseException e11) {
        e11.getMessage();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException e11) {
        e11.getMessage();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
    }
}
