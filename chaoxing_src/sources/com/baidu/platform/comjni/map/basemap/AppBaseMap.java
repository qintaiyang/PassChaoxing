package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import com.baidu.platform.comapi.map.C5210j;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AppBaseMap {

    /* renamed from: b */
    private NABaseMap f15269b;

    /* renamed from: a */
    private long f15268a = 0;

    /* renamed from: c */
    private final ReadWriteLock f15270c = new ReentrantReadWriteLock(true);

    public void AddItemData(Bundle bundle) {
        AddItemData(bundle, false);
    }

    public Bundle GetMapStatus(boolean z11) {
        return this.f15269b.getMapStatus(z11);
    }

    public void ShowHotMap(boolean z11, int i11) {
        this.f15269b.showHotMap(z11, i11);
    }

    public void AddItemData(Bundle bundle, boolean z11) {
        this.f15269b.addItemData(bundle, z11);
    }

    public long AddLayer(int i11, int i12, String str) {
        return this.f15269b.addLayer(i11, i12, str);
    }

    public void AddPopupData(Bundle bundle) {
        this.f15269b.addPopupData(bundle);
    }

    public void AddRtPopData(Bundle bundle) {
        this.f15269b.addRtPopData(bundle);
    }

    public void AddStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (this.f15268a != 0) {
            this.f15269b.addStreetCustomMarker(bundle, bitmap);
        }
    }

    public void BeginLocationLayerAnimation() {
        this.f15269b.beginLocationLayerAnimation();
    }

    public void ClearLayer(long j11) {
        this.f15269b.clearLayer(j11);
    }

    public void ClearLocationLayerData(Bundle bundle) {
        this.f15269b.clearLocationLayerData(bundle);
    }

    public void ClearMistmapLayer() {
        this.f15269b.clearMistmapLayer();
    }

    public void ClearSDKLayer(long j11) {
        this.f15269b.clearSDKLayer(j11);
    }

    public boolean CloseCache() {
        return this.f15269b.closeCache();
    }

    public boolean Create() {
        try {
            this.f15270c.writeLock().lock();
            this.f15268a = this.f15269b.create();
            this.f15270c.writeLock().unlock();
            return true;
        } catch (Throwable th2) {
            this.f15270c.writeLock().unlock();
            throw th2;
        }
    }

    public boolean CreateByDuplicate(long j11) {
        long jCreateByDuplicate = this.f15269b.createByDuplicate(j11);
        this.f15268a = jCreateByDuplicate;
        return jCreateByDuplicate != 0;
    }

    public long CreateDuplicate() {
        return this.f15269b.createDuplicate();
    }

    public int Draw() {
        if (this.f15268a != 0) {
            return this.f15269b.draw();
        }
        return 0;
    }

    public String GeoPtToScrPoint(int i11, int i12) {
        return this.f15269b.geoPtToScrPoint(i11, i12);
    }

    public float GetAdapterZoomUnitsEx() {
        return this.f15269b.getAdapterZoomUnitsEx();
    }

    public int GetCacheSize(int i11) {
        return this.f15269b.getCacheSize(i11);
    }

    public String GetCityInfoByID(int i11) {
        return this.f15269b.getCityInfoByID(i11);
    }

    public Bundle GetDrawingMapStatus() {
        return this.f15269b.getDrawingMapStatus();
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return this.f15269b.getFZoomToBoundF(bundle, bundle2);
    }

    public String GetFocusedBaseIndoorMapInfo() {
        if (this.f15268a != 0) {
            return this.f15269b.getFocusedBaseIndoorMapInfo();
        }
        return null;
    }

    public long GetId() {
        return this.f15268a;
    }

    public int GetMapRenderType() {
        return this.f15269b.getMapRenderType();
    }

    public Bundle GetMapStatus() {
        return this.f15269b.getMapStatus(true);
    }

    public String GetNearlyObjID(long j11, int i11, int i12, int i13) {
        return this.f15269b.getNearlyObjID(j11, i11, i12, i13);
    }

    public int GetVMPMapCityInfo(Bundle bundle) {
        return this.f15269b.getVMPMapCityInfo(bundle);
    }

    public float GetZoomToBound(Bundle bundle, int i11, int i12) {
        return this.f15269b.getZoomToBound(bundle, i11, i12);
    }

    public float GetZoomToBoundF(Bundle bundle) {
        return this.f15269b.getZoomToBoundF(bundle);
    }

    @Deprecated
    public boolean Init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z11, boolean z12) {
        return this.f15268a != 0 && this.f15269b.init(str, str2, str3, str4, str5, str6, str7, i11, i12, i13, i14, i15, i16, i17, z11, z12);
    }

    public boolean IsBaseIndoorMapMode() {
        return this.f15268a != 0 && this.f15269b.isBaseIndoorMapMode();
    }

    public boolean IsPointInFocusBarBorder(double d11, double d12, double d13) {
        return this.f15268a != 0 && this.f15269b.isPointInFocusBarBorder(d11, d12, d13);
    }

    public boolean IsPointInFocusIDRBorder(double d11, double d12) {
        return this.f15268a != 0 && this.f15269b.isPointInFocusIDRBorder(d11, d12);
    }

    public boolean IsStreetArrowShown() {
        return this.f15269b.isStreetArrowShown();
    }

    public boolean IsStreetCustomMarkerShown() {
        return this.f15269b.isStreetCustomMarkerShown();
    }

    public boolean IsStreetPOIMarkerShown() {
        return this.f15268a != 0 && this.f15269b.isStreetPOIMarkerShown();
    }

    public boolean IsStreetRoadClickable() {
        return this.f15269b.isStreetRoadClickable();
    }

    public boolean LayersIsShow(long j11) {
        return this.f15269b.layersIsShow(j11);
    }

    public void MoveToScrPoint(int i11, int i12) {
        this.f15269b.moveToScrPoint(i11, i12);
    }

    public void OnBackground() {
        try {
            this.f15270c.readLock().lock();
            if (this.f15268a != 0) {
                this.f15269b.onBackground();
            }
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public void OnForeground() {
        try {
            this.f15270c.readLock().lock();
            if (this.f15268a != 0) {
                this.f15269b.onForeground();
            }
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public String OnHotcityGet() {
        return this.f15269b.onHotcityGet();
    }

    public void OnPause() {
        try {
            this.f15270c.readLock().lock();
            if (this.f15268a != 0) {
                this.f15269b.onPause();
            }
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public boolean OnRecordAdd(int i11) {
        return this.f15269b.onRecordAdd(i11);
    }

    public String OnRecordGetAll() {
        return this.f15269b.onRecordGetAll();
    }

    public String OnRecordGetAt(int i11) {
        return this.f15269b.onRecordGetAt(i11);
    }

    public boolean OnRecordImport(boolean z11, boolean z12) {
        return this.f15269b.onRecordImport(z11, z12);
    }

    public boolean OnRecordReload(int i11, boolean z11) {
        return this.f15269b.onRecordReload(i11, z11);
    }

    public boolean OnRecordRemove(int i11, boolean z11) {
        return this.f15269b.onRecordRemove(i11, z11);
    }

    public boolean OnRecordStart(int i11, boolean z11, int i12) {
        return this.f15269b.onRecordStart(i11, z11, i12);
    }

    public boolean OnRecordSuspend(int i11, boolean z11, int i12) {
        return this.f15269b.onRecordSuspend(i11, z11, i12);
    }

    public void OnResume() {
        try {
            this.f15270c.readLock().lock();
            if (this.f15268a != 0) {
                this.f15269b.onResume();
            }
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public String OnSchcityGet(String str) {
        return this.f15269b.onSchcityGet(str);
    }

    public boolean OnUsrcityMsgInterval(int i11) {
        return this.f15269b.onUsrcityMsgInterval(i11);
    }

    public int OnWifiRecordAdd(int i11) {
        return this.f15269b.onWifiRecordAdd(i11);
    }

    public boolean Release() {
        try {
            this.f15270c.writeLock().lock();
            long j11 = this.f15268a;
            if (j11 == 0) {
                this.f15270c.writeLock().unlock();
                return false;
            }
            BaseMapCallback.release(j11);
            this.f15269b.dispose();
            this.f15268a = 0L;
            this.f15270c.writeLock().unlock();
            return true;
        } catch (Throwable th2) {
            this.f15270c.writeLock().unlock();
            throw th2;
        }
    }

    public boolean RemoveItemData(Bundle bundle) {
        return this.f15269b.removeItemData(bundle);
    }

    public void RemoveLayer(long j11) {
        this.f15269b.removeLayer(j11);
    }

    public void RemoveStreetAllCustomMarker() {
        this.f15269b.removeStreetAllCustomMarker();
    }

    public void RemoveStreetCustomMaker(String str) {
        this.f15269b.removeStreetCustomMaker(str);
    }

    public void ResetImageRes() {
        if (this.f15268a != 0) {
            this.f15269b.resetImageRes();
        }
    }

    public boolean ResumeCache() {
        return this.f15269b.resumeCache();
    }

    public boolean SaveCache() {
        try {
            return this.f15269b.saveCache();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void SaveScreenToLocal(String str, String str2) {
        this.f15269b.saveScreenToLocal(str, str2);
    }

    public String ScrPtToGeoPoint(int i11, int i12) {
        return this.f15269b.scrPtToGeoPoint(i11, i12);
    }

    public void SetAllStreetCustomMarkerVisibility(boolean z11) {
        if (this.f15268a != 0) {
            this.f15269b.setAllStreetCustomMarkerVisibility(z11);
        }
    }

    public boolean SetCallback(InterfaceC5259a interfaceC5259a) {
        if (interfaceC5259a == null) {
            return false;
        }
        long j11 = this.f15268a;
        return j11 != 0 && BaseMapCallback.setMapCallback(j11, interfaceC5259a);
    }

    public void SetFocus(long j11, long j12, boolean z11, Bundle bundle) {
        this.f15269b.setFocus(j11, j12, z11, bundle);
    }

    public boolean SetItsPreTime(int i11, int i12, int i13) {
        return this.f15269b.setItsPreTime(i11, i12, i13);
    }

    public boolean SetLayerSceneMode(long j11, int i11) {
        return this.f15269b.setLayerSceneMode(j11, i11);
    }

    public void SetLayersClickable(long j11, boolean z11) {
        this.f15269b.setLayersClickable(j11, z11);
    }

    public void SetLocationLayerData(Bundle bundle) {
        this.f15269b.setLocationLayerData(bundle);
    }

    public int SetMapControlMode(int i11) {
        return this.f15269b.setMapControlMode(i11);
    }

    public void SetMapStatus(Bundle bundle) {
        this.f15269b.setMapStatus(bundle);
    }

    public void SetNewMapStatus(Bundle bundle) {
        this.f15269b.setNewMapStatus(bundle);
    }

    public boolean SetSDKLayerCallback(MapSDKLayerDataInterface mapSDKLayerDataInterface) {
        if (mapSDKLayerDataInterface == null) {
            return false;
        }
        long j11 = this.f15268a;
        return j11 != 0 && BaseMapCallback.setMapSDKCallback(j11, mapSDKLayerDataInterface);
    }

    public void SetStreetArrowShow(boolean z11) {
        this.f15269b.setStreetArrowShow(z11);
    }

    public void SetStreetMarkerClickable(String str, boolean z11) {
        this.f15269b.setStreetMarkerClickable(str, z11);
    }

    public void SetStreetRoadClickable(boolean z11) {
        this.f15269b.setStreetRoadClickable(z11);
    }

    public void SetStyleMode(int i11) {
        this.f15269b.setStyleMode(i11);
    }

    public void SetTargetStreetCustomMarkerVisibility(boolean z11, String str) {
        if (this.f15268a != 0) {
            this.f15269b.setTargetStreetCustomMarkerVisibility(z11, str);
        }
    }

    public void ShowBaseIndoorMap(boolean z11) {
        this.f15269b.showBaseIndoorMap(z11);
    }

    public void ShowHotMap(boolean z11, int i11, String str) {
        this.f15269b.showHotMap(z11, i11, str);
    }

    public void ShowLayers(long j11, boolean z11) {
        if (this.f15268a != 0) {
            this.f15269b.showLayers(j11, z11);
        }
    }

    public void ShowMistMap(boolean z11, String str) {
        this.f15269b.showMistMap(z11, str);
    }

    public void ShowSatelliteMap(boolean z11) {
        this.f15269b.showSatelliteMap(z11);
    }

    public void ShowStreetPOIMarker(boolean z11) {
        if (this.f15268a != 0) {
            this.f15269b.showStreetPOIMarker(z11);
        }
    }

    public void ShowStreetRoadMap(boolean z11) {
        this.f15269b.showStreetRoadMap(z11);
    }

    public void ShowTrafficMap(boolean z11) {
        this.f15269b.showTrafficMap(z11);
    }

    public void StartIndoorAnimation() {
        this.f15269b.startIndoorAnimation();
    }

    public boolean SwitchBaseIndoorMapFloor(String str, String str2) {
        return this.f15269b.switchBaseIndoorMapFloor(str, str2);
    }

    public boolean SwitchLayer(long j11, long j12) {
        return this.f15269b.switchLayer(j11, j12);
    }

    public void UpdateLayers(long j11) {
        this.f15269b.updateLayers(j11);
    }

    public void add3DModelIDForFilterList(String str) {
        this.f15269b.add3DModelIDForFilterList(str);
    }

    public boolean addBmLayerBelow(long j11, long j12, int i11, int i12) {
        return this.f15269b.addBmLayerBelow(j11, j12, i11, i12);
    }

    public void addHexagonMapData(long j11, Bundle bundle) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.addHexagonMapData(j11, bundle);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f15269b.addOneOverlayItem(bundle);
    }

    public void addOverlayItems(Bundle[] bundleArr, int i11) {
        this.f15269b.addOverlayItems(bundleArr, i11);
    }

    public boolean addSDKTileData(Bundle bundle) {
        return this.f15269b.nativeAddTileOverlay(this.f15268a, bundle);
    }

    public void cancelPreload(int i11) {
        this.f15269b.cancelPreload(i11);
    }

    public boolean cleanCache(int i11, boolean z11) {
        return this.f15269b.cleanCache(i11, z11);
    }

    public boolean cleanSDKTileDataCache(long j11) {
        return this.f15269b.nativeCleanSDKTileDataCache(this.f15268a, j11);
    }

    public void clearFullscreenMaskColor() {
        this.f15269b.clearFullscreenMaskColor();
    }

    public void clearHeatMapLayerCache(long j11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHeatMapLayerCache(j11);
    }

    public void clearHexagonLayerCache(long j11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHexagonLayerCache(j11);
    }

    public void clearUniversalLayer() {
        this.f15269b.clearUniversalLayer();
    }

    public void closeParticleEffect(String str) {
        this.f15269b.closeParticleEffect(str);
    }

    public void closeParticleEffectByType(int i11) {
        this.f15269b.closeParticleEffectByType(i11);
    }

    public boolean customParticleEffectByType(int i11, Bundle bundle) {
        return this.f15269b.customParticleEffectByType(i11, bundle);
    }

    public void enablePOIAnimation(boolean z11) {
        try {
            this.f15270c.readLock().lock();
            this.f15269b.enablePOIAnimation(z11);
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public void entryFeedTopic(int i11, String str, String str2) {
        this.f15269b.entrySearchTopic(i11, str, str2);
    }

    public void entrySearchTopic(int i11) {
        this.f15269b.entrySearchTopic(i11, "", "");
    }

    public void exitSearchTopic() {
        this.f15269b.exitSearchTopic();
    }

    public void focusTrafficUGCLabel() {
        this.f15269b.focusTrafficUGCLabel();
    }

    public String geoPt3ToScrPoint(int i11, int i12, int i13) {
        return this.f15269b.geoPt3ToScrPoint(i11, i12, i13);
    }

    public boolean get3DModelEnable() {
        return this.f15269b.get3DModelEnable();
    }

    public boolean getDEMEnable() {
        return this.f15269b.getDEMEnable();
    }

    public float getDpiScale() {
        return this.f15269b.getDpiScale();
    }

    public boolean getDrawHouseHeightEnable() {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.getDrawHouseHeightEnable();
    }

    public int getFontSizeLevel() {
        return this.f15269b.getFontSizeLevel();
    }

    public long getLayerIDByTag(String str) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return 0L;
        }
        return nABaseMap.getLayerIDByTag(str);
    }

    public boolean getMapBarData(Bundle bundle) {
        return this.f15269b.getMapBarData(bundle);
    }

    public int getMapLanguage() {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return 0;
        }
        return nABaseMap.getMapLanguage();
    }

    public int getMapScene() {
        return this.f15269b.getMapScene();
    }

    public int getMapSceneAttr() {
        return this.f15269b.getMapSceneAttr();
    }

    public Bundle getMapStatusLimits() {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return null;
        }
        return nABaseMap.getMapStatusLimits();
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        return this.f15269b.getMapStatusLimitsLevel(iArr);
    }

    public int getMapTheme() {
        return this.f15269b.getMapTheme();
    }

    public String getPoiMarkData(int i11, int i12, int i13, int i14, boolean z11) {
        return this.f15269b.getPoiMarkData(i11, i12, i13, i14, z11);
    }

    public boolean getPoiTagEnable(int i11) {
        return this.f15269b.getPoiTagEnable(i11);
    }

    public float[] getProjectionMatrix() {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getProjectMatrix(fArr);
        return fArr;
    }

    public String getProjectionPt(String str) {
        return this.f15269b.getProjectionPt(str);
    }

    public int getScaleLevel(int i11, int i12) {
        return this.f15269b.getScaleLevel(i11, i12);
    }

    public int getSkyboxStyle() {
        return this.f15269b.getSkyboxStyle();
    }

    public String getStreetRoadNearPointFromCenter(double d11, double d12, int i11) {
        return this.f15269b.getStreetRoadNearPointFromCenter(d11, d12, i11);
    }

    public float[] getViewMatrix() {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getViewMatrix(fArr);
        return fArr;
    }

    public boolean importMapTheme(int i11) {
        return this.f15269b.importMapTheme(i11);
    }

    public boolean initCustomStyle(String str, String str2) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.initCustomStyle(str, str2);
    }

    public void initHeatMapData(long j11, Bundle bundle) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.initHeatMapData(j11, bundle);
    }

    public boolean initWithOptions(Bundle bundle, boolean z11) {
        return this.f15268a != 0 && this.f15269b.initWithOptions(bundle, z11);
    }

    public boolean isAnimationRunning() {
        return this.f15269b.isAnimationRunning();
    }

    public boolean isEnableIndoor3D() {
        return this.f15269b.isEnableIndoor3D();
    }

    public boolean isNaviMode() {
        return this.f15269b.isNaviMode();
    }

    public boolean moveLayerBelowTo(long j11, int i11) {
        return this.f15269b.moveLayerBelowTo(j11, i11);
    }

    public boolean performAction(String str) {
        return this.f15269b.performAction(str);
    }

    public boolean preLoad(int i11, List<C5210j> list) {
        return this.f15269b.preLoad(i11, list);
    }

    public byte[] readMapResData(String str) {
        return this.f15269b.readMapResData(str);
    }

    public void recycleMemory(int i11) {
        this.f15269b.recycleMemory(i11);
    }

    public boolean releaseFromOfflineMap() {
        try {
            this.f15270c.writeLock().lock();
            if (this.f15268a == 0) {
                this.f15270c.writeLock().unlock();
                return false;
            }
            this.f15269b.dispose();
            this.f15268a = 0L;
            this.f15270c.writeLock().unlock();
            return true;
        } catch (Throwable th2) {
            this.f15270c.writeLock().unlock();
            throw th2;
        }
    }

    public void remove3DModelIDForFilterList(String str) {
        this.f15269b.remove3DModelIDForFilterList(str);
    }

    public void removeBmLayer(long j11) {
        this.f15269b.removeBmLayer(j11);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f15269b.removeOneOverlayItem(bundle);
    }

    public void removeOverlayItems(Bundle[] bundleArr) {
        this.f15269b.removeOneOverlayItems(bundleArr);
    }

    public void renderDone() {
        try {
            this.f15270c.readLock().lock();
            this.f15269b.renderDone();
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public void renderInit(int i11, int i12, Surface surface, int i13) {
        try {
            this.f15270c.readLock().lock();
            this.f15269b.renderInit(i11, i12, surface, i13);
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public int renderRender() {
        try {
            this.f15270c.readLock().lock();
            return this.f15269b.renderRender();
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public void renderResize(int i11, int i12) {
        try {
            this.f15270c.readLock().lock();
            this.f15269b.renderResize(i11, i12);
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public void resize(int i11, int i12) {
        if (this.f15268a != 0) {
            this.f15269b.renderResize(i11, i12);
        }
    }

    public void set3DModelEnable(boolean z11) {
        this.f15269b.set3DModelEnable(z11);
    }

    public void setBackgroundColor(int i11) {
        this.f15269b.setBackgroundColor(i11);
    }

    public void setCustomStyleEnable(boolean z11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setCustomStyleEnable(z11);
    }

    public void setDEMEnable(boolean z11) {
        this.f15269b.setDEMEnable(z11);
    }

    public void setDpiScale(float f11) {
        this.f15269b.setDpiScale(f11);
    }

    public void setDrawHouseHeightEnable(boolean z11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setDrawHouseHeightEnable(z11);
    }

    public void setEnableIndoor3D(boolean z11) {
        this.f15269b.setEnableIndoor3D(z11);
    }

    public void setFontSizeLevel(int i11) {
        this.f15269b.setFontSizeLevel(i11);
    }

    public void setFullscreenMaskColor(int i11) {
        this.f15269b.setFullscreenMaskColor(i11);
    }

    public void setGlobalLightEnable(boolean z11) {
        this.f15269b.setGlobalLightEnable(z11);
    }

    public void setHeatMapFrameAnimationIndex(long j11, int i11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setHeatMapFrameAnimationIndex(j11, i11);
    }

    public void setMapBackgroundImage(Bundle bundle) {
        this.f15269b.setMapBackgroundImage(bundle);
    }

    public void setMapLanguage(int i11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapLanguage(i11);
    }

    public void setMapScene(int i11) {
        this.f15269b.setMapScene(i11);
    }

    public boolean setMapSceneAttr(int i11) {
        return this.f15269b.setMapSceneAttr(i11);
    }

    public void setMapStatusLimits(Bundle bundle) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapStatusLimits(bundle);
    }

    public boolean setMapStatusLimitsLevel(int i11, int i12) {
        return this.f15269b.setMapStatusLimitsLevel(i11, i12);
    }

    public boolean setMapTheme(int i11, Bundle bundle) {
        return this.f15269b.setMapTheme(i11, bundle);
    }

    public boolean setMapThemeScene(int i11, int i12, Bundle bundle) {
        return this.f15269b.setMapThemeScene(i11, i12, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMaxAndMinZoomLevel(bundle);
    }

    public void setPoiTagEnable(int i11, boolean z11) {
        this.f15269b.setPoiTagEnable(i11, z11);
    }

    public void setRecommendPOIScene(int i11) {
        this.f15269b.setRecommendPOIScene(i11);
    }

    public void setSkyboxStyle(int i11) {
        this.f15269b.setSkyboxStyle(i11);
    }

    public void setStreetLayerNewDesignFlag(boolean z11) {
        this.f15269b.setStreetLayerNewDesignFlag(z11);
    }

    public boolean setTestSwitch(boolean z11) {
        return this.f15269b.setTestSwitch(z11);
    }

    public void setTrafficUGCData(String str) {
        this.f15269b.setTrafficUGCData(str);
    }

    public void setUniversalFilter(String str) {
        this.f15269b.setUniversalFilter(str);
    }

    public void showFootMarkGrid(boolean z11, String str) {
        this.f15269b.showFootMarkGrid(z11, str);
    }

    public boolean showParticleEffect(int i11) {
        return this.f15269b.showParticleEffect(i11);
    }

    public boolean showParticleEffectByName(String str, boolean z11) {
        return this.f15269b.showParticleEffectByName(str, z11);
    }

    public boolean showParticleEffectByType(int i11) {
        return this.f15269b.showParticleEffectByType(i11);
    }

    public boolean showParticleEffectByTypeAndPos(int i11, float f11, float f12, float f13) {
        return this.f15269b.showParticleEffectByTypeAndPos(i11, f11, f12, f13);
    }

    public boolean showParticleEffectByTypeAndStyleID(int i11, int i12) {
        return this.f15269b.showParticleEffectByTypeAndStyleID(i11, i12);
    }

    public void showStreetPopup(boolean z11) {
        this.f15269b.showStreetPopup(z11);
    }

    public void showTrafficUGCMap(boolean z11) {
        this.f15269b.showTrafficUGCMap(z11);
    }

    public void showUniversalLayer(Bundle bundle) {
        this.f15269b.showUniversalLayer(bundle);
    }

    public void startHeatMapFrameAnimation(long j11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.startHeatMapFrameAnimation(j11);
    }

    public void stopHeatMapFrameAnimation(long j11) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.stopHeatMapFrameAnimation(j11);
    }

    public void surfaceDestroyed(Surface surface) {
        try {
            this.f15270c.readLock().lock();
            this.f15269b.surfaceDestroyed(surface);
        } finally {
            this.f15270c.readLock().unlock();
        }
    }

    public void unFocusTrafficUGCLabel() {
        this.f15269b.unFocusTrafficUGCLabel();
    }

    public void updateBaseLayers() {
        this.f15269b.updateBaseLayers();
    }

    public void updateDrawFPS() {
        this.f15269b.updateDrawFPS();
    }

    public void updateFootMarkGrid() {
        this.f15269b.updateFootMarkGrid();
    }

    public void updateHeatMapData(long j11, Bundle bundle) {
        NABaseMap nABaseMap = this.f15269b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.updateHeatMapData(j11, bundle);
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f15269b.updateOneOverlayItem(bundle);
    }

    public boolean updateSDKTile(Bundle bundle) {
        return this.f15269b.nativeUpdateSDKTile(this.f15268a, bundle);
    }

    public String worldPointToScreenPoint(float f11, float f12, float f13) {
        return this.f15269b.worldPointToScreenPoint(f11, f12, f13);
    }

    public AppBaseMap() {
        this.f15269b = null;
        this.f15269b = new NABaseMap();
    }

    public static void renderClearShaderCache(String str) {
        NABaseMap.renderClearShaderCache(str);
    }

    public void Remo() {
    }
}
