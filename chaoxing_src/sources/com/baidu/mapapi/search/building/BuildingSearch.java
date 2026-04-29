package com.baidu.mapapi.search.building;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C4914a;
import com.baidu.platform.core.building.C5265b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BuildingSearch extends C4914a {

    /* renamed from: b */
    private boolean f13408b = false;

    /* renamed from: a */
    private final C5265b f13407a = new C5265b();

    public void destroy() {
        if (this.f13408b) {
            return;
        }
        this.f13408b = true;
        this.f13407a.destroy();
        BMapManager.destroy();
    }

    public boolean requestBuilding(BuildingSearchOption buildingSearchOption) {
        if (this.f13407a == null) {
            throw new IllegalStateException("BDMapSDKException: BuildingSearch is null, please call newInstance() first.");
        }
        if (buildingSearchOption == null || buildingSearchOption.getLatLng() == null) {
            throw new IllegalStateException("BDMapSDKException: option or location can not be null");
        }
        return this.f13407a.searchBuilding(buildingSearchOption);
    }

    public void setOnGetBuildingSearchResultListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        C5265b c5265b = this.f13407a;
        if (c5265b == null) {
            throw new IllegalStateException("BDMapSDKException: BuildingSearch is null, please call newInstance first.");
        }
        if (onGetBuildingSearchResultListener == null) {
            throw new IllegalArgumentException("BDMapSDKException: listener can not be null");
        }
        c5265b.setOnBuildingSearchListener(onGetBuildingSearchResultListener);
    }

    public static BuildingSearch newInstance() {
        BMapManager.init();
        return new BuildingSearch();
    }
}
