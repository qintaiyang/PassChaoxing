package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Bundle;
import com.baidu.mapapi.map.bmsdk.p149ui.RichView;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MarkerOptions extends OverlayOptions {

    /* renamed from: A */
    private InfoWindow f12889A;

    /* renamed from: H */
    int f12896H;

    /* renamed from: J */
    Bundle f12898J;

    /* renamed from: a */
    private LatLng f12899a;

    /* renamed from: b */
    private BitmapDescriptor f12900b;

    /* renamed from: c */
    private BmDrawableResource f12901c;

    /* renamed from: f */
    private RichView f12904f;

    /* renamed from: j */
    private float f12908j;

    /* renamed from: k */
    private TitleOptions f12909k;

    /* renamed from: l */
    private String f12910l;

    /* renamed from: m */
    private int f12911m;

    /* renamed from: n */
    private int f12912n;

    /* renamed from: p */
    private ArrayList<BitmapDescriptor> f12914p;

    /* renamed from: y */
    private Point f12923y;

    /* renamed from: d */
    private float f12902d = 0.5f;

    /* renamed from: e */
    private int f12903e = 2;

    /* renamed from: g */
    private float f12905g = 1.0f;

    /* renamed from: h */
    private boolean f12906h = true;

    /* renamed from: i */
    private boolean f12907i = false;

    /* renamed from: o */
    private boolean f12913o = false;

    /* renamed from: q */
    private int f12915q = 20;

    /* renamed from: r */
    private int f12916r = 160;

    /* renamed from: s */
    private float f12917s = 1.0f;

    /* renamed from: t */
    private float f12918t = 1.0f;

    /* renamed from: u */
    private float f12919u = 1.0f;

    /* renamed from: v */
    private int f12920v = 0;

    /* renamed from: w */
    private int f12921w = MarkerAnimateType.none.ordinal();

    /* renamed from: x */
    private boolean f12922x = false;

    /* renamed from: z */
    private boolean f12924z = true;

    /* renamed from: B */
    private int f12890B = Integer.MAX_VALUE;

    /* renamed from: C */
    private boolean f12891C = false;

    /* renamed from: D */
    private int f12892D = 4;

    /* renamed from: E */
    private int f12893E = 22;

    /* renamed from: F */
    private boolean f12894F = false;

    /* renamed from: G */
    private boolean f12895G = false;

    /* renamed from: I */
    boolean f12897I = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MarkerAnimateType {
        none,
        drop,
        grow,
        jump
    }

    public MarkerOptions alpha(float f11) {
        if (f11 < 0.0f || f11 > 1.0f) {
            this.f12919u = 1.0f;
            return this;
        }
        this.f12919u = f11;
        return this;
    }

    public MarkerOptions anchor(float f11, float f12) {
        if (f11 >= 0.0f && f11 <= 1.0f && f12 >= 0.0f && f12 <= 1.0f) {
            this.f12902d = f11;
            this.f12905g = f12;
        }
        return this;
    }

    public MarkerOptions rotate(float f11) {
        while (f11 < 0.0f) {
            f11 += 360.0f;
        }
        this.f12908j = f11 % 360.0f;
        return this;
    }

    public MarkerOptions scaleX(float f11) {
        if (f11 < 0.0f) {
            return this;
        }
        this.f12917s = f11;
        return this;
    }

    public MarkerOptions scaleY(float f11) {
        if (f11 < 0.0f) {
            return this;
        }
        this.f12918t = f11;
        return this;
    }

    public MarkerOptions animateType(MarkerAnimateType markerAnimateType) {
        if (markerAnimateType == null) {
            markerAnimateType = MarkerAnimateType.none;
        }
        this.f12921w = markerAnimateType.ordinal();
        return this;
    }

    public MarkerOptions clickable(boolean z11) {
        this.f12924z = z11;
        return this;
    }

    public MarkerOptions draggable(boolean z11) {
        this.f12907i = z11;
        return this;
    }

    public MarkerOptions endLevel(int i11) {
        this.f12893E = i11;
        return this;
    }

    public MarkerOptions extraInfo(Bundle bundle) {
        this.f12898J = bundle;
        return this;
    }

    public MarkerOptions fixedScreenPosition(Point point) {
        this.f12923y = point;
        this.f12922x = true;
        return this;
    }

    public MarkerOptions flat(boolean z11) {
        this.f12913o = z11;
        return this;
    }

    public float getAlpha() {
        return this.f12919u;
    }

    public float getAnchorX() {
        return this.f12902d;
    }

    public float getAnchorY() {
        return this.f12905g;
    }

    public MarkerAnimateType getAnimateType() {
        int i11 = this.f12921w;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? MarkerAnimateType.none : MarkerAnimateType.jump : MarkerAnimateType.grow : MarkerAnimateType.drop;
    }

    public int getEndLevel() {
        return this.f12893E;
    }

    public Bundle getExtraInfo() {
        return this.f12898J;
    }

    public boolean getForceDisPlay() {
        return this.f12891C;
    }

    public int getHeight() {
        return this.f12920v;
    }

    public BitmapDescriptor getIcon() {
        return this.f12900b;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f12914p;
    }

    public int getInterval() {
        return this.f12916r;
    }

    public boolean getIsClickable() {
        return this.f12924z;
    }

    public boolean getJoinCollision() {
        return this.f12894F;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Marker marker = new Marker();
        marker.f12969d = this.f12897I;
        marker.f12968c = this.f12896H;
        marker.f12970e = this.f12898J;
        LatLng latLng = this.f12899a;
        if (latLng == null) {
            throw new IllegalStateException("BDMapSDKException: when you add marker, you must set the position");
        }
        marker.f12869g = latLng;
        BitmapDescriptor bitmapDescriptor = this.f12900b;
        if (bitmapDescriptor == null && this.f12914p == null) {
            throw new IllegalStateException("BDMapSDKException: when you add marker, you must set the icon or icons");
        }
        marker.f12870h = bitmapDescriptor;
        marker.f12872j = this.f12901c;
        marker.f12874l = this.f12904f;
        marker.f12876n = this.f12902d;
        marker.f12877o = this.f12905g;
        marker.f12875m = this.f12903e;
        marker.f12878p = this.f12906h;
        marker.f12879q = this.f12907i;
        marker.f12880r = this.f12908j;
        marker.f12882t = this.f12909k;
        marker.f12883u = this.f12911m;
        marker.f12884v = this.f12912n;
        marker.f12885w = this.f12913o;
        marker.f12853G = this.f12914p;
        marker.f12854H = this.f12915q;
        marker.f12855I = this.f12916r;
        marker.f12887y = this.f12919u;
        marker.f12852F = this.f12920v;
        marker.f12857K = this.f12917s;
        marker.f12858L = this.f12918t;
        marker.f12888z = this.f12921w;
        marker.f12847A = this.f12922x;
        marker.f12861O = this.f12889A;
        marker.f12848B = this.f12924z;
        marker.f12864R = this.f12890B;
        marker.f12851E = this.f12891C;
        marker.f12865S = this.f12892D;
        marker.f12866T = this.f12893E;
        marker.f12849C = this.f12894F;
        marker.f12850D = this.f12895G;
        Point point = this.f12923y;
        if (point != null) {
            marker.f12860N = point;
        }
        return marker;
    }

    public int getPeriod() {
        return this.f12915q;
    }

    public LatLng getPosition() {
        return this.f12899a;
    }

    public int getPriority() {
        return this.f12890B;
    }

    public float getRotate() {
        return this.f12908j;
    }

    public int getStartLevel() {
        return this.f12892D;
    }

    @Deprecated
    public String getTitle() {
        return this.f12910l;
    }

    public TitleOptions getTitleOptions() {
        return this.f12909k;
    }

    public int getZIndex() {
        return this.f12896H;
    }

    public MarkerOptions height(int i11) {
        if (i11 < 0) {
            this.f12920v = 0;
            return this;
        }
        this.f12920v = i11;
        return this;
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.f12900b = bitmapDescriptor;
        return this;
    }

    public MarkerOptions icons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icons can not be null");
        }
        if (arrayList.size() != 0) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (arrayList.get(i11) != null && arrayList.get(i11).f12540a != null) {
                }
            }
            this.f12914p = arrayList;
            return this;
        }
        return this;
    }

    public MarkerOptions infoWindow(InfoWindow infoWindow) {
        this.f12889A = infoWindow;
        return this;
    }

    public MarkerOptions interval(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's interval must be greater than zero ");
        }
        this.f12916r = i11;
        return this;
    }

    public boolean isDraggable() {
        return this.f12907i;
    }

    public boolean isFlat() {
        return this.f12913o;
    }

    public MarkerOptions isForceDisPlay(boolean z11) {
        this.f12891C = z11;
        return this;
    }

    public MarkerOptions isJoinCollision(boolean z11) {
        this.f12894F = z11;
        return this;
    }

    public boolean isPerspective() {
        return this.f12906h;
    }

    public boolean isPoiCollided() {
        return this.f12895G;
    }

    public boolean isVisible() {
        return this.f12897I;
    }

    public MarkerOptions period(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's period must be greater than zero ");
        }
        this.f12915q = i11;
        return this;
    }

    public MarkerOptions perspective(boolean z11) {
        this.f12906h = z11;
        return this;
    }

    public MarkerOptions poiCollided(boolean z11) {
        this.f12895G = z11;
        return this;
    }

    public MarkerOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.f12899a = latLng;
        return this;
    }

    public MarkerOptions priority(int i11) {
        this.f12890B = i11;
        return this;
    }

    public MarkerOptions richView(RichView richView) {
        this.f12904f = richView;
        return this;
    }

    public MarkerOptions setDrawableResource(BmDrawableResource bmDrawableResource) {
        this.f12901c = bmDrawableResource;
        return this;
    }

    public MarkerOptions setLocate(int i11) {
        this.f12903e = i11;
        return this;
    }

    public MarkerOptions startLevel(int i11) {
        this.f12892D = i11;
        return this;
    }

    public MarkerOptions title(String str) {
        this.f12910l = str;
        return this;
    }

    public MarkerOptions titleOptions(TitleOptions titleOptions) {
        this.f12902d = 0.5f;
        this.f12905g = 0.0f;
        this.f12909k = titleOptions;
        return this;
    }

    public MarkerOptions visible(boolean z11) {
        this.f12897I = z11;
        return this;
    }

    public MarkerOptions xOffset(int i11) {
        this.f12912n = i11;
        return this;
    }

    public MarkerOptions yOffset(int i11) {
        this.f12911m = i11;
        return this;
    }

    public MarkerOptions zIndex(int i11) {
        this.f12896H = i11;
        return this;
    }
}
