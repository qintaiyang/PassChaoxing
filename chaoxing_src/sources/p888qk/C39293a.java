package p888qk;

import android.graphics.Color;
import android.graphics.Paint;
import com.chaoxing.mobile.fanya.view.WheelView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39293a {

    /* renamed from: b */
    public static final int f142894b = 0;

    /* renamed from: c */
    public static final int f142895c = -1;

    /* renamed from: a */
    public static final Paint f142893a = new Paint();

    /* renamed from: d */
    public static final int f142896d = Color.parseColor("#333333");

    /* renamed from: e */
    public static final int f142897e = Color.parseColor("#0099ff");

    /* renamed from: f */
    public static final int f142898f = Color.parseColor(WheelView.f45512z);

    /* renamed from: g */
    public static final int f142899g = Color.parseColor("#f7a923");

    /* renamed from: h */
    public static final int f142900h = Color.parseColor("#26A555");

    /* renamed from: i */
    public static final int f142901i = Color.parseColor("#FFBD52");

    /* renamed from: j */
    public static final int f142902j = Color.parseColor("#006CE2");

    /* renamed from: k */
    public static final int f142903k = Color.parseColor("#FF4C26");

    /* renamed from: a */
    public static Paint m159907a(int color) {
        Paint paint = f142893a;
        paint.clearShadowLayer();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setFakeBoldText(false);
        paint.setColor(color);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(0.0f);
        paint.setTextSize(0.0f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    /* renamed from: b */
    public static Paint m159908b(int color) {
        Paint paint = f142893a;
        paint.clearShadowLayer();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setFakeBoldText(false);
        paint.setColor(color);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(0.0f);
        paint.setTextSize(0.0f);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    /* renamed from: c */
    public static Paint m159909c(int color) {
        Paint paint = f142893a;
        paint.clearShadowLayer();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setAlpha(255);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setFakeBoldText(false);
        paint.setColor(color);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(0.0f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    /* renamed from: d */
    public static Paint m159910d(int color, float textSize) {
        Paint paint = f142893a;
        paint.clearShadowLayer();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setAlpha(255);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setFakeBoldText(false);
        paint.setColor(color);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(textSize);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }
}
