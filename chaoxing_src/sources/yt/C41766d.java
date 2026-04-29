package yt;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41766d {

    /* renamed from: a */
    public WeakReference<View> f151474a;

    /* renamed from: b */
    public int f151475b;

    /* renamed from: c */
    public int f151476c;

    /* renamed from: d */
    public int f151477d;

    /* renamed from: e */
    public int f151478e;

    /* renamed from: f */
    public int f151479f;

    /* renamed from: g */
    public int f151480g;

    /* renamed from: h */
    public int f151481h;

    /* renamed from: i */
    public int f151482i = 0;

    /* renamed from: j */
    public final a f151483j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yt.d$a */
    public interface a {
        int getCurrentVideoHeight();

        int getCurrentVideoWidth();

        int getVideoSarDen();

        int getVideoSarNum();
    }

    /* renamed from: b */
    public int m168913b() {
        return this.f151480g;
    }

    /* renamed from: c */
    public View m168914c() {
        WeakReference<View> weakReference = this.f151474a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: d */
    public int m168915d() {
        return this.f151481h;
    }

    /* renamed from: e */
    public void m168916e(int widthMeasureSpec, int heightMeasureSpec, int rotate, int pw2, int ph2, int orientation) {
        a aVar = this.f151483j;
        if (aVar != null) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.f151483j.getCurrentVideoHeight();
                int videoSarNum = this.f151483j.getVideoSarNum();
                int videoSarDen = this.f151483j.getVideoSarDen();
                int defaultSize = View.getDefaultSize(ph2, heightMeasureSpec);
                if (currentVideoWidth > 0 && currentVideoHeight > 0) {
                    m168919h(videoSarNum, videoSarDen);
                    m168920i(currentVideoWidth, currentVideoHeight);
                    if (rotate == 90 || rotate == 270) {
                        if (orientation == 2) {
                            this.f151481h = defaultSize;
                            int i11 = (int) (defaultSize / (currentVideoWidth / currentVideoHeight));
                            this.f151480g = i11;
                            if (i11 > pw2) {
                                this.f151481h = (defaultSize * pw2) / i11;
                                this.f151480g = pw2;
                            }
                        } else {
                            this.f151480g = pw2;
                            int i12 = (int) (pw2 / (currentVideoHeight / currentVideoWidth));
                            this.f151481h = i12;
                            if (i12 > defaultSize) {
                                this.f151480g = (pw2 * defaultSize) / i12;
                                this.f151481h = defaultSize;
                            }
                        }
                    } else if (orientation == 2) {
                        this.f151481h = defaultSize;
                        int i13 = (int) (defaultSize / (currentVideoHeight / currentVideoWidth));
                        this.f151480g = i13;
                        if (i13 > pw2) {
                            this.f151481h = (defaultSize * pw2) / i13;
                            this.f151480g = pw2;
                        }
                    } else {
                        this.f151480g = pw2;
                        int i14 = (int) (pw2 / (currentVideoWidth / currentVideoHeight));
                        this.f151481h = i14;
                        if (i14 > defaultSize) {
                            this.f151480g = (pw2 * defaultSize) / i14;
                            this.f151481h = defaultSize;
                        }
                    }
                }
                m168918g(rotate);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: f */
    public void m168917f(int aspectRatio) {
        this.f151482i = aspectRatio;
    }

    /* renamed from: g */
    public void m168918g(int videoRotationDegree) {
        this.f151479f = videoRotationDegree;
    }

    /* renamed from: h */
    public void m168919h(int videoSarNum, int videoSarDen) {
        this.f151477d = videoSarNum;
        this.f151478e = videoSarDen;
    }

    /* renamed from: i */
    public void m168920i(int videoWidth, int videoHeight) {
        this.f151475b = videoWidth;
        this.f151476c = videoHeight;
    }

    public C41766d(View view, a listener) {
        this.f151483j = listener;
        this.f151474a = new WeakReference<>(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m168912a(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        float f11;
        boolean z11;
        int i12;
        this.f151482i = C41772j.m168986f();
        int i13 = this.f151479f;
        if (i13 == 90 || i13 == 270) {
            heightMeasureSpec = widthMeasureSpec;
            widthMeasureSpec = heightMeasureSpec;
        }
        int defaultSize = View.getDefaultSize(this.f151475b, widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(this.f151476c, heightMeasureSpec);
        if (this.f151482i != -4) {
            if (this.f151475b > 0 && this.f151476c > 0) {
                int mode = View.MeasureSpec.getMode(widthMeasureSpec);
                widthMeasureSpec = View.MeasureSpec.getSize(widthMeasureSpec);
                int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
                heightMeasureSpec = View.MeasureSpec.getSize(heightMeasureSpec);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f12 = widthMeasureSpec;
                    float f13 = heightMeasureSpec;
                    float f14 = f12 / f13;
                    int i14 = this.f151482i;
                    if (i14 != 1) {
                        if (i14 != 2) {
                            f11 = this.f151475b / this.f151476c;
                            int i15 = this.f151477d;
                            if (i15 > 0 && (i12 = this.f151478e) > 0) {
                                f11 = (f11 * i15) / i12;
                            }
                        } else {
                            int i16 = this.f151479f;
                            f11 = (i16 == 90 || i16 == 270) ? 0.75f : 1.3333334f;
                        }
                    } else {
                        int i17 = this.f151479f;
                        f11 = (i17 == 90 || i17 == 270) ? 0.5625f : 1.7777778f;
                    }
                    if (f11 > f14) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i14 != 0 && i14 != 1 && i14 != 2) {
                        if (i14 != 4) {
                            if (z11) {
                                widthMeasureSpec = Math.min(this.f151475b, widthMeasureSpec);
                                heightMeasureSpec = (int) (widthMeasureSpec / f11);
                            } else {
                                int iMin = Math.min(this.f151476c, heightMeasureSpec);
                                heightMeasureSpec = iMin;
                                widthMeasureSpec = (int) (iMin * f11);
                            }
                        } else if (z11) {
                        }
                    } else if (!z11) {
                        widthMeasureSpec = (int) (f13 * f11);
                    } else {
                        heightMeasureSpec = (int) (f12 / f11);
                    }
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i18 = this.f151475b;
                    int i19 = i18 * heightMeasureSpec;
                    int i21 = this.f151476c;
                    if (i19 < widthMeasureSpec * i21) {
                        widthMeasureSpec = (i18 * heightMeasureSpec) / i21;
                    } else if (i18 * heightMeasureSpec > widthMeasureSpec * i21) {
                        heightMeasureSpec = (i21 * widthMeasureSpec) / i18;
                    }
                } else if (mode == 1073741824) {
                    int i22 = (this.f151476c * widthMeasureSpec) / this.f151475b;
                    if (mode2 != Integer.MIN_VALUE || i22 <= heightMeasureSpec) {
                        heightMeasureSpec = i22;
                    }
                } else if (mode2 == 1073741824) {
                    int i23 = (this.f151475b * heightMeasureSpec) / this.f151476c;
                    if (mode != Integer.MIN_VALUE || i23 <= widthMeasureSpec) {
                        widthMeasureSpec = i23;
                    }
                } else {
                    int i24 = this.f151475b;
                    int i25 = this.f151476c;
                    if (mode2 == Integer.MIN_VALUE && i25 > heightMeasureSpec) {
                        i11 = (heightMeasureSpec * i24) / i25;
                    } else {
                        i11 = i24;
                        heightMeasureSpec = i25;
                    }
                    if (mode == Integer.MIN_VALUE && i11 > widthMeasureSpec) {
                        heightMeasureSpec = (i25 * widthMeasureSpec) / i24;
                    } else {
                        widthMeasureSpec = i11;
                    }
                }
            } else {
                widthMeasureSpec = defaultSize;
                heightMeasureSpec = defaultSize2;
            }
        }
        this.f151480g = widthMeasureSpec;
        this.f151481h = heightMeasureSpec;
    }
}
