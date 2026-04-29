package com.chaoxing.webkit.layer;

import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.chaoxing.webkit.layer.bean.AttVideoUploadInfo;
import com.chaoxing.webkit.layer.view.AttDomView;
import com.chaoxing.webkit.layer.view.AttVideoDomView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.webkit.layer.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25075p {

    /* renamed from: a */
    public List<AttDomView> f95563a = new ArrayList();

    /* renamed from: b */
    public int f95564b = 0;

    /* renamed from: a */
    public void m102755a() {
        this.f95563a.clear();
    }

    /* renamed from: b */
    public AttDomView m102756b(String cid) {
        AttDom attachmentDom;
        if (!this.f95563a.isEmpty() && !C33960f.m137127c(cid)) {
            for (AttDomView attDomView : this.f95563a) {
                if (attDomView.m102828i() && (attachmentDom = ((AttVideoDomView) attDomView.getAttachmentView()).getAttachmentDom()) != null && attachmentDom.getCId() != null && attachmentDom.getCId().equalsIgnoreCase(cid)) {
                    return attDomView;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public final int[] m102757c(int top2) {
        if (this.f95564b == 0) {
            this.f95564b = C6515e.m23597b(C6515e.m23600e(C8104e.m30969l().m30979m())).getHeight();
        }
        int iAbs = Math.abs(top2);
        double d11 = iAbs;
        int i11 = this.f95564b;
        int i12 = (int) ((i11 * 1.5d) + d11);
        if (d11 > i11 * 0.5d) {
            iAbs = (int) (iAbs - (i11 * 0.5f));
        }
        return new int[]{iAbs, i12};
    }

    /* renamed from: d */
    public List<AttDomView> m102758d() {
        return this.f95563a;
    }

    /* renamed from: g */
    public void m102761g(AttDomView attDomView) {
        this.f95563a.remove(attDomView);
    }

    /* renamed from: h */
    public void m102762h(AttDomView attDomView) {
        this.f95563a.add(attDomView);
    }

    /* renamed from: i */
    public void m102763i(int top2) {
        if (this.f95563a.size() <= 15) {
            return;
        }
        int[] iArrM102757c = m102757c(top2);
        int i11 = iArrM102757c[0];
        int i12 = iArrM102757c[1];
        ListIterator<AttDomView> listIterator = this.f95563a.listIterator();
        while (listIterator.hasNext()) {
            AttDomView next = listIterator.next();
            if (next.m102828i()) {
                AttVideoDomView attVideoDomView = (AttVideoDomView) next.getAttachmentView();
                float f11 = i11;
                if ((next.getDomTop() < f11 || next.getDomTop() > i12) && (next.getDomBottom() < f11 || next.getDomBottom() > i12)) {
                    attVideoDomView.m102839l();
                } else {
                    attVideoDomView.m102837j();
                }
            }
        }
    }

    /* renamed from: j */
    public void m102764j(String cid, String json, Attachment attachment, int top2) {
        AttVideoDomView attVideoDomView;
        AttDom attachmentDom;
        if (this.f95563a.isEmpty() || C33960f.m137127c(cid) || C33960f.m137127c(json) || attachment == null) {
            return;
        }
        for (AttDomView attDomView : this.f95563a) {
            if (attDomView.m102828i() && (attachmentDom = (attVideoDomView = (AttVideoDomView) attDomView.getAttachmentView()).getAttachmentDom()) != null && attachmentDom.getCId() != null && attachmentDom.getCId().equalsIgnoreCase(cid)) {
                attachmentDom.setAttachment(attachment);
                attachmentDom.setAttStr(json);
                attVideoDomView.m102838k(attachmentDom, !m102759e(attDomView, top2));
            }
        }
    }

    /* renamed from: k */
    public void m102765k(String cid, long curProgress, long totalProgress, int status, long totalSize) {
        AttVideoDomView attVideoDomView;
        AttDom attachmentDom;
        if (this.f95563a.isEmpty()) {
            return;
        }
        for (AttDomView attDomView : this.f95563a) {
            if ((attDomView.getAttachmentView() instanceof AttVideoDomView) && (attachmentDom = (attVideoDomView = (AttVideoDomView) attDomView.getAttachmentView()).getAttachmentDom()) != null && attachmentDom.getCId() != null && attachmentDom.getCId().equalsIgnoreCase(cid)) {
                attVideoDomView.setUploadInfo(new AttVideoUploadInfo(cid, curProgress, totalProgress, status, totalSize));
            }
        }
    }

    /* renamed from: e */
    public final boolean m102759e(AttDomView attDomView, int top2) {
        int[] iArrM102757c = m102757c(top2);
        int i11 = iArrM102757c[0];
        int i12 = iArrM102757c[1];
        float f11 = i11;
        if ((attDomView.getDomTop() < f11 || attDomView.getDomTop() > i12) && (attDomView.getDomBottom() < f11 || attDomView.getDomBottom() > i12)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public void m102760f() {
        m102755a();
    }
}
