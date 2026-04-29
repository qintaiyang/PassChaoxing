package com.baidu.mapapi.map;

import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.bmsdk.p149ui.RichView;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.p189ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmRichView;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.BmFrameResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Marker extends Overlay {

    /* renamed from: F */
    int f12852F;

    /* renamed from: G */
    ArrayList<BitmapDescriptor> f12853G;

    /* renamed from: I */
    int f12855I;

    /* renamed from: J */
    Animation f12856J;

    /* renamed from: N */
    Point f12860N;

    /* renamed from: O */
    InfoWindow f12861O;

    /* renamed from: P */
    InfoWindow.InterfaceC4853a f12862P;

    /* renamed from: V */
    InfoWindowAdapter f12868V;

    /* renamed from: g */
    LatLng f12869g;

    /* renamed from: h */
    BitmapDescriptor f12870h;

    /* renamed from: i */
    BmBitmapResource f12871i;

    /* renamed from: j */
    BmDrawableResource f12872j;

    /* renamed from: k */
    BmIconMarker f12873k;

    /* renamed from: l */
    RichView f12874l;

    /* renamed from: m */
    int f12875m;

    /* renamed from: n */
    float f12876n;

    /* renamed from: o */
    float f12877o;

    /* renamed from: p */
    boolean f12878p;

    /* renamed from: q */
    boolean f12879q;

    /* renamed from: r */
    float f12880r;

    /* renamed from: s */
    String f12881s;

    /* renamed from: t */
    TitleOptions f12882t;

    /* renamed from: u */
    int f12883u;

    /* renamed from: v */
    int f12884v;

    /* renamed from: y */
    float f12887y;

    /* renamed from: z */
    int f12888z;

    /* renamed from: w */
    boolean f12885w = false;

    /* renamed from: x */
    boolean f12886x = false;

    /* renamed from: A */
    boolean f12847A = false;

    /* renamed from: B */
    boolean f12848B = true;

    /* renamed from: C */
    boolean f12849C = false;

    /* renamed from: D */
    boolean f12850D = false;

    /* renamed from: E */
    boolean f12851E = false;

    /* renamed from: H */
    int f12854H = 20;

    /* renamed from: K */
    float f12857K = 1.0f;

    /* renamed from: L */
    float f12858L = 1.0f;

    /* renamed from: M */
    float f12859M = 1.0f;

    /* renamed from: Q */
    boolean f12863Q = false;

    /* renamed from: R */
    int f12864R = Integer.MAX_VALUE;

    /* renamed from: S */
    int f12865S = 4;

    /* renamed from: T */
    int f12866T = 22;

    /* renamed from: U */
    int f12867U = 0;

    /* renamed from: a */
    private void m14440a(InfoWindow infoWindow, InfoWindow infoWindow2) {
        infoWindow.f12738b = infoWindow2.getBitmapDescriptor();
        infoWindow.f12740d = infoWindow2.getPosition();
        infoWindow.f12737a = infoWindow2.getTag();
        infoWindow.f12739c = infoWindow2.getView();
        infoWindow.f12743g = infoWindow2.getYOffset();
        infoWindow.f12747k = infoWindow2.f12747k;
        infoWindow.f12741e = infoWindow2.f12741e;
    }

    public void setAlpha(float f11) {
        if (f11 < 0.0f || f11 > 1.0d) {
            this.f12887y = 1.0f;
            return;
        }
        this.f12887y = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16110a(this.f12887y);
        this.f12971f.m16146b();
    }

    public void setAnchor(float f11, float f12) {
        if (f11 < 0.0f || f11 > 1.0f || f12 < 0.0f || f12 > 1.0f) {
            return;
        }
        this.f12876n = f11;
        this.f12877o = f12;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo14302c(this);
    }

    public void setAnimation(Animation animation) {
        if (animation == null) {
            return;
        }
        this.f12856J = animation;
        animation.bdAnimation.setAnimation(this, animation);
    }

    public void setRotate(float f11) {
        while (f11 < 0.0f) {
            f11 += 360.0f;
        }
        float f12 = f11 % 360.0f;
        this.f12880r = f12;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16078b(f12);
        this.f12971f.m16146b();
    }

    public void setScale(float f11) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f12857K = f11;
        this.f12858L = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16082c(f11);
        this.f12971f.m16146b();
    }

    public void setScaleX(float f11) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f12857K = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16083d(f11);
        this.f12971f.m16146b();
    }

    public void setScaleY(float f11) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f12858L = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16085e(f11);
        this.f12971f.m16146b();
    }

    public void setToTop() {
        BmLayer bmLayer;
        this.f12886x = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || (bmLayer = this.f12971f) == null) {
            return;
        }
        BmDrawItem bmDrawItemM16139a = bmLayer.m16139a(bmIconMarker.getName());
        if (bmDrawItemM16139a != null) {
            this.f12971f.m16143a(bmDrawItemM16139a);
        }
        this.f12971f.m16145a(this.f12873k.getName(), this.f12873k);
        this.f12971f.m16146b();
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            throw new IllegalArgumentException("BDMapSDKException: the InfoWindow can not be null");
        }
        InfoWindow infoWindow2 = this.f12861O;
        if (infoWindow2 == null) {
            this.f12861O = infoWindow;
        } else {
            InfoWindow.InterfaceC4853a interfaceC4853a = this.f12862P;
            if (interfaceC4853a != null) {
                interfaceC4853a.mo14304a(infoWindow2);
            }
            m14440a(this.f12861O, infoWindow);
        }
        InfoWindow.InterfaceC4853a interfaceC4853a2 = this.f12862P;
        if (interfaceC4853a2 != null) {
            interfaceC4853a2.mo14305b(this.f12861O);
            this.f12863Q = true;
        }
    }

    /* renamed from: c */
    private int m14442c() {
        if (this.f12850D) {
            return 8;
        }
        if (this.f12849C) {
            return this.f12851E ? 1 : 2;
        }
        return 0;
    }

    public void addRichView(RichView richView) {
        BmIconMarker bmIconMarker;
        if (richView == null || (bmIconMarker = this.f12873k) == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16075a(richView.getBmRichView());
        this.f12971f.m16146b();
    }

    public void cancelAnimation() {
        Animation animation = this.f12856J;
        if (animation != null) {
            animation.bdAnimation.cancelAnimation();
        }
    }

    public float getAlpha() {
        return this.f12887y;
    }

    public float getAnchorX() {
        return this.f12876n;
    }

    public float getAnchorY() {
        return this.f12877o;
    }

    public int getEndLevel() {
        return this.f12866T;
    }

    public Point getFixedPosition() {
        return this.f12860N;
    }

    public BitmapDescriptor getIcon() {
        return this.f12870h;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f12853G;
    }

    public String getId() {
        return this.f12966a;
    }

    public InfoWindow getInfoWindow() {
        return this.f12861O;
    }

    public int getInterval() {
        return this.f12855I;
    }

    public int getPeriod() {
        return this.f12854H;
    }

    public LatLng getPosition() {
        return this.f12869g;
    }

    public int getPriority() {
        return this.f12864R;
    }

    public float getRotate() {
        return this.f12880r;
    }

    public float getScale() {
        return this.f12859M;
    }

    public float getScaleX() {
        return this.f12857K;
    }

    public float getScaleY() {
        return this.f12858L;
    }

    public int getStartLevel() {
        return this.f12865S;
    }

    public String getTitle() {
        return this.f12881s;
    }

    public TitleOptions getTitleOptions() {
        return this.f12882t;
    }

    public int getXOffset() {
        return this.f12884v;
    }

    public int getYOffset() {
        return this.f12883u;
    }

    public void hideInfoWindow() {
        InfoWindow.InterfaceC4853a interfaceC4853a = this.f12862P;
        if (interfaceC4853a != null) {
            interfaceC4853a.mo14304a(this.f12861O);
            this.f12863Q = false;
        }
        this.f12861O = null;
    }

    public void interval(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's interval must be greater than zero ");
        }
        this.f12855I = i11;
    }

    public boolean isClickable() {
        return this.f12848B;
    }

    public boolean isDraggable() {
        return this.f12879q;
    }

    public boolean isFixed() {
        return this.f12847A;
    }

    public boolean isFlat() {
        return this.f12885w;
    }

    public boolean isForceDisplay() {
        return this.f12851E;
    }

    public boolean isInfoWindowEnabled() {
        return this.f12863Q;
    }

    public boolean isJoinCollision() {
        return this.f12849C;
    }

    public boolean isPerspective() {
        return this.f12878p;
    }

    public boolean isPoiCollided() {
        return this.f12850D;
    }

    public void poiCollided(boolean z11) {
        this.f12850D = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16084d(m14442c());
        this.f12873k.m16081b((short) this.f12864R);
        this.f12971f.m16146b();
    }

    public void setAnimateType(int i11) {
        this.f12888z = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16137m(i11);
        this.f12971f.m16146b();
    }

    public void setClickable(boolean z11) {
        this.f12848B = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16114a(z11);
        this.f12971f.m16146b();
    }

    public void setDraggable(boolean z11) {
        this.f12879q = z11;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo14302c(this);
    }

    public void setEndLevel(int i11) {
        this.f12866T = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16111a(i11);
        this.f12971f.m16146b();
    }

    public void setFixedScreenPosition(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("BDMapSDKException: the screenPosition can not be null");
        }
        this.f12860N = point;
        this.f12847A = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16089h(this.f12847A ? 1 : 0);
        this.f12873k.m16086e(this.f12860N.x);
        this.f12873k.m16087f(this.f12860N.y);
        this.f12971f.m16146b();
    }

    public void setFlat(boolean z11) {
        this.f12885w = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        if (z11) {
            bmIconMarker.m16088g(3);
        } else {
            bmIconMarker.m16088g(0);
        }
        this.f12971f.m16146b();
    }

    public void setForceDisplay(boolean z11) {
        this.f12851E = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16084d(m14442c());
        this.f12873k.m16081b((short) this.f12864R);
        this.f12971f.m16146b();
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.f12870h = bitmapDescriptor;
        this.f12871i = new BmBitmapResource(bitmapDescriptor.getBitmap());
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16135a(new BmBitmapResource(this.f12870h.getBitmap()));
        this.f12971f.m16146b();
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icons can not be null");
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (arrayList.size() == 1) {
            this.f12870h = arrayList.get(0);
        } else {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (arrayList.get(i11) == null || arrayList.get(i11).f12540a == null) {
                    return;
                }
            }
            this.f12853G = (ArrayList) arrayList.clone();
            this.f12870h = null;
        }
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        if (this.f12853G != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<BitmapDescriptor> it = this.f12853G.iterator();
            while (it.hasNext()) {
                arrayList2.add(new BmBitmapResource(it.next().getBitmap()));
            }
            this.f12873k.m16135a(new BmFrameResource(arrayList2, 500, Integer.MAX_VALUE));
        } else if (this.f12870h != null) {
            bmIconMarker.m16135a(new BmBitmapResource(this.f12870h.getBitmap()));
        }
        this.f12971f.m16146b();
    }

    public void setJoinCollision(boolean z11) {
        this.f12849C = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16084d(m14442c());
        this.f12873k.m16081b((short) this.f12864R);
        this.f12971f.m16146b();
    }

    public void setLocate(int i11) {
        BmIconMarker bmIconMarker;
        this.f12875m = i11;
        if (!OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.f12873k) == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16090i(i11);
        this.f12971f.m16146b();
    }

    public void setPeriod(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's period must be greater than zero ");
        }
        this.f12854H = i11;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo14302c(this);
    }

    public void setPerspective(boolean z11) {
        this.f12878p = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16093l(this.f12878p ? 1 : 0);
        this.f12971f.m16146b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.f12869g = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12873k == null || this.f12971f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12869g);
            this.f12873k.m16074a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f12971f.m16146b();
        }
    }

    public void setPositionWithInfoWindow(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.f12869g = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else if (this.f12873k != null && this.f12971f != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12869g);
            this.f12873k.m16074a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f12971f.m16146b();
        }
        InfoWindow infoWindow = this.f12861O;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void setPriority(int i11) {
        this.f12864R = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16081b((short) i11);
        this.f12971f.m16146b();
    }

    public void setStartLevel(int i11) {
        this.f12865S = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16116b(i11);
        this.f12971f.m16146b();
    }

    public void setTitle(String str) {
        this.f12881s = str;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo14302c(this);
    }

    public void setTitleOptions(TitleOptions titleOptions) {
        if (titleOptions == null) {
            return;
        }
        this.f12882t = titleOptions;
        this.f12867U = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f12873k == null || this.f12971f == null) {
            return;
        }
        if (this.f12882t != null) {
            BmLabelUI bmLabelUI = new BmLabelUI();
            bmLabelUI.setName("titleOption");
            bmLabelUI.m16235a(this.f12882t.getText());
            if (this.f12882t.getTitleBgBitmapDescriptor() != null) {
                bmLabelUI.m16225a(new BmBitmapResource(this.f12882t.getTitleBgBitmapDescriptor().getBitmap()));
            }
            bmLabelUI.m16236e(this.f12882t.getMaxLines());
            bmLabelUI.m16224a(this.f12882t.getLeftPadding(), this.f12882t.getTopPadding(), this.f12882t.getRightPadding(), this.f12882t.getBottomPadding());
            bmLabelUI.m16223a(this.f12882t.getTitleBgColor());
            bmLabelUI.m16229d(this.f12882t.getWidth());
            bmLabelUI.m16228c(this.f12882t.getHeight());
            BmTextStyle bmTextStyle = new BmTextStyle();
            bmTextStyle.m16208d(this.f12882t.getTitleFontColor());
            bmTextStyle.m16209e(this.f12882t.getTitleFontSize());
            bmLabelUI.m16234a(bmTextStyle);
            BmRichView bmRichView = new BmRichView();
            bmRichView.m16242a(bmLabelUI);
            bmRichView.m16245b(this.f12882t.getAlign());
            this.f12873k.m16075a(bmRichView);
        }
        this.f12971f.m16146b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public void setVisible(boolean z11) {
        this.f12969d = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16118c(z11 ? 1 : 0);
        this.f12971f.m16146b();
    }

    public void setXOffset(int i11) {
        this.f12884v = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16091j(i11);
        this.f12971f.m16146b();
    }

    public void setYOffset(int i11) {
        this.f12883u = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || this.f12971f == null) {
            return;
        }
        bmIconMarker.m16092k(i11);
        this.f12971f.m16146b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public void setZIndex(int i11) {
        BmLayer bmLayer;
        this.f12968c = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f12873k;
        if (bmIconMarker == null || (bmLayer = this.f12971f) == null) {
            return;
        }
        if (bmLayer.m16139a(bmIconMarker.getName()) != null) {
            this.f12971f.m16143a(this.f12873k);
        }
        this.f12971f.m16144a(this.f12873k, (short) i11);
        this.f12971f.m16146b();
    }

    public void showSmoothMoveInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            return;
        }
        if (!infoWindow.f12747k) {
            throw new IllegalArgumentException("BDMapSDKException: the SmoothMoveInfoWindow must build with View");
        }
        if (infoWindow.f12739c == null) {
            throw new IllegalArgumentException("BDMapSDKException: the SmoothMoveInfoWindow's View can not be null");
        }
        InfoWindow infoWindow2 = this.f12861O;
        if (infoWindow2 == null) {
            this.f12861O = infoWindow;
        } else {
            m14440a(infoWindow2, infoWindow);
        }
        InfoWindow infoWindow3 = this.f12861O;
        infoWindow3.f12746j = true;
        InfoWindow.InterfaceC4853a interfaceC4853a = this.f12862P;
        if (interfaceC4853a != null) {
            interfaceC4853a.mo14305b(infoWindow3);
            this.f12863Q = true;
        }
    }

    public void startAnimation() {
        Animation animation = this.f12856J;
        if (animation != null) {
            animation.bdAnimation.startAnimation();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmIconMarker bmIconMarker = new BmIconMarker();
        this.f12873k = bmIconMarker;
        bmIconMarker.m16134a(this);
        setDrawItem(this.f12873k);
        super.toDrawItem();
        if (this.f12853G != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<BitmapDescriptor> it = this.f12853G.iterator();
            while (it.hasNext()) {
                arrayList.add(new BmBitmapResource(it.next().getBitmap()));
            }
            this.f12873k.m16135a(new BmFrameResource(arrayList, this.f12855I, Integer.MAX_VALUE));
        } else if (this.f12870h != null) {
            this.f12873k.m16135a(new BmBitmapResource(this.f12870h.getBitmap()));
        }
        LatLng latLng = this.f12869g;
        if (latLng != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            this.f12873k.m16074a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f12873k.m16090i(this.f12875m);
        this.f12873k.m16110a(this.f12887y);
        this.f12873k.m16114a(this.f12848B);
        this.f12873k.m16112a(this.f12865S, this.f12866T);
        this.f12873k.m16109a((short) this.f12968c);
        this.f12873k.m16082c(this.f12859M);
        this.f12873k.m16083d(this.f12857K);
        this.f12873k.m16085e(this.f12858L);
        this.f12873k.m16091j(this.f12884v);
        this.f12873k.m16092k(this.f12883u);
        this.f12873k.m16078b(this.f12880r);
        this.f12873k.m16137m(this.f12888z);
        this.f12873k.m16076a(this.f12966a);
        Point point = this.f12860N;
        if (point != null) {
            this.f12873k.m16086e(point.x);
            this.f12873k.m16087f(this.f12860N.y);
        }
        this.f12873k.m16109a((short) this.f12968c);
        this.f12873k.m16089h(this.f12847A ? 1 : 0);
        this.f12873k.m16093l(this.f12878p ? 1 : 0);
        this.f12873k.m16084d(m14442c());
        this.f12873k.m16081b((short) this.f12864R);
        if (this.f12885w) {
            this.f12873k.m16088g(3);
        } else {
            this.f12873k.m16088g(0);
        }
        if (this.f12882t != null) {
            BmLabelUI bmLabelUI = new BmLabelUI();
            bmLabelUI.setName("titleOption");
            bmLabelUI.m16235a(this.f12882t.getText());
            if (this.f12882t.getTitleBgBitmapDescriptor() != null) {
                bmLabelUI.m16225a(new BmBitmapResource(this.f12882t.getTitleBgBitmapDescriptor().getBitmap()));
            }
            bmLabelUI.m16236e(this.f12882t.getMaxLines());
            bmLabelUI.m16224a(this.f12882t.getLeftPadding(), this.f12882t.getTopPadding(), this.f12882t.getRightPadding(), this.f12882t.getBottomPadding());
            bmLabelUI.m16223a(this.f12882t.getTitleBgColor());
            bmLabelUI.m16229d(this.f12882t.getWidth());
            bmLabelUI.m16228c(this.f12882t.getHeight());
            BmTextStyle bmTextStyle = new BmTextStyle();
            bmTextStyle.m16208d(this.f12882t.getTitleFontColor());
            bmTextStyle.m16209e(this.f12882t.getTitleFontSize());
            bmLabelUI.m16234a(bmTextStyle);
            BmRichView bmRichView = new BmRichView();
            bmRichView.m16242a(bmLabelUI);
            bmRichView.m16245b(this.f12882t.getAlign());
            this.f12873k.m16075a(bmRichView);
        }
        RichView richView = this.f12874l;
        if (richView != null) {
            this.f12873k.m16075a(richView.getBmRichView());
        }
        return this.f12873k;
    }

    public void updateInfoWindowBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        InfoWindow infoWindow = this.f12861O;
        if (infoWindow == null || infoWindow.f12748l) {
            return;
        }
        infoWindow.setBitmapDescriptor(bitmapDescriptor);
    }

    public void updateInfoWindowPosition(LatLng latLng) {
        InfoWindow infoWindow = this.f12861O;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void updateInfoWindowView(View view) {
        InfoWindow infoWindow = this.f12861O;
        if (infoWindow == null || !infoWindow.f12747k) {
            return;
        }
        infoWindow.setView(view);
    }

    public void updateInfoWindowYOffset(int i11) {
        InfoWindow infoWindow = this.f12861O;
        if (infoWindow != null) {
            infoWindow.setYOffset(i11);
        }
    }

    public Marker() {
        this.type = EnumC4987d.marker;
    }

    public void setAnimation(Animation animation, TypeEvaluator typeEvaluator) {
        if (animation != null) {
            this.f12856J = animation;
            animation.bdAnimation.setTypeEvaluator(typeEvaluator);
            this.f12856J.bdAnimation.setAnimation(this, animation);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) throws NoSuchAlgorithmException {
        super.mo14229a(bundle);
        Bundle bundle2 = new Bundle();
        BitmapDescriptor bitmapDescriptor = this.f12870h;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.m14340a());
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12869g);
        bundle.putInt("animatetype", this.f12888z);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("perspective", this.f12878p ? 1 : 0);
        bundle.putFloat("anchor_x", this.f12876n);
        bundle.putFloat("anchor_y", this.f12877o);
        bundle.putFloat("rotate", this.f12880r);
        bundle.putInt("y_offset", this.f12883u);
        bundle.putInt("x_offset", this.f12884v);
        bundle.putInt("isflat", this.f12885w ? 1 : 0);
        bundle.putInt("istop", this.f12886x ? 1 : 0);
        bundle.putInt("period", this.f12854H);
        bundle.putFloat("alpha", this.f12887y);
        bundle.putInt("m_height", this.f12852F);
        bundle.putFloat("scaleX", this.f12857K);
        bundle.putFloat("scaleY", this.f12858L);
        bundle.putInt("isClickable", this.f12848B ? 1 : 0);
        bundle.putInt("priority", this.f12864R);
        bundle.putInt("isJoinCollision", this.f12849C ? 1 : 0);
        bundle.putInt("isForceDisplay", this.f12851E ? 1 : 0);
        bundle.putInt("startLevel", this.f12865S);
        bundle.putInt("endLevel", this.f12866T);
        Point point = this.f12860N;
        if (point != null) {
            bundle.putInt("fix_x", point.x);
            bundle.putInt("fix_y", this.f12860N.y);
        }
        bundle.putInt("isfixed", this.f12847A ? 1 : 0);
        ArrayList<BitmapDescriptor> arrayList = this.f12853G;
        if (arrayList != null && arrayList.size() > 0) {
            m14441a(this.f12853G, bundle);
        }
        bundle2.putBundle(RemoteMessageConst.MessageBody.PARAM, bundle);
        TitleOptions titleOptions = this.f12882t;
        if (titleOptions != null) {
            bundle.putBundle("m_title", titleOptions.m14523a());
        }
        bundle.putInt("update", this.f12867U);
        bundle.putInt("poi_collied", this.f12850D ? 1 : 0);
        return bundle;
    }

    public void showInfoWindow() {
        LatLng latLng;
        InfoWindowAdapter infoWindowAdapter = this.f12868V;
        if (infoWindowAdapter == null) {
            Log.e("BDMapSDKException", "Marker showInfoWindow InfoWindowAdapter listener can not be null");
            return;
        }
        InfoWindow infoWindow = infoWindowAdapter.getInfoWindow(this);
        if (infoWindow == null) {
            View infoWindowView = this.f12868V.getInfoWindowView(this);
            int infoWindowViewYOffset = this.f12868V.getInfoWindowViewYOffset();
            if (infoWindowView != null && (latLng = this.f12869g) != null) {
                infoWindow = new InfoWindow(infoWindowView, latLng, infoWindowViewYOffset);
            }
        }
        if (infoWindow != null) {
            InfoWindow infoWindow2 = this.f12861O;
            if (infoWindow2 == null) {
                this.f12861O = infoWindow;
            } else {
                InfoWindow.InterfaceC4853a interfaceC4853a = this.f12862P;
                if (interfaceC4853a != null) {
                    interfaceC4853a.mo14304a(infoWindow2);
                }
                m14440a(this.f12861O, infoWindow);
            }
            InfoWindow.InterfaceC4853a interfaceC4853a2 = this.f12862P;
            if (interfaceC4853a2 != null) {
                interfaceC4853a2.mo14305b(this.f12861O);
                this.f12863Q = true;
            }
        }
    }

    /* renamed from: a */
    private void m14441a(ArrayList<BitmapDescriptor> arrayList, Bundle bundle) throws NoSuchAlgorithmException {
        int i11;
        MessageDigest messageDigest;
        ArrayList arrayList2 = new ArrayList();
        Iterator<BitmapDescriptor> it = arrayList.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            BitmapDescriptor next = it.next();
            ParcelItem parcelItem = new ParcelItem();
            Bundle bundle2 = new Bundle();
            Bitmap bitmap = next.f12540a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            bundle2.putByteArray("image_data", bArrArray);
            bundle2.putInt("image_width", bitmap.getWidth());
            bundle2.putInt("image_height", bitmap.getHeight());
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e11) {
                e11.printStackTrace();
                messageDigest = null;
            }
            if (messageDigest != null) {
                messageDigest.update(bArrArray, 0, bArrArray.length);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder("");
                while (i11 < bArrDigest.length) {
                    sb2.append(Integer.toString((bArrDigest[i11] & 255) + 256, 16).substring(1));
                    i11++;
                }
                bundle2.putString("image_hashcode", sb2.toString());
            }
            parcelItem.setBundle(bundle2);
            arrayList2.add(parcelItem);
        }
        if (arrayList2.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList2.size()];
            while (i11 < arrayList2.size()) {
                parcelItemArr[i11] = (ParcelItem) arrayList2.get(i11);
                i11++;
            }
            bundle.putParcelableArray("icons", parcelItemArr);
        }
    }
}
