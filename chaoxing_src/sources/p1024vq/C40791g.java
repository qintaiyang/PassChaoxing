package p1024vq;

import android.text.TextUtils;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.reader.document.BookCertInfo;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.reader.pdz.document.BookMeta;
import com.chaoxing.router.reader.bean.BookFormat;
import gr.C33381a;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p929rq.C39599g;
import p929rq.C39600h;
import p949sq.AbstractC40083b;
import p949sq.C40085d;
import p949sq.C40086e;
import p967tq.C40340c;
import p967tq.C40341d;
import p996uq.C40557e;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40791g extends AbstractC40083b {
    @Override // p949sq.AbstractC40083b
    /* renamed from: a */
    public boolean mo162935a() {
        String strM163792c;
        Book bookM160721c = this.f146081a.m160721c();
        BookCertInfo certEx = C40085d.m162949a().m162952d().getCertEx(bookM160721c.getBookPath(), "1", "5110309462", "1", "1", "com/chaoxing/reader/document/BookCertInfo");
        C40340c c40340c = new C40340c();
        if (!c40340c.m163794e(certEx) || c40340c.m163793d(certEx) != 0 || (strM163792c = c40340c.m163792c()) == null) {
            return false;
        }
        C40085d.m162949a().m162952d().getOutputFileEx(bookM160721c.getBookPath(), this.f146081a.m160735q() + "/" + new File(bookM160721c.getBookPath()).getName() + BookFormat.FORMAT_PDF, strM163792c);
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: d */
    public boolean mo162938d() {
        Book bookM160721c = this.f146081a.m160721c();
        if (TextUtils.isEmpty(bookM160721c.getTitle())) {
            bookM160721c.setTitle(bookM160721c.getBookPath().substring(bookM160721c.getBookPath().lastIndexOf("/") + 1));
        }
        MuPDFCore muPDFCoreM162950b = C40085d.m162949a().m162950b(bookM160721c.getBookPath());
        if (muPDFCoreM162950b == null) {
            return false;
        }
        this.f146081a.m160712L(muPDFCoreM162950b.countPages());
        HashMap map = new HashMap();
        if (this.f146081a.m160733o() > 0) {
            map.put(6, Integer.valueOf(this.f146081a.m160733o()));
        }
        this.f146081a.m160715O(1);
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (i11 <= 9) {
            Integer num = (Integer) map.get(Integer.valueOf(i11));
            int iIntValue = num != null ? num.intValue() : 0;
            int iM160737s = i11 == 6 ? this.f146081a.m160737s() : 1;
            C39600h c39600h = new C39600h();
            c39600h.m160751g(i11);
            c39600h.m160752h(iM160737s);
            c39600h.m160750f(iIntValue);
            c39600h.m160749e(C33381a.m135252h(6));
            arrayList.add(c39600h);
            i11++;
        }
        this.f146081a.m160713M(arrayList);
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        return new C40557e(this.f146081a);
    }

    public C40791g(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: c */
    public boolean mo162937c() throws SAXException, IOException {
        BookMeta bookMetaM163796a;
        String metaDataEx = C40085d.m162949a().m162952d().getMetaDataEx(this.f146081a.m160721c().getBookPath());
        if (metaDataEx != null && metaDataEx.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C40341d c40341d = new C40341d();
                xMLReader.setContentHandler(c40341d);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(metaDataEx.getBytes())));
                bookMetaM163796a = c40341d.m163796a();
            } catch (Exception e11) {
                e11.printStackTrace();
                bookMetaM163796a = null;
            }
            Book bookM160721c = this.f146081a.m160721c();
            if (bookMetaM163796a != null) {
                bookM160721c.setSsId(bookMetaM163796a.ssid);
                bookM160721c.setTitle(bookMetaM163796a.title);
                bookM160721c.setAuthor(bookMetaM163796a.author);
                bookM160721c.setPublisher(bookMetaM163796a.publisher);
                bookM160721c.setPublishdate(bookMetaM163796a.publishdate);
                this.f146081a.m160712L(bookMetaM163796a.pageNum);
                return true;
            }
        }
        return false;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() {
        if (!m162936b()) {
            return C40086e.m162957c("图书不存在");
        }
        if (!mo162935a()) {
            return C40086e.m162957c("解析图书证书失败");
        }
        if (mo162937c()) {
            return C40086e.m162957c("获取图书元数据信息失败");
        }
        return C40086e.m162960f(this.f146081a);
    }
}
