package f00;

import android.graphics.Canvas;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c00.InterfaceC3049b;
import com.p434rd.animation.type.AnimationType;
import g00.C33204a;
import h00.C33501a;
import k00.C35237a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f00.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32938b {

    /* renamed from: a */
    public InterfaceC3049b f126927a;

    /* renamed from: b */
    public C33501a f126928b;

    /* renamed from: c */
    public C33204a f126929c;

    /* renamed from: d */
    public b f126930d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f00.b$b */
    public interface b {
        /* renamed from: a */
        void m133971a(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f00.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f126931a;

        static {
            int[] iArr = new int[AnimationType.values().length];
            f126931a = iArr;
            try {
                iArr[AnimationType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f126931a[AnimationType.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f126931a[AnimationType.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f126931a[AnimationType.WORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f126931a[AnimationType.SLIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f126931a[AnimationType.FILL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f126931a[AnimationType.THIN_WORM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f126931a[AnimationType.DROP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f126931a[AnimationType.SWAP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f126931a[AnimationType.SCALE_DOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: a */
    public void m133964a(@NonNull Canvas canvas) {
        int iM134873c = this.f126929c.m134873c();
        for (int i11 = 0; i11 < iM134873c; i11++) {
            m133965b(canvas, i11, C35237a.m140240g(this.f126929c, i11), C35237a.m140241h(this.f126929c, i11));
        }
    }

    /* renamed from: b */
    public final void m133965b(@NonNull Canvas canvas, int i11, int i12, int i13) {
        boolean zM134843A = this.f126929c.m134843A();
        int iM134887q = this.f126929c.m134887q();
        int iM134888r = this.f126929c.m134888r();
        boolean z11 = false;
        boolean z12 = !zM134843A && (i11 == iM134887q || i11 == this.f126929c.m134876f());
        if (zM134843A && (i11 == iM134887q || i11 == iM134888r)) {
            z11 = true;
        }
        boolean z13 = z12 | z11;
        this.f126928b.m135663k(i11, i12, i13);
        if (this.f126927a == null || !z13) {
            this.f126928b.m135653a(canvas, z13);
        } else {
            m133966c(canvas);
        }
    }

    /* renamed from: c */
    public final void m133966c(@NonNull Canvas canvas) {
        switch (a.f126931a[this.f126929c.m134871b().ordinal()]) {
            case 1:
                this.f126928b.m135653a(canvas, true);
                break;
            case 2:
                this.f126928b.m135654b(canvas, this.f126927a);
                break;
            case 3:
                this.f126928b.m135657e(canvas, this.f126927a);
                break;
            case 4:
                this.f126928b.m135662j(canvas, this.f126927a);
                break;
            case 5:
                this.f126928b.m135659g(canvas, this.f126927a);
                break;
            case 6:
                this.f126928b.m135656d(canvas, this.f126927a);
                break;
            case 7:
                this.f126928b.m135661i(canvas, this.f126927a);
                break;
            case 8:
                this.f126928b.m135655c(canvas, this.f126927a);
                break;
            case 9:
                this.f126928b.m135660h(canvas, this.f126927a);
                break;
            case 10:
                this.f126928b.m135658f(canvas, this.f126927a);
                break;
        }
    }

    /* renamed from: d */
    public final void m133967d(float f11, float f12) {
        int iM140237d;
        if (this.f126930d == null || (iM140237d = C35237a.m140237d(this.f126929c, f11, f12)) < 0) {
            return;
        }
        this.f126930d.m133971a(iM140237d);
    }

    /* renamed from: e */
    public void m133968e(@Nullable b bVar) {
        this.f126930d = bVar;
    }

    /* renamed from: f */
    public void m133969f(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            m133967d(motionEvent.getX(), motionEvent.getY());
        }
    }

    /* renamed from: g */
    public void m133970g(@Nullable InterfaceC3049b interfaceC3049b) {
        this.f126927a = interfaceC3049b;
    }

    public C32938b(@NonNull C33204a c33204a) {
        this.f126929c = c33204a;
        this.f126928b = new C33501a(c33204a);
    }
}
