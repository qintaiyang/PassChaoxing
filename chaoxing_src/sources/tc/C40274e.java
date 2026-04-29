package tc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.TypedValue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tc.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40274e {

    /* renamed from: a */
    public static final int f146651a = -1;

    /* renamed from: b */
    public static final String f146652b = "#AAFFFFFF";

    /* renamed from: c */
    public static final String f146653c = "#B0000000";

    /* renamed from: d */
    public static final float f146654d = 3.0f;

    /* renamed from: e */
    public static final float f146655e = 5.0f;

    /* renamed from: f */
    public static final float f146656f = 1.0f;

    /* renamed from: a */
    public static float m163532a() {
        return 5.0f;
    }

    /* renamed from: b */
    public static float m163533b() {
        return 3.0f;
    }

    /* renamed from: c */
    public static Paint m163534c(Context context) {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(f146653c));
        return paint;
    }

    /* renamed from: f */
    public static Paint m163537f() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(f146652b));
        paint.setStrokeWidth(1.0f);
        return paint;
    }

    /* renamed from: g */
    public static Paint m163538g() {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStrokeWidth(3.0f);
        return paint;
    }

    /* renamed from: d */
    public static Paint m163535d(Context context) {
        float fApplyDimension = TypedValue.applyDimension(1, 3.0f, context.getResources().getDisplayMetrics());
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(f146652b));
        paint.setStrokeWidth(fApplyDimension);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    /* renamed from: e */
    public static Paint m163536e(Context context) {
        float fApplyDimension = TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics());
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStrokeWidth(fApplyDimension);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }
}
