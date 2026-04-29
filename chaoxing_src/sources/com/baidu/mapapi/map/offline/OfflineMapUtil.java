package com.baidu.mapapi.map.offline;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.C4993j;
import com.baidu.mapsdkplatform.comapi.map.C4995l;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class OfflineMapUtil {
    public static MKOLSearchRecord getSearchRecordFromLocalCityInfo(C4993j c4993j) {
        if (c4993j == null) {
            return null;
        }
        MKOLSearchRecord mKOLSearchRecord = new MKOLSearchRecord();
        mKOLSearchRecord.cityID = c4993j.f14076a;
        mKOLSearchRecord.cityName = c4993j.f14077b;
        mKOLSearchRecord.cityType = c4993j.f14079d;
        long j11 = 0;
        if (c4993j.m15076a() != null) {
            ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
            Iterator<C4993j> it = c4993j.m15076a().iterator();
            while (it.hasNext()) {
                arrayList.add(getSearchRecordFromLocalCityInfo(it.next()));
                j11 += r5.f14078c;
                mKOLSearchRecord.childCities = arrayList;
            }
        }
        if (mKOLSearchRecord.cityType == 1) {
            mKOLSearchRecord.dataSize = j11;
            return mKOLSearchRecord;
        }
        mKOLSearchRecord.dataSize = c4993j.f14078c;
        return mKOLSearchRecord;
    }

    public static MKOLUpdateElement getUpdatElementFromLocalMapElement(C4995l c4995l) {
        if (c4995l == null) {
            return null;
        }
        MKOLUpdateElement mKOLUpdateElement = new MKOLUpdateElement();
        mKOLUpdateElement.cityID = c4995l.f14086a;
        mKOLUpdateElement.cityName = c4995l.f14087b;
        GeoPoint geoPoint = c4995l.f14092g;
        if (geoPoint != null) {
            mKOLUpdateElement.geoPt = CoordUtil.mc2ll(geoPoint);
        }
        mKOLUpdateElement.level = c4995l.f14090e;
        int i11 = c4995l.f14094i;
        mKOLUpdateElement.ratio = i11;
        int i12 = c4995l.f14093h;
        mKOLUpdateElement.serversize = i12;
        if (i11 == 100) {
            mKOLUpdateElement.size = i12;
        } else {
            mKOLUpdateElement.size = (i12 / 100) * i11;
        }
        mKOLUpdateElement.status = c4995l.f14097l;
        mKOLUpdateElement.update = c4995l.f14095j;
        return mKOLUpdateElement;
    }
}
