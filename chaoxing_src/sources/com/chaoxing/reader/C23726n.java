package com.chaoxing.reader;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.document.Book;
import com.chaoxing.util.PdgParserEx;
import com.chaoxing.util.pdzParser;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p584ft.C33164x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23726n {

    /* renamed from: a */
    public PdgParserEx f88458a = new PdgParserEx();

    /* renamed from: b */
    public pdzParser f88459b = new pdzParser();

    /* renamed from: c */
    public int f88460c;

    /* renamed from: a */
    public Book m95876a() throws SAXException, IOException {
        Book bookM134760a;
        String metaData = this.f88460c == 1 ? this.f88458a.getMetaData() : this.f88459b.getMetaData();
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33164x c33164x = new C33164x();
            xMLReader.setContentHandler(c33164x);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(metaData.getBytes())));
            new Book();
            bookM134760a = c33164x.m134760a();
        } catch (Exception unused) {
        }
        if (bookM134760a != null) {
            return bookM134760a;
        }
        return null;
    }

    /* renamed from: b */
    public Book m95877b(String bookPath) {
        String metaDataEx = this.f88458a.getMetaDataEx(bookPath);
        if (metaDataEx != null && metaDataEx.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C33164x c33164x = new C33164x();
                xMLReader.setContentHandler(c33164x);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(metaDataEx.getBytes())));
                new Book();
                Book bookM134760a = c33164x.m134760a();
                if (bookM134760a != null) {
                    return bookM134760a;
                }
                return null;
            } catch (Exception e11) {
                C6335d.m22919d().mo22902a("Sys.out", "解析出错", e11);
            }
        }
        return null;
    }

    /* renamed from: c */
    public PdgParserEx m95878c() {
        return this.f88458a;
    }

    /* renamed from: d */
    public pdzParser m95879d() {
        return this.f88459b;
    }

    /* renamed from: e */
    public void m95880e(String did) {
    }
}
