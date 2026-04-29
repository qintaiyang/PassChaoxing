package mw;

import com.fanzhou.widget.spinkit.Style;
import p900qw.C39329a;
import p900qw.C39330b;
import p900qw.C39331c;
import p900qw.C39332d;
import p900qw.C39333e;
import p900qw.C39334f;
import p900qw.C39335g;
import p900qw.C39336h;
import p900qw.C39337i;
import p900qw.C39338j;
import p900qw.C39339k;
import p900qw.C39340l;
import p900qw.C39341m;
import p900qw.C39342n;
import p900qw.C39343o;
import pw.AbstractC39145f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37819a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mw.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f139635a;

        static {
            int[] iArr = new int[Style.values().length];
            f139635a = iArr;
            try {
                iArr[Style.ROTATING_PLANE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f139635a[Style.DOUBLE_BOUNCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f139635a[Style.WAVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f139635a[Style.WANDERING_CUBES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f139635a[Style.PULSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f139635a[Style.CHASING_DOTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f139635a[Style.THREE_BOUNCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f139635a[Style.CIRCLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f139635a[Style.CUBE_GRID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f139635a[Style.FADING_CIRCLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f139635a[Style.FOLDING_CUBE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f139635a[Style.ROTATING_CIRCLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f139635a[Style.MULTIPLE_PULSE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f139635a[Style.PULSE_RING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f139635a[Style.MULTIPLE_PULSE_RING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* renamed from: a */
    public static AbstractC39145f m155582a(Style style) {
        switch (a.f139635a[style.ordinal()]) {
            case 1:
                return new C39340l();
            case 2:
                return new C39332d();
            case 3:
                return new C39343o();
            case 4:
                return new C39342n();
            case 5:
                return new C39337i();
            case 6:
                return new C39329a();
            case 7:
                return new C39341m();
            case 8:
                return new C39330b();
            case 9:
                return new C39331c();
            case 10:
                return new C39333e();
            case 11:
                return new C39334f();
            case 12:
                return new C39339k();
            case 13:
                return new C39335g();
            case 14:
                return new C39338j();
            case 15:
                return new C39336h();
            default:
                return null;
        }
    }
}
