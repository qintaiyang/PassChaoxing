package com.baidu.mapapi.map;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.p189ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmRichView;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import vi.com.gdi.bgl.android.java.EnvDrawText;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Text extends Overlay {

    /* renamed from: g */
    BmTextMarker f13115g;

    /* renamed from: h */
    BmRichView f13116h;

    /* renamed from: i */
    String f13117i;

    /* renamed from: j */
    LatLng f13118j;

    /* renamed from: k */
    int f13119k;

    /* renamed from: l */
    BitmapDescriptor f13120l;

    /* renamed from: m */
    int f13121m;

    /* renamed from: n */
    int f13122n;

    /* renamed from: o */
    Typeface f13123o;

    /* renamed from: p */
    int f13124p;

    /* renamed from: q */
    int f13125q;

    /* renamed from: r */
    int f13126r;

    /* renamed from: s */
    int f13127s;

    /* renamed from: t */
    float f13128t;

    /* renamed from: u */
    int f13129u;

    /* renamed from: v */
    boolean f13130v = true;

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        if (this.f13118j == null) {
            throw new IllegalStateException("BDMapSDKException: when you add a text overlay, you must provide text and the position info.");
        }
        bundle.putString("text", this.f13117i);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13118j);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        int i11 = this.f13121m;
        bundle.putInt("font_color", Color.argb(i11 >>> 24, i11 & 255, (i11 >> 8) & 255, (i11 >> 16) & 255));
        int i12 = this.f13119k;
        bundle.putInt("bg_color", Color.argb(i12 >>> 24, i12 & 255, (i12 >> 8) & 255, (i12 >> 16) & 255));
        bundle.putInt("font_size", this.f13122n);
        Typeface typeface = this.f13123o;
        if (typeface != null) {
            EnvDrawText.registFontCache(typeface.hashCode(), this.f13123o);
            bundle.putInt("type_face", this.f13123o.hashCode());
        }
        int i13 = this.f13126r;
        bundle.putFloat("align_x", i13 != 1 ? i13 != 2 ? 0.5f : 1.0f : 0.0f);
        int i14 = this.f13127s;
        bundle.putFloat("align_y", i14 != 8 ? i14 != 16 ? 0.5f : 1.0f : 0.0f);
        bundle.putFloat("rotate", this.f13128t);
        bundle.putInt("update", this.f13129u);
        bundle.putInt("isClickable", this.f13130v ? 1 : 0);
        return bundle;
    }

    /* renamed from: c */
    private void m14484c() {
        BmTextMarker bmTextMarker = this.f13115g;
        if (bmTextMarker == null || this.f12971f == null) {
            return;
        }
        if (this.f13120l != null) {
            BmLabelUI bmLabelUI = new BmLabelUI();
            BmTextStyle bmTextStyle = new BmTextStyle();
            bmLabelUI.m16235a(this.f13117i);
            Typeface typeface = this.f13123o;
            if (typeface != null) {
                bmTextStyle.m16207c(typeface.getStyle());
            }
            bmTextStyle.m16209e(this.f13122n);
            bmTextStyle.m16208d(this.f13121m);
            bmLabelUI.m16234a(bmTextStyle);
            bmLabelUI.m16225a(new BmBitmapResource(this.f13120l.getBitmap()));
            bmLabelUI.m16223a(this.f13119k);
            bmLabelUI.m16227b(48);
            this.f13115g.m16080b(this.f13116h);
            BmRichView bmRichView = new BmRichView();
            this.f13116h = bmRichView;
            bmRichView.m16242a(bmLabelUI);
            this.f13115g.m16075a(this.f13116h);
        } else {
            bmTextMarker.m16185b(this.f13117i);
            BmTextStyle bmTextStyle2 = new BmTextStyle();
            bmTextStyle2.m16209e(this.f13122n);
            bmTextStyle2.m16208d(this.f13121m);
            Typeface typeface2 = this.f13123o;
            if (typeface2 != null) {
                bmTextStyle2.m16207c(typeface2.getStyle());
            }
            this.f13115g.m16184a(bmTextStyle2);
        }
        this.f12971f.m16146b();
    }

    public float getAlignX() {
        return this.f13126r;
    }

    public float getAlignY() {
        return this.f13127s;
    }

    public int getBgColor() {
        return this.f13119k;
    }

    public int getFontColor() {
        return this.f13121m;
    }

    public int getFontSize() {
        return this.f13122n;
    }

    public LatLng getPosition() {
        return this.f13118j;
    }

    public float getRotate() {
        return this.f13128t;
    }

    public String getText() {
        return this.f13117i;
    }

    public Typeface getTypeface() {
        return this.f13123o;
    }

    public boolean isClickable() {
        return this.f13130v;
    }

    public void setAlign(int i11, int i12) {
        this.f13126r = i11;
        this.f13127s = i12;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo14302c(this);
    }

    public void setBgColor(int i11) {
        this.f13119k = i11;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14484c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setClickable(boolean z11) {
        this.f13130v = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmTextMarker bmTextMarker = this.f13115g;
        if (bmTextMarker == null || this.f12971f == null) {
            return;
        }
        bmTextMarker.m16114a(z11);
        this.f12971f.m16146b();
    }

    public void setFontColor(int i11) {
        this.f13121m = i11;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14484c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setFontSize(int i11) {
        this.f13122n = i11;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14484c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setLocate(int i11) {
        this.f13125q = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmTextMarker bmTextMarker = this.f13115g;
        if (bmTextMarker == null || this.f12971f == null) {
            return;
        }
        bmTextMarker.m16090i(i11);
        this.f12971f.m16146b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f13118j = latLng;
        this.f13129u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f13115g == null || this.f12971f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13118j);
            this.f13115g.m16074a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f12971f.m16146b();
        }
    }

    public void setRotate(float f11) {
        this.f13128t = f11;
        this.f13129u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmTextMarker bmTextMarker = this.f13115g;
        if (bmTextMarker == null || this.f12971f == null) {
            return;
        }
        bmTextMarker.m16078b(f11);
        this.f12971f.m16146b();
    }

    public void setText(String str) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("BDMapSDKException: text can not be null or empty");
        }
        this.f13117i = str;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14484c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    public void setTypeface(Typeface typeface) {
        this.f13123o = typeface;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo14302c(this);
    }

    public void setTypefaceType(int i11) {
        this.f13124p = i11;
        this.f13129u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            m14484c();
        } else {
            this.listener.mo14302c(this);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmTextMarker bmTextMarker = new BmTextMarker();
        this.f13115g = bmTextMarker;
        bmTextMarker.m16183a(this);
        setDrawItem(this.f13115g);
        super.toDrawItem();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13118j);
        this.f13115g.m16074a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        if (this.f13120l != null) {
            BmLabelUI bmLabelUI = new BmLabelUI();
            BmTextStyle bmTextStyle = new BmTextStyle();
            bmLabelUI.m16235a(this.f13117i);
            bmTextStyle.m16207c(this.f13124p);
            bmTextStyle.m16209e(this.f13122n);
            bmTextStyle.m16208d(this.f13121m);
            bmLabelUI.m16234a(bmTextStyle);
            bmLabelUI.m16225a(new BmBitmapResource(this.f13120l.getBitmap()));
            bmLabelUI.m16223a(this.f13119k);
            bmLabelUI.m16227b(48);
            BmRichView bmRichView = new BmRichView();
            this.f13116h = bmRichView;
            bmRichView.m16242a(bmLabelUI);
            this.f13115g.m16075a(this.f13116h);
        } else {
            this.f13115g.m16185b(this.f13117i);
            BmTextStyle bmTextStyle2 = new BmTextStyle();
            bmTextStyle2.m16209e(this.f13122n);
            bmTextStyle2.m16208d(this.f13121m);
            bmTextStyle2.m16207c(this.f13124p);
            this.f13115g.m16184a(bmTextStyle2);
        }
        this.f13115g.m16078b(this.f13128t);
        this.f13115g.m16090i(this.f13125q);
        return this.f13115g;
    }

    public Text() {
        this.type = EnumC4987d.text;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14462a() {
        Typeface typeface = this.f13123o;
        if (typeface != null) {
            EnvDrawText.removeFontCache(typeface.hashCode());
        }
        return super.mo14462a();
    }
}
