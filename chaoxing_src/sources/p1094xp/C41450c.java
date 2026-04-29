package p1094xp;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(8)
/* renamed from: xp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41450c extends C41449b {

    /* renamed from: l */
    public final ScaleGestureDetector f150744l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xp.c$a */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            return true;
        }

        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            float scaleFactor = detector.getScaleFactor();
            if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
                C41450c.this.f150734a.mo93987c(scaleFactor, detector.getFocusX(), detector.getFocusY());
                return true;
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
        }
    }

    @Override // p1094xp.C41448a, p1094xp.InterfaceC41451d
    /* renamed from: a */
    public boolean mo167788a() {
        return this.f150744l.isInProgress();
    }

    @Override // p1094xp.C41449b, p1094xp.C41448a, p1094xp.InterfaceC41451d
    public boolean onTouchEvent(MotionEvent ev2) {
        this.f150744l.onTouchEvent(ev2);
        return super.onTouchEvent(ev2);
    }

    public C41450c(Context context) {
        super(context);
        this.f150744l = new ScaleGestureDetector(context, new a());
    }
}
