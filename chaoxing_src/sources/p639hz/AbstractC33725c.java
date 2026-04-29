package p639hz;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import p667iz.C34992a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33725c extends AbstractC33723a {
    /* renamed from: g */
    public abstract void m136591g(@NonNull C28854g c28854g);

    /* renamed from: h */
    public abstract void m136592h(@NonNull C28854g c28854g);

    /* renamed from: i */
    public abstract void m136593i(@NonNull C28854g c28854g, @NonNull Exception exc);

    /* renamed from: j */
    public abstract void m136594j(@NonNull C28854g c28854g);

    /* renamed from: l */
    public abstract void m136595l(@NonNull C28854g c28854g);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hz.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f129073a;

        static {
            int[] iArr = new int[EndCause.values().length];
            f129073a = iArr;
            try {
                iArr[EndCause.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f129073a[EndCause.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f129073a[EndCause.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f129073a[EndCause.PRE_ALLOCATE_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f129073a[EndCause.FILE_BUSY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f129073a[EndCause.SAME_TASK_BUSY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // p667iz.C34992a.a
    /* renamed from: a */
    public void mo85607a(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull C34992a.b bVar) {
        switch (a.f129073a[endCause.ordinal()]) {
            case 1:
                m136592h(c28854g);
                break;
            case 2:
                m136591g(c28854g);
                break;
            case 3:
            case 4:
                m136593i(c28854g, exc);
                break;
            case 5:
            case 6:
                m136595l(c28854g);
                break;
            default:
                C28829c.m115066F("DownloadListener3", "Don't support " + endCause);
                break;
        }
    }

    @Override // p667iz.C34992a.a
    /* renamed from: e */
    public final void mo85610e(@NonNull C28854g c28854g, @NonNull C34992a.b bVar) {
        m136594j(c28854g);
    }
}
