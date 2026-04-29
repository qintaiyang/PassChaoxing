package com.baidu.platform.comapi.bmsdk.animation;

import com.baidu.platform.comapi.bmsdk.BmObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmAnimation extends BmObject {
    private static final int ABSOLUTE = 0;
    private static final int END = 2;
    public static final int FILL_AFTER = 2;
    public static final int FILL_BEFORE = 0;
    public static final int FILL_FIRST = 1;
    public static final int INFINITE = -1;
    private static final int RELATIVE_TO_SELF = 1;
    private static final int REPEAT = 3;
    public static final int RESTART = 1;
    public static final int REVERSE = 2;
    private static final int START = 1;
    private static final int START_ON_FIRST_FRAME = -1;
    private static Object sync = new Object();
    private static List<WeakReference<BmAnimation>> wkListenerAnimations = new ArrayList();
    long mDuration;
    private String mExtParam;
    int mFillMode;
    private AbstractC5146a mInterpolator;
    private InterfaceC5144a mListener;
    int mRepeatCount;
    int mRepeatMode;
    long mStartDelay;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.bmsdk.animation.BmAnimation$a */
    public interface InterfaceC5144a {
        /* renamed from: a */
        void mo14525a(BmAnimation bmAnimation);

        /* renamed from: b */
        void mo14526b(BmAnimation bmAnimation);

        /* renamed from: c */
        void mo14527c(BmAnimation bmAnimation);
    }

    private BmAnimation() {
        super(80, 0L);
        this.mFillMode = 0;
        this.mRepeatCount = 0;
        this.mRepeatMode = 1;
        this.mExtParam = "";
    }

    private static native boolean nativeCancel(long j11);

    private static native boolean nativePause(long j11);

    private static native boolean nativeReset(long j11);

    private static native boolean nativeResume(long j11);

    private static native boolean nativeSetDuration(long j11, long j12);

    private static native boolean nativeSetFillMode(long j11, int i11);

    private static native boolean nativeSetInterpolator(long j11, long j12);

    private static native boolean nativeSetListener(long j11, boolean z11);

    private static native boolean nativeSetRepeatCount(long j11, int i11);

    private static native boolean nativeSetRepeatMode(long j11, int i11);

    private static native boolean nativeSetStartDelay(long j11, long j12);

    private static native boolean nativeSetStartTime(long j11, long j12);

    private static void addAnimation(BmAnimation bmAnimation) {
        if (bmAnimation == null) {
            return;
        }
        synchronized (sync) {
            try {
                int size = wkListenerAnimations.size() - 1;
                while (true) {
                    if (size < 0) {
                        wkListenerAnimations.add(new WeakReference<>(bmAnimation));
                        break;
                    }
                    BmAnimation bmAnimation2 = wkListenerAnimations.get(size).get();
                    if (bmAnimation2 == null || bmAnimation2 != bmAnimation) {
                        size--;
                    }
                }
            } finally {
            }
        }
    }

    public static boolean dispatchAnimationListener(long j11, int i11) {
        InterfaceC5144a interfaceC5144a;
        synchronized (sync) {
            try {
                for (int size = wkListenerAnimations.size() - 1; size >= 0; size--) {
                    BmAnimation bmAnimation = wkListenerAnimations.get(size).get();
                    if (bmAnimation == null) {
                        wkListenerAnimations.remove(size);
                    } else if (bmAnimation.nativeInstance == j11 && (interfaceC5144a = bmAnimation.mListener) != null) {
                        if (i11 == 1) {
                            interfaceC5144a.mo14526b(bmAnimation);
                        } else if (i11 == 2) {
                            interfaceC5144a.mo14525a(bmAnimation);
                        } else if (i11 == 3) {
                            interfaceC5144a.mo14527c(bmAnimation);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public boolean cancel() {
        return nativeCancel(this.nativeInstance);
    }

    public String getExtParam() {
        return this.mExtParam;
    }

    public boolean pause() {
        return nativePause(this.nativeInstance);
    }

    public boolean reset() {
        return nativeReset(this.nativeInstance);
    }

    public boolean resume() {
        return nativeResume(this.nativeInstance);
    }

    public boolean setAnimationListener(InterfaceC5144a interfaceC5144a) {
        this.mListener = interfaceC5144a;
        if (interfaceC5144a != null) {
            addAnimation(this);
        } else {
            removeAnimation(this);
        }
        return nativeSetListener(this.nativeInstance, interfaceC5144a != null);
    }

    public boolean setDuration(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative");
        }
        this.mDuration = j11;
        return nativeSetDuration(this.nativeInstance, j11);
    }

    public void setExtParam(String str) {
        this.mExtParam = str;
    }

    public boolean setFillMode(int i11) {
        this.mFillMode = i11;
        return nativeSetFillMode(this.nativeInstance, i11);
    }

    public boolean setInterpolator(AbstractC5146a abstractC5146a) {
        this.mInterpolator = abstractC5146a;
        return nativeSetInterpolator(this.nativeInstance, abstractC5146a == null ? 0L : abstractC5146a.getNativeInstance());
    }

    public boolean setRepeatCount(int i11) {
        if (i11 < 0) {
            i11 = -1;
        }
        this.mRepeatCount = i11;
        return nativeSetRepeatCount(this.nativeInstance, i11);
    }

    public boolean setRepeatMode(int i11) {
        this.mRepeatMode = i11;
        return nativeSetRepeatMode(this.nativeInstance, i11);
    }

    public boolean setStartDelay(long j11) {
        this.mStartDelay = j11;
        return nativeSetStartDelay(this.nativeInstance, j11);
    }

    public boolean setStartTime(long j11) {
        return nativeSetStartTime(this.nativeInstance, j11);
    }

    public boolean start() {
        return setStartTime(-1L);
    }

    public BmAnimation(int i11, long j11) {
        super(i11, j11);
        this.mFillMode = 0;
        this.mRepeatCount = 0;
        this.mRepeatMode = 1;
        this.mExtParam = "";
    }

    private static void removeAnimation(BmAnimation bmAnimation) {
    }
}
