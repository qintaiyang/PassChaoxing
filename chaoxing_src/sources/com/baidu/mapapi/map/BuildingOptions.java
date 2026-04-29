package com.baidu.mapapi.map;

import com.baidu.mapapi.map.Prism;
import com.baidu.mapapi.search.core.BuildingInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BuildingOptions extends PrismOptions {

    /* renamed from: j */
    private int f12556j;

    /* renamed from: k */
    private BitmapDescriptor f12557k;

    /* renamed from: m */
    private BuildingInfo f12559m;

    /* renamed from: h */
    private float f12554h = 0.0f;

    /* renamed from: i */
    private boolean f12555i = false;

    /* renamed from: l */
    private Prism.AnimateType f12558l = Prism.AnimateType.AnimateNormal;

    /* renamed from: n */
    private boolean f12560n = true;

    /* renamed from: o */
    boolean f12561o = true;

    public BuildingOptions setFloorColor(int i11) {
        this.f12555i = true;
        this.f12556j = i11;
        return this;
    }

    public BuildingOptions setFloorSideTextureImage(BitmapDescriptor bitmapDescriptor) {
        this.f12555i = true;
        this.f12557k = bitmapDescriptor;
        return this;
    }

    public Prism.AnimateType getBuildingFloorAnimateType() {
        return this.f12558l;
    }

    public BuildingInfo getBuildingInfo() {
        return this.f12559m;
    }

    public int getFloorColor() {
        return this.f12556j;
    }

    public float getFloorHeight() {
        return this.f12554h;
    }

    public BitmapDescriptor getFloorSideTextureImage() {
        return this.f12557k;
    }

    @Override // com.baidu.mapapi.map.PrismOptions, com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Building building = new Building();
        building.f12969d = this.f12561o;
        building.f13077n = getCustomSideImage();
        building.f13070g = getHeight();
        building.f13076m = getSideFaceColor();
        building.f13075l = getTopFaceColor();
        building.f12552y = this.f12560n;
        building.f12551x = this.f13086g;
        BuildingInfo buildingInfo = this.f12559m;
        building.f12543p = buildingInfo;
        if (buildingInfo != null) {
            building.f13071h = buildingInfo.getGeom();
            building.f13072i = EncodePointType.BUILDINGINFO.ordinal();
        }
        building.f12548u = this.f12555i;
        building.f12544q = this.f12554h;
        building.f12547t = this.f12556j;
        building.f12549v = this.f12557k;
        building.f12550w = this.f12558l;
        return building;
    }

    public boolean isAnimation() {
        return this.f12560n;
    }

    public BuildingOptions setAnimation(boolean z11) {
        this.f12560n = z11;
        return this;
    }

    public BuildingOptions setBuildingFloorAnimateType(Prism.AnimateType animateType) {
        this.f12558l = animateType;
        return this;
    }

    public BuildingOptions setBuildingInfo(BuildingInfo buildingInfo) {
        this.f12559m = buildingInfo;
        return this;
    }

    public BuildingOptions setFloorHeight(float f11) {
        BuildingInfo buildingInfo = this.f12559m;
        if (buildingInfo == null) {
            return this;
        }
        if (f11 < 0.0f) {
            this.f12554h = 0.0f;
            return this;
        }
        if (f11 > buildingInfo.getHeight()) {
            this.f12554h = this.f12559m.getHeight();
            return this;
        }
        this.f12554h = f11;
        return this;
    }
}
