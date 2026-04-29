package com.panoramagl.hotspots;

import com.panoramagl.PLIImage;
import com.panoramagl.PLIObject;
import com.panoramagl.PLIRenderer;
import com.panoramagl.PLIScene;
import com.panoramagl.PLITexture;
import com.panoramagl.PLIView;
import com.panoramagl.PLSceneElementBase;
import com.panoramagl.PLTexture;
import com.panoramagl.computation.PLVector3;
import com.panoramagl.enumerations.PLSceneElementTouchStatus;
import com.panoramagl.interpreters.PLCommandInterpreter;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLRect;
import com.panoramagl.utils.PLUtils;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLHotspot extends PLSceneElementBase implements PLIHotspot {
    private boolean hasChangedCoordProperty;
    private float mAth;
    private float mAtv;
    private float mDefaultOverAlpha;
    private float mHeight;
    private String mOnClick;
    private float mOverAlpha;
    private FloatBuffer mTextureCoordsBuffer;
    private float[] mVertexs;
    private FloatBuffer mVertexsBuffer;
    private float mWidth;

    public PLHotspot(long j11, float f11, float f12) {
        super(j11);
        setAtv(f11);
        setAth(f12);
    }

    public void array(float[] fArr, int i11, float... fArr2) {
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[i12] = fArr2[i12];
        }
    }

    @Override // com.panoramagl.PLSceneElementBase, com.panoramagl.PLObject
    public void finalize() throws Throwable {
        this.mTextureCoordsBuffer = null;
        this.mVertexsBuffer = null;
        this.mVertexs = null;
        super.finalize();
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public PLRect getRect() {
        PLRect pLRectPLRectMake = PLRect.PLRectMake();
        getRect(pLRectPLRectMake);
        return pLRectPLRectMake;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setHeight(float f11) {
        if (f11 < 0.0f || f11 > 1.0f || getHeight() == f11) {
            return;
        }
        this.mHeight = f11 * 1.0f * 2.0f;
        this.hasChangedCoordProperty = true;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setWidth(float f11) {
        if (f11 < 0.0f || f11 > 1.0f || getWidth() == f11) {
            return;
        }
        this.mWidth = f11 * 1.0f * 2.0f;
        this.hasChangedCoordProperty = true;
    }

    public void calculateCoords(GL10 gl10) {
        if (this.hasChangedCoordProperty) {
            this.hasChangedCoordProperty = false;
            float[] fArr = new float[8];
            List<PLPosition> listCalculatePoints = calculatePoints(gl10);
            PLPosition pLPosition = listCalculatePoints.get(0);
            PLPosition pLPosition2 = listCalculatePoints.get(1);
            PLPosition pLPosition3 = listCalculatePoints.get(2);
            PLPosition pLPosition4 = listCalculatePoints.get(3);
            array(this.mVertexs, 12, pLPosition.f113216x, pLPosition.f113217y, pLPosition.f113218z, pLPosition2.f113216x, pLPosition2.f113217y, pLPosition2.f113218z, pLPosition3.f113216x, pLPosition3.f113217y, pLPosition3.f113218z, pLPosition4.f113216x, pLPosition4.f113217y, pLPosition4.f113218z);
            array(fArr, 8, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
            this.mVertexsBuffer = PLUtils.makeFloatBuffer(this.mVertexs);
            this.mTextureCoordsBuffer = PLUtils.makeFloatBuffer(fArr);
        }
    }

    public List<PLPosition> calculatePoints(GL10 gl10) {
        ArrayList arrayList = new ArrayList(4);
        PLPosition pLPositionConvertPitchAndYawToPosition = convertPitchAndYawToPosition(this.mAtv, this.mAth);
        PLPosition pLPositionConvertPitchAndYawToPosition2 = convertPitchAndYawToPosition(this.mAtv + 1.0E-4f, this.mAth);
        PLVector3 pLVector3 = new PLVector3(pLPositionConvertPitchAndYawToPosition.f113216x, pLPositionConvertPitchAndYawToPosition.f113217y, pLPositionConvertPitchAndYawToPosition.f113218z);
        PLVector3 pLVector3Sub = new PLVector3(0.0f, 0.0f, 0.0f).sub(pLVector3);
        PLVector3 pLVector3CrossProduct = pLVector3Sub.crossProduct(new PLVector3(pLPositionConvertPitchAndYawToPosition2.f113216x, pLPositionConvertPitchAndYawToPosition2.f113217y, pLPositionConvertPitchAndYawToPosition2.f113218z).sub(pLVector3));
        PLVector3 pLVector3CrossProduct2 = pLVector3Sub.crossProduct(pLVector3CrossProduct);
        pLVector3CrossProduct.normalize();
        pLVector3CrossProduct2.normalize();
        float f11 = this.mWidth * 1.0f;
        float f12 = this.mHeight * 1.0f;
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f12 * f12));
        float fAsin = (float) Math.asin(f12 / fSqrt);
        PLVector3 pLVector32 = new PLVector3(0.0f, 0.0f, 0.0f);
        float[] fArr = {3.1415927f - fAsin, fAsin, 3.1415927f + fAsin, 6.2831855f - fAsin};
        for (int i11 = 0; i11 < 4; i11++) {
            double d11 = fArr[i11];
            pLVector32.f113206x = pLVector3.f113206x + (((float) Math.cos(d11)) * fSqrt * pLVector3CrossProduct.f113206x) + (((float) Math.sin(d11)) * fSqrt * pLVector3CrossProduct2.f113206x);
            pLVector32.f113207y = pLVector3.f113207y + (((float) Math.cos(d11)) * fSqrt * pLVector3CrossProduct.f113207y) + (((float) Math.sin(d11)) * fSqrt * pLVector3CrossProduct2.f113207y);
            pLVector32.f113208z = pLVector3.f113208z + (((float) Math.cos(d11)) * fSqrt * pLVector3CrossProduct.f113208z) + (((float) Math.sin(d11)) * fSqrt * pLVector3CrossProduct2.f113208z);
            pLVector32.normalize();
            arrayList.add(PLPosition.PLPositionMake(pLVector32.f113206x, pLVector32.f113207y, pLVector32.f113208z));
        }
        return arrayList;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public float getAth() {
        return this.mAth;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public float getAtv() {
        return this.mAtv;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public float getDefaultOverAlpha() {
        return this.mDefaultOverAlpha;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public float getHeight() {
        return this.mHeight / 2.0f;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public String getOnClick() {
        return this.mOnClick;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public float getOverAlpha() {
        return this.mOverAlpha;
    }

    @Override // com.panoramagl.PLISceneElement
    public float[] getVertexs() {
        if (this.mVertexsBuffer != null) {
            return this.mVertexs;
        }
        return null;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public float getWidth() {
        return this.mWidth / 2.0f;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setAth(float f11) {
        if (this.mAth != f11) {
            this.mAth = f11;
            this.hasChangedCoordProperty = true;
        }
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setAtv(float f11) {
        if (this.mAtv != f11) {
            this.mAtv = f11;
            this.hasChangedCoordProperty = true;
        }
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setDefaultOverAlpha(float f11) {
        this.mDefaultOverAlpha = f11;
    }

    public void setInternalAth(float f11) {
        this.mAth = f11;
    }

    public void setInternalAtv(float f11) {
        this.mAtv = f11;
    }

    public void setInternalHeight(float f11) {
        this.mHeight = f11;
    }

    public void setInternalWidth(float f11) {
        this.mWidth = f11;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setOnClick(String str) {
        this.mOnClick = str != null ? str.trim() : null;
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setOverAlpha(float f11) {
        this.mOverAlpha = f11;
    }

    @Override // com.panoramagl.PLSceneElementBase, com.panoramagl.PLObject, com.panoramagl.PLIObject
    public boolean clonePropertiesOf(PLIObject pLIObject) {
        if (super.clonePropertiesOf(pLIObject)) {
            if (pLIObject instanceof PLIHotspot) {
                PLIHotspot pLIHotspot = (PLIHotspot) pLIObject;
                setAtv(pLIHotspot.getAtv());
                setAth(pLIHotspot.getAth());
                setWidth(pLIHotspot.getWidth());
                setHeight(pLIHotspot.getHeight());
                setOverAlpha(pLIHotspot.getOverAlpha());
                setDefaultOverAlpha(pLIHotspot.getDefaultOverAlpha());
                return true;
            }
            return true;
        }
        return false;
    }

    public PLPosition convertPitchAndYawToPosition(float f11, float f12) {
        float z11 = getZ();
        double d11 = (90.0f - f11) * 0.017453292f;
        double d12 = (-f12) * 0.017453292f;
        return PLPosition.PLPositionMake(((float) Math.sin(d11)) * z11 * ((float) Math.sin(d12)), z11 * ((float) Math.cos(d11)), ((float) Math.sin(d11)) * z11 * ((float) Math.cos(d12)));
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void getRect(PLRect pLRect) {
        if (pLRect != null) {
            if (this.mVertexsBuffer != null) {
                float[] fArr = this.mVertexs;
                pLRect.setValues(fArr[0], fArr[1], fArr[2], fArr[9], fArr[10], fArr[11]);
            } else {
                pLRect.reset();
            }
        }
    }

    @Override // com.panoramagl.PLSceneElementBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        this.mVertexs = new float[12];
        setWidth(0.05f);
        setHeight(0.05f);
        this.mAth = 0.0f;
        this.mAtv = 0.0f;
        setYZAxisInverseRotation(true);
        setZ(1.0f);
        this.mOnClick = null;
        setAlpha(0.8f);
        setDefaultAlpha(0.8f);
        this.mDefaultOverAlpha = 1.0f;
        this.mOverAlpha = 1.0f;
        this.hasChangedCoordProperty = true;
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void internalRender(GL10 gl10, PLIRenderer pLIRenderer) {
        int textureId;
        float alpha;
        calculateCoords(gl10);
        List<PLITexture> textures = getTextures();
        if (textures.size() > 0) {
            textureId = textures.get(0).getTextureId(gl10);
        } else {
            textureId = 0;
        }
        if (textureId != 0 && this.mVertexsBuffer != null && this.mTextureCoordsBuffer != null) {
            gl10.glEnable(3553);
            PLIView internalView = pLIRenderer.getInternalView();
            if ((internalView != null && internalView.isValidForTransition()) || getTouchStatus() == PLSceneElementTouchStatus.PLSceneElementTouchStatusOut) {
                alpha = getAlpha();
            } else {
                alpha = this.mOverAlpha;
            }
            gl10.glColor4f(1.0f, 1.0f, 1.0f, alpha);
            gl10.glVertexPointer(3, 5126, 0, this.mVertexsBuffer);
            gl10.glTexCoordPointer(2, 5126, 0, this.mTextureCoordsBuffer);
            gl10.glEnableClientState(32884);
            gl10.glEnableClientState(32888);
            gl10.glEnable(2884);
            gl10.glCullFace(1028);
            gl10.glShadeModel(7425);
            gl10.glBindTexture(3553, textureId);
            gl10.glDrawArrays(5, 0, 4);
            gl10.glDisable(3553);
            gl10.glDisable(3042);
            gl10.glDisableClientState(32884);
            gl10.glDisableClientState(32888);
        }
    }

    @Override // com.panoramagl.PLSceneElementBase, com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void reset() {
        super.reset();
        setOverAlpha(this.mDefaultOverAlpha);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setAlpha(float f11) {
        setInternalAlpha(Math.min(f11, getDefaultAlpha()));
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setLayout(float f11, float f12, float f13, float f14) {
        setPitch(f11);
        setYaw(f12);
        setWidth(f13);
        setHeight(f14);
    }

    @Override // com.panoramagl.hotspots.PLIHotspot
    public void setSize(float f11, float f12) {
        setWidth(f11);
        setHeight(f12);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setZ(float f11) {
        if (getZ() != f11) {
            super.setZ(f11);
            this.hasChangedCoordProperty = true;
        }
    }

    @Override // com.panoramagl.PLSceneElementBase, com.panoramagl.PLISceneElement
    public boolean touchDown(Object obj) {
        if (super.touchDown(obj)) {
            String str = this.mOnClick;
            if (str != null && str.length() > 0) {
                PLCommandInterpreter pLCommandInterpreter = new PLCommandInterpreter();
                if (obj instanceof PLIScene) {
                    pLCommandInterpreter.interpret(((PLIScene) obj).getInternalView(), this.mOnClick);
                    return true;
                }
                if (obj instanceof PLIRenderer) {
                    pLCommandInterpreter.interpret(((PLIRenderer) obj).getInternalView(), this.mOnClick);
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public PLHotspot(long j11, float f11, float f12, float f13, float f14) {
        super(j11);
        setAtv(f11);
        setAth(f12);
        setWidth(f13);
        setHeight(f14);
    }

    public PLHotspot(long j11, PLITexture pLITexture, float f11, float f12) {
        super(j11, pLITexture);
        setAtv(f11);
        setAth(f12);
    }

    public PLHotspot(long j11, PLITexture pLITexture, float f11, float f12, float f13, float f14) {
        super(j11, pLITexture);
        setAtv(f11);
        setAth(f12);
        setWidth(f13);
        setHeight(f14);
    }

    public PLHotspot(long j11, PLIImage pLIImage, float f11, float f12) {
        this(j11, new PLTexture(pLIImage), f11, f12);
    }

    public PLHotspot(long j11, PLIImage pLIImage, float f11, float f12, float f13, float f14) {
        this(j11, new PLTexture(pLIImage), f11, f12, f13, f14);
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setX(float f11) {
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLIObject
    public void setY(float f11) {
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void translate(GL10 gl10) {
    }
}
