package com.chaoxing.pickerview.lib;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.google.android.material.timepicker.TimeModel;
import iq.InterfaceC34951c;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p691jq.InterfaceC35181c;
import p722kq.InterfaceC37253a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WheelView extends View {

    /* renamed from: V */
    public static final int f87126V = 5;

    /* renamed from: W */
    public static final float f87127W = 0.8f;

    /* renamed from: A */
    public float f87128A;

    /* renamed from: B */
    public float f87129B;

    /* renamed from: C */
    public int f87130C;

    /* renamed from: D */
    public int f87131D;

    /* renamed from: E */
    public int f87132E;

    /* renamed from: F */
    public int f87133F;

    /* renamed from: G */
    public int f87134G;

    /* renamed from: H */
    public int f87135H;

    /* renamed from: I */
    public int f87136I;

    /* renamed from: J */
    public int f87137J;

    /* renamed from: K */
    public int f87138K;

    /* renamed from: L */
    public int f87139L;

    /* renamed from: M */
    public float f87140M;

    /* renamed from: N */
    public long f87141N;

    /* renamed from: O */
    public int f87142O;

    /* renamed from: P */
    public int f87143P;

    /* renamed from: Q */
    public int f87144Q;

    /* renamed from: R */
    public int f87145R;

    /* renamed from: S */
    public float f87146S;

    /* renamed from: T */
    public int f87147T;

    /* renamed from: U */
    public int f87148U;

    /* renamed from: a */
    public DividerType f87149a;

    /* renamed from: b */
    public Context f87150b;

    /* renamed from: c */
    public Handler f87151c;

    /* renamed from: d */
    public GestureDetector f87152d;

    /* renamed from: e */
    public InterfaceC35181c f87153e;

    /* renamed from: f */
    public boolean f87154f;

    /* renamed from: g */
    public boolean f87155g;

    /* renamed from: h */
    public ScheduledExecutorService f87156h;

    /* renamed from: i */
    public ScheduledFuture<?> f87157i;

    /* renamed from: j */
    public Paint f87158j;

    /* renamed from: k */
    public Paint f87159k;

    /* renamed from: l */
    public Paint f87160l;

    /* renamed from: m */
    public InterfaceC34951c f87161m;

    /* renamed from: n */
    public String f87162n;

    /* renamed from: o */
    public int f87163o;

    /* renamed from: p */
    public int f87164p;

    /* renamed from: q */
    public int f87165q;

    /* renamed from: r */
    public float f87166r;

    /* renamed from: s */
    public Typeface f87167s;

    /* renamed from: t */
    public int f87168t;

    /* renamed from: u */
    public int f87169u;

    /* renamed from: v */
    public int f87170v;

    /* renamed from: w */
    public float f87171w;

    /* renamed from: x */
    public boolean f87172x;

    /* renamed from: y */
    public float f87173y;

    /* renamed from: z */
    public float f87174z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DividerType {
        FILL,
        WRAP
    }

    public WheelView(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public int m94412d(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int iCeil = 0;
        for (int i11 = 0; i11 < length; i11++) {
            iCeil += (int) Math.ceil(r2[i11]);
        }
        return iCeil;
    }

    public void setLineSpacingMultiplier(float lineSpacingMultiplier) {
        if (lineSpacingMultiplier != 0.0f) {
            this.f87171w = lineSpacingMultiplier;
            m94416h();
        }
    }

    public final void setTextSize(float size) {
        if (size > 0.0f) {
            int i11 = (int) (this.f87150b.getResources().getDisplayMetrics().density * size);
            this.f87163o = i11;
            this.f87158j.setTextSize(i11);
            this.f87159k.setTextSize(this.f87163o);
        }
    }

    public WheelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f87154f = false;
        this.f87155g = true;
        this.f87156h = Executors.newSingleThreadScheduledExecutor();
        this.f87167s = Typeface.MONOSPACE;
        this.f87168t = -5723992;
        this.f87169u = -14013910;
        this.f87170v = -2763307;
        this.f87171w = 1.6f;
        this.f87134G = 11;
        this.f87139L = 0;
        this.f87140M = 0.0f;
        this.f87141N = 0L;
        this.f87143P = 17;
        this.f87144Q = 0;
        this.f87145R = 0;
        this.f87163o = getResources().getDimensionPixelSize(C25727R.dimen.pickerview_textsize);
        float f11 = getResources().getDisplayMetrics().density;
        if (f11 < 1.0f) {
            this.f87146S = 2.4f;
        } else if (1.0f <= f11 && f11 < 2.0f) {
            this.f87146S = 3.6f;
        } else if (1.0f <= f11 && f11 < 2.0f) {
            this.f87146S = 4.5f;
        } else if (2.0f <= f11 && f11 < 3.0f) {
            this.f87146S = 6.0f;
        } else if (f11 >= 3.0f) {
            this.f87146S = f11 * 2.5f;
        }
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.pickerview, 0, 0);
            this.f87143P = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.pickerview_pickerview_gravity, 17);
            this.f87168t = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.pickerview_pickerview_textColorOut, this.f87168t);
            this.f87169u = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.pickerview_pickerview_textColorCenter, this.f87169u);
            this.f87170v = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.pickerview_pickerview_dividerColor, this.f87170v);
            this.f87163o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C25727R.styleable.pickerview_pickerview_textSize, this.f87163o);
            this.f87171w = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.pickerview_pickerview_lineSpacingMultiplier, this.f87171w);
            typedArrayObtainStyledAttributes.recycle();
        }
        m94416h();
        m94413e(context);
    }

    /* renamed from: a */
    public void m94409a() {
        ScheduledFuture<?> scheduledFuture = this.f87157i;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f87157i.cancel(true);
        this.f87157i = null;
    }

    /* renamed from: b */
    public final String m94410b(Object item) {
        return item == null ? "" : item instanceof InterfaceC37253a ? ((InterfaceC37253a) item).getPickerViewText() : item instanceof Integer ? String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, (Integer) item) : item.toString();
    }

    /* renamed from: c */
    public final int m94411c(int index) {
        return index < 0 ? m94411c(index + this.f87161m.mo138817a()) : index > this.f87161m.mo138817a() + (-1) ? m94411c(index - this.f87161m.mo138817a()) : index;
    }

    /* renamed from: e */
    public final void m94413e(Context context) {
        this.f87150b = context;
        this.f87151c = new HandlerC23494c(this);
        GestureDetector gestureDetector = new GestureDetector(context, new C23493b(this));
        this.f87152d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f87172x = true;
        this.f87129B = 0.0f;
        this.f87130C = -1;
        m94414f();
    }

    /* renamed from: f */
    public final void m94414f() {
        Paint paint = new Paint();
        this.f87158j = paint;
        paint.setColor(this.f87168t);
        this.f87158j.setAntiAlias(true);
        this.f87158j.setTypeface(this.f87167s);
        this.f87158j.setTextSize(this.f87163o);
        Paint paint2 = new Paint();
        this.f87159k = paint2;
        paint2.setColor(this.f87169u);
        this.f87159k.setAntiAlias(true);
        this.f87159k.setTextScaleX(1.1f);
        this.f87159k.setTypeface(this.f87167s);
        this.f87159k.setTextSize(this.f87163o);
        Paint paint3 = new Paint();
        this.f87160l = paint3;
        paint3.setColor(this.f87170v);
        this.f87160l.setAntiAlias(true);
        setLayerType(1, null);
    }

    public final InterfaceC34951c getAdapter() {
        return this.f87161m;
    }

    public final int getCurrentItem() {
        return this.f87131D;
    }

    public int getItemsCount() {
        InterfaceC34951c interfaceC34951c = this.f87161m;
        if (interfaceC34951c != null) {
            return interfaceC34951c.mo138817a();
        }
        return 0;
    }

    /* renamed from: h */
    public final void m94416h() {
        float f11 = this.f87171w;
        if (f11 < 1.2f) {
            this.f87171w = 1.2f;
        } else if (f11 > 2.0f) {
            this.f87171w = 2.0f;
        }
    }

    /* renamed from: i */
    public final void m94417i() {
        Rect rect = new Rect();
        for (int i11 = 0; i11 < this.f87161m.mo138817a(); i11++) {
            String strM94410b = m94410b(this.f87161m.getItem(i11));
            this.f87159k.getTextBounds(strM94410b, 0, strM94410b.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.f87164p) {
                this.f87164p = iWidth;
            }
            this.f87159k.getTextBounds("星期", 0, 2, rect);
            this.f87165q = rect.height() + 2;
        }
        this.f87166r = this.f87171w * this.f87165q;
    }

    /* renamed from: j */
    public final void m94418j(String content) {
        String str;
        Rect rect = new Rect();
        this.f87159k.getTextBounds(content, 0, content.length(), rect);
        int i11 = this.f87143P;
        if (i11 == 3) {
            this.f87144Q = this.f87148U;
            return;
        }
        if (i11 == 5) {
            this.f87144Q = ((this.f87136I - rect.width()) - ((int) this.f87146S)) - this.f87147T;
            return;
        }
        if (i11 != 17) {
            return;
        }
        if (this.f87154f || (str = this.f87162n) == null || str.equals("") || !this.f87155g) {
            this.f87144Q = (int) ((this.f87136I - rect.width()) * 0.5d);
        } else {
            this.f87144Q = (int) ((this.f87136I - rect.width()) * 0.25d);
        }
    }

    /* renamed from: k */
    public final void m94419k(String content) {
        String str;
        Rect rect = new Rect();
        this.f87158j.getTextBounds(content, 0, content.length(), rect);
        int i11 = this.f87143P;
        if (i11 == 3) {
            this.f87145R = this.f87148U;
            return;
        }
        if (i11 == 5) {
            this.f87145R = ((this.f87136I - rect.width()) - ((int) this.f87146S)) - this.f87147T;
            return;
        }
        if (i11 != 17) {
            return;
        }
        if (this.f87154f || (str = this.f87162n) == null || str.equals("") || !this.f87155g) {
            this.f87145R = (int) ((this.f87136I - rect.width()) * 0.5d);
        } else {
            this.f87145R = (int) ((this.f87136I - rect.width()) * 0.25d);
        }
    }

    /* renamed from: l */
    public final void m94420l() {
        if (this.f87153e != null) {
            postDelayed(new RunnableC23495d(this), 200L);
        }
    }

    /* renamed from: m */
    public final void m94421m(String contentText) {
        Rect rect = new Rect();
        this.f87159k.getTextBounds(contentText, 0, contentText.length(), rect);
        int i11 = this.f87163o;
        for (int iWidth = rect.width(); iWidth > this.f87136I; iWidth = rect.width()) {
            i11--;
            this.f87159k.setTextSize(i11);
            this.f87159k.getTextBounds(contentText, 0, contentText.length(), rect);
        }
        this.f87158j.setTextSize(i11);
    }

    /* renamed from: n */
    public final void m94422n() {
        if (this.f87161m == null) {
            return;
        }
        m94417i();
        int i11 = (int) (this.f87166r * (this.f87134G - 1));
        this.f87137J = i11;
        this.f87135H = (int) ((i11 * 2) / 3.141592653589793d);
        this.f87138K = (int) (i11 / 3.141592653589793d);
        this.f87136I = View.MeasureSpec.getSize(this.f87142O);
        int i12 = this.f87135H;
        float f11 = this.f87166r;
        this.f87173y = (i12 - f11) / 2.0f;
        float f12 = (i12 + f11) / 2.0f;
        this.f87174z = f12;
        this.f87128A = (f12 - ((f11 - this.f87165q) / 2.0f)) - this.f87146S;
        if (this.f87130C == -1) {
            if (this.f87172x) {
                this.f87130C = (this.f87161m.mo138817a() + 1) / 2;
            } else {
                this.f87130C = 0;
            }
        }
        this.f87132E = this.f87130C;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f11;
        String strM94410b;
        InterfaceC34951c interfaceC34951c = this.f87161m;
        if (interfaceC34951c == null) {
            return;
        }
        Object[] objArr = new Object[this.f87134G];
        int i11 = (int) (this.f87129B / this.f87166r);
        this.f87133F = i11;
        try {
            this.f87132E = this.f87130C + (i11 % interfaceC34951c.mo138817a());
        } catch (ArithmeticException unused) {
            C6335d.m22919d().mo22907e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
        }
        if (this.f87172x) {
            if (this.f87132E < 0) {
                this.f87132E = this.f87161m.mo138817a() + this.f87132E;
            }
            if (this.f87132E > this.f87161m.mo138817a() - 1) {
                this.f87132E -= this.f87161m.mo138817a();
            }
        } else {
            if (this.f87132E < 0) {
                this.f87132E = 0;
            }
            if (this.f87132E > this.f87161m.mo138817a() - 1) {
                this.f87132E = this.f87161m.mo138817a() - 1;
            }
        }
        float f12 = this.f87129B % this.f87166r;
        int i12 = 0;
        while (true) {
            int i13 = this.f87134G;
            if (i12 >= i13) {
                break;
            }
            int i14 = this.f87132E - ((i13 / 2) - i12);
            if (this.f87172x) {
                objArr[i12] = this.f87161m.getItem(m94411c(i14));
            } else if (i14 < 0) {
                objArr[i12] = "";
            } else if (i14 > this.f87161m.mo138817a() - 1) {
                objArr[i12] = "";
            } else {
                objArr[i12] = this.f87161m.getItem(i14);
            }
            i12++;
        }
        if (this.f87149a == DividerType.WRAP) {
            float f13 = (TextUtils.isEmpty(this.f87162n) ? (this.f87136I - this.f87164p) / 2 : (this.f87136I - this.f87164p) / 4) - 12;
            float f14 = f13 <= 0.0f ? 10.0f : f13;
            float f15 = this.f87136I - f14;
            float f16 = this.f87173y;
            canvas2 = canvas;
            canvas2.drawLine(f14, f16, f15, f16, this.f87160l);
            float f17 = this.f87174z;
            canvas2.drawLine(f14, f17, f15, f17, this.f87160l);
        } else {
            float f18 = this.f87173y;
            canvas.drawLine(0.0f, f18, this.f87136I, f18, this.f87160l);
            float f19 = this.f87174z;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, f19, this.f87136I, f19, this.f87160l);
        }
        if (!TextUtils.isEmpty(this.f87162n) && this.f87155g) {
            canvas2.drawText(this.f87162n, (this.f87136I - m94412d(this.f87159k, this.f87162n)) - this.f87146S, this.f87128A, this.f87159k);
        }
        int i15 = 0;
        while (i15 < this.f87134G) {
            canvas2.save();
            double d11 = ((this.f87166r * i15) - f12) / this.f87138K;
            float f21 = (float) (90.0d - ((d11 / 3.141592653589793d) * 180.0d));
            if (f21 >= 90.0f || f21 <= -90.0f) {
                f11 = f12;
                canvas2.restore();
            } else {
                if (this.f87155g || TextUtils.isEmpty(this.f87162n) || TextUtils.isEmpty(m94410b(objArr[i15]))) {
                    strM94410b = m94410b(objArr[i15]);
                } else {
                    strM94410b = m94410b(objArr[i15]) + this.f87162n;
                }
                m94421m(strM94410b);
                m94418j(strM94410b);
                m94419k(strM94410b);
                f11 = f12;
                float fCos = (float) ((this.f87138K - (Math.cos(d11) * this.f87138K)) - ((Math.sin(d11) * this.f87165q) / 2.0d));
                canvas2.translate(0.0f, fCos);
                canvas2.scale(1.0f, (float) Math.sin(d11));
                float f22 = this.f87173y;
                if (fCos > f22 || this.f87165q + fCos < f22) {
                    float f23 = this.f87174z;
                    if (fCos > f23 || this.f87165q + fCos < f23) {
                        if (fCos >= f22) {
                            int i16 = this.f87165q;
                            if (i16 + fCos <= f23) {
                                canvas2.drawText(strM94410b, this.f87144Q, i16 - this.f87146S, this.f87159k);
                                this.f87131D = this.f87161m.indexOf(objArr[i15]);
                            }
                        }
                        canvas2.save();
                        canvas2.clipRect(0, 0, this.f87136I, (int) this.f87166r);
                        canvas2.scale(1.0f, ((float) Math.sin(d11)) * 0.8f);
                        canvas2.drawText(strM94410b, this.f87145R, this.f87165q, this.f87158j);
                        canvas2.restore();
                        canvas2.restore();
                        this.f87159k.setTextSize(this.f87163o);
                    } else {
                        canvas2.save();
                        canvas2.clipRect(0.0f, 0.0f, this.f87136I, this.f87174z - fCos);
                        canvas2.scale(1.0f, ((float) Math.sin(d11)) * 1.0f);
                        canvas2.drawText(strM94410b, this.f87144Q, this.f87165q - this.f87146S, this.f87159k);
                        canvas2.restore();
                        canvas2.save();
                        canvas2.clipRect(0.0f, this.f87174z - fCos, this.f87136I, (int) this.f87166r);
                        canvas2.scale(1.0f, ((float) Math.sin(d11)) * 0.8f);
                        canvas2.drawText(strM94410b, this.f87145R, this.f87165q, this.f87158j);
                        canvas2.restore();
                    }
                } else {
                    canvas2.save();
                    canvas2.clipRect(0.0f, 0.0f, this.f87136I, this.f87173y - fCos);
                    canvas2.scale(1.0f, ((float) Math.sin(d11)) * 0.8f);
                    canvas2.drawText(strM94410b, this.f87145R, this.f87165q, this.f87158j);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipRect(0.0f, this.f87173y - fCos, this.f87136I, (int) this.f87166r);
                    canvas2.scale(1.0f, ((float) Math.sin(d11)) * 1.0f);
                    canvas2.drawText(strM94410b, this.f87144Q, this.f87165q - this.f87146S, this.f87159k);
                    canvas2.restore();
                }
                canvas2.restore();
                this.f87159k.setTextSize(this.f87163o);
            }
            i15++;
            f12 = f11;
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f87142O = widthMeasureSpec;
        m94422n();
        setMeasuredDimension(this.f87136I, this.f87135H);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent = this.f87152d.onTouchEvent(event);
        int action = event.getAction();
        if (action == 0) {
            this.f87141N = System.currentTimeMillis();
            m94409a();
            this.f87140M = event.getRawY();
        } else if (action == 2) {
            float rawY = this.f87140M - event.getRawY();
            this.f87140M = event.getRawY();
            this.f87129B += rawY;
            if (!this.f87172x) {
                float f11 = (-this.f87130C) * this.f87166r;
                float fMo138817a = (this.f87161m.mo138817a() - 1) - this.f87130C;
                float f12 = this.f87166r;
                float f13 = fMo138817a * f12;
                float f14 = this.f87129B;
                if (f14 - (f12 * 0.25d) < f11) {
                    f11 = f14 - rawY;
                } else if (f14 + (f12 * 0.25d) > f13) {
                    f13 = f14 - rawY;
                }
                if (f14 < f11) {
                    this.f87129B = (int) f11;
                } else if (f14 > f13) {
                    this.f87129B = (int) f13;
                }
            }
        } else if (!zOnTouchEvent) {
            float y11 = event.getY();
            int i11 = this.f87138K;
            double dAcos = Math.acos((i11 - y11) / i11) * this.f87138K;
            float f15 = this.f87166r;
            this.f87139L = (int) (((((int) ((dAcos + (f15 / 2.0f)) / f15)) - (this.f87134G / 2)) * f15) - (((this.f87129B % f15) + f15) % f15));
            if (System.currentTimeMillis() - this.f87141N > 120) {
                m94424p(ACTION.DAGGLE);
            } else {
                m94424p(ACTION.CLICK);
            }
        }
        invalidate();
        return true;
    }

    public final void setAdapter(InterfaceC34951c adapter) {
        this.f87161m = adapter;
        m94422n();
        invalidate();
    }

    public final void setCurrentItem(int currentItem) {
        this.f87130C = currentItem;
        this.f87129B = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean cyclic) {
        this.f87172x = cyclic;
    }

    public void setDividerColor(int dividerColor) {
        if (dividerColor != 0) {
            this.f87170v = dividerColor;
            this.f87160l.setColor(dividerColor);
        }
    }

    public void setDividerType(DividerType dividerType) {
        this.f87149a = dividerType;
    }

    public void setGravity(int gravity) {
        this.f87143P = gravity;
    }

    public void setIsOptions(boolean options) {
        this.f87154f = options;
    }

    public void setLabel(String label) {
        this.f87162n = label;
    }

    public final void setOnItemSelectedListener(InterfaceC35181c OnItemSelectedListener) {
        this.f87153e = OnItemSelectedListener;
    }

    public void setPaddingLeft(int paddingLeft) {
        this.f87148U = paddingLeft;
    }

    public void setPaddingRight(int paddingRight) {
        this.f87147T = paddingRight;
    }

    public void setTextColorCenter(int textColorCenter) {
        if (textColorCenter != 0) {
            this.f87169u = textColorCenter;
            this.f87159k.setColor(textColorCenter);
        }
    }

    public void setTextColorOut(int textColorOut) {
        if (textColorOut != 0) {
            this.f87168t = textColorOut;
            this.f87158j.setColor(textColorOut);
        }
    }

    public final void setTypeface(Typeface font) {
        this.f87167s = font;
        this.f87158j.setTypeface(font);
        this.f87159k.setTypeface(this.f87167s);
    }

    /* renamed from: g */
    public void m94415g(Boolean isCenterLabel) {
        this.f87155g = isCenterLabel.booleanValue();
    }

    /* renamed from: o */
    public final void m94423o(float velocityY) {
        m94409a();
        this.f87157i = this.f87156h.scheduleWithFixedDelay(new C23492a(this, velocityY), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: p */
    public void m94424p(ACTION action) {
        m94409a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f11 = this.f87129B;
            float f12 = this.f87166r;
            int i11 = (int) (((f11 % f12) + f12) % f12);
            this.f87139L = i11;
            if (i11 > f12 / 2.0f) {
                this.f87139L = (int) (f12 - i11);
            } else {
                this.f87139L = -i11;
            }
        }
        this.f87157i = this.f87156h.scheduleWithFixedDelay(new C23496e(this, this.f87139L), 0L, 10L, TimeUnit.MILLISECONDS);
    }
}
