package com.chaoxing.mobile.player.resource.model;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import ht.C33688c;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.resource.model.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20676b extends DefaultHandler implements ContentHandler {

    /* renamed from: q */
    public static final int f75962q = 1;

    /* renamed from: a */
    public String f75963a;

    /* renamed from: b */
    public String f75964b;

    /* renamed from: c */
    public String f75965c;

    /* renamed from: d */
    public String f75966d;

    /* renamed from: e */
    public String f75967e;

    /* renamed from: f */
    public String f75968f;

    /* renamed from: g */
    public String f75969g;

    /* renamed from: h */
    public String f75970h;

    /* renamed from: i */
    public String f75971i;

    /* renamed from: j */
    public String f75972j;

    /* renamed from: k */
    public String f75973k;

    /* renamed from: l */
    public String f75974l;

    /* renamed from: m */
    public String f75975m;

    /* renamed from: n */
    public String f75976n;

    /* renamed from: o */
    public String f75977o = "System.out";

    /* renamed from: p */
    public InterfaceC20677c f75978p;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) throws SAXException {
        if (this.f75976n.equals("id")) {
            this.f75963a = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("title")) {
            this.f75964b = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("owner")) {
            this.f75969g = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("seriesid")) {
            this.f75968f = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("series")) {
            this.f75967e = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("url1")) {
            this.f75971i = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("cateid")) {
            this.f75965c = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("catename")) {
            this.f75966d = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals("coverurl")) {
            this.f75970h = new String(ch2, start, length);
            return;
        }
        if (this.f75976n.equals(C33688c.d.f128924q)) {
            this.f75973k = new String(ch2, start, length);
        } else if (this.f75976n.equals("scorecount")) {
            this.f75974l = new String(ch2, start, length);
        } else if (this.f75976n.equals(C33688c.d.f128922o)) {
            this.f75975m = new String(ch2, start, length);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.f75978p.mo81790a();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if (localName.equals("videoitem")) {
            VideoSeriesItem videoSeriesItem = new VideoSeriesItem();
            videoSeriesItem.setM3u8Url(this.f75972j);
            videoSeriesItem.setSeriesId(this.f75968f);
            videoSeriesItem.setSeries(this.f75967e);
            videoSeriesItem.setSpeaker(this.f75969g);
            videoSeriesItem.setVideoId(this.f75963a);
            videoSeriesItem.setVideoName(this.f75967e);
            videoSeriesItem.setVideoName(this.f75964b);
            videoSeriesItem.setVideoUrl(this.f75971i);
            this.f75978p.mo81791b(videoSeriesItem);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        this.f75976n = localName;
        if (localName.equals("videoitem")) {
            for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                C6335d.m22919d().mo22909i(this.f75977o, attributes.getLocalName(i11) + "=" + attributes.getValue(i11));
            }
        }
    }

    public C20676b(InterfaceC20677c listener) {
        this.f75978p = listener;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
    }
}
