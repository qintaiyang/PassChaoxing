package p1024vq;

import android.text.TextUtils;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.reader.pdz.document.BookMeta;
import gr.C33381a;
import gr.C33389i;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p522dr.C32644a;
import p929rq.C39599g;
import p929rq.C39600h;
import p949sq.AbstractC40083b;
import p949sq.C40085d;
import p949sq.C40086e;
import p949sq.C40087f;
import p967tq.C40339b;
import p967tq.C40341d;
import p996uq.C40559g;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40792h extends AbstractC40083b {
    @Override // p949sq.AbstractC40083b
    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        return new C40559g(this.f146081a);
    }

    /* renamed from: j */
    public final C40087f m165666j() {
        Book bookM160721c = this.f146081a.m160721c();
        if (TextUtils.isEmpty(bookM160721c.getUniqueId())) {
            return C40087f.m162971a("uniqueId不能为空");
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        String cert = C40085d.m162949a().m162951c().getCert(bookM160721c.getBookPath(), "", "0", bookM160721c.getUniqueId());
        C40085d.m162949a().m162951c().StartPdf(bookM160721c.getBookPath(), "", "", iArr, iArr2, "");
        if (TextUtils.isEmpty(cert)) {
            return C40087f.m162971a("获取图书证书失败");
        }
        if (cert.indexOf("ver=") == 0) {
            C33389i c33389i = new C33389i();
            c33389i.m135308b(cert);
            String strM135307a = c33389i.m135307a("un");
            String strM135307a2 = c33389i.m135307a("type");
            this.f146081a.m160717Q(strM135307a);
            if ((strM135307a2 != null ? Integer.parseInt(strM135307a2) : -1) == 3) {
                String cReaderUserId = CReader.get().getCallback().getCReaderUserId(strM135307a, bookM160721c.getUniqueId());
                if (TextUtils.isEmpty(cReaderUserId)) {
                    return C40087f.m162974d(2);
                }
                cert = C40085d.m162949a().m162951c().getCert(bookM160721c.getBookPath(), "", cReaderUserId, bookM160721c.getUniqueId());
                C40085d.m162949a().m162951c().StartPdf(bookM160721c.getBookPath(), "", "", iArr, iArr2, "");
                if (TextUtils.isEmpty(cert)) {
                    return C40087f.m162971a("获取图书证书失败");
                }
            }
        }
        return C40087f.m162973c(cert);
    }

    public C40792h(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: c */
    public boolean mo162937c() throws SAXException, IOException {
        BookMeta bookMetaM163796a;
        String metaData = C40085d.m162949a().m162951c().getMetaData();
        if (metaData != null && metaData.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C40341d c40341d = new C40341d();
                xMLReader.setContentHandler(c40341d);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(metaData.getBytes())));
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
    /* renamed from: d */
    public boolean mo162938d() {
        int iM160733o;
        int iM160737s;
        int[] pageInfo = C40085d.m162949a().m162951c().getPageInfo();
        if (pageInfo == null || pageInfo.length == 0) {
            return false;
        }
        if (pageInfo[0] - 1 < 1) {
            pageInfo[0] = 1;
        }
        this.f146081a.m160715O(pageInfo[0]);
        if (this.f146081a.m160733o() > 0) {
            iM160733o = this.f146081a.m160733o();
        } else {
            iM160733o = pageInfo[6];
        }
        pageInfo[6] = iM160733o;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= 9; i11++) {
            C39600h c39600h = new C39600h();
            c39600h.m160750f(pageInfo[i11]);
            c39600h.m160751g(i11);
            if (i11 == 6) {
                iM160737s = this.f146081a.m160737s();
            } else {
                iM160737s = 1;
            }
            c39600h.m160752h(iM160737s);
            c39600h.m160749e(C33381a.m135252h(i11));
            arrayList.add(c39600h);
        }
        this.f146081a.m160713M(arrayList);
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() throws SAXException, IOException {
        if (!m162936b()) {
            return C40086e.m162957c("图书不存在");
        }
        C40087f c40087fM165665i = m165665i();
        if (c40087fM165665i.m162978h()) {
            return C40086e.m162957c(c40087fM165665i.m162977g());
        }
        if (c40087fM165665i.m162980j()) {
            return C40086e.m162961g(c40087fM165665i);
        }
        if (!mo162937c()) {
            return C40086e.m162957c("获取图书mate数据异常");
        }
        if (!mo162938d()) {
            return C40086e.m162957c("解析图书page信息异常");
        }
        return C40086e.m162960f(this.f146081a);
    }

    /* renamed from: i */
    public final C40087f m165665i() throws SAXException, IOException {
        C40087f c40087fM165666j = m165666j();
        if (!c40087fM165666j.m162979i()) {
            return c40087fM165666j;
        }
        String strM162977g = c40087fM165666j.m162977g();
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C40339b c40339b = new C40339b();
            xMLReader.setContentHandler(c40339b);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(strM162977g.getBytes())));
            C32644a c32644aM163789a = c40339b.m163789a();
            if (c32644aM163789a != null && !TextUtils.isEmpty(c32644aM163789a.m132652b())) {
                C40085d.m162949a().m162951c().SetBookAuth(c32644aM163789a.m132652b());
                this.f146081a.m160721c().setBookKey(c32644aM163789a.m132652b());
                return C40087f.m162972b();
            }
            return C40087f.m162971a("获取图书key失败");
        } catch (Exception unused) {
            return C40087f.m162971a("解析图书证书失败");
        }
    }
}
