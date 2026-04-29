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
public class C4451f extends BDAnimation {

    /* renamed from: a */
    private Animator f12184a = null;

    /* renamed from: b */
    private long f12185b = 0;

    /* renamed from: c */
    private Interpolator f12186c = null;

    /* renamed from: d */
    private TypeEvaluator f12187d = null;

    /* renamed from: e */
    private Animation.AnimationListener f12188e = null;

    /* renamed from: f */
    private int f12189f = 1;

    /* renamed from: g */
    private int f12190g = 0;

    /* renamed from: h */
    private Object[] f12191h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.f$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4451f.this.f12188e != null) {
                C4451f.this.f12188e.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4451f.this.f12188e != null) {
                C4451f.this.f12188e.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4451f.this.f12188e != null) {
                C4451f.this.f12188e.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4451f.this.f12188e != null) {
                C4451f.this.f12188e.onAnimationStart();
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
        public Object evaluate(float f10, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d10 = latLng.longitude;
            double d11 = f10;
            double d12 = d10 + ((latLng2.longitude - d10) * d11);
            double d13 = latLng.latitude;
            return new LatLng(d13 + (d11 * (latLng2.latitude - d13)), d12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(11)
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.f$c */
    public class c implements TypeEvaluator {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f10, Object obj, Object obj2) {
            Point point = (Point) obj;
            Point point2 = (Point) obj2;
            return new Point((int) (point.x + ((point2.x - r0) * f10)), (int) (point.y + (f10 * (point2.y - r5))));
        }
    }

    public C4451f(LatLng... latLngArr) {
        this.f12191h = latLngArr;
    }

    /* renamed from: a */
    public int m11568a() {
        return this.f12189f;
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
        Animator animator = this.f12184a;
        if (animator != null) {
            animator.cancel();
            this.f12184a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f12188e = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j9) {
        if (j9 < 0) {
            j9 = 0;
        }
        this.f12185b = j9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f12186c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i9) {
        if (i9 > 0 || i9 == -1) {
            this.f12190g = i9;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i9) {
        this.f12189f = i9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
        this.f12187d = typeEvaluator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f12184a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m11569a(Marker marker) {
        ObjectAnimator objectAnimatorOfObject;
        if (marker.isFixed()) {
            if (this.f12191h[0] instanceof Point) {
                objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "fixedScreenPosition", new c(), this.f12191h);
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker is fixed on screen, the parameters of Transformation must be android.graphics.Point");
            }
        } else {
            Object[] objArr = this.f12191h;
            if (objArr[0] instanceof LatLng) {
                TypeEvaluator typeEvaluator = this.f12187d;
                if (typeEvaluator != null) {
                    objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "position", typeEvaluator, objArr);
                } else {
                    objectAnimatorOfObject = ObjectAnimator.ofObject(marker, "position", new b(), this.f12191h);
                }
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker isn't fixed on screen, the parameters of Transformation must be Latlng");
            }
        }
        if (objectAnimatorOfObject != null) {
            objectAnimatorOfObject.setRepeatCount(this.f12190g);
            objectAnimatorOfObject.setRepeatMode(m11568a());
            objectAnimatorOfObject.setDuration(this.f12185b);
            Interpolator interpolator = this.f12186c;
            if (interpolator != null) {
                objectAnimatorOfObject.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfObject;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM11569a = m11569a(marker);
        this.f12184a = objectAnimatorM11569a;
        addAnimationListener(objectAnimatorM11569a);
    }

    public C4451f(Point... pointArr) {
        this.f12191h = pointArr;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i9) {
    }
}
