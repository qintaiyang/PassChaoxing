package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.map.Prism;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapsdkplatform.comapi.map.C5003t;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Building extends Prism {

    /* renamed from: p */
    BuildingInfo f12543p;

    /* renamed from: s */
    int f12546s;

    /* renamed from: v */
    BitmapDescriptor f12549v;

    /* renamed from: x */
    int f12551x;

    /* renamed from: y */
    boolean f12552y;

    /* renamed from: q */
    float f12544q = 0.0f;

    /* renamed from: r */
    float f12545r = 0.0f;

    /* renamed from: t */
    int f12547t = 0;

    /* renamed from: u */
    boolean f12548u = false;

    /* renamed from: w */
    Prism.AnimateType f12550w = Prism.AnimateType.AnimateNormal;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimateType {
        AnimateSlow,
        AnimateNormal,
        AnimateFast
    }

    public void setFloorColor(int i11) {
        this.f12548u = true;
        this.f12547t = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f13078o == null || this.f12971f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        BmSurfaceStyle bmSurfaceStyle2 = new BmSurfaceStyle();
        bmSurfaceStyle.m16202a(this.f12547t);
        bmSurfaceStyle2.m16202a(this.f12547t);
        if (this.f12549v != null) {
            bmSurfaceStyle.m16203a(new BmBitmapResource(this.f12549v.getBitmap()));
        }
        this.f13078o.m16182e(this.f12548u);
        this.f13078o.m16171b(bmSurfaceStyle2);
        this.f13078o.m16168a(bmSurfaceStyle);
        this.f12971f.m16146b();
    }

    public Prism.AnimateType getBuildingFloorAnimateType() {
        return this.f12550w;
    }

    public int getBuildingId() {
        return this.f12546s;
    }

    public BuildingInfo getBuildingInfo() {
        return this.f12543p;
    }

    public int getFloorColor() {
        return this.f12547t;
    }

    public float getFloorHeight() {
        return this.f12544q;
    }

    public BitmapDescriptor getFloorSideTextureImage() {
        return this.f12549v;
    }

    @Override // com.baidu.mapapi.map.Prism
    public float getHeight() {
        return this.f13070g;
    }

    @Override // com.baidu.mapapi.map.Prism
    public List<LatLng> getPoints() {
        return this.f13073j;
    }

    public int getShowLevel() {
        return this.f12551x;
    }

    @Override // com.baidu.mapapi.map.Prism
    public int getSideFaceColor() {
        return this.f13076m;
    }

    @Override // com.baidu.mapapi.map.Prism
    public int getTopFaceColor() {
        return this.f13075l;
    }

    public boolean isAnimation() {
        return this.f12552y;
    }

    public void setAnimation(boolean z11) {
        BmPrism bmPrism;
        this.f12552y = z11;
        if (!OverlayUtil.isOverlayUpgrade() || (bmPrism = this.f13078o) == null || this.f12971f == null) {
            return;
        }
        bmPrism.m16176c(z11);
        this.f12971f.m16146b();
    }

    public void setBuildingFloorAnimateType(Prism.AnimateType animateType) {
        this.f12550w = animateType;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPrism bmPrism = this.f13078o;
        if (bmPrism == null || this.f12971f == null) {
            return;
        }
        bmPrism.m16181e(this.f12550w.ordinal());
        this.f12971f.m16146b();
    }

    public void setBuildingInfo(BuildingInfo buildingInfo) {
        if (buildingInfo == null) {
            return;
        }
        this.f12543p = buildingInfo;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPrism bmPrism = this.f13078o;
        if (bmPrism == null || this.f12971f == null) {
            return;
        }
        bmPrism.m16174c();
        float height = this.f12543p.getHeight();
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = new C5003t().m15118d(this.f12543p.getGeom()).iterator();
        while (it.hasNext()) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
            arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f13074k.m16124a(arrayList);
        this.f13078o.m16169a(this.f13074k);
        this.f13078o.m16175c(height);
        this.f12971f.m16146b();
    }

    public void setFloorHeight(float f11) {
        BuildingInfo buildingInfo = this.f12543p;
        if (buildingInfo == null) {
            return;
        }
        if (f11 < 0.0f) {
            this.f12545r = this.f12544q;
            this.f12544q = 0.0f;
            return;
        }
        if (f11 > buildingInfo.getHeight()) {
            this.f12545r = this.f12544q;
            this.f12544q = this.f12543p.getHeight();
            return;
        }
        this.f12545r = this.f12544q;
        this.f12544q = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        BmPrism bmPrism = this.f13078o;
        if (bmPrism == null || this.f12971f == null) {
            return;
        }
        bmPrism.m16172b(this.f12544q);
        this.f13078o.m16178d(this.f12545r);
        this.f12971f.m16146b();
    }

    public void setFloorSideTextureImage(BitmapDescriptor bitmapDescriptor) {
        this.f12549v = bitmapDescriptor;
        this.f12548u = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        if (this.f13078o == null || this.f12971f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m16202a(this.f12547t);
        if (this.f12549v != null) {
            bmSurfaceStyle.m16203a(new BmBitmapResource(this.f12549v.getBitmap()));
        }
        this.f13078o.m16168a(bmSurfaceStyle);
        this.f13078o.m16182e(this.f12548u);
        this.f12971f.m16146b();
    }

    public void setShowLevel(int i11) {
        this.f12551x = i11;
    }

    @Override // com.baidu.mapapi.map.Prism, com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmPrism bmPrism = new BmPrism();
        this.f13078o = bmPrism;
        bmPrism.m16167a(this);
        setDrawItem(this.f13078o);
        super.toDrawItem();
        this.f13074k = new BmGeoElement();
        BuildingInfo buildingInfo = this.f12543p;
        if (buildingInfo != null) {
            this.f13078o.m16175c(buildingInfo.getHeight());
            this.f13078o.m16180d(true);
            this.f13078o.m16176c(this.f12552y);
            this.f13078o.m16116b(this.f12551x);
            BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
            BmSurfaceStyle bmSurfaceStyle2 = new BmSurfaceStyle();
            if (this.f12549v != null) {
                bmSurfaceStyle.m16203a(new BmBitmapResource(this.f12549v.getBitmap()));
            }
            bmSurfaceStyle.m16202a(this.f12547t);
            bmSurfaceStyle2.m16202a(this.f12547t);
            this.f13078o.m16182e(this.f12548u);
            this.f13078o.m16178d(this.f12545r);
            this.f13078o.m16168a(bmSurfaceStyle);
            this.f13078o.m16171b(bmSurfaceStyle2);
            this.f13078o.m16172b(this.f12544q);
            this.f13078o.m16181e(this.f12550w.ordinal());
            this.f13078o.m16179d(1);
            ArrayList arrayList = new ArrayList();
            Iterator<LatLng> it = new C5003t().m15118d(this.f12543p.getGeom()).iterator();
            while (it.hasNext()) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            }
            this.f13074k.m16124a(arrayList);
            this.f13078o.m16169a(this.f13074k);
        }
        int iHashCode = hashCode();
        this.f12546s = iHashCode;
        this.f13078o.m16170a(String.valueOf(iHashCode));
        return this.f13078o;
    }

    public Building() {
        this.type = EnumC4987d.prism;
    }

    @Override // com.baidu.mapapi.map.Prism, com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        int i11;
        super.mo14229a(bundle);
        if (this.f12543p != null) {
            bundle.putDouble("m_height", r0.getHeight());
            bundle.putString("encodedPoints", this.f12543p.getGeom());
            bundle.putInt("encodePointType", EncodePointType.BUILDINGINFO.ordinal());
            bundle.putInt("m_showLevel", this.f12551x);
            bundle.putInt("m_isAnimation", this.f12552y ? 1 : 0);
            bundle.putInt("m_has_floor", this.f12548u ? 1 : 0);
            bundle.putFloat("m_floor_height", this.f12544q);
            bundle.putFloat("m_last_floor_height", this.f12545r);
            Overlay.m14452a(this.f12547t, bundle);
            if (this.f12549v != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putBundle("image_info", this.f12549v.m14340a());
                bundle.putBundle("m_floor_image", bundle2);
            }
            bundle.putInt("m_buildingFloorAnimateType", this.f12550w.ordinal());
        }
        if (this.f12543p != null) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        bundle.putInt("m_isBuilding", i11);
        int iHashCode = hashCode();
        this.f12546s = iHashCode;
        bundle.putInt("buildingId", iHashCode);
        return bundle;
    }
}
