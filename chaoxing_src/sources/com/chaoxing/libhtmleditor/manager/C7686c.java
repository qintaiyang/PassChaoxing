package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22765e0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7686c extends C10880b {

    /* renamed from: d */
    public static C7686c f24937d;

    /* renamed from: b */
    public EditingItemStatus f24938b;

    /* renamed from: c */
    public EditingItemStatus f24939c;

    /* renamed from: a */
    public void m29147a() {
        this.f24938b = null;
        this.f24939c = null;
    }

    /* renamed from: c */
    public static C7686c m29146c(Context context) {
        if (f24937d == null) {
            f24937d = new C7686c(context.getApplicationContext());
        }
        return f24937d;
    }

    /* renamed from: b */
    public EditingItemStatus m29148b() {
        return this.f24938b;
    }

    /* renamed from: d */
    public List<String> m29149d() {
        if (this.f24939c == null || this.f24938b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f24939c.getFontsize() != this.f24938b.getFontsize()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("setFontSize", this.f24939c.getFontsize());
                arrayList.add(jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (this.f24939c.isBold() != this.f24938b.isBold()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("setBold", this.f24939c.isBold() ? 1 : 0);
                arrayList.add(jSONObject2.toString());
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        if (this.f24939c.isItalic() != this.f24938b.isItalic()) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("setItalic", this.f24939c.isItalic() ? 1 : 0);
                arrayList.add(jSONObject3.toString());
            } catch (JSONException e13) {
                e13.printStackTrace();
            }
        }
        if (this.f24939c.isHighlight() != this.f24938b.isHighlight()) {
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("setBackgroundColor", this.f24939c.isHighlight() ? 1 : 0);
                arrayList.add(jSONObject4.toString());
            } catch (JSONException e14) {
                e14.printStackTrace();
            }
        }
        if (this.f24939c.isStrikeThrough() != this.f24938b.isStrikeThrough()) {
            try {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("setStrikeThrough", this.f24939c.isStrikeThrough() ? 1 : 0);
                arrayList.add(jSONObject5.toString());
            } catch (JSONException e15) {
                e15.printStackTrace();
            }
        }
        if (this.f24939c.isUnderline() != this.f24938b.isUnderline()) {
            try {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("setUnderline", this.f24939c.isUnderline() ? 1 : 0);
                arrayList.add(jSONObject6.toString());
            } catch (JSONException e16) {
                e16.printStackTrace();
            }
        }
        if (this.f24939c.getTextcolor() != this.f24938b.getTextcolor()) {
            try {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("setTextColor", this.f24939c.getTextcolor());
                arrayList.add(jSONObject7.toString());
            } catch (JSONException e17) {
                e17.printStackTrace();
            }
        }
        C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", "getJsActionList4Web====" + C41243d.m166798a().m107913D(arrayList));
        return arrayList;
    }

    /* renamed from: e */
    public EditingItemStatus m29150e() {
        return this.f24939c;
    }

    /* renamed from: f */
    public void m29151f() {
        EditingItemStatus editingItemStatus = this.f24938b;
        if (editingItemStatus != null) {
            this.f24939c = (EditingItemStatus) C22765e0.m91329a(editingItemStatus);
        } else {
            this.f24939c = new EditingItemStatus();
        }
    }

    /* renamed from: h */
    public void m29153h(EditingItemStatus editingItemStatus) {
        this.f24938b = editingItemStatus;
        EditingItemStatus editingItemStatus2 = this.f24939c;
        if (editingItemStatus2 != null) {
            editingItemStatus2.setHasUndo(editingItemStatus.isHasUndo());
            this.f24939c.setHasRedo(editingItemStatus.isHasRedo());
            this.f24939c.setJustifyType(editingItemStatus.getJustifyType());
        }
    }

    /* renamed from: i */
    public String m29154i(int i11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus == null || this.f24938b == null) {
            return null;
        }
        editingItemStatus.setFontsize(i11);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("setFontSize", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: j */
    public String m29155j(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus != null && this.f24938b != null) {
            editingItemStatus.setHighlight(z11);
            if (this.f24939c.isHighlight() != this.f24938b.isHighlight()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("setBackgroundColor", z11 ? 1 : 0);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                return jSONObject.toString();
            }
        }
        return null;
    }

    /* renamed from: k */
    public String m29156k(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus != null && this.f24938b != null) {
            editingItemStatus.setItalic(z11);
            if (this.f24939c.isItalic() != this.f24938b.isItalic()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("setItalic", z11 ? 1 : 0);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                return jSONObject.toString();
            }
        }
        return null;
    }

    /* renamed from: l */
    public String m29157l(int i11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus != null && this.f24938b != null) {
            editingItemStatus.setJustifyType(i11);
            if (this.f24939c.getJustifyType() != this.f24938b.getJustifyType()) {
                if (this.f24939c.getJustifyType() == 0) {
                    return "zss_editor.setJustifyLeft()";
                }
                if (this.f24939c.getJustifyType() == 1) {
                    return "zss_editor.setJustifyCenter()";
                }
                if (this.f24939c.getJustifyType() == 2) {
                    return "zss_editor.setJustifyRight()";
                }
            }
        }
        return null;
    }

    /* renamed from: m */
    public void m29158m(EditingItemStatus editingItemStatus) {
        this.f24939c = editingItemStatus;
    }

    /* renamed from: n */
    public String m29159n(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus != null && this.f24938b != null) {
            editingItemStatus.setStrikeThrough(z11);
            if (this.f24939c.isStrikeThrough() != this.f24938b.isStrikeThrough()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("setStrikeThrough", z11 ? 1 : 0);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                return jSONObject.toString();
            }
        }
        return null;
    }

    /* renamed from: o */
    public String m29160o(int i11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus == null || this.f24938b == null) {
            return null;
        }
        editingItemStatus.setTextcolor(i11);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("setTextColor", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: p */
    public String m29161p(boolean z11) {
        EditingItemStatus editingItemStatus = this.f24939c;
        if (editingItemStatus != null && this.f24938b != null) {
            editingItemStatus.setUnderline(z11);
            if (this.f24939c.isUnderline() != this.f24938b.isUnderline()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("setUnderline", z11 ? 1 : 0);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                return jSONObject.toString();
            }
        }
        return null;
    }

    public C7686c(Context context) {
        super(context);
    }

    /* renamed from: g */
    public String m29152g(boolean z11) {
        C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", "setBold====" + z11);
        if (this.f24939c != null && this.f24938b != null) {
            C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", "newEditingItemStatus.setBold====" + z11);
            this.f24939c.setBold(z11);
            if (this.f24939c.isBold() != this.f24938b.isBold()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("setBold", z11 ? 1 : 0);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                return jSONObject.toString();
            }
        }
        return null;
    }
}
