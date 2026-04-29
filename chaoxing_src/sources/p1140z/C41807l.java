package p1140z;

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
public class C41807l implements InterfaceC41809n, InterfaceC41805j {

    /* renamed from: d */
    public final String f151678d;

    /* renamed from: f */
    public final MergePaths f151680f;

    /* renamed from: a */
    public final Path f151675a = new Path();

    /* renamed from: b */
    public final Path f151676b = new Path();

    /* renamed from: c */
    public final Path f151677c = new Path();

    /* renamed from: e */
    public final List<InterfaceC41809n> f151679e = new ArrayList();

    /* renamed from: d */
    public final void m169087d() {
        for (int i11 = 0; i11 < this.f151679e.size(); i11++) {
            this.f151677c.addPath(this.f151679e.get(i11).getPath());
        }
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        for (int i11 = 0; i11 < this.f151679e.size(); i11++) {
            this.f151679e.get(i11).mo9497f(list, list2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f151681a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f151681a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f151681a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f151681a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f151681a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f151681a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @TargetApi(19)
    /* renamed from: e */
    public final void m169088e(Path.Op op2) {
        this.f151676b.reset();
        this.f151675a.reset();
        for (int size = this.f151679e.size() - 1; size >= 1; size--) {
            InterfaceC41809n interfaceC41809n = this.f151679e.get(size);
            if (interfaceC41809n instanceof C41799d) {
                C41799d c41799d = (C41799d) interfaceC41809n;
                List<InterfaceC41809n> listM169074j = c41799d.m169074j();
                for (int size2 = listM169074j.size() - 1; size2 >= 0; size2--) {
                    Path path = listM169074j.get(size2).getPath();
                    path.transform(c41799d.m169075k());
                    this.f151676b.addPath(path);
                }
            } else {
                this.f151676b.addPath(interfaceC41809n.getPath());
            }
        }
        InterfaceC41809n interfaceC41809n2 = this.f151679e.get(0);
        if (interfaceC41809n2 instanceof C41799d) {
            C41799d c41799d2 = (C41799d) interfaceC41809n2;
            List<InterfaceC41809n> listM169074j2 = c41799d2.m169074j();
            for (int i11 = 0; i11 < listM169074j2.size(); i11++) {
                Path path2 = listM169074j2.get(i11).getPath();
                path2.transform(c41799d2.m169075k());
                this.f151675a.addPath(path2);
            }
        } else {
            this.f151675a.set(interfaceC41809n2.getPath());
        }
        this.f151677c.op(this.f151675a, this.f151676b, op2);
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151678d;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        this.f151677c.reset();
        if (this.f151680f.m9414d()) {
            return this.f151677c;
        }
        int i11 = a.f151681a[this.f151680f.m9412b().ordinal()];
        if (i11 == 1) {
            m169087d();
        } else if (i11 == 2) {
            m169088e(Path.Op.UNION);
        } else if (i11 == 3) {
            m169088e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i11 == 4) {
            m169088e(Path.Op.INTERSECT);
        } else if (i11 == 5) {
            m169088e(Path.Op.XOR);
        }
        return this.f151677c;
    }

    public C41807l(MergePaths mergePaths) {
        this.f151678d = mergePaths.m9413c();
        this.f151680f = mergePaths;
    }

    @Override // p1140z.InterfaceC41805j
    /* renamed from: b */
    public void mo169086b(ListIterator<InterfaceC41798c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC41798c interfaceC41798cPrevious = listIterator.previous();
            if (interfaceC41798cPrevious instanceof InterfaceC41809n) {
                this.f151679e.add((InterfaceC41809n) interfaceC41798cPrevious);
                listIterator.remove();
            }
        }
    }
}
