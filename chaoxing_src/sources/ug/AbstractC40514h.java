package ug;

import android.content.Context;
import androidx.annotation.NonNull;
import ie.C33967m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ug.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC40514h {

    /* renamed from: d */
    public static final String f147869d = "version";

    /* renamed from: a */
    public final String f147870a;

    /* renamed from: b */
    public final int f147871b;

    /* renamed from: c */
    public a f147872c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ug.h$a */
    public class a {

        /* renamed from: a */
        public List<AbstractC40513g> f147873a = new ArrayList();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ug.h$a$a, reason: collision with other inner class name */
        public class C42322a implements Comparator<AbstractC40513g> {
            public C42322a() {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(AbstractC40513g o12, AbstractC40513g o22) {
                return o12.compareTo(o22);
            }
        }

        /* renamed from: a */
        public a m164910a(AbstractC40513g... migrations) {
            for (AbstractC40513g abstractC40513g : migrations) {
                this.f147873a.add(abstractC40513g);
            }
            return this;
        }

        public a() {
        }

        /* renamed from: b */
        public List<AbstractC40513g> m164911b() {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f147873a);
            Collections.sort(arrayList, new C42322a());
            return arrayList;
        }
    }

    /* renamed from: a */
    public AbstractC40514h m164905a(@NonNull AbstractC40513g... migrations) {
        for (AbstractC40513g abstractC40513g : migrations) {
            if (abstractC40513g.f147867a > this.f147871b) {
                throw new RuntimeException(abstractC40513g.getClass().getName() + ".version > " + getClass().getName() + ".version");
            }
            this.f147872c.m164910a(abstractC40513g);
        }
        return this;
    }

    /* renamed from: b */
    public abstract void mo46394b(@NonNull Context context);

    /* renamed from: c */
    public List<AbstractC40513g> m164906c() {
        return this.f147872c.m164911b();
    }

    /* renamed from: d */
    public boolean m164907d(@NonNull Context context) {
        return m164908e(context, this.f147871b);
    }

    /* renamed from: e */
    public boolean m164908e(@NonNull Context context, int version) {
        return C33967m.m137204k(context, this.f147870a, "version", 0) >= version;
    }

    /* renamed from: f */
    public void m164909f(@NonNull Context context, int version) {
        C33967m.m137216w(context, this.f147870a, "version", version);
    }

    public AbstractC40514h(@NonNull String migrationName, int version) {
        this.f147870a = migrationName;
        this.f147871b = version;
    }
}
