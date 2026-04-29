package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Point;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.animation.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4977f extends BDAnimation {

    /* renamed from: a */
    private Animator f13911a = null;

    /* renamed from: b */
    private long f13912b = 0;

    /* renamed from: c */
    private Interpolator f13913c = null;

    /* renamed from: d */
    private TypeEvaluator f13914d = null;

    /* renamed from: e */
    private Animation.AnimationListener f13915e = null;

    /* renamed from: f */
    private int f13916f = 1;

    /* renamed from: g */
    private int f13917g = 0;

    /* renamed from: h */
    private Object[] f13918h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.f$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4977f.this.f13915e != null) {
                C4977f.this.f13915e.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4977f.this.f13915e != null) {
                C4977f.this.f13915e.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4977f.this.f13915e != null) {
                C4977f.this.f13915e.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4977f.this.f13915e != null) {
                C4977f.this.f13915e.onAnimationStart();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(11)
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.f$b */
    public class b implements TypeEvaluator {
        public b() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f11, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d11 = latLng.longitude;
            double d12 = f11;
            double d13 = d11 + ((latLng2.longitude - d11) * d12);
            double d14 = latLng.latitude;
            return new LatLng(d14 + (d12 * (latLng2.latitude - d14)), d13);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(11)
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.f$c */
    public class c implements TypeEvaluator {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f11, Object obj, Object obj2) {
            Point point = (Point) obj;
            Point point2 = (Point) obj2;
            return new Point((int) (point.x + ((point2.x - r0) * f11)), (int) (point.y + (f11 * (point2.y - r5))));
        }
    }

    public C4977f(LatLng... latLngArr) {
        this.f13918h = latLngArr;
    }

    /* renamed from: a */
    public int m14849a() {
        return this.f13916f;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void addAnimationListener(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.addListener(new a());
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void cancelAnimation() {
        Animator animator = this.f13911a;
        if (animator != null) {
            animator.cancel();
            this.f13911a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f13915e = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j11) {
        if (j11 < 0) {
            j11 = 0;
        }
        this.f13912b = j11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f13913c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i11) {
        if (i11 > 0 || i11 == -1) {
            this.f13917g = i11;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i11) {
        this.f13916f = i11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
        this.f13914d = typeEvaluator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f13911a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m14850a(Marker marker) {
        ObjectAnimator objectAnimatorOfObject;
        if (marker.isFixed()) {
            if (this.f13918h[0] instanceof Point) {
                objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "fixedScreenPosition", new c(), this.f13918h);
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker is fixed on screen, the parameters of Transformation must be android.graphics.Point");
            }
        } else {
            Object[] objArr = this.f13918h;
            if (objArr[0] instanceof LatLng) {
                TypeEvaluator typeEvaluator = this.f13914d;
                if (typeEvaluator != null) {
                    objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "position", typeEvaluator, objArr);
                } else {
                    objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "position", new b(), this.f13918h);
                }
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker isn't fixed on screen, the parameters of Transformation must be Latlng");
            }
        }
        if (objectAnimatorOfObject != null) {
            objectAnimatorOfObject.setRepeatCount(this.f13917g);
            objectAnimatorOfObject.setRepeatMode(m14849a());
            objectAnimatorOfObject.setDuration(this.f13912b);
            Interpolator interpolator = this.f13913c;
            if (interpolator != null) {
                objectAnimatorOfObject.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfObject;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM14850a = m14850a(marker);
        this.f13911a = objectAnimatorM14850a;
        addAnimationListener(objectAnimatorM14850a);
    }

    public C4977f(Point... pointArr) {
        this.f13918h = pointArr;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i11) {
    }
}
