package androidx.navigation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityNavArgsLazyKt {
    @MainThread
    public static final /* synthetic */ <Args extends NavArgs> NavArgsLazy<Args> navArgs(final Activity activity) {
        C35645f0.m144276p(activity, "<this>");
        C35645f0.m144285y(4, "Args");
        return new NavArgsLazy<>(C35661n0.m144339d(NavArgs.class), new InterfaceC39199a<Bundle>() { // from class: androidx.navigation.ActivityNavArgsLazyKt.navArgs.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @NotNull
            public final Bundle invoke() {
                Bundle extras;
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Activity activity2 = activity;
                    extras = intent.getExtras();
                    if (extras == null) {
                        throw new IllegalStateException("Activity " + activity2 + " has null extras in " + intent);
                    }
                } else {
                    extras = null;
                }
                if (extras != null) {
                    return extras;
                }
                throw new IllegalStateException("Activity " + activity + " has a null Intent");
            }
        });
    }
}
