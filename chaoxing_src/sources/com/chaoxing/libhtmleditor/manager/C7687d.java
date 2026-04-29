package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22765e0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7687d extends C10880b {

    /* renamed from: d */
    public static C7687d f24940d;

    /* renamed from: b */
    public EditingItemStatus f24941b;

    /* renamed from: c */
    public EditingItemStatus f24942c;

    /* renamed from: a */
    public void m29163a() {
        this.f24941b = null;
        this.f24942c = null;
    }

    /* renamed from: c */
    public static C7687d m29162c(Context context) {
        if (f24940d == null) {
            f24940d = new C7687d(context.getApplicationContext());
        }
        return f24940d;
    }

    /* renamed from: b */
    public EditingItemStatus m29164b() {
        return this.f24941b;
    }

    /* renamed from: d */
    public List<String> m29165d() {
        if (this.f24942c == null || this.f24941b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f24942c.getFontsize() != this.f24941b.getFontsize()) {
            arrayList.add(String.format("zss_editor.setFontSize('%d')", Integer.valueOf(this.f24942c.getFontsize())));
        }
        if (this.f24942c.isBold() != this.f24941b.isBold()) {
            arrayList.add("zss_editor.setBold()");
        }
        if (this.f24942c.isItalic() != this.f24941b.isItalic()) {
            arrayList.add("zss_editor.setItalic()");
        }
        if (this.f24942c.isHighlight() != this.f24941b.isHighlight()) {
            arrayList.add(String.format("zss_editor.setBackgroundColor('%d')", Integer.valueOf(this.f24942c.isHighlight() ? 1 : 0)));
        }
        if (this.f24942c.isStrikeThrough() != this.f24941b.isStrikeThrough()) {
            arrayList.add("zss_editor.setStrikeThrough()");
        }
        if (this.f24942c.isUnderline() != this.f24941b.isUnderline()) {
            arrayList.add("zss_editor.setUnderline()");
        }
        if (this.f24942c.getTextcolor() != this.f24941b.getTextcolor()) {
            arrayList.add(String.format("zss_editor.setTextColor('%d')", Integer.valueOf(this.f24942c.getTextcolor())));
        }
        return arrayList;
    }

    /* renamed from: e */
    public EditingItemStatus m29166e() {
        return this.f24942c;
    }

    /* renamed from: f */
    public void m29167f() {
        EditingItemStatus editingItemStatus = this.f24941b;
        if (editingItemStatus != null) {
            this.f24942c = (EditingItemStatus) C22765e0.m91329a(editingItemStatus);
        } else {
            this.f24942c = new EditingItemStatus();
        }
    }

    /* renamed from: g */
    public String m29168g(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus != null && this.f24941b != null) {
            editingItemStatus.setBold(z11);
            if (this.f24942c.isBold() != this.f24941b.isBold()) {
                return "zss_editor.setBold()";
            }
        }
        return null;
    }

    /* renamed from: h */
    public void m29169h(EditingItemStatus editingItemStatus) {
        this.f24941b = editingItemStatus;
        EditingItemStatus editingItemStatus2 = this.f24942c;
        if (editingItemStatus2 != null) {
            editingItemStatus2.setHasUndo(editingItemStatus.isHasUndo());
            this.f24942c.setHasRedo(editingItemStatus.isHasRedo());
            this.f24942c.setJustifyType(editingItemStatus.getJustifyType());
        }
    }

    /* renamed from: i */
    public String m29170i(int i11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus == null || this.f24941b == null) {
            return null;
        }
        editingItemStatus.setFontsize(i11);
        return String.format("zss_editor.setFontSize('%d')", Integer.valueOf(this.f24942c.getFontsize()));
    }

    /* renamed from: j */
    public String m29171j(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus != null && this.f24941b != null) {
            editingItemStatus.setHighlight(z11);
            if (this.f24942c.isHighlight() != this.f24941b.isHighlight()) {
                return String.format("zss_editor.setBackgroundColor('%d')", Integer.valueOf(this.f24942c.isHighlight() ? 1 : 0));
            }
        }
        return null;
    }

    /* renamed from: k */
    public String m29172k(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus != null && this.f24941b != null) {
            editingItemStatus.setItalic(z11);
            if (this.f24942c.isItalic() != this.f24941b.isItalic()) {
                return "zss_editor.setItalic()";
            }
        }
        return null;
    }

    /* renamed from: l */
    public String m29173l(int i11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus != null && this.f24941b != null) {
            editingItemStatus.setJustifyType(i11);
            if (this.f24942c.getJustifyType() != this.f24941b.getJustifyType()) {
                if (this.f24942c.getJustifyType() == 0) {
                    return "zss_editor.setJustifyLeft()";
                }
                if (this.f24942c.getJustifyType() == 1) {
                    return "zss_editor.setJustifyCenter()";
                }
                if (this.f24942c.getJustifyType() == 2) {
                    return "zss_editor.setJustifyRight()";
                }
            }
        }
        return null;
    }

    /* renamed from: m */
    public void m29174m(EditingItemStatus editingItemStatus) {
        this.f24942c = editingItemStatus;
    }

    /* renamed from: n */
    public String m29175n(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus != null && this.f24941b != null) {
            editingItemStatus.setStrikeThrough(z11);
            if (this.f24942c.isStrikeThrough() != this.f24941b.isStrikeThrough()) {
                return "zss_editor.setStrikeThrough()";
            }
        }
        return null;
    }

    /* renamed from: o */
    public String m29176o(int i11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus == null || this.f24941b == null) {
            return null;
        }
        editingItemStatus.setTextcolor(i11);
        return String.format("zss_editor.setTextColor('%d')", Integer.valueOf(this.f24942c.getTextcolor()));
    }

    /* renamed from: p */
    public String m29177p(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24942c;
        if (editingItemStatus != null && this.f24941b != null) {
            editingItemStatus.setUnderline(z11);
            if (this.f24942c.isUnderline() != this.f24941b.isUnderline()) {
                return "zss_editor.setUnderline()";
            }
        }
        return null;
    }

    public C7687d(Context context) {
        super(context);
    }
}
