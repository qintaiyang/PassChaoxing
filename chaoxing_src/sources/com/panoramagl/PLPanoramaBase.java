package com.panoramagl;

import com.panoramagl.computation.PLMath;
import com.panoramagl.computation.PLVector3;
import com.panoramagl.hotspots.PLIHotspot;
import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.utils.PLLog;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLPanoramaBase extends PLSceneBase implements PLIPanorama {
    protected static final PLITexture sNullTexture = new PLNullTexture();
    private List<PLIHotspot> mHotspots;
    private PLITexture[] mPreviewTextures;
    private PLITexture[] mTextures;

    public PLITexture[] getPreviewTextures() {
        return this.mPreviewTextures;
    }

    public PLITexture[] getTextures() {
        return this.mTextures;
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase
    public void internalClear() {
        removeAllPreviewTextures(true);
        removeAllTextures(true);
        removeAllHotspots(true);
        super.internalClear();
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean removeAllHotspots() {
        if (this.mHotspots.size() <= 0) {
            return false;
        }
        synchronized (this.mHotspots) {
            this.mHotspots.clear();
        }
        return true;
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean removeAllPreviewTextures() {
        return removeTextures(this.mPreviewTextures, getPreviewTilesNumber(), false);
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean removeAllTextures() {
        return removeTextures(this.mTextures, getTilesNumber(), false);
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean removePreviewTexture(PLITexture pLITexture) {
        return removeTexture(this.mPreviewTextures, getPreviewTilesNumber(), pLITexture, false);
    }

    @Override // com.panoramagl.PLIPanorama
    public PLITexture removePreviewTextureAtIndex(int i11) {
        return removeTextureAtIndex(this.mPreviewTextures, getPreviewTilesNumber(), i11, false);
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean removeTexture(PLITexture pLITexture) {
        return removeTexture(this.mTextures, getTilesNumber(), pLITexture, false);
    }

    @Override // com.panoramagl.PLIPanorama
    public PLITexture removeTextureAtIndex(int i11) {
        return removeTextureAtIndex(this.mTextures, getTilesNumber(), i11, false);
    }

    public boolean removeTextures(PLITexture[] pLITextureArr, int i11, boolean z11) {
        boolean z12;
        synchronized (pLITextureArr) {
            z12 = false;
            for (int i12 = 0; i12 < i11; i12++) {
                try {
                    PLITexture pLITexture = pLITextureArr[i12];
                    if (pLITexture != null) {
                        if (z11 && pLITexture.isRecycledByParent()) {
                            pLITexture.recycle();
                        }
                        pLITextureArr[i12] = null;
                        z12 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return z12;
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean setPreviewTexture(PLITexture pLITexture, int i11) {
        return setTexture(this.mPreviewTextures, getPreviewTilesNumber(), pLITexture, i11, true);
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean setTexture(PLITexture pLITexture, int i11) {
        return setTexture(this.mTextures, getTilesNumber(), pLITexture, i11, true);
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean addHotspot(PLIHotspot pLIHotspot) {
        if (pLIHotspot == null) {
            return false;
        }
        synchronized (this.mHotspots) {
            this.mHotspots.add(pLIHotspot);
        }
        return true;
    }

    @Override // com.panoramagl.PLIPanorama
    public PLIHotspot getHotspot(int i11) {
        if (i11 < 0 || i11 >= this.mHotspots.size()) {
            return null;
        }
        return this.mHotspots.get(i11);
    }

    @Override // com.panoramagl.PLIPanorama
    public List<PLIHotspot> getHotspots(List<PLIHotspot> list) {
        if (list == null || this.mHotspots.size() <= 0) {
            return list;
        }
        synchronized (this.mHotspots) {
            list.clear();
            list.addAll(this.mHotspots);
        }
        return list;
    }

    @Override // com.panoramagl.PLIPanorama
    public PLITexture getPreviewTexture(int i11) {
        if (i11 < 0 || i11 >= getPreviewTilesNumber()) {
            return null;
        }
        return this.mPreviewTextures[i11];
    }

    @Override // com.panoramagl.PLIPanorama
    public List<PLITexture> getPreviewTextures(List<PLITexture> list) {
        return getTextures(this.mPreviewTextures, getPreviewTilesNumber(), list);
    }

    @Override // com.panoramagl.PLIPanorama
    public PLITexture getTexture(int i11) {
        if (i11 < 0 || i11 >= getTilesNumber()) {
            return null;
        }
        return this.mTextures[i11];
    }

    @Override // com.panoramagl.PLIPanorama
    public List<PLITexture> getTextures(List<PLITexture> list) {
        return getTextures(this.mTextures, getTilesNumber(), list);
    }

    @Override // com.panoramagl.PLIPanorama
    public int hotspotsLength() {
        return this.mHotspots.size();
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean insertHotspot(PLIHotspot pLIHotspot, int i11) {
        if (pLIHotspot == null || i11 < 0 || i11 > this.mHotspots.size()) {
            return false;
        }
        synchronized (this.mHotspots) {
            this.mHotspots.add(i11, pLIHotspot);
        }
        return true;
    }

    public boolean removeAllPreviewTextures(boolean z11) {
        return removeTextures(this.mPreviewTextures, getPreviewTilesNumber(), z11);
    }

    public boolean removeAllTextures(boolean z11) {
        return removeTextures(this.mTextures, getTilesNumber(), z11);
    }

    @Override // com.panoramagl.PLIPanorama
    public boolean removeHotspot(PLIHotspot pLIHotspot) {
        if (pLIHotspot == null || !this.mHotspots.contains(pLIHotspot)) {
            return false;
        }
        synchronized (this.mHotspots) {
            this.mHotspots.remove(pLIHotspot);
        }
        return true;
    }

    @Override // com.panoramagl.PLIPanorama
    public PLIHotspot removeHotspotAtIndex(int i11) {
        PLIHotspot pLIHotspotRemove;
        if (i11 < 0 || i11 >= this.mHotspots.size()) {
            return null;
        }
        synchronized (this.mHotspots) {
            pLIHotspotRemove = this.mHotspots.remove(i11);
        }
        return pLIHotspotRemove;
    }

    public boolean removePreviewTexture(PLITexture pLITexture, boolean z11) {
        return removeTexture(this.mPreviewTextures, getPreviewTilesNumber(), pLITexture, z11);
    }

    public PLITexture removePreviewTextureAtIndex(int i11, boolean z11) {
        return removeTextureAtIndex(this.mPreviewTextures, getPreviewTilesNumber(), i11, z11);
    }

    public boolean removeTexture(PLITexture pLITexture, boolean z11) {
        return removeTexture(this.mTextures, getTilesNumber(), pLITexture, z11);
    }

    public PLITexture removeTextureAtIndex(int i11, boolean z11) {
        return removeTextureAtIndex(this.mTextures, getTilesNumber(), i11, z11);
    }

    @Override // com.panoramagl.PLIPanorama
    public void setPreviewImage(PLIImage pLIImage) {
        if (pLIImage != null) {
            synchronized (this.mPreviewTextures) {
                try {
                    removeAllPreviewTextures(true);
                    int width = pLIImage.getWidth();
                    int height = pLIImage.getHeight();
                    if (PLMath.isPowerOfTwo(width) && (height % width == 0 || width % height == 0)) {
                        int[] previewTilesOrder = getPreviewTilesOrder();
                        int previewTilesNumber = getPreviewTilesNumber();
                        if (previewTilesNumber != 1) {
                            if (width > height) {
                                width = height;
                            }
                            height = width;
                        }
                        for (int i11 = 0; i11 < previewTilesNumber; i11++) {
                            try {
                                this.mPreviewTextures[i11] = new PLTexture(new PLImage(pLIImage.getSubImage(0, previewTilesOrder[i11] * width, width, height)));
                            } catch (Throwable th2) {
                                removeAllPreviewTextures(true);
                                PLLog.error("PLPanoramaBase::setPreviewTexture", "setPreviewTexture fails: %s", th2);
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    public boolean setPreviewTexture(PLITexture pLITexture, int i11, boolean z11) {
        return setTexture(this.mPreviewTextures, getPreviewTilesNumber(), pLITexture, i11, z11);
    }

    public boolean setTexture(PLITexture pLITexture, int i11, boolean z11) {
        return setTexture(this.mTextures, getTilesNumber(), pLITexture, i11, z11);
    }

    @Override // com.panoramagl.PLSceneBase
    public int checkCollisionsWithRay(GL10 gl10, PLVector3[] pLVector3Arr, CGPoint cGPoint, boolean z11) {
        return super.checkCollisionsWithRay(gl10, pLVector3Arr, cGPoint, z11) + checkSceneElementsCollisionWithRay(gl10, this.mHotspots, pLVector3Arr, cGPoint, z11);
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLObject
    public void finalize() throws Throwable {
        super.finalize();
        this.mTextures = null;
        this.mPreviewTextures = null;
        this.mHotspots = null;
    }

    public List<PLITexture> getTextures(PLITexture[] pLITextureArr, int i11, List<PLITexture> list) {
        if (list == null) {
            return list;
        }
        synchronized (pLITextureArr) {
            try {
                list.clear();
                for (int i12 = 0; i12 < i11; i12++) {
                    PLITexture pLITexture = pLITextureArr[i12];
                    if (pLITexture == null) {
                        pLITexture = sNullTexture;
                    }
                    list.add(pLITexture);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return list;
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        int previewTilesNumber = getPreviewTilesNumber();
        int tilesNumber = getTilesNumber();
        this.mPreviewTextures = new PLITexture[previewTilesNumber];
        this.mTextures = new PLITexture[tilesNumber];
        for (int i11 = 0; i11 < previewTilesNumber; i11++) {
            this.mPreviewTextures[i11] = null;
        }
        for (int i12 = 0; i12 < tilesNumber; i12++) {
            this.mTextures[i12] = null;
        }
        this.mHotspots = new ArrayList();
        super.initializeValues();
    }

    @Override // com.panoramagl.PLIPanorama
    public int previewTexturesLength() {
        return getPreviewTilesNumber();
    }

    public boolean removeTexture(PLITexture[] pLITextureArr, int i11, PLITexture pLITexture, boolean z11) {
        if (pLITexture != null) {
            for (int i12 = 0; i12 < i11; i12++) {
                if (pLITextureArr[i12] == pLITexture) {
                    synchronized (pLITextureArr) {
                        if (z11) {
                            try {
                                if (pLITexture.isRecycledByParent()) {
                                    pLITexture.recycle();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        pLITextureArr[i12] = null;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public PLITexture removeTextureAtIndex(PLITexture[] pLITextureArr, int i11, int i12, boolean z11) {
        PLITexture pLITexture;
        if (i12 < 0 || i12 >= i11 || (pLITexture = pLITextureArr[i12]) == null) {
            return null;
        }
        synchronized (pLITextureArr) {
            if (z11) {
                try {
                    if (pLITexture.isRecycledByParent()) {
                        pLITexture.recycle();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            pLITextureArr[i12] = null;
        }
        return pLITexture;
    }

    @Override // com.panoramagl.PLSceneBase
    public void renderElements(GL10 gl10, PLIRenderer pLIRenderer) {
        super.renderElements(gl10, pLIRenderer);
        renderRenderableElements(gl10, pLIRenderer, this.mHotspots);
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void reset() {
        if (!isLocked()) {
            super.reset();
            for (int i11 = 0; i11 < this.mHotspots.size(); i11++) {
                this.mHotspots.get(i11).reset();
            }
        }
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLIScene
    public void resetAlpha() {
        super.resetAlpha();
        resetObjectsAlpha(this.mHotspots);
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setAlpha(float f11) {
        super.setAlpha(f11);
        setObjectsAlpha(this.mHotspots, f11);
    }

    public boolean setTexture(PLITexture[] pLITextureArr, int i11, PLITexture pLITexture, int i12, boolean z11) {
        if (pLITexture == null || i12 < 0 || i12 >= i11) {
            return false;
        }
        synchronized (pLITextureArr) {
            try {
                PLITexture pLITexture2 = pLITextureArr[i12];
                if (z11 && pLITexture2 != null && pLITexture2.isRecycledByParent()) {
                    pLITexture2.recycle();
                }
                pLITextureArr[i12] = pLITexture;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // com.panoramagl.PLIPanorama
    public int texturesLength() {
        return getTilesNumber();
    }

    public boolean removeAllHotspots(boolean z11) {
        int size = this.mHotspots.size();
        if (size <= 0) {
            return false;
        }
        synchronized (this.mHotspots) {
            if (z11) {
                for (int i11 = 0; i11 < size; i11++) {
                    try {
                        PLIHotspot pLIHotspot = this.mHotspots.get(i11);
                        if (pLIHotspot.isRecycledByParent()) {
                            pLIHotspot.clear();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.mHotspots.clear();
        }
        return true;
    }
}
