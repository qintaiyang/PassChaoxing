package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.fanzhou.document.SpeechInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mt.C37812b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LocationOverlay extends InnerOverlay {

    /* renamed from: d */
    private AppBaseMap f14824d;

    public LocationOverlay() {
        super(7);
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public boolean getDefaultShowStatus() {
        return true;
    }

    public LocationOverlay(AppBaseMap appBaseMap) {
        super(7, appBaseMap);
        this.f14824d = appBaseMap;
    }

    public void beginLocationLayerAnimation() {
        this.f14824d.BeginLocationLayerAnimation();
    }

    public void clearLocationLayerData(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("locationaddr", this.mLayerID);
        this.f14824d.ClearLocationLayerData(bundle);
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getLayerTag() {
        return "location";
    }

    public void setLocationLayerData(List<OverlayLocationData> list) {
        int i11;
        List<OverlayLocationData> list2 = list;
        if (list2 == null || list2.size() <= 0 || this.mLayerID == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("locationaddr", this.mLayerID);
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < list2.size()) {
            OverlayLocationData overlayLocationData = list2.get(i12);
            if (overlayLocationData.getImgType() != "arrowicon") {
                if (overlayLocationData.getImgType() != "icon") {
                    i11 = i12;
                    if (overlayLocationData.getImgType() != "gificon") {
                        if (overlayLocationData.getImage() == null) {
                            return;
                        }
                        ParcelItem parcelItem = new ParcelItem();
                        Bitmap image = overlayLocationData.getImage();
                        Bundle bundle2 = new Bundle();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(image.getWidth() * image.getHeight() * 4);
                        image.copyPixelsToBuffer(byteBufferAllocate);
                        byte[] bArrArray = byteBufferAllocate.array();
                        bundle2.putByteArray("imgbin", bArrArray);
                        bundle2.putInt(SpeechInfo.WORD, overlayLocationData.getImgWidth());
                        bundle2.putInt("h", overlayLocationData.getImgHeight());
                        bundle2.putInt("rotation", overlayLocationData.isRotation());
                        bundle2.putString("name", overlayLocationData.getImgName() + "_" + Arrays.hashCode(bArrArray));
                        parcelItem.setBundle(bundle2);
                        arrayList.add(parcelItem);
                    } else if (overlayLocationData.getGIFImgPath() != null) {
                        ParcelItem parcelItem2 = new ParcelItem();
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("rotation", overlayLocationData.isRotation());
                        bundle3.putInt(ExecutorServiceC5463a.f15950g, overlayLocationData.isAnimation());
                        bundle3.putString("gifpath", overlayLocationData.getGIFImgPath());
                        bundle3.putString("imgtype", overlayLocationData.getImgType());
                        bundle3.putString("name", overlayLocationData.getImgName());
                        bundle3.putFloat("markersize", overlayLocationData.getMarkerSize());
                        parcelItem2.setBundle(bundle3);
                        arrayList.add(parcelItem2);
                    }
                } else if (overlayLocationData.getImage() != null) {
                    ParcelItem parcelItem3 = new ParcelItem();
                    Bitmap image2 = overlayLocationData.getImage();
                    i11 = i12;
                    Bundle bundle4 = new Bundle();
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(image2.getWidth() * image2.getHeight() * 4);
                    image2.copyPixelsToBuffer(byteBufferAllocate2);
                    bundle4.putByteArray("imgbin", byteBufferAllocate2.array());
                    bundle4.putInt(SpeechInfo.WORD, overlayLocationData.getImgWidth());
                    bundle4.putInt("h", overlayLocationData.getImgHeight());
                    bundle4.putInt(C37812b.f139587j, image2.getWidth() * image2.getHeight() * 4);
                    bundle4.putInt("rotation", overlayLocationData.isRotation());
                    bundle4.putInt(ExecutorServiceC5463a.f15950g, overlayLocationData.isAnimation());
                    bundle4.putString("imgtype", overlayLocationData.getImgType());
                    bundle4.putString("name", overlayLocationData.getImgName());
                    bundle4.putFloat("markersize", overlayLocationData.getMarkerSize());
                    parcelItem3.setBundle(bundle4);
                    arrayList.add(parcelItem3);
                }
                i12 = i11 + 1;
                list2 = list;
            } else if (overlayLocationData.getImage() != null) {
                ParcelItem parcelItem4 = new ParcelItem();
                Bitmap image3 = overlayLocationData.getImage();
                Bundle bundle5 = new Bundle();
                ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(image3.getWidth() * image3.getHeight() * 4);
                image3.copyPixelsToBuffer(byteBufferAllocate3);
                bundle5.putByteArray("imgbin", byteBufferAllocate3.array());
                bundle5.putInt(SpeechInfo.WORD, overlayLocationData.getImgWidth());
                bundle5.putInt("h", overlayLocationData.getImgHeight());
                bundle5.putInt(C37812b.f139587j, image3.getWidth() * image3.getHeight() * 4);
                bundle5.putInt("rotation", 1);
                bundle5.putString("imgtype", overlayLocationData.getImgType());
                bundle5.putString("name", overlayLocationData.getImgName());
                bundle5.putFloat("arrowsize", overlayLocationData.getArrowSize());
                parcelItem4.setBundle(bundle5);
                arrayList.add(parcelItem4);
            }
            i11 = i12;
            i12 = i11 + 1;
            list2 = list;
        }
        if (arrayList.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList.size()];
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                parcelItemArr[i13] = (ParcelItem) arrayList.get(i13);
            }
            bundle.putParcelableArray("imagedata", parcelItemArr);
        }
        this.f14824d.SetLocationLayerData(bundle);
    }
}
