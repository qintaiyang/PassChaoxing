package p407z;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(19)
/* renamed from: z.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7851l implements InterfaceC7853n, InterfaceC7849j {

    /* renamed from: d */
    public final String f24418d;

    /* renamed from: f */
    public final MergePaths f24420f;

    /* renamed from: a */
    public final Path f24415a = new Path();

    /* renamed from: b */
    public final Path f24416b = new Path();

    /* renamed from: c */
    public final Path f24417c = new Path();

    /* renamed from: e */
    public final List<InterfaceC7853n> f24419e = new ArrayList();

    /* renamed from: d */
    public final void m25910d() {
        for (int i9 = 0; i9 < this.f24419e.size(); i9++) {
            this.f24417c.addPath(this.f24419e.get(i9).getPath());
        }
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        for (int i9 = 0; i9 < this.f24419e.size(); i9++) {
            this.f24419e.get(i9).mo6209f(list, list2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24421a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f24421a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24421a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24421a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24421a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24421a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @TargetApi(19)
    /* renamed from: e */
    public final void m25911e(Path.Op op) {
        this.f24416b.reset();
        this.f24415a.reset();
        for (int size = this.f24419e.size() - 1; size >= 1; size--) {
            InterfaceC7853n interfaceC7853n = this.f24419e.get(size);
            if (interfaceC7853n instanceof C7843d) {
                C7843d c7843d = (C7843d) interfaceC7853n;
                List<InterfaceC7853n> listM25894j = c7843d.m25894j();
                for (int size2 = listM25894j.size() - 1; size2 >= 0; size2--) {
                    Path path = listM25894j.get(size2).getPath();
                    path.transform(c7843d.m25895k());
                    this.f24416b.addPath(path);
                }
            } else {
                this.f24416b.addPath(interfaceC7853n.getPath());
            }
        }
        InterfaceC7853n interfaceC7853n2 = this.f24419e.get(0);
        if (interfaceC7853n2 instanceof C7843d) {
            C7843d c7843d2 = (C7843d) interfaceC7853n2;
            List<InterfaceC7853n> listM25894j2 = c7843d2.m25894j();
            for (int i9 = 0; i9 < listM25894j2.size(); i9++) {
                Path path2 = listM25894j2.get(i9).getPath();
                path2.transform(c7843d2.m25895k());
                this.f24415a.addPath(path2);
            }
        } else {
            this.f24415a.set(interfaceC7853n2.getPath());
        }
        this.f24417c.op(this.f24415a, this.f24416b, op);
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24418d;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        this.f24417c.reset();
        if (this.f24420f.m6125d()) {
            return this.f24417c;
        }
        int i9 = a.f24421a[this.f24420f.m6123b().ordinal()];
        if (i9 == 1) {
            m25910d();
        } else if (i9 == 2) {
            m25911e(Path.Op.UNION);
        } else if (i9 == 3) {
            m25911e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i9 == 4) {
            m25911e(Path.Op.INTERSECT);
        } else if (i9 == 5) {
            m25911e(Path.Op.XOR);
        }
        return this.f24417c;
    }

    public C7851l(MergePaths mergePaths) {
        this.f24418d = mergePaths.m6124c();
        this.f24420f = mergePaths;
    }

    @Override // p407z.InterfaceC7849j
    /* renamed from: b */
    public void mo25909b(ListIterator<InterfaceC7842c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC7842c interfaceC7842cPrevious = listIterator.previous();
            if (interfaceC7842cPrevious instanceof InterfaceC7853n) {
                this.f24419e.add((InterfaceC7853n) interfaceC7842cPrevious);
                listIterator.remove();
            }
        }
    }
}
