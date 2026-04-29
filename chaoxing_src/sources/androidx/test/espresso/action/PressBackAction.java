package androidx.test.espresso.action;

import android.app.Activity;
import android.view.View;
import androidx.test.espresso.UiController;
import androidx.test.espresso.action.EspressoKey;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PressBackAction extends KeyEventActionBase {
    private final boolean conditional;

    public PressBackAction(boolean z11) {
        this(z11, new EspressoKey.Builder().withKeyCode(4).build());
    }

    public PressBackAction(boolean z11, EspressoKey espressoKey) {
        super(espressoKey);
        this.conditional = z11;
    }

    @Override // androidx.test.espresso.action.KeyEventActionBase, androidx.test.espresso.ViewAction
    public /* bridge */ /* synthetic */ Matcher getConstraints() {
        return super.getConstraints();
    }

    @Override // androidx.test.espresso.action.KeyEventActionBase, androidx.test.espresso.ViewAction
    public /* bridge */ /* synthetic */ String getDescription() {
        return super.getDescription();
    }

    @Override // androidx.test.espresso.action.KeyEventActionBase, androidx.test.espresso.ViewAction
    public void perform(UiController uiController, View view) {
        Activity currentActivity = KeyEventActionBase.getCurrentActivity();
        super.perform(uiController, view);
        KeyEventActionBase.waitForStageChangeInitialActivity(uiController, currentActivity);
        KeyEventActionBase.waitForPendingForegroundActivities(uiController, this.conditional);
    }
}
