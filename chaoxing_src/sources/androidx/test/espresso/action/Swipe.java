package androidx.test.espresso.action;

import android.view.MotionEvent;
import androidx.test.espresso.UiController;
import androidx.test.espresso.action.Swiper;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Swipe implements Swiper {
    private static final int SWIPE_EVENT_COUNT = 10;
    private static final int SWIPE_FAST_DURATION_MS = 150;
    private static final int SWIPE_SLOW_DURATION_MS = 1500;
    public static final Swipe FAST = new C21721("FAST", 0);
    public static final Swipe SLOW = new C21732("SLOW", 1);
    private static final /* synthetic */ Swipe[] $VALUES = $values();
    private static final String TAG = Swipe.class.getSimpleName();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Swipe$1 */
    public enum C21721 extends Swipe {
        private C21721(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.Swiper
        public Swiper.Status sendSwipe(UiController uiController, float[] fArr, float[] fArr2, float[] fArr3) {
            return Swipe.sendLinearSwipe(uiController, fArr, fArr2, fArr3, 150);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Swipe$2 */
    public enum C21732 extends Swipe {
        private C21732(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.Swiper
        public Swiper.Status sendSwipe(UiController uiController, float[] fArr, float[] fArr2, float[] fArr3) {
            return Swipe.sendLinearSwipe(uiController, fArr, fArr2, fArr3, 1500);
        }
    }

    private static /* synthetic */ Swipe[] $values() {
        return new Swipe[]{FAST, SLOW};
    }

    private static float[][] interpolate(float[] fArr, float[] fArr2, int i11) {
        Preconditions.checkElementIndex(1, fArr.length);
        Preconditions.checkElementIndex(1, fArr2.length);
        float[][] fArr3 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, i11, 2);
        for (int i12 = 1; i12 < i11 + 1; i12++) {
            float[] fArr4 = fArr3[i12 - 1];
            float f11 = fArr[0];
            float f12 = i12;
            float f13 = i11 + 2.0f;
            fArr4[0] = f11 + (((fArr2[0] - f11) * f12) / f13);
            float f14 = fArr[1];
            fArr4[1] = f14 + (((fArr2[1] - f14) * f12) / f13);
        }
        return fArr3;
    }

    private Swipe(String str, int i11) {
    }

    public static Swipe valueOf(String str) {
        return (Swipe) Enum.valueOf(Swipe.class, str);
    }

    public static Swipe[] values() {
        return (Swipe[]) $VALUES.clone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Swiper.Status sendLinearSwipe(UiController uiController, float[] fArr, float[] fArr2, float[] fArr3, int i11) {
        Preconditions.checkNotNull(uiController);
        Preconditions.checkNotNull(fArr);
        Preconditions.checkNotNull(fArr2);
        Preconditions.checkNotNull(fArr3);
        float[][] fArrInterpolate = interpolate(fArr, fArr2, 10);
        ArrayList arrayList = new ArrayList();
        MotionEvent motionEventObtainDownEvent = MotionEvents.obtainDownEvent(fArr, fArr3);
        arrayList.add(motionEventObtainDownEvent);
        try {
            try {
                long length = i11 / fArrInterpolate.length;
                long downTime = motionEventObtainDownEvent.getDownTime();
                for (float[] fArr4 : fArrInterpolate) {
                    downTime += length;
                    arrayList.add(MotionEvents.obtainMovement(motionEventObtainDownEvent, downTime, fArr4));
                }
                arrayList.add(MotionEvents.obtainUpEvent(motionEventObtainDownEvent, downTime + length, fArr2));
                uiController.injectMotionEventSequence(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MotionEvent) it.next()).recycle();
                }
                return Swiper.Status.SUCCESS;
            } catch (Exception unused) {
                Swiper.Status status = Swiper.Status.FAILURE;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((MotionEvent) it2.next()).recycle();
                }
                return status;
            }
        } catch (Throwable th2) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((MotionEvent) it3.next()).recycle();
            }
            throw th2;
        }
    }
}
