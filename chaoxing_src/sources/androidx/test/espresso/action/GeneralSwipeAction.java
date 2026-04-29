package androidx.test.espresso.action;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.test.espresso.PerformException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.action.Swiper;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.espresso.util.HumanReadables;
import java.util.Locale;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class GeneralSwipeAction implements ViewAction {
    private static final int MAX_TRIES = 3;
    private static final int VIEW_DISPLAY_PERCENTAGE = 90;
    final CoordinatesProvider endCoordinatesProvider;
    final PrecisionDescriber precisionDescriber;
    final CoordinatesProvider startCoordinatesProvider;
    final Swiper swiper;

    @Override // androidx.test.espresso.ViewAction
    public Matcher<View> getConstraints() {
        return ViewMatchers.isDisplayingAtLeast(90);
    }

    @Override // androidx.test.espresso.ViewAction
    public String getDescription() {
        return this.swiper.toString().toLowerCase() + " swipe";
    }

    @Override // androidx.test.espresso.ViewAction
    public void perform(UiController uiController, View view) {
        float[] fArrCalculateCoordinates = this.startCoordinatesProvider.calculateCoordinates(view);
        float[] fArrCalculateCoordinates2 = this.endCoordinatesProvider.calculateCoordinates(view);
        float[] fArrDescribePrecision = this.precisionDescriber.describePrecision();
        Swiper.Status statusSendSwipe = Swiper.Status.FAILURE;
        for (int i11 = 0; i11 < 3 && statusSendSwipe != Swiper.Status.SUCCESS; i11++) {
            try {
                statusSendSwipe = this.swiper.sendSwipe(uiController, fArrCalculateCoordinates, fArrCalculateCoordinates2, fArrDescribePrecision);
                int pressedStateDuration = ViewConfiguration.getPressedStateDuration();
                if (pressedStateDuration > 0) {
                    uiController.loopMainThreadForAtLeast(pressedStateDuration);
                }
            } catch (RuntimeException e11) {
                throw new PerformException.Builder().withActionDescription(getDescription()).withViewDescription(HumanReadables.describe(view)).withCause(e11).build();
            }
        }
        if (statusSendSwipe == Swiper.Status.FAILURE) {
            throw new PerformException.Builder().withActionDescription(getDescription()).withViewDescription(HumanReadables.describe(view)).withCause(new RuntimeException(String.format(Locale.ROOT, "Couldn't swipe from: %s,%s to: %s,%s precision: %s, %s . Swiper: %s start coordinate provider: %s precision describer: %s. Tried %s times", Float.valueOf(fArrCalculateCoordinates[0]), Float.valueOf(fArrCalculateCoordinates[1]), Float.valueOf(fArrCalculateCoordinates2[0]), Float.valueOf(fArrCalculateCoordinates2[1]), Float.valueOf(fArrDescribePrecision[0]), Float.valueOf(fArrDescribePrecision[1]), this.swiper, this.startCoordinatesProvider, this.precisionDescriber, 3))).build();
        }
    }

    public GeneralSwipeAction(Swiper swiper, CoordinatesProvider coordinatesProvider, CoordinatesProvider coordinatesProvider2, PrecisionDescriber precisionDescriber) {
        this.swiper = swiper;
        this.startCoordinatesProvider = coordinatesProvider;
        this.endCoordinatesProvider = coordinatesProvider2;
        this.precisionDescriber = precisionDescriber;
    }
}
