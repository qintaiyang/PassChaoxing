package p929rq;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rq.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39601i {

    /* renamed from: h */
    public static C39601i f143753h = new C39601i();

    /* renamed from: a */
    public int f143754a;

    /* renamed from: b */
    public int f143755b;

    /* renamed from: c */
    public int f143756c;

    /* renamed from: d */
    public int f143757d;

    /* renamed from: e */
    public int f143758e;

    /* renamed from: f */
    public float f143759f = 1.0f;

    /* renamed from: g */
    public float f143760g = 0.0f;

    /* renamed from: a */
    public void m160756a() {
        this.f143757d = 0;
        this.f143758e = 0;
        this.f143759f = 1.0f;
        this.f143760g = 0.0f;
    }

    /* renamed from: b */
    public static C39601i m160753b() {
        return f143753h;
    }

    /* renamed from: i */
    public static int[] m160754i(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        try {
            Point point = new Point();
            Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
            i11 = point.x;
            i12 = point.y;
        } catch (Exception unused) {
        }
        return new int[]{i11, i12};
    }

    /* renamed from: l */
    public static float m160755l(float f11) {
        return Float.parseFloat(String.format(Locale.ENGLISH, "%.2f", Float.valueOf(f11)));
    }

    /* renamed from: c */
    public float m160757c() {
        return this.f143759f;
    }

    /* renamed from: d */
    public int m160758d() {
        int i11 = this.f143758e;
        return i11 <= 0 ? this.f143755b : i11;
    }

    /* renamed from: e */
    public int m160759e() {
        int i11 = this.f143757d;
        return i11 <= 0 ? this.f143754a : i11;
    }

    /* renamed from: f */
    public int m160760f() {
        return this.f143756c;
    }

    /* renamed from: g */
    public float m160761g() {
        return this.f143760g;
    }

    /* renamed from: h */
    public int m160762h() {
        return this.f143755b;
    }

    /* renamed from: j */
    public int m160763j() {
        return this.f143754a;
    }

    /* renamed from: m */
    public void m160765m(float scale) {
        this.f143759f = scale;
    }

    /* renamed from: n */
    public void m160766n(int height) {
        this.f143758e = height;
    }

    /* renamed from: o */
    public void m160767o(int width) {
        this.f143757d = width;
    }

    /* renamed from: p */
    public void m160768p(int height) {
        this.f143756c = height;
    }

    /* renamed from: q */
    public void m160769q(float preRotateScale) {
        this.f143760g = preRotateScale;
    }

    /* renamed from: k */
    public void m160764k(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int[] iArrM160754i = m160754i(context);
        this.f143754a = iArrM160754i[0];
        this.f143755b = iArrM160754i[1];
    }
}
