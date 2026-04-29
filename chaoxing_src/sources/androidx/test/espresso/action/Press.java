package androidx.test.espresso.action;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Press implements PrecisionDescriber {
    public static final Press PINPOINT = new C21681("PINPOINT", 0);
    public static final Press FINGER = new C21692("FINGER", 1);
    public static final Press THUMB = new C21703("THUMB", 2);
    private static final /* synthetic */ Press[] $VALUES = $values();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Press$1 */
    public enum C21681 extends Press {
        @Override // androidx.test.espresso.action.PrecisionDescriber
        public float[] describePrecision() {
            return new float[]{1.0f, 1.0f};
        }

        private C21681(String str, int i11) {
            super(str, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Press$2 */
    public enum C21692 extends Press {
        @Override // androidx.test.espresso.action.PrecisionDescriber
        public float[] describePrecision() {
            return new float[]{16.0f, 16.0f};
        }

        private C21692(String str, int i11) {
            super(str, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Press$3 */
    public enum C21703 extends Press {
        @Override // androidx.test.espresso.action.PrecisionDescriber
        public float[] describePrecision() {
            return new float[]{25.0f, 25.0f};
        }

        private C21703(String str, int i11) {
            super(str, i11);
        }
    }

    private static /* synthetic */ Press[] $values() {
        return new Press[]{PINPOINT, FINGER, THUMB};
    }

    private Press(String str, int i11) {
    }

    public static Press valueOf(String str) {
        return (Press) Enum.valueOf(Press.class, str);
    }

    public static Press[] values() {
        return (Press[]) $VALUES.clone();
    }
}
