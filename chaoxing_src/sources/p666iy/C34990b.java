package p666iy;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import org.threeten.p836bp.zone.TzdbZoneRulesProvider;
import org.threeten.p836bp.zone.ZoneRulesInitializer;
import org.threeten.p836bp.zone.ZoneRulesProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iy.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C34990b extends ZoneRulesInitializer {

    /* renamed from: a */
    public final Context f132406a;

    /* renamed from: b */
    public final String f132407b;

    @Override // org.threeten.p836bp.zone.ZoneRulesInitializer
    public void initializeProviders() throws IOException {
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = this.f132406a.getAssets().open(this.f132407b);
                TzdbZoneRulesProvider tzdbZoneRulesProvider = new TzdbZoneRulesProvider(inputStreamOpen);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                ZoneRulesProvider.registerProvider(tzdbZoneRulesProvider);
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new IllegalStateException(this.f132407b + " missing from assets", e11);
        }
    }

    public C34990b(Context context, String str) {
        this.f132406a = context;
        this.f132407b = str;
    }
}
