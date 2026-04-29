package androidx.test.espresso.action;

import android.graphics.Rect;
import android.view.View;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class GeneralLocation implements CoordinatesProvider {
    public static final GeneralLocation TOP_LEFT = new C21551("TOP_LEFT", 0);
    public static final GeneralLocation TOP_CENTER = new C21572("TOP_CENTER", 1);
    public static final GeneralLocation TOP_RIGHT = new C21583("TOP_RIGHT", 2);
    public static final GeneralLocation CENTER_LEFT = new C21594("CENTER_LEFT", 3);
    public static final GeneralLocation CENTER = new C21605("CENTER", 4);
    public static final GeneralLocation CENTER_RIGHT = new C21616("CENTER_RIGHT", 5);
    public static final GeneralLocation BOTTOM_LEFT = new C21627("BOTTOM_LEFT", 6);
    public static final GeneralLocation BOTTOM_CENTER = new C21638("BOTTOM_CENTER", 7);
    public static final GeneralLocation BOTTOM_RIGHT = new C21649("BOTTOM_RIGHT", 8);
    public static final GeneralLocation VISIBLE_CENTER = new C215610("VISIBLE_CENTER", 9);
    private static final /* synthetic */ GeneralLocation[] $VALUES = $values();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$1 */
    public enum C21551 extends GeneralLocation {
        private C21551(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            Position position = Position.BEGIN;
            return GeneralLocation.getCoordinates(view, position, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$10 */
    public enum C215610 extends GeneralLocation {
        private C215610(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            Position position = Position.MIDDLE;
            return GeneralLocation.getCoordinatesOfVisiblePart(view, position, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$2 */
    public enum C21572 extends GeneralLocation {
        private C21572(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            return GeneralLocation.getCoordinates(view, Position.BEGIN, Position.MIDDLE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$3 */
    public enum C21583 extends GeneralLocation {
        private C21583(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            return GeneralLocation.getCoordinates(view, Position.BEGIN, Position.END);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$4 */
    public enum C21594 extends GeneralLocation {
        private C21594(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            return GeneralLocation.getCoordinates(view, Position.MIDDLE, Position.BEGIN);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$5 */
    public enum C21605 extends GeneralLocation {
        private C21605(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            Position position = Position.MIDDLE;
            return GeneralLocation.getCoordinates(view, position, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$6 */
    public enum C21616 extends GeneralLocation {
        private C21616(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            return GeneralLocation.getCoordinates(view, Position.MIDDLE, Position.END);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$7 */
    public enum C21627 extends GeneralLocation {
        private C21627(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            return GeneralLocation.getCoordinates(view, Position.END, Position.BEGIN);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$8 */
    public enum C21638 extends GeneralLocation {
        private C21638(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            return GeneralLocation.getCoordinates(view, Position.END, Position.MIDDLE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.GeneralLocation$9 */
    public enum C21649 extends GeneralLocation {
        private C21649(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.CoordinatesProvider
        public float[] calculateCoordinates(View view) {
            Position position = Position.END;
            return GeneralLocation.getCoordinates(view, position, position);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Position {
        public static final Position BEGIN = new C21651("BEGIN", 0);
        public static final Position MIDDLE = new C21662("MIDDLE", 1);
        public static final Position END = new C21673("END", 2);
        private static final /* synthetic */ Position[] $VALUES = $values();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.espresso.action.GeneralLocation$Position$1 */
        public enum C21651 extends Position {
            @Override // androidx.test.espresso.action.GeneralLocation.Position
            public float getPosition(int i11, int i12) {
                return i11;
            }

            private C21651(String str, int i11) {
                super(str, i11);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.espresso.action.GeneralLocation$Position$2 */
        public enum C21662 extends Position {
            @Override // androidx.test.espresso.action.GeneralLocation.Position
            public float getPosition(int i11, int i12) {
                return i11 + ((i12 - 1) / 2.0f);
            }

            private C21662(String str, int i11) {
                super(str, i11);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.espresso.action.GeneralLocation$Position$3 */
        public enum C21673 extends Position {
            @Override // androidx.test.espresso.action.GeneralLocation.Position
            public float getPosition(int i11, int i12) {
                return (i11 + i12) - 1;
            }

            private C21673(String str, int i11) {
                super(str, i11);
            }
        }

        private static /* synthetic */ Position[] $values() {
            return new Position[]{BEGIN, MIDDLE, END};
        }

        public abstract float getPosition(int i11, int i12);

        private Position(String str, int i11) {
        }

        public static Position valueOf(String str) {
            return (Position) Enum.valueOf(Position.class, str);
        }

        public static Position[] values() {
            return (Position[]) $VALUES.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] getCoordinates(View view, Position position, Position position2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new float[]{position2.getPosition(iArr[0], view.getWidth()), position.getPosition(iArr[1], view.getHeight())};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] getCoordinatesOfVisiblePart(View view, Position position, Position position2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return new float[]{position2.getPosition(iArr[0], rect.width()), position.getPosition(iArr[1], rect.height())};
    }

    private static /* synthetic */ GeneralLocation[] $values() {
        return new GeneralLocation[]{TOP_LEFT, TOP_CENTER, TOP_RIGHT, CENTER_LEFT, CENTER, CENTER_RIGHT, BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT, VISIBLE_CENTER};
    }

    private GeneralLocation(String str, int i11) {
    }

    public static CoordinatesProvider translate(CoordinatesProvider coordinatesProvider, float f11, float f12) {
        return new TranslatedCoordinatesProvider(coordinatesProvider, f11, f12);
    }

    public static GeneralLocation valueOf(String str) {
        return (GeneralLocation) Enum.valueOf(GeneralLocation.class, str);
    }

    public static GeneralLocation[] values() {
        return (GeneralLocation[]) $VALUES.clone();
    }
}
