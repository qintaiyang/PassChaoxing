package com.baidu.mapapi.map.bmsdk.p116ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p156ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p156ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LabelUI extends BaseUI {

    /* renamed from: c */
    private BmLabelUI f11584c;

    /* renamed from: d */
    private String f11585d = "";

    /* renamed from: e */
    private BmTextStyle f11586e;

    @Override // com.baidu.mapapi.map.bmsdk.p116ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f11584c;
    }

    public BmTextStyle getStyle() {
        return this.f11586e;
    }

    public String getText() {
        return this.f11585d;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f11584c.m12944a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i9) {
        this.f11584c.m12942a(i9);
    }

    public void setClickable(boolean z9) {
        this.f11584c.m12945a(z9);
    }

    public void setGravity(int i9) {
        this.f11584c.m12946b(i9);
    }

    public void setHeight(int i9) {
        this.f11584c.m12947c(i9);
    }

    public void setMaxLines(int i9) {
        this.f11584c.m12955e(i9);
    }

    public void setPadding(int i9, int i10, int i11, int i12) {
        this.f11584c.m12943a(i9, i10, i11, i12);
    }

    public void setText(String str) {
        this.f11584c.m12954a(str);
        this.f11585d = str;
    }

    public void setTextStyle(TextStyle textStyle) {
        if (textStyle != null) {
            this.f11584c.m12953a(textStyle.getBmTextStyle());
        }
    }

    public void setWidth(int i9) {
        this.f11584c.m12948d(i9);
    }

    public void updateBackground(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12944a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m12865b();
    }

    public void updateBackgroundColor(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12942a(i9);
        overlay.getBmLayer().m12865b();
    }

    public void updateClickable(boolean z9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12945a(z9);
        overlay.getBmLayer().m12865b();
    }

    public void updateGravity(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12946b(i9);
        overlay.getBmLayer().m12865b();
    }

    public void updateHeight(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12947c(i9);
        overlay.getBmLayer().m12865b();
    }

    public void updateMaxLines(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12955e(i9);
        overlay.getBmLayer().m12865b();
    }

    public void updatePadding(int i9, int i10, int i11, int i12, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12943a(i9, i10, i11, i12);
        overlay.getBmLayer().m12865b();
    }

    public void updateText(String str, Overlay overlay) {
        if (str == null || str.length() <= 0 || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12954a(str);
        overlay.getBmLayer().m12865b();
    }

    public void updateTextStyle(TextStyle textStyle, Overlay overlay) {
        if (textStyle == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12953a(textStyle.getBmTextStyle());
        overlay.getBmLayer().m12865b();
    }

    public void updateWidth(int i9, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f11584c.m12948d(i9);
        overlay.getBmLayer().m12865b();
    }

    public LabelUI() {
        BmLabelUI bmLabelUI = new BmLabelUI();
        this.f11584c = bmLabelUI;
        bmLabelUI.m12941a(this);
    }
}
