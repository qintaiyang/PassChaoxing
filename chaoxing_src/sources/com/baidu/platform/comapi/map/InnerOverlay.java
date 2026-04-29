package com.baidu.platform.comapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class InnerOverlay extends Overlay {

    /* renamed from: a */
    protected String f14811a;

    /* renamed from: b */
    protected Bundle f14812b;

    /* renamed from: c */
    private boolean f14813c;
    public AppBaseMap mBaseMap;

    public InnerOverlay() {
        this.mBaseMap = null;
        this.f14811a = null;
        this.f14812b = null;
        this.f14813c = true;
    }

    public boolean getDefaultShowStatus() {
        return false;
    }

    public int getUpdateTimeInterval() {
        return 0;
    }

    public int getUpdateType() {
        return 0;
    }

    public void setFocus(int i11, boolean z11, String str) {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("uid", str);
        }
        this.mBaseMap.SetFocus(this.mLayerID, i11, z11, bundle);
    }

    public boolean IsOverlayShow() {
        AppBaseMap appBaseMap;
        return (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0 || !this.mBaseMap.LayersIsShow(this.mLayerID)) ? false : true;
    }

    public void SetMapParam(long j11, AppBaseMap appBaseMap) {
        this.mLayerID = j11;
        this.mBaseMap = appBaseMap;
    }

    public void SetOverlayShow(boolean z11) {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = C5212l.f15192a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.ShowLayers(this.mLayerID, z11);
        if (C5212l.f15192a) {
            C5212l.m16497a("InnerOverlay", "ShowLayer:" + this.mLayerID + Constants.COLON_SEPARATOR + z11 + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public void UpdateOverlay() {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = C5212l.f15192a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.UpdateLayers(this.mLayerID);
        if (C5212l.f15192a) {
            C5212l.m16497a("InnerOverlay", "UpdateLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public boolean addedToMapView() {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap != null && appBaseMap.GetId() != 0) {
            long jCurrentTimeMillis = C5212l.f15192a ? System.currentTimeMillis() : 0L;
            this.mLayerID = this.mBaseMap.AddLayer(getUpdateType(), getUpdateTimeInterval(), getLayerTag());
            if (C5212l.f15192a) {
                C5212l.m16497a("InnerOverlay", "AddLayer:" + this.mLayerID + " type:" + this.mType + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
            }
            long j11 = this.mLayerID;
            if (j11 != 0) {
                this.mBaseMap.SetLayersClickable(j11, this.f14813c);
                SetOverlayShow(getDefaultShowStatus());
                return true;
            }
        }
        return false;
    }

    public void clear() {
        long jCurrentTimeMillis = C5212l.f15192a ? System.currentTimeMillis() : 0L;
        if (!TextUtils.isEmpty(this.f14811a)) {
            this.f14811a = null;
            AppBaseMap appBaseMap = this.mBaseMap;
            if (appBaseMap != null) {
                appBaseMap.ClearLayer(this.mLayerID);
            }
        }
        if (C5212l.f15192a) {
            C5212l.m16497a("InnerOverlay", "ClearLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public String getData() {
        return this.f14811a;
    }

    public String getLayerTag() {
        return "default";
    }

    public Bundle getParam() {
        return this.f14812b;
    }

    public int getType() {
        return this.mType;
    }

    public void setClickAble(boolean z11) {
        this.f14813c = z11;
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        long j11 = this.mLayerID;
        if (j11 != 0) {
            this.mBaseMap.SetLayersClickable(j11, z11);
        }
    }

    public void setData(String str) {
        if (str != null) {
            this.f14811a = str;
        }
    }

    public void setParam(Bundle bundle) {
        this.f14812b = bundle;
    }

    public void setType(int i11) {
        this.mType = i11;
    }

    public InnerOverlay(int i11) {
        this.mBaseMap = null;
        this.f14811a = null;
        this.f14812b = null;
        this.f14813c = true;
        setType(i11);
    }

    public void setFocus(int i11, boolean z11) {
        setFocus(i11, z11, null);
    }

    public InnerOverlay(int i11, AppBaseMap appBaseMap) {
        this.mBaseMap = null;
        this.f14811a = null;
        this.f14812b = null;
        this.f14813c = true;
        setType(i11);
        this.mBaseMap = appBaseMap;
    }
}
