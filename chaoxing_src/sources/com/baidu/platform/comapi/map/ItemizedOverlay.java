package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.OverlayItem;
import com.baidu.platform.comapi.util.C5235c;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemizedOverlay<Item extends OverlayItem> extends Overlay implements Comparator<Integer> {

    /* renamed from: a */
    protected ArrayList<OverlayItem> f14814a;

    /* renamed from: b */
    protected ArrayList<Integer> f14815b;

    /* renamed from: c */
    protected Drawable f14816c;

    /* renamed from: d */
    protected MapSurfaceView f14817d;

    /* renamed from: e */
    protected MapTextureView f14818e;

    /* renamed from: f */
    protected boolean f14819f;

    /* renamed from: g */
    protected Drawable f14820g;

    /* renamed from: h */
    protected OverlayItem f14821h;

    /* renamed from: i */
    protected int f14822i = 0;

    /* renamed from: j */
    protected int f14823j;

    public ItemizedOverlay(Drawable drawable, MapSurfaceView mapSurfaceView) {
        this.mType = 27;
        this.f14816c = drawable;
        this.f14814a = new ArrayList<>();
        this.f14815b = new ArrayList<>();
        this.f14817d = mapSurfaceView;
        this.mLayerID = 0L;
    }

    /* renamed from: a */
    private void m16310a(List<OverlayItem> list, boolean z11) {
        m16311a(list, z11, false);
    }

    public void addItem(OverlayItem overlayItem) {
        if (overlayItem != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(overlayItem);
            addItem(arrayList);
        }
    }

    public void addItemsByReplace(List<OverlayItem> list) {
        m16311a(list, false, true);
    }

    /* renamed from: b */
    public synchronized void m16315b(boolean z11) {
        this.f14819f = z11;
    }

    /* renamed from: c */
    public void m16317c() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f14814a);
        }
        removeAll();
        addItem(arrayList);
    }

    public GeoPoint getCenter() {
        int iM16312a = m16312a(0);
        if (iM16312a == -1) {
            return null;
        }
        return getItem(iM16312a).getPoint();
    }

    public int getLatSpanE6() {
        return m16309a(true);
    }

    public int getLonSpanE6() {
        return m16309a(false);
    }

    public boolean onTap(int i11) {
        return false;
    }

    public boolean removeAll() {
        synchronized (this) {
            try {
                if (this.f14814a.isEmpty()) {
                    return false;
                }
                if (this.f14817d.getController() != null && this.f14817d.getController().getBaseMap() != null) {
                    this.f14817d.getController().getBaseMap().ClearLayer(this.mLayerID);
                }
                synchronized (this) {
                    this.f14814a.clear();
                    this.f14819f = true;
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setFocusMarker(Drawable drawable) {
        this.f14820g = drawable;
        if (this.f14821h == null) {
            this.f14821h = new OverlayItem(null, "", "");
        }
        this.f14821h.setMarker(this.f14820g);
    }

    public synchronized int size() {
        ArrayList<OverlayItem> arrayList;
        arrayList = this.f14814a;
        return arrayList == null ? 0 : arrayList.size();
    }

    public boolean updateItem(OverlayItem overlayItem) {
        ArrayList arrayList;
        if (overlayItem == null || overlayItem.getId().equals("")) {
            return false;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f14814a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (overlayItem.getId().equals(((OverlayItem) it.next()).getId())) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(overlayItem);
                m16310a(arrayList2, true);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m16311a(List<OverlayItem> list, boolean z11, boolean z12) {
        if (z12) {
            synchronized (this) {
                try {
                    ArrayList<OverlayItem> arrayList = this.f14814a;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                } finally {
                }
            }
        }
        if (this.mLayerID == 0) {
            if (z11) {
                return;
            }
            synchronized (this) {
                try {
                    ArrayList<OverlayItem> arrayList2 = this.f14814a;
                    if (arrayList2 != null && list != null) {
                        arrayList2.addAll(list);
                    }
                } finally {
                }
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.clear();
        ArrayList arrayList3 = new ArrayList();
        bundle.putLong("itemaddr", this.mLayerID);
        bundle.putInt("bshow", 1);
        if (z11) {
            bundle.putString("extparam", "update");
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            OverlayItem overlayItem = list.get(i11);
            if (overlayItem.getMarker() == null) {
                overlayItem.setMarker(this.f14816c);
            }
            if (TextUtils.isEmpty(overlayItem.getId())) {
                overlayItem.setId(C5216p.m16502a());
            }
            ParcelItem parcelItem = new ParcelItem();
            Drawable marker = overlayItem.getMarker();
            byte[] gifData = overlayItem.getGifData();
            if (marker != null || gifData != null) {
                Bundle bundle2 = new Bundle();
                GeoPoint geoPointM16498a = overlayItem.getCoordType() == OverlayItem.CoordType.CoordType_BD09LL ? C5213m.m16498a(overlayItem.getPoint()) : overlayItem.getPoint();
                bundle2.putDouble("x", geoPointM16498a.getLongitude());
                bundle2.putDouble("y", geoPointM16498a.getLatitude());
                bundle2.putFloat(MapBundleKey.MapObjKey.OBJ_GEO_Z, overlayItem.getGeoZ());
                bundle2.putInt(MapBundleKey.MapObjKey.OBJ_INDOOR_POI, overlayItem.getIndoorPoi());
                bundle2.putInt("showLR", 1);
                bundle2.putInt("iconwidth", 0);
                bundle2.putInt("iconlayer", 1);
                bundle2.putFloat("ax", overlayItem.getAnchorX());
                bundle2.putFloat("ay", overlayItem.getAnchorY());
                bundle2.putInt("bound", overlayItem.getBound());
                bundle2.putInt("level", overlayItem.getLevel());
                bundle2.putInt("mask", overlayItem.getMask());
                bundle2.putString("popname", "" + overlayItem.getId());
                if (gifData != null) {
                    bundle2.putFloat("gifscale", overlayItem.getScale());
                    bundle2.putInt("gifsize", gifData.length);
                    bundle2.putByteArray("imgdata", gifData);
                    bundle2.putInt("imgindex", m16308a());
                } else {
                    Bitmap bitmapM16560a = C5235c.m16560a(marker);
                    if (bitmapM16560a != null) {
                        bundle2.putInt("imgindex", overlayItem.getResId());
                        bundle2.putInt("imgW", bitmapM16560a.getWidth());
                        bundle2.putInt("imgH", bitmapM16560a.getHeight());
                        if (z11 || !m16313a(overlayItem)) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapM16560a.getWidth() * bitmapM16560a.getHeight() * 4);
                            bitmapM16560a.copyPixelsToBuffer(byteBufferAllocate);
                            bundle2.putByteArray("imgdata", byteBufferAllocate.array());
                        } else {
                            bundle2.putByteArray("imgdata", null);
                        }
                    }
                }
                String[] strArrM16314a = m16314a(overlayItem.getClickRect());
                if (strArrM16314a != null && strArrM16314a.length > 0) {
                    bundle2.putStringArray("clickrect", strArrM16314a);
                }
                bundle2.putBundle("animate", overlayItem.getAnimate());
                bundle2.putBundle("delay", overlayItem.getDelay());
                parcelItem.setBundle(bundle2);
                arrayList3.add(parcelItem);
                if (!z11) {
                    this.f14814a.add(overlayItem);
                }
            }
        }
        if (arrayList3.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList3.size()];
            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                parcelItemArr[i12] = (ParcelItem) arrayList3.get(i12);
            }
            bundle.putParcelableArray("itemdatas", parcelItemArr);
            this.f14817d.getController().getBaseMap().AddItemData(bundle, z12);
        }
        synchronized (this) {
            this.f14819f = true;
        }
    }

    /* renamed from: b */
    public boolean m16316b() {
        return this.f14819f;
    }

    @Override // java.util.Comparator
    public int compare(Integer num, Integer num2) {
        GeoPoint point;
        GeoPoint point2;
        synchronized (this) {
            point = this.f14814a.get(num.intValue()).getPoint();
            point2 = this.f14814a.get(num2.intValue()).getPoint();
        }
        if (point.getLatitude() > point2.getLatitude()) {
            return -1;
        }
        if (point.getLatitude() < point2.getLatitude()) {
            return 1;
        }
        if (point.getLongitude() < point2.getLongitude()) {
            return -1;
        }
        return point.getLongitude() == point2.getLongitude() ? 0 : 1;
    }

    public ArrayList<OverlayItem> getAllItem() {
        return this.f14814a;
    }

    public final OverlayItem getItem(int i11) {
        ArrayList arrayList;
        if (this.f14814a == null) {
            return null;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f14814a);
        }
        if (arrayList.size() <= i11 || i11 < 0) {
            return null;
        }
        return (OverlayItem) arrayList.get(i11);
    }

    public int getUpdateType() {
        return this.f14822i;
    }

    public void initLayer() {
        long jAddLayer = this.f14817d.getController().getBaseMap().AddLayer(0, 0, MapController.ITEM_LAYER_TAG);
        this.mLayerID = jAddLayer;
        if (jAddLayer == 0) {
            throw new RuntimeException("can not add new layer");
        }
    }

    public boolean onTap(int i11, int i12, GeoPoint geoPoint) {
        return false;
    }

    public boolean removeItem(OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.f14817d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        synchronized (this) {
            this.f14814a.remove(overlayItem);
            this.f14819f = true;
        }
        return true;
    }

    public boolean removeOneItem(Iterator<OverlayItem> it, OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.f14817d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        it.remove();
        synchronized (this) {
            this.f14819f = true;
        }
        return true;
    }

    public void setFocus(int i11, boolean z11) {
        OverlayItem item;
        ArrayList arrayList;
        if (this.f14821h == null || (item = getItem(i11)) == null) {
            return;
        }
        if (z11) {
            this.f14821h.setGeoPoint(new GeoPoint(item.getPoint().getLatitude(), item.getPoint().getLongitude()));
            synchronized (this) {
                arrayList = new ArrayList(this.f14814a);
            }
            if (arrayList.contains(this.f14821h)) {
                updateItem(this.f14821h);
            } else {
                addItem(this.f14821h);
            }
        } else {
            removeItem(this.f14821h);
        }
        MapSurfaceView mapSurfaceView = this.f14817d;
        if (mapSurfaceView != null) {
            mapSurfaceView.refresh(this);
        }
    }

    public void setUpdateType(int i11) {
        this.f14822i = i11;
    }

    public void setmMarker(Drawable drawable) {
        this.f14816c = drawable;
    }

    public boolean onTap(GeoPoint geoPoint, MapSurfaceView mapSurfaceView) {
        return false;
    }

    public void addItem(List<OverlayItem> list) {
        m16311a(list, false, false);
    }

    public void setFocusMarker(Drawable drawable, float f11, float f12) {
        this.f14820g = drawable;
        if (this.f14821h == null) {
            OverlayItem overlayItem = new OverlayItem(null, "", "");
            this.f14821h = overlayItem;
            overlayItem.setAnchor(f11, f12);
        }
        this.f14821h.setMarker(this.f14820g);
    }

    public ItemizedOverlay(Drawable drawable, MapTextureView mapTextureView) {
        this.mType = 27;
        this.f14816c = drawable;
        this.f14814a = new ArrayList<>();
        this.f14815b = new ArrayList<>();
        this.f14818e = mapTextureView;
        this.mLayerID = 0L;
    }

    public boolean updateItem(List<OverlayItem> list) {
        if (list == null) {
            return false;
        }
        m16310a(list, true);
        return true;
    }

    /* renamed from: a */
    public String[] m16314a(ArrayList<Bundle> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 < size; i11++) {
            JSONObject jSONObject = new JSONObject();
            Bundle bundle = arrayList.get(i11);
            for (String str : bundle.keySet()) {
                try {
                    jSONObject.put(str, bundle.get(str));
                } catch (JSONException unused) {
                }
            }
            strArr[i11] = jSONObject.toString();
        }
        return strArr;
    }

    /* renamed from: a */
    private int m16309a(boolean z11) {
        ArrayList arrayList;
        if (this.f14814a == null) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f14814a.size() == 0) {
                    return 0;
                }
                synchronized (this) {
                    arrayList = new ArrayList(this.f14814a);
                }
                Iterator it = arrayList.iterator();
                int i11 = Integer.MIN_VALUE;
                int i12 = Integer.MAX_VALUE;
                while (it.hasNext()) {
                    GeoPoint point = ((OverlayItem) it.next()).getPoint();
                    int latitude = (int) (z11 ? point.getLatitude() : point.getLongitude());
                    if (latitude > i11) {
                        i11 = latitude;
                    }
                    if (latitude < i12) {
                        i12 = latitude;
                    }
                }
                return i11 - i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public int m16312a(int i11) {
        synchronized (this) {
            try {
                ArrayList<OverlayItem> arrayList = this.f14814a;
                if (arrayList != null && arrayList.size() != 0) {
                    return i11;
                }
                return -1;
            } finally {
            }
        }
    }

    /* renamed from: a */
    public boolean m16313a(OverlayItem overlayItem) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f14814a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            OverlayItem overlayItem2 = (OverlayItem) it.next();
            if (overlayItem.getResId() == -1) {
                return false;
            }
            if (overlayItem2.getResId() != -1 && overlayItem.getResId() == overlayItem2.getResId()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private int m16308a() {
        int i11 = this.f14823j;
        if (i11 >= Integer.MAX_VALUE) {
            return 0;
        }
        int i12 = i11 + 1;
        this.f14823j = i12;
        return i12;
    }
}
