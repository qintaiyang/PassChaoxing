package androidx.test.services.events.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.services.events.discovery.TestDiscoveryEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class TestDiscoveryEventFactory implements Parcelable.Creator<TestDiscoveryEvent> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.services.events.discovery.TestDiscoveryEventFactory$1 */
    public static /* synthetic */ class C23311 {

        /* renamed from: $SwitchMap$androidx$test$services$events$discovery$TestDiscoveryEvent$EventType */
        static final /* synthetic */ int[] f1855x9458f1dc;

        static {
            int[] iArr = new int[TestDiscoveryEvent.EventType.values().length];
            f1855x9458f1dc = iArr;
            try {
                iArr[TestDiscoveryEvent.EventType.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1855x9458f1dc[TestDiscoveryEvent.EventType.TEST_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1855x9458f1dc[TestDiscoveryEvent.EventType.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1855x9458f1dc[TestDiscoveryEvent.EventType.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public TestDiscoveryEvent createFromParcel(Parcel source) {
        TestDiscoveryEvent.EventType eventTypeValueOf = TestDiscoveryEvent.EventType.valueOf(source.readString());
        int i11 = C23311.f1855x9458f1dc[eventTypeValueOf.ordinal()];
        if (i11 == 1) {
            return new TestDiscoveryStartedEvent();
        }
        if (i11 == 2) {
            return new TestFoundEvent(source);
        }
        if (i11 == 3) {
            return new TestDiscoveryErrorEvent(source);
        }
        if (i11 == 4) {
            return new TestDiscoveryFinishedEvent();
        }
        throw new IllegalArgumentException("Unhandled event type: " + String.valueOf(eventTypeValueOf));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public TestDiscoveryEvent[] newArray(int size) {
        return new TestDiscoveryEvent[size];
    }
}
