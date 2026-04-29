package com.baidu.mapapi.map.offline;

import com.baidu.mapsdkplatform.comapi.map.C4988e;
import com.baidu.mapsdkplatform.comapi.map.C4993j;
import com.baidu.mapsdkplatform.comapi.map.C4994k;
import com.baidu.mapsdkplatform.comapi.map.C4995l;
import com.baidu.mapsdkplatform.comapi.map.C4996m;
import com.baidu.mapsdkplatform.comapi.map.InterfaceC4997n;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MKOfflineMap {
    public static final int TYPE_DOWNLOAD_UPDATE = 0;
    public static final int TYPE_NETWORK_ERROR = 2;
    public static final int TYPE_NEW_OFFLINE = 6;
    public static final int TYPE_VER_UPDATE = 4;

    /* renamed from: a */
    private C4994k f13322a;

    /* renamed from: b */
    private MKOfflineMapListener f13323b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.offline.MKOfflineMap$a */
    public class C4887a implements InterfaceC4997n {
        @Override // com.baidu.mapsdkplatform.comapi.map.InterfaceC4997n
        /* renamed from: a */
        public void mo14565a(int i11, int i12) {
            if (i11 == 4) {
                ArrayList<MKOLUpdateElement> allUpdateInfo = MKOfflineMap.this.getAllUpdateInfo();
                if (allUpdateInfo != null) {
                    for (MKOLUpdateElement mKOLUpdateElement : allUpdateInfo) {
                        if (mKOLUpdateElement.update) {
                            MKOfflineMap.this.f13323b.onGetOfflineMapState(4, mKOLUpdateElement.cityID);
                        }
                    }
                    return;
                }
                return;
            }
            if (i11 == 6) {
                MKOfflineMap.this.f13323b.onGetOfflineMapState(6, i12);
                return;
            }
            if (i11 == 8) {
                MKOfflineMap.this.f13323b.onGetOfflineMapState(0, i12 >> 8);
            } else if (i11 == 10) {
                MKOfflineMap.this.f13323b.onGetOfflineMapState(2, i12);
            } else {
                if (i11 != 12) {
                    return;
                }
                MKOfflineMap.this.f13322a.m15086a(true, false);
            }
        }

        public C4887a() {
        }
    }

    @Deprecated
    public int importOfflineData() {
        return importOfflineData(false);
    }

    public ArrayList<MKOLUpdateElement> getAllUpdateInfo() {
        ArrayList<C4996m> arrayListM15092d = this.f13322a.m15092d();
        if (arrayListM15092d == null) {
            return null;
        }
        ArrayList<MKOLUpdateElement> arrayList = new ArrayList<>();
        Iterator<C4996m> it = arrayListM15092d.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getUpdatElementFromLocalMapElement(it.next().m15098a()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getHotCityList() {
        ArrayList<C4993j> arrayListM15094e = this.f13322a.m15094e();
        if (arrayListM15094e == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<C4993j> it = arrayListM15094e.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getOfflineCityList() {
        ArrayList<C4993j> arrayListM15090c = this.f13322a.m15090c();
        if (arrayListM15090c == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<C4993j> it = arrayListM15090c.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public MKOLUpdateElement getUpdateInfo(int i11) {
        C4996m c4996mM15087b = this.f13322a.m15087b(i11);
        if (c4996mM15087b == null) {
            return null;
        }
        return OfflineMapUtil.getUpdatElementFromLocalMapElement(c4996mM15087b.m15098a());
    }

    @Deprecated
    public int importOfflineData(boolean z11) {
        int size;
        int i11;
        ArrayList<C4996m> arrayListM15092d = this.f13322a.m15092d();
        if (arrayListM15092d != null) {
            size = arrayListM15092d.size();
            i11 = size;
        } else {
            size = 0;
            i11 = 0;
        }
        this.f13322a.m15086a(z11, true);
        ArrayList<C4996m> arrayListM15092d2 = this.f13322a.m15092d();
        if (arrayListM15092d2 != null) {
            size = arrayListM15092d2.size();
        }
        return size - i11;
    }

    public boolean pause(int i11) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i11));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "4", map);
        return this.f13322a.m15095e(i11);
    }

    public boolean remove(int i11) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i11));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "5", map);
        return this.f13322a.m15091c(i11);
    }

    public ArrayList<MKOLSearchRecord> searchCity(String str) {
        ArrayList<C4993j> arrayListM15083a = this.f13322a.m15083a(str);
        if (arrayListM15083a == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<C4993j> it = arrayListM15083a.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public boolean start(int i11) {
        int i12;
        HashMap map = new HashMap();
        if (this.f13322a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "2", map);
            return false;
        }
        map.put("I", Integer.valueOf(i11));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "2", map);
        if (this.f13322a.m15092d() != null) {
            Iterator<C4996m> it = this.f13322a.m15092d().iterator();
            while (it.hasNext()) {
                C4995l c4995l = it.next().f14098a;
                if (c4995l.f14086a == i11) {
                    if (c4995l.f14095j || (i12 = c4995l.f14097l) == 2 || i12 == 3 || i12 == 6) {
                        return this.f13322a.m15093d(i11);
                    }
                    return false;
                }
            }
        }
        return this.f13322a.m15085a(i11);
    }

    public boolean update(int i11) {
        HashMap map = new HashMap();
        if (this.f13322a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "3", map);
            return false;
        }
        map.put("I", Integer.valueOf(i11));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "3", map);
        if (this.f13322a.m15092d() != null) {
            Iterator<C4996m> it = this.f13322a.m15092d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C4995l c4995l = it.next().f14098a;
                if (c4995l.f14086a == i11) {
                    if (c4995l.f14095j) {
                        return this.f13322a.m15097g(i11);
                    }
                }
            }
        }
        return false;
    }

    public void destroy() {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "1", null);
        this.f13322a.m15096f(0);
        this.f13322a.m15089b((InterfaceC4997n) null);
        this.f13322a.m15088b();
        C4988e.m15067a();
    }

    public boolean init(MKOfflineMapListener mKOfflineMapListener) {
        C4988e.m15069c();
        C4994k c4994kM15080f = C4994k.m15080f();
        this.f13322a = c4994kM15080f;
        if (c4994kM15080f == null) {
            return false;
        }
        c4994kM15080f.m15084a(new C4887a());
        this.f13323b = mKOfflineMapListener;
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "OFF", "0", null);
        return true;
    }
}
