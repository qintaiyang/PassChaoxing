package androidx.test.services.events.platform;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.services.events.platform.TestPlatformEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestPlatformEventFactory implements Parcelable.Creator<TestPlatformEvent> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.services.events.platform.TestPlatformEventFactory$1 */
    public static /* synthetic */ class C23371 {

        /* renamed from: $SwitchMap$androidx$test$services$events$platform$TestPlatformEvent$EventType */
        static final /* synthetic */ int[] f1856xc4d5d4b0;

        static {
            int[] iArr = new int[TestPlatformEvent.EventType.values().length];
            f1856xc4d5d4b0 = iArr;
            try {
                iArr[TestPlatformEvent.EventType.TEST_RUN_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1856xc4d5d4b0[TestPlatformEvent.EventType.TEST_RUN_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1856xc4d5d4b0[TestPlatformEvent.EventType.TEST_CASE_STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1856xc4d5d4b0[TestPlatformEvent.EventType.TEST_CASE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1856xc4d5d4b0[TestPlatformEvent.EventType.TEST_CASE_FINISHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1856xc4d5d4b0[TestPlatformEvent.EventType.TEST_RUN_FINISHED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public TestPlatformEvent createFromParcel(Parcel source) {
        TestPlatformEvent.EventType eventTypeValueOf = TestPlatformEvent.EventType.valueOf(source.readString());
        switch (C23371.f1856xc4d5d4b0[eventTypeValueOf.ordinal()]) {
            case 1:
                return new TestRunStartedEvent(source);
            case 2:
                return new TestRunErrorEvent(source);
            case 3:
                return new TestCaseStartedEvent(source);
            case 4:
                return new TestCaseErrorEvent(source);
            case 5:
                return new TestCaseFinishedEvent(source);
            case 6:
                return new TestRunFinishedEvent(source);
            default:
                throw new IllegalArgumentException("Unhandled event type: " + String.valueOf(eventTypeValueOf));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public TestPlatformEvent[] newArray(int size) {
        return new TestPlatformEvent[size];
    }
}
