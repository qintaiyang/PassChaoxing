package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface IRoutePlanSearch {
    boolean bikingSearch(BikingRoutePlanOption bikingRoutePlanOption);

    void destroy();

    boolean drivingSearch(DrivingRoutePlanOption drivingRoutePlanOption);

    boolean masstransitSearch(MassTransitRoutePlanOption massTransitRoutePlanOption);

    void setOnGetRoutePlanResultListener(OnGetRoutePlanResultListener onGetRoutePlanResultListener);

    boolean transitSearch(TransitRoutePlanOption transitRoutePlanOption);

    boolean walkingIndoorSearch(IndoorRoutePlanOption indoorRoutePlanOption);

    boolean walkingSearch(WalkingRoutePlanOption walkingRoutePlanOption);
}
