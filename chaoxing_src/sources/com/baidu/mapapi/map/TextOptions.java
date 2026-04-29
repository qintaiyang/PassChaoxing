package com.baidu.mapapi.map;

import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TextOptions extends OverlayOptions {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* renamed from: a */
    private String f13131a;

    /* renamed from: b */
    private LatLng f13132b;

    /* renamed from: c */
    private int f13133c;

    /* renamed from: d */
    private BitmapDescriptor f13134d;

    /* renamed from: g */
    private Typeface f13137g;

    /* renamed from: h */
    private int f13138h;

    /* renamed from: l */
    private float f13142l;

    /* renamed from: n */
    int f13144n;

    /* renamed from: p */
    Bundle f13146p;

    /* renamed from: e */
    private int f13135e = -16777216;

    /* renamed from: f */
    private int f13136f = 12;

    /* renamed from: i */
    private int f13139i = 1;

    /* renamed from: j */
    private int f13140j = 4;

    /* renamed from: k */
    private int f13141k = 32;

    /* renamed from: m */
    private boolean f13143m = true;

    /* renamed from: o */
    boolean f13145o = true;

    public TextOptions align(int i11, int i12) {
        this.f13140j = i11;
        this.f13141k = i12;
        return this;
    }

    public TextOptions bgBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        this.f13134d = bitmapDescriptor;
        return this;
    }

    public TextOptions bgColor(int i11) {
        this.f13133c = i11;
        return this;
    }

    public TextOptions extraInfo(Bundle bundle) {
        this.f13146p = bundle;
        return this;
    }

    public TextOptions fontColor(int i11) {
        this.f13135e = i11;
        return this;
    }

    public TextOptions fontSize(int i11) {
        this.f13136f = i11;
        return this;
    }

    public float getAlignX() {
        return this.f13140j;
    }

    public float getAlignY() {
        return this.f13141k;
    }

    public BitmapDescriptor getBgBitmapDescriptor() {
        return this.f13134d;
    }

    public int getBgColor() {
        return this.f13133c;
    }

    public Bundle getExtraInfo() {
        return this.f13146p;
    }

    public int getFontColor() {
        return this.f13135e;
    }

    public int getFontSize() {
        return this.f13136f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Text text = new Text();
        text.f12969d = this.f13145o;
        text.f12968c = this.f13144n;
        text.f12970e = this.f13146p;
        text.f13117i = this.f13131a;
        text.f13118j = this.f13132b;
        text.f13119k = this.f13133c;
        text.f13120l = this.f13134d;
        text.f13121m = this.f13135e;
        text.f13122n = this.f13136f;
        text.f13123o = this.f13137g;
        text.f13124p = this.f13138h;
        text.f13126r = this.f13140j;
        text.f13127s = this.f13141k;
        text.f13125q = this.f13139i;
        text.f13128t = this.f13142l;
        text.f13130v = this.f13143m;
        return text;
    }

    public LatLng getPosition() {
        return this.f13132b;
    }

    public float getRotate() {
        return this.f13142l;
    }

    public String getText() {
        return this.f13131a;
    }

    public Typeface getTypeface() {
        return this.f13137g;
    }

    public int getTypefaceType() {
        return this.f13138h;
    }

    public int getZIndex() {
        return this.f13144n;
    }

    public boolean isVisible() {
        return this.f13145o;
    }

    public TextOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f13132b = latLng;
        return this;
    }

    public TextOptions rotate(float f11) {
        this.f13142l = f11;
        return this;
    }

    public TextOptions setClickable(boolean z11) {
        this.f13143m = z11;
        return this;
    }

    public TextOptions setLocate(int i11) {
        this.f13139i = i11;
        return this;
    }

    public TextOptions text(String str) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("BDMapSDKException: text can not be null or empty");
        }
        this.f13131a = str;
        return this;
    }

    public TextOptions typeFaceType(int i11) {
        this.f13138h = i11;
        return this;
    }

    public TextOptions typeface(Typeface typeface) {
        this.f13137g = typeface;
        return this;
    }

    public TextOptions visible(boolean z11) {
        this.f13145o = z11;
        return this;
    }

    public TextOptions zIndex(int i11) {
        this.f13144n = i11;
        return this;
    }
}
