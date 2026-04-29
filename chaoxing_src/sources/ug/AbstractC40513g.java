package ug;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ug.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC40513g implements Comparable<AbstractC40513g> {

    /* renamed from: a */
    public final int f147867a;

    /* renamed from: b */
    public Context f147868b;

    /* renamed from: c */
    public abstract void mo46393c(@NonNull AbstractC40514h helper);

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC40513g o11) {
        int i11 = this.f147867a;
        int i12 = o11.f147867a;
        if (i11 == i12) {
            return 0;
        }
        return i11 > i12 ? 1 : -1;
    }

    @NonNull
    /* renamed from: b */
    public Context m164904b() {
        return this.f147868b;
    }

    public AbstractC40513g(@NonNull Context context, int version) {
        this.f147868b = context.getApplicationContext();
        this.f147867a = version;
    }
}
