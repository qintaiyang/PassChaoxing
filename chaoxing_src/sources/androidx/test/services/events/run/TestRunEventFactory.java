package androidx.test.services.events.run;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.services.events.run.TestRunEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class TestRunEventFactory implements Parcelable.Creator<TestRunEvent> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.services.events.run.TestRunEventFactory$1 */
    public static /* synthetic */ class C23381 {

        /* renamed from: $SwitchMap$androidx$test$services$events$run$TestRunEvent$EventType */
        static final /* synthetic */ int[] f1857xe62b46e6;

        static {
            int[] iArr = new int[TestRunEvent.EventType.values().length];
            f1857xe62b46e6 = iArr;
            try {
                iArr[TestRunEvent.EventType.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1857xe62b46e6[TestRunEvent.EventType.TEST_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1857xe62b46e6[TestRunEvent.EventType.TEST_FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1857xe62b46e6[TestRunEvent.EventType.TEST_ASSUMPTION_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1857xe62b46e6[TestRunEvent.EventType.TEST_FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1857xe62b46e6[TestRunEvent.EventType.TEST_IGNORED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1857xe62b46e6[TestRunEvent.EventType.FINISHED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public TestRunEvent createFromParcel(Parcel source) {
        TestRunEvent.EventType eventTypeValueOf = TestRunEvent.EventType.valueOf(source.readString());
        switch (C23381.f1857xe62b46e6[eventTypeValueOf.ordinal()]) {
            case 1:
                return new TestRunStartedEvent(source);
            case 2:
                return new TestStartedEvent(source);
            case 3:
                return new TestFinishedEvent(source);
            case 4:
                return new TestAssumptionFailureEvent(source);
            case 5:
                return new TestFailureEvent(source);
            case 6:
                return new TestIgnoredEvent(source);
            case 7:
                return new TestRunFinishedEvent(source);
            default:
                throw new IllegalArgumentException("Unhandled event type: " + String.valueOf(eventTypeValueOf));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public TestRunEvent[] newArray(int size) {
        return new TestRunEvent[size];
    }
}
