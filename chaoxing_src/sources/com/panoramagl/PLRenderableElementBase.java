package com.panoramagl;

import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLRotation;
import com.panoramagl.utils.PLLog;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLRenderableElementBase extends PLObject implements PLIRenderableElement {
    private boolean mIsRendering;
    private boolean mIsValid;
    private boolean mIsVisible;

    public abstract void internalClear();

    public abstract void internalRender(GL10 gl10, PLIRenderer pLIRenderer);

    @Override // com.panoramagl.PLIRenderableElement
    public boolean render(GL10 gl10, PLIRenderer pLIRenderer) {
        try {
            if (this.mIsVisible && this.mIsValid) {
                this.mIsRendering = true;
                beginRender(gl10, pLIRenderer);
                internalRender(gl10, pLIRenderer);
                endRender(gl10, pLIRenderer);
                this.mIsRendering = false;
                return true;
            }
        } catch (Throwable th2) {
            this.mIsRendering = false;
            PLLog.error("PLRenderableElementBase::render", th2);
        }
        return false;
    }

    public void beginAlpha(GL10 gl10) {
        gl10.glEnable(3042);
        gl10.glBlendFunc(770, 771);
        gl10.glColor4f(1.0f, 1.0f, 1.0f, getAlpha());
    }

    @Override // com.panoramagl.PLIRenderableElement
    public void clear() {
        boolean z11 = this.mIsVisible;
        if (z11) {
            this.mIsVisible = false;
        }
        while (this.mIsRendering) {
        }
        internalClear();
        if (z11) {
            this.mIsVisible = true;
        }
    }

    public void endAlpha(GL10 gl10) {
        gl10.glDisable(3042);
        gl10.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override // com.panoramagl.PLIRenderableElement
    public boolean isRendering() {
        return this.mIsRendering;
    }

    @Override // com.panoramagl.PLIRenderableElement
    public boolean isValid() {
        return this.mIsValid;
    }

    @Override // com.panoramagl.PLIRenderableElement
    public boolean isVisible() {
        return this.mIsVisible;
    }

    public void setRendering(boolean z11) {
        this.mIsRendering = z11;
    }

    public void setValid(boolean z11) {
        this.mIsValid = z11;
    }

    public void setVisible(boolean z11) {
        this.mIsVisible = z11;
    }

    public void beginRender(GL10 gl10, PLIRenderer pLIRenderer) {
        gl10.glPushMatrix();
        rotate(gl10);
        translate(gl10);
        beginAlpha(gl10);
    }

    public void endRender(GL10 gl10, PLIRenderer pLIRenderer) {
        endAlpha(gl10);
        gl10.glPopMatrix();
    }

    @Override // com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        this.mIsValid = true;
        this.mIsVisible = true;
        this.mIsRendering = false;
    }

    public void internalRotate(GL10 gl10, PLRotation pLRotation) {
        float f11;
        float f12;
        boolean zIsYZAxisInverseRotation = isYZAxisInverseRotation();
        boolean zIsReverseRotation = isReverseRotation();
        if (zIsYZAxisInverseRotation) {
            f11 = 1.0f;
        } else {
            f11 = 0.0f;
        }
        if (zIsYZAxisInverseRotation) {
            f12 = 0.0f;
        } else {
            f12 = 1.0f;
        }
        if (isPitchEnabled()) {
            float f13 = pLRotation.pitch;
            if (!zIsReverseRotation) {
                f13 = -f13;
            }
            gl10.glRotatef(f13, 1.0f, 0.0f, 0.0f);
        }
        if (isYawEnabled()) {
            float f14 = pLRotation.yaw;
            if (!zIsReverseRotation) {
                f14 = -f14;
            }
            gl10.glRotatef(f14, 0.0f, f11, f12);
        }
        if (isRollEnabled()) {
            float f15 = pLRotation.roll;
            if (!zIsReverseRotation) {
                f15 = -f15;
            }
            gl10.glRotatef(f15, 0.0f, f11, f12);
        }
    }

    public void rotate(GL10 gl10) {
        internalRotate(gl10, getRotation());
    }

    public void translate(GL10 gl10) {
        float f11;
        float f12;
        float f13;
        boolean zIsYZAxisInverseRotation = isYZAxisInverseRotation();
        PLPosition position = getPosition();
        if (zIsYZAxisInverseRotation) {
            f11 = position.f113218z;
        } else {
            f11 = position.f113217y;
        }
        if (zIsYZAxisInverseRotation) {
            f12 = position.f113217y;
        } else {
            f12 = position.f113218z;
        }
        if (isXAxisEnabled()) {
            f13 = position.f113216x;
        } else {
            f13 = 0.0f;
        }
        if (!isYAxisEnabled()) {
            f11 = 0.0f;
        }
        if (!isZAxisEnabled()) {
            f12 = 0.0f;
        }
        gl10.glTranslatef(f13, f11, f12);
    }
}
