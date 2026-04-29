package androidx.test.espresso.action;

import android.view.KeyEvent;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.remote.annotation.RemoteMsgConstructor;
import androidx.test.espresso.remote.annotation.RemoteMsgField;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class EspressoKey {

    @RemoteMsgField(order = 0)
    private final int keyCode;

    @RemoteMsgField(order = 1)
    private final int metaState;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private int builderKeyCode = -1;
        private boolean isAltPressed;
        private boolean isCtrlPressed;
        private boolean isShiftPressed;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        public int getMetaState() {
            boolean z11 = this.isShiftPressed;
            ?? r02 = z11;
            if (this.isAltPressed) {
                r02 = (z11 ? 1 : 0) | 2;
            }
            return this.isCtrlPressed ? r02 | 4096 : r02;
        }

        public EspressoKey build() {
            int i11 = this.builderKeyCode;
            Preconditions.checkState(i11 > 0 && i11 < KeyEvent.getMaxKeyCode(), "Invalid key code: %s", this.builderKeyCode);
            return new EspressoKey(this);
        }

        public Builder withAltPressed(boolean z11) {
            this.isAltPressed = z11;
            return this;
        }

        public Builder withCtrlPressed(boolean z11) {
            this.isCtrlPressed = z11;
            return this;
        }

        public Builder withKeyCode(int i11) {
            this.builderKeyCode = i11;
            return this;
        }

        public Builder withShiftPressed(boolean z11) {
            this.isShiftPressed = z11;
            return this;
        }
    }

    @RemoteMsgConstructor
    public EspressoKey(int i11, int i12) {
        this.keyCode = i11;
        this.metaState = i12;
    }

    public int getKeyCode() {
        return this.keyCode;
    }

    public int getMetaState() {
        return this.metaState;
    }

    public String toString() {
        return String.format(Locale.ROOT, "keyCode: %s, metaState: %s", Integer.valueOf(this.keyCode), Integer.valueOf(this.metaState));
    }

    private EspressoKey(Builder builder) {
        this(builder.builderKeyCode, builder.getMetaState());
    }
}
