package androidx.test.espresso.action;

import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class TranslatedCoordinatesProvider implements CoordinatesProvider {
    final CoordinatesProvider coordinatesProvider;

    /* renamed from: dx */
    final float f1833dx;

    /* renamed from: dy */
    final float f1834dy;

    @Override // androidx.test.espresso.action.CoordinatesProvider
    public float[] calculateCoordinates(View view) {
        float[] fArrCalculateCoordinates = this.coordinatesProvider.calculateCoordinates(view);
        fArrCalculateCoordinates[0] = fArrCalculateCoordinates[0] + (this.f1833dx * view.getWidth());
        fArrCalculateCoordinates[1] = fArrCalculateCoordinates[1] + (this.f1834dy * view.getHeight());
        return fArrCalculateCoordinates;
    }

    public TranslatedCoordinatesProvider(CoordinatesProvider coordinatesProvider, float f11, float f12) {
        this.coordinatesProvider = coordinatesProvider;
        this.f1833dx = f11;
        this.f1834dy = f12;
    }
}
