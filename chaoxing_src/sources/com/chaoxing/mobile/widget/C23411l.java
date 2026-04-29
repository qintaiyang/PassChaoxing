package com.chaoxing.mobile.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23411l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.l$a */
    public static class a implements GestureDetector.OnDoubleTapListener {

        /* renamed from: a */
        public ViewOnTouchListenerC23405f f86604a;

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e11) {
            return false;
        }

        /* renamed from: a */
        public void m93947a(ViewOnTouchListenerC23405f newPhotoViewAttacher) {
            this.f86604a = newPhotoViewAttacher;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent ev2) {
            ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = this.f86604a;
            if (viewOnTouchListenerC23405f == null) {
                return false;
            }
            try {
                float scale = viewOnTouchListenerC23405f.getScale();
                float x11 = ev2.getX();
                float y11 = ev2.getY();
                if (scale < this.f86604a.getMediumScale()) {
                    ViewOnTouchListenerC23405f viewOnTouchListenerC23405f2 = this.f86604a;
                    viewOnTouchListenerC23405f2.mo93800e(viewOnTouchListenerC23405f2.getMediumScale(), x11, y11, true);
                } else if (scale < this.f86604a.getMediumScale() || scale >= this.f86604a.getMaximumScale()) {
                    ViewOnTouchListenerC23405f viewOnTouchListenerC23405f3 = this.f86604a;
                    viewOnTouchListenerC23405f3.mo93800e(viewOnTouchListenerC23405f3.getMinimumScale(), x11, y11, true);
                } else {
                    ViewOnTouchListenerC23405f viewOnTouchListenerC23405f4 = this.f86604a;
                    viewOnTouchListenerC23405f4.mo93800e(viewOnTouchListenerC23405f4.getMaximumScale(), x11, y11, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            RectF displayRect;
            ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = this.f86604a;
            if (viewOnTouchListenerC23405f == null) {
                return false;
            }
            ImageView imageViewM93907v = viewOnTouchListenerC23405f.m93907v();
            if (this.f86604a.getOnPhotoTapListener() != null && (displayRect = this.f86604a.getDisplayRect()) != null) {
                float x11 = e11.getX();
                float y11 = e11.getY();
                if (displayRect.contains(x11, y11)) {
                    this.f86604a.getOnPhotoTapListener().m93912j(imageViewM93907v, (x11 - displayRect.left) / displayRect.width(), (y11 - displayRect.top) / displayRect.height());
                    return true;
                }
            }
            if (this.f86604a.getOnViewTapListener() != null) {
                this.f86604a.getOnViewTapListener().m93913e(imageViewM93907v, e11.getX(), e11.getY());
            }
            return false;
        }

        public a(ViewOnTouchListenerC23405f photoViewAttacher) {
            m93947a(photoViewAttacher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.l$b */
    public interface b {
        /* renamed from: a */
        boolean mo93943a();

        /* renamed from: b */
        void mo93944b(c listener);

        boolean onTouchEvent(MotionEvent ev2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.l$c */
    public interface c {
        /* renamed from: a */
        void mo93897a(float dx2, float dy2);

        /* renamed from: b */
        void mo93898b(float startX, float startY, float velocityX, float velocityY);

        /* renamed from: c */
        void mo93899c(float scaleFactor, float focusX, float focusY);
    }
}
