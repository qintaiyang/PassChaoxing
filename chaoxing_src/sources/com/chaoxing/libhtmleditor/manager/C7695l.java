package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22765e0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7695l extends C10880b {

    /* renamed from: d */
    public static C7695l f25063d;

    /* renamed from: b */
    public EditingItemStatus f25064b;

    /* renamed from: c */
    public EditingItemStatus f25065c;

    /* renamed from: a */
    public void m29280a() {
        this.f25064b = null;
        this.f25065c = null;
    }

    /* renamed from: c */
    public static C7695l m29279c(Context context) {
        if (f25063d == null) {
            f25063d = new C7695l(context.getApplicationContext());
        }
        return f25063d;
    }

    /* renamed from: b */
    public EditingItemStatus m29281b() {
        return this.f25064b;
    }

    /* renamed from: d */
    public List<String> m29282d() {
        if (this.f25065c == null || this.f25064b == null) {
            return null;
        }
        return new ArrayList();
    }

    /* renamed from: e */
    public EditingItemStatus m29283e() {
        return this.f25065c;
    }

    /* renamed from: g */
    public void m29285g() {
        EditingItemStatus editingItemStatus = this.f25064b;
        if (editingItemStatus != null) {
            this.f25065c = (EditingItemStatus) C22765e0.m91329a(editingItemStatus);
        } else {
            this.f25065c = new EditingItemStatus();
        }
    }

    /* renamed from: h */
    public String m29286h(boolean z11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus != null && this.f25064b != null) {
            editingItemStatus.setBold(z11);
            if (this.f25065c.isBold() != this.f25064b.isBold()) {
                return "cxeditor.setBold()";
            }
        }
        return null;
    }

    /* renamed from: i */
    public void m29287i(EditingItemStatus editingItemStatus) {
        this.f25064b = editingItemStatus;
        EditingItemStatus editingItemStatus2 = this.f25065c;
        if (editingItemStatus2 != null) {
            editingItemStatus2.setHasUndo(editingItemStatus.isHasUndo());
            this.f25065c.setHasRedo(editingItemStatus.isHasRedo());
            this.f25065c.setJustifyType(editingItemStatus.getJustifyType());
            this.f25065c.setItalic(editingItemStatus.isItalic());
            this.f25065c.setHighlight(editingItemStatus.isHighlight());
            this.f25065c.setUnderline(editingItemStatus.isUnderline());
            this.f25065c.setTitleSize(editingItemStatus.getTitleSize());
            this.f25065c.setFontsize(editingItemStatus.getFontsize());
            this.f25065c.setBold(editingItemStatus.isBold());
            this.f25065c.setTextcolor(editingItemStatus.getTextcolor());
            this.f25065c.setStrikeThrough(editingItemStatus.isStrikeThrough());
        }
    }

    /* renamed from: j */
    public String m29288j(int i11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus == null || this.f25064b == null) {
            return null;
        }
        editingItemStatus.setFontsize(i11);
        return String.format("cxeditor.setFontSize(%d)", Integer.valueOf(m29284f(this.f25065c.getFontsize())));
    }

    /* renamed from: k */
    public String m29289k(boolean z11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus != null && this.f25064b != null) {
            editingItemStatus.setHighlight(z11);
            if (this.f25065c.isHighlight() != this.f25064b.isHighlight()) {
                return String.format("cxeditor.setBackgroundColor(%d)", Integer.valueOf(this.f25065c.isHighlight() ? 1 : 0));
            }
        }
        return null;
    }

    /* renamed from: l */
    public String m29290l(boolean z11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus != null && this.f25064b != null) {
            editingItemStatus.setItalic(z11);
            if (this.f25065c.isItalic() != this.f25064b.isItalic()) {
                return "cxeditor.setItalic()";
            }
        }
        return null;
    }

    /* renamed from: m */
    public String m29291m(int i11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus != null && this.f25064b != null) {
            editingItemStatus.setJustifyType(i11);
            if (this.f25065c.getJustifyType() != this.f25064b.getJustifyType()) {
                if (this.f25065c.getJustifyType() == 0) {
                    return "cxeditor.setJustifyLeft()";
                }
                if (this.f25065c.getJustifyType() == 1) {
                    return "cxeditor.setJustifyCenter()";
                }
                if (this.f25065c.getJustifyType() == 2) {
                    return "cxeditor.setJustifyRight()";
                }
            }
        }
        return null;
    }

    /* renamed from: n */
    public void m29292n(EditingItemStatus editingItemStatus) {
        this.f25065c = editingItemStatus;
    }

    /* renamed from: o */
    public String m29293o(boolean z11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus != null && this.f25064b != null) {
            editingItemStatus.setStrikeThrough(z11);
            if (this.f25065c.isStrikeThrough() != this.f25064b.isStrikeThrough()) {
                return "cxeditor.setStrikeThrough()";
            }
        }
        return null;
    }

    /* renamed from: p */
    public String m29294p(int i11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus == null || this.f25064b == null) {
            return null;
        }
        editingItemStatus.setTextcolor(i11);
        return String.format("cxeditor.setTextColor(%d)", Integer.valueOf(this.f25065c.getTextcolor()));
    }

    /* renamed from: q */
    public String m29295q(int i11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus == null || this.f25064b == null) {
            return null;
        }
        editingItemStatus.setTitleSize(i11);
        return String.format("cxeditor.setHeading(%d)", Integer.valueOf(this.f25065c.getTitleSize()));
    }

    /* renamed from: r */
    public String m29296r(boolean z11) {
        EditingItemStatus editingItemStatus = this.f25065c;
        if (editingItemStatus != null && this.f25064b != null) {
            editingItemStatus.setUnderline(z11);
            if (this.f25065c.isUnderline() != this.f25064b.isUnderline()) {
                return "cxeditor.setUnderline()";
            }
        }
        return null;
    }

    public C7695l(Context context) {
        super(context);
    }

    /* renamed from: f */
    public int m29284f(int i11) {
        return i11;
    }
}
