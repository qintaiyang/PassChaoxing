package com.baidu.mapapi.navi;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WayPoint {

    /* renamed from: a */
    private List<WayPointInfo> f13399a;

    public List<WayPointInfo> getViaPoints() {
        return this.f13399a;
    }

    public WayPoint(List<WayPointInfo> list) {
        if (list == null) {
            return;
        }
        this.f13399a = list;
    }
}
