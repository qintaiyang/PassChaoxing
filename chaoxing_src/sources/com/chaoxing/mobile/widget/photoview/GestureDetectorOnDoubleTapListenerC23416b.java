package com.chaoxing.mobile.widget.photoview;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.photoview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GestureDetectorOnDoubleTapListenerC23416b implements GestureDetector.OnDoubleTapListener {

    /* renamed from: a */
    public ViewOnTouchListenerC23418d f86629a;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e11) {
        return false;
    }

    /* renamed from: a */
    public void m93973a(ViewOnTouchListenerC23418d newPhotoViewAttacher) {
        this.f86629a = newPhotoViewAttacher;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent ev2) {
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = this.f86629a;
        if (viewOnTouchListenerC23418d == null) {
            return false;
        }
        try {
            float scale = viewOnTouchListenerC23418d.getScale();
            float x11 = ev2.getX();
            float y11 = ev2.getY();
            if (scale < this.f86629a.getMediumScale()) {
                ViewOnTouchListenerC23418d viewOnTouchListenerC23418d2 = this.f86629a;
                viewOnTouchListenerC23418d2.mo93965e(viewOnTouchListenerC23418d2.getMediumScale(), x11, y11, true);
            } else if (scale < this.f86629a.getMediumScale() || scale >= this.f86629a.getMaximumScale()) {
                ViewOnTouchListenerC23418d viewOnTouchListenerC23418d3 = this.f86629a;
                viewOnTouchListenerC23418d3.mo93965e(viewOnTouchListenerC23418d3.getMinimumScale(), x11, y11, true);
            } else {
                ViewOnTouchListenerC23418d viewOnTouchListenerC23418d4 = this.f86629a;
                viewOnTouchListenerC23418d4.mo93965e(viewOnTouchListenerC23418d4.getMaximumScale(), x11, y11, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e11) {
        RectF displayRect;
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = this.f86629a;
        if (viewOnTouchListenerC23418d == null) {
            return false;
        }
        ImageView imageViewM93995t = viewOnTouchListenerC23418d.m93995t();
        if (this.f86629a.getOnPhotoTapListener() != null && (displayRect = this.f86629a.getDisplayRect()) != null) {
            float x11 = e11.getX();
            float y11 = e11.getY();
            if (displayRect.contains(x11, y11)) {
                this.f86629a.getOnPhotoTapListener().m94001j(imageViewM93995t, (x11 - displayRect.left) / displayRect.width(), (y11 - displayRect.top) / displayRect.height());
                return true;
            }
        }
        if (this.f86629a.getOnViewTapListener() != null) {
            this.f86629a.getOnViewTapListener().m94002e(imageViewM93995t, e11.getX(), e11.getY());
        }
        return false;
    }

    public GestureDetectorOnDoubleTapListenerC23416b(ViewOnTouchListenerC23418d photoViewAttacher) {
        m93973a(photoViewAttacher);
    }
}
