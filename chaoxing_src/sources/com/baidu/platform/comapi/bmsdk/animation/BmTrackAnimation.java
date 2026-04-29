package com.baidu.platform.comapi.bmsdk.animation;

import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.C5147b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmTrackAnimation extends BmAnimation {
    public static final int TRACK_BACKWARD = 64;
    public static final int TRACK_FORWARD = 32;
    public static final int TRACK_NONE = 0;
    public static final int TRACK_X = 1;
    public static final int TRACK_XY = 3;
    public static final int TRACK_Y = 2;
    private static Object sync = new Object();
    private static List<WeakReference<BmTrackAnimation>> wkListenerAnimations = new ArrayList();
    private C5147b mFromPt;
    private float mFromRadio;
    private C5147b mToPt;
    private float mToRadio;
    private InterfaceC5145a mTrackListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation$a */
    public interface InterfaceC5145a {
        /* renamed from: a */
        void mo14524a(C5147b c5147b, float f11, float f12);
    }

    private static native long nativeCreate();

    private static native boolean nativeSetSdkTrack(long j11, long j12);

    private static native boolean nativeSetTrackEndPos(long j11, double d11, double d12);

    private static native boolean nativeSetTrackEndRadio(long j11, float f11);

    private static native boolean nativeSetTrackLine(long j11, long j12);

    private static native boolean nativeSetTrackPath(long j11, long j12);

    private static native boolean nativeSetTrackPos(long j11, double d11, double d12, double d13, double d14);

    private static native boolean nativeSetTrackPosRadio(long j11, float f11, float f12);

    private static native boolean nativeSetTrackUpdateListener(long j11, boolean z11);

    public boolean setTrackPos(C5147b c5147b, C5147b c5147b2) {
        this.mFromPt = c5147b;
        this.mToPt = c5147b2;
        this.mFromRadio = -1.0f;
        this.mToRadio = -1.0f;
        return nativeSetTrackPos(this.nativeInstance, c5147b.f14668a, c5147b.f14669b, c5147b2.f14668a, c5147b2.f14669b);
    }

    public boolean setTrackPosRadio(float f11, float f12) {
        this.mFromRadio = f11;
        this.mToRadio = f12;
        this.mFromPt = null;
        this.mToPt = null;
        return nativeSetTrackPosRadio(this.nativeInstance, f11, f12);
    }

    private static void addAnimation(BmTrackAnimation bmTrackAnimation) {
        synchronized (sync) {
            try {
                boolean z11 = false;
                for (int size = wkListenerAnimations.size() - 1; size >= 0; size--) {
                    BmTrackAnimation bmTrackAnimation2 = wkListenerAnimations.get(size).get();
                    if (bmTrackAnimation2 == null) {
                        wkListenerAnimations.remove(size);
                    } else if (bmTrackAnimation2 == bmTrackAnimation) {
                        z11 = true;
                    }
                }
                if (!z11) {
                    wkListenerAnimations.add(new WeakReference<>(bmTrackAnimation));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean dispatchTrackUpdateListener(long j11, double d11, double d12, float f11, float f12) {
        InterfaceC5145a interfaceC5145a;
        synchronized (sync) {
            try {
                for (int size = wkListenerAnimations.size() - 1; size >= 0; size--) {
                    BmTrackAnimation bmTrackAnimation = wkListenerAnimations.get(size).get();
                    if (bmTrackAnimation == null) {
                        wkListenerAnimations.remove(size);
                    } else if (bmTrackAnimation.getNativeInstance() == j11 && (interfaceC5145a = bmTrackAnimation.mTrackListener) != null) {
                        interfaceC5145a.mo14524a(new C5147b(d11, d12), f11, f12);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    private static void removeAnimation(BmTrackAnimation bmTrackAnimation) {
        synchronized (sync) {
            try {
                for (int size = wkListenerAnimations.size() - 1; size >= 0; size--) {
                    BmTrackAnimation bmTrackAnimation2 = wkListenerAnimations.get(size).get();
                    if (bmTrackAnimation2 == null) {
                        wkListenerAnimations.remove(size);
                    } else if (bmTrackAnimation2 == bmTrackAnimation) {
                        wkListenerAnimations.remove(size);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean setSdkTrack(BmDrawItem bmDrawItem) {
        if (bmDrawItem == null || bmDrawItem.getObjType() == 25) {
            return nativeSetSdkTrack(this.nativeInstance, bmDrawItem == null ? 0L : bmDrawItem.getNativeInstance());
        }
        return false;
    }

    public boolean setTrackLine(BmDrawItem bmDrawItem) {
        int objType;
        if (bmDrawItem == null || (objType = bmDrawItem.getObjType()) == 8 || objType == 9 || objType == 10) {
            return nativeSetTrackLine(this.nativeInstance, bmDrawItem == null ? 0L : bmDrawItem.getNativeInstance());
        }
        return false;
    }

    public boolean setTrackPath(BmGeoElement bmGeoElement) {
        return nativeSetTrackPath(this.nativeInstance, bmGeoElement == null ? 0L : bmGeoElement.getNativeInstance());
    }

    public boolean setTrackUpdateListener(InterfaceC5145a interfaceC5145a) {
        this.mTrackListener = interfaceC5145a;
        if (interfaceC5145a != null) {
            addAnimation(this);
        } else {
            removeAnimation(this);
        }
        return nativeSetTrackUpdateListener(this.nativeInstance, interfaceC5145a != null);
    }

    public BmTrackAnimation() {
        super(85, nativeCreate());
        this.mTrackListener = null;
    }

    public boolean setTrackPos(C5147b c5147b) {
        this.mToPt = c5147b;
        this.mFromRadio = -1.0f;
        this.mToRadio = -1.0f;
        return nativeSetTrackEndPos(this.nativeInstance, c5147b.f14668a, c5147b.f14669b);
    }

    public boolean setTrackPosRadio(float f11) {
        this.mToRadio = f11;
        this.mFromPt = null;
        this.mToPt = null;
        return nativeSetTrackEndRadio(this.nativeInstance, f11);
    }
}
