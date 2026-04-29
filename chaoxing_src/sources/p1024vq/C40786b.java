package p1024vq;

import android.text.TextUtils;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.reader.pdz.bean.Book;
import gr.C33381a;
import java.util.ArrayList;
import java.util.HashMap;
import p929rq.C39599g;
import p929rq.C39600h;
import p949sq.AbstractC40083b;
import p949sq.C40085d;
import p949sq.C40086e;
import p996uq.C40557e;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40786b extends AbstractC40083b {
    @Override // p949sq.AbstractC40083b
    /* renamed from: a */
    public boolean mo162935a() {
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: c */
    public boolean mo162937c() {
        Book bookM160721c = this.f146081a.m160721c();
        if (TextUtils.isEmpty(bookM160721c.getTitle())) {
            bookM160721c.setTitle(bookM160721c.getBookPath().substring(bookM160721c.getBookPath().lastIndexOf("/") + 1));
        }
        MuPDFCore muPDFCoreM162950b = C40085d.m162949a().m162950b(bookM160721c.getBookPath());
        if (muPDFCoreM162950b == null) {
            return false;
        }
        this.f146081a.m160712L(muPDFCoreM162950b.countPages());
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: d */
    public boolean mo162938d() {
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

    public C40786b(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() {
        if (!m162936b()) {
            return C40086e.m162957c("图书文件路径为空");
        }
        if (!mo162937c()) {
            return C40086e.m162957c("获取图书元数据信息失败");
        }
        if (!mo162938d()) {
            return C40086e.m162957c("解析图书page信息异常");
        }
        return C40086e.m162960f(this.f146081a);
    }
}
