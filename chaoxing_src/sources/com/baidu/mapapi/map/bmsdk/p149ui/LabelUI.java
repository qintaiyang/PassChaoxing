package com.baidu.mapapi.map.bmsdk.p149ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LabelUI extends BaseUI {

    /* renamed from: c */
    private BmLabelUI f13311c;

    /* renamed from: d */
    private String f13312d = "";

    /* renamed from: e */
    private BmTextStyle f13313e;

    @Override // com.baidu.mapapi.map.bmsdk.p149ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f13311c;
    }

    public BmTextStyle getStyle() {
        return this.f13313e;
    }

    public String getText() {
        return this.f13312d;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f13311c.m16225a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i11) {
        this.f13311c.m16223a(i11);
    }

    public void setClickable(boolean z11) {
        this.f13311c.m16226a(z11);
    }

    public void setGravity(int i11) {
        this.f13311c.m16227b(i11);
    }

    public void setHeight(int i11) {
        this.f13311c.m16228c(i11);
    }

    public void setMaxLines(int i11) {
        this.f13311c.m16236e(i11);
    }

    public void setPadding(int i11, int i12, int i13, int i14) {
        this.f13311c.m16224a(i11, i12, i13, i14);
    }

    public void setText(String str) {
        this.f13311c.m16235a(str);
        this.f13312d = str;
    }

    public void setTextStyle(TextStyle textStyle) {
        if (textStyle != null) {
            this.f13311c.m16234a(textStyle.getBmTextStyle());
        }
    }

    public void setWidth(int i11) {
        this.f13311c.m16229d(i11);
    }

    public void updateBackground(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16225a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m16146b();
    }

    public void updateBackgroundColor(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16223a(i11);
        overlay.getBmLayer().m16146b();
    }

    public void updateClickable(boolean z11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16226a(z11);
        overlay.getBmLayer().m16146b();
    }

    public void updateGravity(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16227b(i11);
        overlay.getBmLayer().m16146b();
    }

    public void updateHeight(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16228c(i11);
        overlay.getBmLayer().m16146b();
    }

    public void updateMaxLines(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16236e(i11);
        overlay.getBmLayer().m16146b();
    }

    public void updatePadding(int i11, int i12, int i13, int i14, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16224a(i11, i12, i13, i14);
        overlay.getBmLayer().m16146b();
    }

    public void updateText(String str, Overlay overlay) {
        if (str == null || str.length() <= 0 || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16235a(str);
        overlay.getBmLayer().m16146b();
    }

    public void updateTextStyle(TextStyle textStyle, Overlay overlay) {
        if (textStyle == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16234a(textStyle.getBmTextStyle());
        overlay.getBmLayer().m16146b();
    }

    public void updateWidth(int i11, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f13311c.m16229d(i11);
        overlay.getBmLayer().m16146b();
    }

    public LabelUI() {
        BmLabelUI bmLabelUI = new BmLabelUI();
        this.f13311c = bmLabelUI;
        bmLabelUI.m16222a(this);
    }
}
