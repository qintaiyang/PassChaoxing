package com.chaoxing.study.screencast.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.libraryscreencast.C8175R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RockerView extends View {

    /* renamed from: B */
    public static final String f94177B = "RockerView";

    /* renamed from: C */
    public static final int f94178C = 400;

    /* renamed from: C0 */
    public static final int f94179C0 = 0;

    /* renamed from: D */
    public static final float f94180D = 0.5f;

    /* renamed from: E */
    public static final double f94181E = 0.0d;

    /* renamed from: F */
    public static final double f94182F = 360.0d;

    /* renamed from: G */
    public static final double f94183G = 90.0d;

    /* renamed from: H */
    public static final double f94184H = 270.0d;

    /* renamed from: I */
    public static final double f94185I = 0.0d;

    /* renamed from: J */
    public static final double f94186J = 180.0d;

    /* renamed from: K */
    public static final double f94187K = 0.0d;

    /* renamed from: L */
    public static final double f94188L = 90.0d;

    /* renamed from: M */
    public static final double f94189M = 180.0d;

    /* renamed from: N */
    public static final double f94190N = 270.0d;

    /* renamed from: O */
    public static final double f94191O = 45.0d;

    /* renamed from: P */
    public static final double f94192P = 135.0d;

    /* renamed from: P0 */
    public static final int f94193P0 = 1;

    /* renamed from: Q */
    public static final double f94194Q = 225.0d;

    /* renamed from: R */
    public static final double f94195R = 315.0d;

    /* renamed from: S */
    public static final double f94196S = 22.5d;

    /* renamed from: T */
    public static final double f94197T = 67.5d;

    /* renamed from: U */
    public static final double f94198U = 112.5d;

    /* renamed from: V */
    public static final double f94199V = 157.5d;

    /* renamed from: V0 */
    public static final int f94200V0 = 2;

    /* renamed from: W */
    public static final double f94201W = 202.5d;

    /* renamed from: W0 */
    public static final int f94202W0 = 3;

    /* renamed from: X0 */
    public static final int f94203X0 = 4;

    /* renamed from: Y0 */
    public static final int f94204Y0 = 5;

    /* renamed from: Z0 */
    public static final int f94205Z0 = 6;

    /* renamed from: a0 */
    public static final double f94206a0 = 247.5d;

    /* renamed from: a1 */
    public static final int f94207a1 = 7;

    /* renamed from: b0 */
    public static final double f94208b0 = 292.5d;

    /* renamed from: c0 */
    public static final double f94209c0 = 337.5d;

    /* renamed from: A */
    public int f94210A;

    /* renamed from: a */
    public Paint f94211a;

    /* renamed from: b */
    public Paint f94212b;

    /* renamed from: c */
    public Point f94213c;

    /* renamed from: d */
    public Point f94214d;

    /* renamed from: e */
    public int f94215e;

    /* renamed from: f */
    public float f94216f;

    /* renamed from: g */
    public int f94217g;

    /* renamed from: h */
    public CallBackMode f94218h;

    /* renamed from: i */
    public InterfaceC24784b f94219i;

    /* renamed from: j */
    public InterfaceC24786d f94220j;

    /* renamed from: k */
    public InterfaceC24785c f94221k;

    /* renamed from: l */
    public DirectionMode f94222l;

    /* renamed from: m */
    public Direction f94223m;

    /* renamed from: n */
    public float f94224n;

    /* renamed from: o */
    public boolean f94225o;

    /* renamed from: p */
    public float f94226p;

    /* renamed from: q */
    public int f94227q;

    /* renamed from: r */
    public int f94228r;

    /* renamed from: s */
    public Bitmap f94229s;

    /* renamed from: t */
    public Bitmap f94230t;

    /* renamed from: u */
    public Bitmap f94231u;

    /* renamed from: v */
    public int f94232v;

    /* renamed from: w */
    public int f94233w;

    /* renamed from: x */
    public Bitmap f94234x;

    /* renamed from: y */
    public Bitmap f94235y;

    /* renamed from: z */
    public Bitmap f94236z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CallBackMode {
        CALL_BACK_MODE_MOVE,
        CALL_BACK_MODE_STATE_CHANGE,
        CALL_BACK_MODE_STATE_DISTANCE_CHANGE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Direction {
        DIRECTION_LEFT,
        DIRECTION_RIGHT,
        DIRECTION_UP,
        DIRECTION_DOWN,
        DIRECTION_UP_LEFT,
        DIRECTION_UP_RIGHT,
        DIRECTION_DOWN_LEFT,
        DIRECTION_DOWN_RIGHT,
        DIRECTION_CENTER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DirectionMode {
        DIRECTION_2_HORIZONTAL,
        DIRECTION_2_VERTICAL,
        DIRECTION_4_ROTATE_0,
        DIRECTION_4_ROTATE_45,
        DIRECTION_8
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.RockerView$b */
    public interface InterfaceC24784b {
        /* renamed from: a */
        void m101334a(double d11);

        void onFinish();

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.RockerView$c */
    public interface InterfaceC24785c {
        /* renamed from: a */
        void m101335a(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.RockerView$d */
    public interface InterfaceC24786d {
        /* renamed from: a */
        void mo60184a(Direction direction);

        void onFinish();

        void onStart();
    }

    /* renamed from: a */
    public final void m101322a(double d11, float f11) {
        Log.d("distance", f11 + "");
        float fAbs = Math.abs(f11 - this.f94224n);
        float f12 = this.f94226p;
        int i11 = this.f94227q;
        if (fAbs >= f12 / i11) {
            this.f94224n = f11;
            InterfaceC24785c interfaceC24785c = this.f94221k;
            if (interfaceC24785c != null) {
                interfaceC24785c.m101335a((int) (f11 / (f12 / i11)));
            }
        }
        InterfaceC24784b interfaceC24784b = this.f94219i;
        if (interfaceC24784b != null) {
            interfaceC24784b.m101334a(d11);
        }
        if (this.f94220j != null) {
            CallBackMode callBackMode = CallBackMode.CALL_BACK_MODE_MOVE;
            CallBackMode callBackMode2 = this.f94218h;
            if (callBackMode == callBackMode2) {
                int i12 = C24783a.f94237a[this.f94222l.ordinal()];
                if (i12 == 1) {
                    if ((0.0d <= d11 && 90.0d > d11) || (270.0d <= d11 && 360.0d > d11)) {
                        this.f94220j.mo60184a(Direction.DIRECTION_RIGHT);
                        return;
                    } else {
                        if (90.0d > d11 || 270.0d <= d11) {
                            return;
                        }
                        this.f94220j.mo60184a(Direction.DIRECTION_LEFT);
                        return;
                    }
                }
                if (i12 == 2) {
                    if (0.0d <= d11 && 180.0d > d11) {
                        this.f94220j.mo60184a(Direction.DIRECTION_DOWN);
                        return;
                    } else {
                        if (180.0d > d11 || 360.0d <= d11) {
                            return;
                        }
                        this.f94220j.mo60184a(Direction.DIRECTION_UP);
                        return;
                    }
                }
                if (i12 == 3) {
                    if (0.0d <= d11 && 90.0d > d11) {
                        this.f94220j.mo60184a(Direction.DIRECTION_DOWN_RIGHT);
                        return;
                    }
                    if (90.0d <= d11 && 180.0d > d11) {
                        this.f94220j.mo60184a(Direction.DIRECTION_DOWN_LEFT);
                        return;
                    }
                    if (180.0d <= d11 && 270.0d > d11) {
                        this.f94220j.mo60184a(Direction.DIRECTION_UP_LEFT);
                        return;
                    } else {
                        if (270.0d > d11 || 360.0d <= d11) {
                            return;
                        }
                        this.f94220j.mo60184a(Direction.DIRECTION_UP_RIGHT);
                        return;
                    }
                }
                if (i12 == 4) {
                    if ((0.0d <= d11 && 45.0d > d11) || (315.0d <= d11 && 360.0d > d11)) {
                        this.f94220j.mo60184a(Direction.DIRECTION_RIGHT);
                        return;
                    }
                    if (45.0d <= d11 && 135.0d > d11) {
                        this.f94220j.mo60184a(Direction.DIRECTION_DOWN);
                        return;
                    }
                    if (135.0d <= d11 && 225.0d > d11) {
                        this.f94220j.mo60184a(Direction.DIRECTION_LEFT);
                        return;
                    } else {
                        if (225.0d > d11 || 315.0d <= d11) {
                            return;
                        }
                        this.f94220j.mo60184a(Direction.DIRECTION_UP);
                        return;
                    }
                }
                if (i12 != 5) {
                    return;
                }
                if ((0.0d <= d11 && 22.5d > d11) || (337.5d <= d11 && 360.0d > d11)) {
                    this.f94220j.mo60184a(Direction.DIRECTION_RIGHT);
                    return;
                }
                if (22.5d <= d11 && 67.5d > d11) {
                    this.f94220j.mo60184a(Direction.DIRECTION_DOWN_RIGHT);
                    return;
                }
                if (67.5d <= d11 && 112.5d > d11) {
                    this.f94220j.mo60184a(Direction.DIRECTION_DOWN);
                    return;
                }
                if (112.5d <= d11 && 157.5d > d11) {
                    this.f94220j.mo60184a(Direction.DIRECTION_DOWN_LEFT);
                    return;
                }
                if (157.5d <= d11 && 202.5d > d11) {
                    this.f94220j.mo60184a(Direction.DIRECTION_LEFT);
                    return;
                }
                if (202.5d <= d11 && 247.5d > d11) {
                    this.f94220j.mo60184a(Direction.DIRECTION_UP_LEFT);
                    return;
                }
                if (247.5d <= d11 && 292.5d > d11) {
                    this.f94220j.mo60184a(Direction.DIRECTION_UP);
                    return;
                } else {
                    if (292.5d > d11 || 337.5d <= d11) {
                        return;
                    }
                    this.f94220j.mo60184a(Direction.DIRECTION_UP_RIGHT);
                    return;
                }
            }
            if (CallBackMode.CALL_BACK_MODE_STATE_CHANGE == callBackMode2) {
                int i13 = C24783a.f94237a[this.f94222l.ordinal()];
                if (i13 == 1) {
                    if ((0.0d <= d11 && 90.0d > d11) || (270.0d <= d11 && 360.0d > d11)) {
                        Direction direction = this.f94223m;
                        Direction direction2 = Direction.DIRECTION_RIGHT;
                        if (direction != direction2) {
                            this.f94223m = direction2;
                            this.f94220j.mo60184a(direction2);
                            return;
                        }
                    }
                    if (90.0d > d11 || 270.0d <= d11) {
                        return;
                    }
                    Direction direction3 = this.f94223m;
                    Direction direction4 = Direction.DIRECTION_LEFT;
                    if (direction3 != direction4) {
                        this.f94223m = direction4;
                        this.f94220j.mo60184a(direction4);
                        return;
                    }
                    return;
                }
                if (i13 == 2) {
                    if (0.0d <= d11 && 180.0d > d11) {
                        Direction direction5 = this.f94223m;
                        Direction direction6 = Direction.DIRECTION_DOWN;
                        if (direction5 != direction6) {
                            this.f94223m = direction6;
                            this.f94220j.mo60184a(direction6);
                            return;
                        }
                    }
                    if (180.0d > d11 || 360.0d <= d11) {
                        return;
                    }
                    Direction direction7 = this.f94223m;
                    Direction direction8 = Direction.DIRECTION_UP;
                    if (direction7 != direction8) {
                        this.f94223m = direction8;
                        this.f94220j.mo60184a(direction8);
                        return;
                    }
                    return;
                }
                if (i13 == 3) {
                    if (0.0d <= d11 && 90.0d > d11) {
                        Direction direction9 = this.f94223m;
                        Direction direction10 = Direction.DIRECTION_DOWN_RIGHT;
                        if (direction9 != direction10) {
                            this.f94223m = direction10;
                            this.f94220j.mo60184a(direction10);
                            return;
                        }
                    }
                    if (90.0d <= d11 && 180.0d > d11) {
                        Direction direction11 = this.f94223m;
                        Direction direction12 = Direction.DIRECTION_DOWN_LEFT;
                        if (direction11 != direction12) {
                            this.f94223m = direction12;
                            this.f94220j.mo60184a(direction12);
                            return;
                        }
                    }
                    if (180.0d <= d11 && 270.0d > d11) {
                        Direction direction13 = this.f94223m;
                        Direction direction14 = Direction.DIRECTION_UP_LEFT;
                        if (direction13 != direction14) {
                            this.f94223m = direction14;
                            this.f94220j.mo60184a(direction14);
                            return;
                        }
                    }
                    if (270.0d > d11 || 360.0d <= d11) {
                        return;
                    }
                    Direction direction15 = this.f94223m;
                    Direction direction16 = Direction.DIRECTION_UP_RIGHT;
                    if (direction15 != direction16) {
                        this.f94223m = direction16;
                        this.f94220j.mo60184a(direction16);
                        return;
                    }
                    return;
                }
                if (i13 == 4) {
                    if ((0.0d <= d11 && 45.0d > d11) || (315.0d <= d11 && 360.0d > d11)) {
                        Direction direction17 = this.f94223m;
                        Direction direction18 = Direction.DIRECTION_RIGHT;
                        if (direction17 != direction18) {
                            this.f94223m = direction18;
                            this.f94220j.mo60184a(direction18);
                            return;
                        }
                    }
                    if (45.0d <= d11 && 135.0d > d11) {
                        Direction direction19 = this.f94223m;
                        Direction direction20 = Direction.DIRECTION_DOWN;
                        if (direction19 != direction20) {
                            this.f94223m = direction20;
                            this.f94220j.mo60184a(direction20);
                            return;
                        }
                    }
                    if (135.0d <= d11 && 225.0d > d11) {
                        Direction direction21 = this.f94223m;
                        Direction direction22 = Direction.DIRECTION_LEFT;
                        if (direction21 != direction22) {
                            this.f94223m = direction22;
                            this.f94220j.mo60184a(direction22);
                            return;
                        }
                    }
                    if (225.0d > d11 || 315.0d <= d11) {
                        return;
                    }
                    Direction direction23 = this.f94223m;
                    Direction direction24 = Direction.DIRECTION_UP;
                    if (direction23 != direction24) {
                        this.f94223m = direction24;
                        this.f94220j.mo60184a(direction24);
                        return;
                    }
                    return;
                }
                if (i13 != 5) {
                    return;
                }
                if ((0.0d <= d11 && 22.5d > d11) || (337.5d <= d11 && 360.0d > d11)) {
                    Direction direction25 = this.f94223m;
                    Direction direction26 = Direction.DIRECTION_RIGHT;
                    if (direction25 != direction26) {
                        this.f94223m = direction26;
                        this.f94220j.mo60184a(direction26);
                        return;
                    }
                }
                if (22.5d <= d11 && 67.5d > d11) {
                    Direction direction27 = this.f94223m;
                    Direction direction28 = Direction.DIRECTION_DOWN_RIGHT;
                    if (direction27 != direction28) {
                        this.f94223m = direction28;
                        this.f94220j.mo60184a(direction28);
                        return;
                    }
                }
                if (67.5d <= d11 && 112.5d > d11) {
                    Direction direction29 = this.f94223m;
                    Direction direction30 = Direction.DIRECTION_DOWN;
                    if (direction29 != direction30) {
                        this.f94223m = direction30;
                        this.f94220j.mo60184a(direction30);
                        return;
                    }
                }
                if (112.5d <= d11 && 157.5d > d11) {
                    Direction direction31 = this.f94223m;
                    Direction direction32 = Direction.DIRECTION_DOWN_LEFT;
                    if (direction31 != direction32) {
                        this.f94223m = direction32;
                        this.f94220j.mo60184a(direction32);
                        return;
                    }
                }
                if (157.5d <= d11 && 202.5d > d11) {
                    Direction direction33 = this.f94223m;
                    Direction direction34 = Direction.DIRECTION_LEFT;
                    if (direction33 != direction34) {
                        this.f94223m = direction34;
                        this.f94220j.mo60184a(direction34);
                        return;
                    }
                }
                if (202.5d <= d11 && 247.5d > d11) {
                    Direction direction35 = this.f94223m;
                    Direction direction36 = Direction.DIRECTION_UP_LEFT;
                    if (direction35 != direction36) {
                        this.f94223m = direction36;
                        this.f94220j.mo60184a(direction36);
                        return;
                    }
                }
                if (247.5d <= d11 && 292.5d > d11) {
                    Direction direction37 = this.f94223m;
                    Direction direction38 = Direction.DIRECTION_UP;
                    if (direction37 != direction38) {
                        this.f94223m = direction38;
                        this.f94220j.mo60184a(direction38);
                        return;
                    }
                }
                if (292.5d > d11 || 337.5d <= d11) {
                    return;
                }
                Direction direction39 = this.f94223m;
                Direction direction40 = Direction.DIRECTION_UP_RIGHT;
                if (direction39 != direction40) {
                    this.f94223m = direction40;
                    this.f94220j.mo60184a(direction40);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.RockerView$a */
    public static /* synthetic */ class C24783a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f94237a;

        static {
            int[] iArr = new int[DirectionMode.values().length];
            f94237a = iArr;
            try {
                iArr[DirectionMode.DIRECTION_2_HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94237a[DirectionMode.DIRECTION_2_VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94237a[DirectionMode.DIRECTION_4_ROTATE_0.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94237a[DirectionMode.DIRECTION_4_ROTATE_45.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f94237a[DirectionMode.DIRECTION_8.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: b */
    public final void m101323b() {
        this.f94223m = Direction.DIRECTION_CENTER;
        InterfaceC24784b interfaceC24784b = this.f94219i;
        if (interfaceC24784b != null) {
            interfaceC24784b.onFinish();
        }
        InterfaceC24786d interfaceC24786d = this.f94220j;
        if (interfaceC24786d != null) {
            interfaceC24786d.onFinish();
        }
    }

    /* renamed from: c */
    public final void m101324c() {
        this.f94223m = Direction.DIRECTION_CENTER;
        InterfaceC24784b interfaceC24784b = this.f94219i;
        if (interfaceC24784b != null) {
            interfaceC24784b.onStart();
        }
        InterfaceC24786d interfaceC24786d = this.f94220j;
        if (interfaceC24786d != null) {
            interfaceC24786d.onStart();
        }
    }

    /* renamed from: d */
    public final void m101325d(boolean z11) {
        int i11 = this.f94228r;
        if (i11 == 0 || 2 == i11) {
            if (z11) {
                if (this.f94230t == null) {
                    this.f94230t = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8175R.drawable.study_screencast_rock_view_background_pressed);
                }
                this.f94229s = this.f94230t;
                Canvas canvas = new Canvas();
                Rect rect = new Rect(0, 0, this.f94229s.getWidth(), this.f94229s.getHeight());
                Point point = this.f94214d;
                int i12 = point.x;
                int i13 = this.f94215e;
                int i14 = point.y;
                canvas.drawBitmap(this.f94229s, rect, new Rect(i12 - i13, i14 - i13, i12 + i13, i14 + i13), this.f94211a);
                return;
            }
            if (this.f94231u == null) {
                this.f94231u = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8175R.drawable.study_screencast_rock_view_background_normal);
            }
            this.f94229s = this.f94231u;
            Canvas canvas2 = new Canvas();
            Rect rect2 = new Rect(0, 0, this.f94229s.getWidth(), this.f94229s.getHeight());
            Point point2 = this.f94214d;
            int i15 = point2.x;
            int i16 = this.f94215e;
            int i17 = point2.y;
            canvas2.drawBitmap(this.f94229s, rect2, new Rect(i15 - i16, i17 - i16, i15 + i16, i17 + i16), this.f94211a);
        }
    }

    /* renamed from: e */
    public final void m101326e(boolean z11) {
        int i11 = this.f94233w;
        if (4 == i11 || 6 == i11) {
            if (z11) {
                if (this.f94235y == null) {
                    this.f94235y = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8175R.drawable.study_screencast_rock_handle_pressed);
                }
                this.f94234x = this.f94235y;
                Canvas canvas = new Canvas();
                Rect rect = new Rect(0, 0, this.f94234x.getWidth(), this.f94234x.getHeight());
                Point point = this.f94213c;
                int i12 = point.x;
                int i13 = this.f94217g;
                int i14 = point.y;
                canvas.drawBitmap(this.f94234x, rect, new Rect(i12 - i13, i14 - i13, i12 + i13, i14 + i13), this.f94212b);
                return;
            }
            if (this.f94236z == null) {
                this.f94236z = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8175R.drawable.study_screencast_rock_handle_normal);
            }
            this.f94234x = this.f94236z;
            Canvas canvas2 = new Canvas();
            Rect rect2 = new Rect(0, 0, this.f94234x.getWidth(), this.f94234x.getHeight());
            Point point2 = this.f94213c;
            int i15 = point2.x;
            int i16 = this.f94217g;
            int i17 = point2.y;
            canvas2.drawBitmap(this.f94234x, rect2, new Rect(i15 - i16, i17 - i16, i15 + i16, i17 + i16), this.f94212b);
        }
    }

    /* renamed from: g */
    public final CallBackMode m101328g(int i11) {
        return i11 != 0 ? i11 != 1 ? this.f94218h : CallBackMode.CALL_BACK_MODE_STATE_CHANGE : CallBackMode.CALL_BACK_MODE_MOVE;
    }

    /* renamed from: h */
    public final Point m101329h(Point point, Point point2, float f11, float f12) {
        float f13 = point2.x - point.x;
        float f14 = point2.y - point.y;
        float fSqrt = (float) Math.sqrt((f13 * f13) + (f14 * f14));
        double dAcos = Math.acos(f13 / fSqrt) * (point2.y < point.y ? -1 : 1);
        double dM101332k = m101332k(dAcos);
        if (fSqrt + f12 <= f11) {
            m101322a(dM101332k, (int) fSqrt);
            return point2;
        }
        double d11 = f11 - f12;
        int iCos = (int) (point.x + (Math.cos(dAcos) * d11));
        int iSin = (int) (point.y + (d11 * Math.sin(dAcos)));
        int i11 = point.x;
        int i12 = point.y;
        m101322a(dM101332k, (int) Math.sqrt(((iCos - i11) * (iCos - i11)) + ((iSin - i12) * (iSin - i12))));
        return new Point(iCos, iSin);
    }

    /* renamed from: i */
    public final void m101330i(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8175R.styleable.study_screencast_RockerView);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C8175R.styleable.study_screencast_RockerView_study_screencast_areaBackground);
        if (drawable == null) {
            this.f94228r = 3;
        } else if (drawable instanceof BitmapDrawable) {
            this.f94229s = ((BitmapDrawable) drawable).getBitmap();
            this.f94228r = 0;
        } else if (drawable instanceof GradientDrawable) {
            this.f94229s = m101327f(drawable);
            this.f94228r = 2;
        } else if (drawable instanceof ColorDrawable) {
            this.f94232v = ((ColorDrawable) drawable).getColor();
            this.f94228r = 1;
        } else {
            this.f94228r = 3;
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C8175R.styleable.study_screencast_RockerView_study_screencast_rockerBackground);
        if (drawable2 == null) {
            this.f94233w = 7;
        } else if (drawable2 instanceof BitmapDrawable) {
            this.f94234x = ((BitmapDrawable) drawable2).getBitmap();
            this.f94233w = 4;
        } else if (drawable2 instanceof GradientDrawable) {
            this.f94234x = m101327f(drawable2);
            this.f94233w = 6;
        } else if (drawable2 instanceof ColorDrawable) {
            this.f94210A = ((ColorDrawable) drawable2).getColor();
            this.f94233w = 5;
        } else {
            this.f94233w = 7;
        }
        this.f94216f = typedArrayObtainStyledAttributes.getFloat(C8175R.styleable.study_screencast_RockerView_study_screencast_rockerScale, 0.5f);
        this.f94227q = typedArrayObtainStyledAttributes.getInt(C8175R.styleable.study_screencast_RockerView_study_screencast_rockerSpeedLevel, 10);
        this.f94218h = m101328g(typedArrayObtainStyledAttributes.getInt(C8175R.styleable.study_screencast_RockerView_study_screencast_rockerCallBackMode, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    public final void m101331j(float f11, float f12) {
        this.f94213c.set((int) f11, (int) f12);
        invalidate();
    }

    /* renamed from: l */
    public void m101333l(DirectionMode directionMode, InterfaceC24786d interfaceC24786d) {
        this.f94222l = directionMode;
        this.f94220j = interfaceC24786d;
    }

    public void setCallBackMode(CallBackMode callBackMode) {
        this.f94218h = callBackMode;
    }

    public void setOnAngleChangeListener(InterfaceC24784b interfaceC24784b) {
        this.f94219i = interfaceC24784b;
    }

    public void setOnDistanceLevelListener(InterfaceC24785c interfaceC24785c) {
        this.f94221k = interfaceC24785c;
    }

    public RockerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f94218h = CallBackMode.CALL_BACK_MODE_MOVE;
        this.f94223m = Direction.DIRECTION_CENTER;
        this.f94224n = 0.0f;
        this.f94225o = false;
        this.f94226p = 0.0f;
        this.f94227q = 10;
        this.f94228r = 3;
        this.f94233w = 7;
        m101330i(context, attributeSet);
        isInEditMode();
        Paint paint = new Paint();
        this.f94211a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f94212b = paint2;
        paint2.setAntiAlias(true);
        this.f94214d = new Point();
        this.f94213c = new Point();
    }

    /* renamed from: f */
    public final Bitmap m101327f(Drawable drawable) {
        Bitmap.Config config;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f11;
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i11 = measuredWidth / 2;
        int i12 = measuredHeight / 2;
        this.f94214d.set(i11, i12);
        if (measuredWidth <= measuredHeight) {
            f11 = i11;
        } else {
            f11 = i12;
        }
        int i13 = (int) (f11 / (this.f94216f + 1.0f));
        this.f94215e = i13;
        this.f94217g = (int) (i13 * this.f94216f);
        Point point = this.f94213c;
        if (point.x == 0 || point.y == 0) {
            Point point2 = this.f94214d;
            point.set(point2.x, point2.y);
        }
        int i14 = this.f94228r;
        if (i14 != 0 && 2 != i14) {
            if (1 == i14) {
                this.f94211a.setColor(this.f94232v);
                Point point3 = this.f94214d;
                canvas.drawCircle(point3.x, point3.y, this.f94215e, this.f94211a);
            } else {
                this.f94211a.setColor(-7829368);
                Point point4 = this.f94214d;
                canvas.drawCircle(point4.x, point4.y, this.f94215e, this.f94211a);
            }
        } else {
            Rect rect = new Rect(0, 0, this.f94229s.getWidth(), this.f94229s.getHeight());
            Point point5 = this.f94214d;
            int i15 = point5.x;
            int i16 = this.f94215e;
            int i17 = point5.y;
            canvas.drawBitmap(this.f94229s, rect, new Rect(i15 - i16, i17 - i16, i15 + i16, i17 + i16), this.f94211a);
        }
        int i18 = this.f94233w;
        if (4 != i18 && 6 != i18) {
            if (5 == i18) {
                this.f94212b.setColor(this.f94210A);
                Point point6 = this.f94213c;
                canvas.drawCircle(point6.x, point6.y, this.f94217g, this.f94212b);
                return;
            } else {
                this.f94212b.setColor(SupportMenu.CATEGORY_MASK);
                Point point7 = this.f94213c;
                canvas.drawCircle(point7.x, point7.y, this.f94217g, this.f94212b);
                return;
            }
        }
        Rect rect2 = new Rect(0, 0, this.f94234x.getWidth(), this.f94234x.getHeight());
        Point point8 = this.f94213c;
        int i19 = point8.x;
        int i21 = this.f94217g;
        int i22 = point8.y;
        canvas.drawBitmap(this.f94234x, rect2, new Rect(i19 - i21, i22 - i21, i19 + i21, i22 + i21), this.f94212b);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824) {
            size = 400;
        }
        if (mode2 != 1073741824) {
            size2 = 400;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                }
                return true;
            }
            m101325d(false);
            m101326e(false);
            m101323b();
            InterfaceC24786d interfaceC24786d = this.f94220j;
            if (interfaceC24786d != null) {
                interfaceC24786d.mo60184a(Direction.DIRECTION_CENTER);
            }
            motionEvent.getX();
            motionEvent.getY();
            Point point = this.f94214d;
            m101331j(point.x, point.y);
            return true;
        }
        m101324c();
        m101325d(true);
        m101326e(true);
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        this.f94226p = this.f94215e + 2;
        Log.d("baseDistance", this.f94226p + "");
        Point point2 = this.f94214d;
        Point point3 = new Point((int) x11, (int) y11);
        int i11 = this.f94215e;
        this.f94213c = m101329h(point2, point3, i11 + r0, this.f94217g);
        m101331j(r5.x, r5.y);
        return true;
    }

    /* renamed from: k */
    public final double m101332k(double d11) {
        double dRound = Math.round((d11 / 3.141592653589793d) * 180.0d);
        if (dRound >= 0.0d) {
            return dRound;
        }
        return dRound + 360.0d;
    }
}
