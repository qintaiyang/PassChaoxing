package androidx.test.espresso.action;

import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.test.espresso.PerformException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.action.Tapper;
import androidx.test.espresso.core.internal.deps.guava.base.Optional;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.espresso.util.HumanReadables;
import java.util.Locale;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class GeneralClickAction implements ViewAction {
    private static final String TAG = "GeneralClickAction";
    private final int buttonState;
    final CoordinatesProvider coordinatesProvider;
    private final int inputDevice;
    final PrecisionDescriber precisionDescriber;
    private final Optional<ViewAction> rollbackAction;
    private Tapper.Status status;
    final Tapper tapper;

    @Deprecated
    public GeneralClickAction(Tapper tapper, CoordinatesProvider coordinatesProvider, PrecisionDescriber precisionDescriber) {
        this(tapper, coordinatesProvider, precisionDescriber, 0, 0, null);
    }

    public GeneralClickAction(Tapper tapper, CoordinatesProvider coordinatesProvider, PrecisionDescriber precisionDescriber, int i11, int i12) {
        this(tapper, coordinatesProvider, precisionDescriber, i11, i12, null);
    }

    @Override // androidx.test.espresso.ViewAction
    public Matcher<View> getConstraints() {
        Matcher<View> matcherIsDisplayingAtLeast = ViewMatchers.isDisplayingAtLeast(90);
        return this.rollbackAction.isPresent() ? Matchers.allOf(matcherIsDisplayingAtLeast, ((ViewAction) this.rollbackAction.get()).getConstraints()) : matcherIsDisplayingAtLeast;
    }

    @Override // androidx.test.espresso.ViewAction
    public String getDescription() {
        return this.tapper.toString().toLowerCase() + " click";
    }

    @Override // androidx.test.espresso.ViewAction
    public void perform(UiController uiController, View view) {
        UiController uiController2;
        float[] fArr;
        char c11;
        char c12;
        char c13;
        char c14;
        float[] fArrCalculateCoordinates = this.coordinatesProvider.calculateCoordinates(view);
        float[] fArrDescribePrecision = this.precisionDescriber.describePrecision();
        Tapper.Status statusSendTap = Tapper.Status.FAILURE;
        int i11 = 0;
        while (statusSendTap != Tapper.Status.SUCCESS && i11 < 3) {
            try {
                uiController2 = uiController;
                statusSendTap = this.tapper.sendTap(uiController2, fArrCalculateCoordinates, fArrDescribePrecision, this.inputDevice, this.buttonState);
                if (Log.isLoggable(TAG, 3)) {
                    c11 = 0;
                    try {
                        c12 = 4;
                        try {
                            c13 = 2;
                        } catch (RuntimeException e11) {
                            e = e11;
                            fArr = fArrCalculateCoordinates;
                            c13 = 2;
                            c14 = 3;
                            PerformException.Builder builder = new PerformException.Builder();
                            Locale locale = Locale.ROOT;
                            String description = getDescription();
                            Integer numValueOf = Integer.valueOf((int) fArr[c11]);
                            Integer numValueOf2 = Integer.valueOf((int) fArr[1]);
                            Integer numValueOf3 = Integer.valueOf((int) fArrDescribePrecision[c11]);
                            Integer numValueOf4 = Integer.valueOf((int) fArrDescribePrecision[1]);
                            Object[] objArr = new Object[5];
                            objArr[c11] = description;
                            objArr[1] = numValueOf;
                            objArr[c13] = numValueOf2;
                            objArr[c14] = numValueOf3;
                            objArr[c12] = numValueOf4;
                            throw builder.withActionDescription(String.format(locale, "%s - At Coordinates: %d, %d and precision: %d, %d", objArr)).withViewDescription(HumanReadables.describe(view)).withCause(e).build();
                        }
                        try {
                            c14 = 3;
                            try {
                                fArr = fArrCalculateCoordinates;
                                try {
                                    Log.d(TAG, "perform: " + String.format(Locale.ROOT, "%s - At Coordinates: %d, %d and precision: %d, %d", getDescription(), Integer.valueOf((int) fArrCalculateCoordinates[0]), Integer.valueOf((int) fArrCalculateCoordinates[1]), Integer.valueOf((int) fArrDescribePrecision[0]), Integer.valueOf((int) fArrDescribePrecision[1])));
                                } catch (RuntimeException e12) {
                                    e = e12;
                                    PerformException.Builder builder2 = new PerformException.Builder();
                                    Locale locale2 = Locale.ROOT;
                                    String description2 = getDescription();
                                    Integer numValueOf5 = Integer.valueOf((int) fArr[c11]);
                                    Integer numValueOf22 = Integer.valueOf((int) fArr[1]);
                                    Integer numValueOf32 = Integer.valueOf((int) fArrDescribePrecision[c11]);
                                    Integer numValueOf42 = Integer.valueOf((int) fArrDescribePrecision[1]);
                                    Object[] objArr2 = new Object[5];
                                    objArr2[c11] = description2;
                                    objArr2[1] = numValueOf5;
                                    objArr2[c13] = numValueOf22;
                                    objArr2[c14] = numValueOf32;
                                    objArr2[c12] = numValueOf42;
                                    throw builder2.withActionDescription(String.format(locale2, "%s - At Coordinates: %d, %d and precision: %d, %d", objArr2)).withViewDescription(HumanReadables.describe(view)).withCause(e).build();
                                }
                            } catch (RuntimeException e13) {
                                e = e13;
                                fArr = fArrCalculateCoordinates;
                            }
                        } catch (RuntimeException e14) {
                            e = e14;
                            fArr = fArrCalculateCoordinates;
                            c14 = 3;
                            PerformException.Builder builder22 = new PerformException.Builder();
                            Locale locale22 = Locale.ROOT;
                            String description22 = getDescription();
                            Integer numValueOf52 = Integer.valueOf((int) fArr[c11]);
                            Integer numValueOf222 = Integer.valueOf((int) fArr[1]);
                            Integer numValueOf322 = Integer.valueOf((int) fArrDescribePrecision[c11]);
                            Integer numValueOf422 = Integer.valueOf((int) fArrDescribePrecision[1]);
                            Object[] objArr22 = new Object[5];
                            objArr22[c11] = description22;
                            objArr22[1] = numValueOf52;
                            objArr22[c13] = numValueOf222;
                            objArr22[c14] = numValueOf322;
                            objArr22[c12] = numValueOf422;
                            throw builder22.withActionDescription(String.format(locale22, "%s - At Coordinates: %d, %d and precision: %d, %d", objArr22)).withViewDescription(HumanReadables.describe(view)).withCause(e).build();
                        }
                    } catch (RuntimeException e15) {
                        e = e15;
                        fArr = fArrCalculateCoordinates;
                        c12 = 4;
                        c13 = 2;
                        c14 = 3;
                        PerformException.Builder builder222 = new PerformException.Builder();
                        Locale locale222 = Locale.ROOT;
                        String description222 = getDescription();
                        Integer numValueOf522 = Integer.valueOf((int) fArr[c11]);
                        Integer numValueOf2222 = Integer.valueOf((int) fArr[1]);
                        Integer numValueOf3222 = Integer.valueOf((int) fArrDescribePrecision[c11]);
                        Integer numValueOf4222 = Integer.valueOf((int) fArrDescribePrecision[1]);
                        Object[] objArr222 = new Object[5];
                        objArr222[c11] = description222;
                        objArr222[1] = numValueOf522;
                        objArr222[c13] = numValueOf2222;
                        objArr222[c14] = numValueOf3222;
                        objArr222[c12] = numValueOf4222;
                        throw builder222.withActionDescription(String.format(locale222, "%s - At Coordinates: %d, %d and precision: %d, %d", objArr222)).withViewDescription(HumanReadables.describe(view)).withCause(e).build();
                    }
                } else {
                    fArr = fArrCalculateCoordinates;
                    c11 = 0;
                    c12 = 4;
                    c13 = 2;
                    c14 = 3;
                }
                int pressedStateDuration = ViewConfiguration.getPressedStateDuration();
                if (pressedStateDuration > 0) {
                    uiController2.loopMainThreadForAtLeast(pressedStateDuration);
                }
                if (statusSendTap == Tapper.Status.WARNING) {
                    if (!this.rollbackAction.isPresent()) {
                        break;
                    } else {
                        ((ViewAction) this.rollbackAction.get()).perform(uiController2, view);
                    }
                }
                i11++;
                fArrCalculateCoordinates = fArr;
            } catch (RuntimeException e16) {
                e = e16;
                fArr = fArrCalculateCoordinates;
                c11 = 0;
            }
        }
        uiController2 = uiController;
        fArr = fArrCalculateCoordinates;
        c11 = 0;
        c12 = 4;
        c13 = 2;
        c14 = 3;
        if (statusSendTap != Tapper.Status.FAILURE) {
            if (this.tapper == Tap.SINGLE && (view instanceof WebView)) {
                uiController2.loopMainThreadForAtLeast(ViewConfiguration.getDoubleTapTimeout());
                return;
            }
            return;
        }
        PerformException.Builder builderWithViewDescription = new PerformException.Builder().withActionDescription(getDescription()).withViewDescription(HumanReadables.describe(view));
        Locale locale3 = Locale.ROOT;
        Float fValueOf = Float.valueOf(fArr[c11]);
        Float fValueOf2 = Float.valueOf(fArr[1]);
        Float fValueOf3 = Float.valueOf(fArrDescribePrecision[c11]);
        Float fValueOf4 = Float.valueOf(fArrDescribePrecision[1]);
        Tapper tapper = this.tapper;
        CoordinatesProvider coordinatesProvider = this.coordinatesProvider;
        PrecisionDescriber precisionDescriber = this.precisionDescriber;
        Integer numValueOf6 = Integer.valueOf(i11);
        Boolean boolValueOf = Boolean.valueOf(this.rollbackAction.isPresent());
        Object[] objArr3 = new Object[9];
        objArr3[c11] = fValueOf;
        objArr3[1] = fValueOf2;
        objArr3[c13] = fValueOf3;
        objArr3[c14] = fValueOf4;
        objArr3[c12] = tapper;
        objArr3[5] = coordinatesProvider;
        objArr3[6] = precisionDescriber;
        objArr3[7] = numValueOf6;
        objArr3[8] = boolValueOf;
        throw builderWithViewDescription.withCause(new RuntimeException(String.format(locale3, "Couldn't click at: %s,%s precision: %s, %s . Tapper: %s coordinate provider: %s precision describer: %s. Tried %s times. With Rollback? %s", objArr3))).build();
    }

    public GeneralClickAction(Tapper tapper, CoordinatesProvider coordinatesProvider, PrecisionDescriber precisionDescriber, int i11, int i12, ViewAction viewAction) {
        this.coordinatesProvider = coordinatesProvider;
        this.tapper = tapper;
        this.precisionDescriber = precisionDescriber;
        this.inputDevice = i11;
        this.buttonState = i12;
        this.rollbackAction = Optional.fromNullable(viewAction);
    }

    @Deprecated
    public GeneralClickAction(Tapper tapper, CoordinatesProvider coordinatesProvider, PrecisionDescriber precisionDescriber, ViewAction viewAction) {
        this(tapper, coordinatesProvider, precisionDescriber, 0, 0, viewAction);
    }
}
