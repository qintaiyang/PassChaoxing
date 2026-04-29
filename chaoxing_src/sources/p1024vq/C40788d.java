package p1024vq;

import android.util.SparseArray;
import com.chaoxing.router.reader.bean.BookFormat;
import gr.C33386f;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xml.sax.SAXException;
import p929rq.C39599g;
import p929rq.C39600h;
import p949sq.AbstractC40083b;
import p949sq.C40086e;
import p949sq.C40087f;
import p949sq.C40088g;
import p996uq.C40558f;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40788d extends AbstractC40083b {
    @Override // p949sq.AbstractC40083b
    /* renamed from: d */
    public boolean mo162938d() {
        return this.f146081a.m160741w() ? m165662k() : m165661j();
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        return new C40558f(this.f146081a);
    }

    /* renamed from: j */
    public final boolean m165661j() {
        File[] fileArrListFiles = new File(this.f146081a.m160721c().getBookPath()).listFiles(new FilenameFilter() { // from class: vq.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.toLowerCase().endsWith(BookFormat.FORMAT_PDG);
            }
        });
        SparseArray sparseArray = new SparseArray();
        for (int i11 = 1; i11 <= 9; i11++) {
            C39600h c39600h = new C39600h();
            c39600h.m160752h(1);
            sparseArray.put(i11, c39600h);
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            int iM135292f = C33386f.m135292f(name);
            int iM135291e = C33386f.m135291e(name);
            if (iM135292f > 0 && iM135292f <= 9) {
                C39600h c39600h2 = (C39600h) sparseArray.get(iM135292f);
                int iM160748d = c39600h2.m160748d();
                c39600h2.m160750f(c39600h2.m160746b() + 1);
                if (iM160748d <= iM135291e) {
                    iM135291e = iM160748d;
                }
                c39600h2.m160752h(iM135291e);
            }
        }
        this.f146081a.m160715O(((C39600h) sparseArray.get(6)).m160748d());
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < sparseArray.size(); i12++) {
            arrayList.add((C39600h) sparseArray.valueAt(i12));
        }
        this.f146081a.m160713M(arrayList);
        return true;
    }

    /* renamed from: k */
    public final boolean m165662k() {
        HashMap<Integer, Integer> pageInfo = this.f146081a.m160725g().getPageInfo();
        if (pageInfo == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int startPage = 1;
        for (Integer num : pageInfo.keySet()) {
            C39600h c39600h = new C39600h();
            if (num.intValue() == 6) {
                startPage = this.f146081a.m160725g().getStartPage();
                if (startPage <= 0) {
                    startPage = 1;
                }
                c39600h.m160752h(startPage);
                this.f146081a.m160712L(pageInfo.get(num).intValue());
            } else {
                c39600h.m160752h(1);
            }
            c39600h.m160751g(num.intValue());
            c39600h.m160750f(pageInfo.get(num).intValue());
            arrayList.add(c39600h);
        }
        this.f146081a.m160715O(startPage);
        this.f146081a.m160713M(arrayList);
        return true;
    }

    /* renamed from: l */
    public final boolean m165663l() {
        return this.f146081a.m160723e() == 50;
    }

    public C40788d(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() throws SAXException, IOException {
        if (!m165663l()) {
            return C40086e.m162957c("图书类型不支持");
        }
        if (!this.f146081a.m160741w()) {
            C40087f c40087fM162982a = C40088g.m162981b().m162982a(this.f146081a);
            if (c40087fM162982a.m162978h()) {
                return C40086e.m162957c(c40087fM162982a.m162977g());
            }
            if (c40087fM162982a.m162980j()) {
                return C40086e.m162961g(c40087fM162982a);
            }
        }
        if (!mo162938d()) {
            return C40086e.m162957c("解析图书页面信息失败");
        }
        return C40086e.m162960f(this.f146081a);
    }
}
