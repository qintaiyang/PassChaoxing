package p1024vq;

import java.io.IOException;
import java.util.ArrayList;
import org.xml.sax.SAXException;
import p929rq.C39599g;
import p929rq.C39600h;
import p949sq.AbstractC40083b;
import p949sq.C40085d;
import p949sq.C40086e;
import p949sq.C40087f;
import p949sq.C40088g;
import p996uq.C40559g;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40789e extends AbstractC40083b {
    /* renamed from: i */
    private boolean m165664i() {
        return this.f146081a.m160723e() == 51;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: d */
    public boolean mo162938d() {
        int[] pdgPageInfo;
        if (this.f146081a.m160730l() == null || !this.f146081a.m160730l().exists() || (pdgPageInfo = C40085d.m162949a().m162951c().getPdgPageInfo(this.f146081a.m160730l().getAbsolutePath())) == null || pdgPageInfo.length == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int startPage = 1;
        for (int i11 = 1; i11 < pdgPageInfo.length; i11++) {
            C39600h c39600h = new C39600h();
            if (i11 == 6) {
                if (this.f146081a.m160741w()) {
                    startPage = this.f146081a.m160725g().getStartPage();
                }
                if (startPage <= 0) {
                    startPage = 1;
                }
                c39600h.m160752h(startPage);
                this.f146081a.m160712L(pdgPageInfo[i11]);
            } else {
                c39600h.m160752h(1);
            }
            c39600h.m160751g(i11);
            c39600h.m160750f(pdgPageInfo[i11]);
            arrayList.add(c39600h);
        }
        this.f146081a.m160715O(startPage);
        this.f146081a.m160713M(arrayList);
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        return new C40559g(this.f146081a);
    }

    public C40789e(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() throws SAXException, IOException {
        if (!m165664i()) {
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
