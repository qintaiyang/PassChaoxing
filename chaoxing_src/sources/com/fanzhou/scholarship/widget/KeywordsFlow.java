package com.fanzhou.scholarship.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.LinkedList;
import java.util.Random;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KeywordsFlow extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: A */
    public static AlphaAnimation f99922A = null;

    /* renamed from: B */
    public static ScaleAnimation f99923B = null;

    /* renamed from: C */
    public static ScaleAnimation f99924C = null;

    /* renamed from: D */
    public static ScaleAnimation f99925D = null;

    /* renamed from: E */
    public static ScaleAnimation f99926E = null;

    /* renamed from: k */
    public static final int f99927k = 0;

    /* renamed from: l */
    public static final int f99928l = 1;

    /* renamed from: m */
    public static final int f99929m = 2;

    /* renamed from: n */
    public static final int f99930n = 3;

    /* renamed from: o */
    public static final int f99931o = 1;

    /* renamed from: p */
    public static final int f99932p = 2;

    /* renamed from: q */
    public static final int f99933q = 1;

    /* renamed from: r */
    public static final int f99934r = 2;

    /* renamed from: s */
    public static final int f99935s = 3;

    /* renamed from: t */
    public static final int f99936t = 4;

    /* renamed from: u */
    public static final long f99937u = 800;

    /* renamed from: v */
    public static final int f99938v = 10;

    /* renamed from: w */
    public static final int f99939w = 25;

    /* renamed from: x */
    public static final int f99940x = 15;

    /* renamed from: y */
    public static Interpolator f99941y;

    /* renamed from: z */
    public static AlphaAnimation f99942z;

    /* renamed from: a */
    public View.OnClickListener f99943a;

    /* renamed from: b */
    public Vector<String> f99944b;

    /* renamed from: c */
    public int f99945c;

    /* renamed from: d */
    public int f99946d;

    /* renamed from: e */
    public boolean f99947e;

    /* renamed from: f */
    public Random f99948f;

    /* renamed from: g */
    public int f99949g;

    /* renamed from: h */
    public int f99950h;

    /* renamed from: i */
    public long f99951i;

    /* renamed from: j */
    public long f99952j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.KeywordsFlow$a */
    public class AnimationAnimationListenerC26035a implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f99953a;

        public AnimationAnimationListenerC26035a(final TextView val$txt) {
            this.f99953a = val$txt;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f99953a.setOnClickListener(null);
            this.f99953a.setClickable(false);
            this.f99953a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public KeywordsFlow(Context context) {
        super(context);
        m106319f();
    }

    /* renamed from: g */
    public final boolean m106320g(int startA, int endA, int startB, int endB) {
        if (startB >= startA && startB <= endA) {
            return true;
        }
        if (endB >= startA && endB <= endA) {
            return true;
        }
        if (startA < startB || startA > endB) {
            return endA >= startB && endA <= endB;
        }
        return true;
    }

    /* renamed from: h */
    public final int[] m106321h(Random ran, LinkedList<Integer> listX, LinkedList<Integer> listY, int xItem) {
        return new int[]{listX.remove(ran.nextInt(listX.size())).intValue(), listY.remove(ran.nextInt(listY.size())).intValue(), 0, 0};
    }

    /* renamed from: l */
    public final void m106325l(LinkedList<TextView> listTxt, int endIdx) {
        int i11 = 0;
        while (i11 < endIdx) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < endIdx; i13++) {
                if (((int[]) listTxt.get(i13).getTag())[3] < ((int[]) listTxt.get(i11).getTag())[3]) {
                    TextView textView = listTxt.get(i11);
                    listTxt.set(i11, listTxt.get(i13));
                    listTxt.set(i13, textView);
                }
            }
            i11 = i12;
        }
    }

    /* renamed from: a */
    public final void m106314a(LinkedList<TextView> listTxt, int xCenter, int yCenter, int yItem) {
        char c11;
        char c12;
        int size = listTxt.size();
        m106325l(listTxt, size);
        char c13 = 0;
        int i11 = 0;
        while (i11 < size) {
            View view = (TextView) listTxt.get(i11);
            int[] iArr = (int[]) view.getTag();
            char c14 = 1;
            int i12 = iArr[1] - yCenter;
            int iAbs = Math.abs(i12);
            int i13 = i11 - 1;
            while (true) {
                if (i13 < 0) {
                    c11 = 1;
                    c12 = 0;
                    break;
                }
                int[] iArr2 = (int[]) listTxt.get(i13).getTag();
                int i14 = iArr2[c13];
                c12 = 0;
                int i15 = i14 + iArr2[2];
                if ((iArr2[c14] - yCenter) * i12 > 0) {
                    c11 = 1;
                    int i16 = iArr[0];
                    if (m106320g(i14, i15, i16, iArr[2] + i16)) {
                        int iAbs2 = Math.abs(iArr[1] - iArr2[1]);
                        if (iAbs2 > yItem) {
                            iAbs = iAbs2;
                        } else if (iAbs > 0) {
                            iAbs = 0;
                        }
                    }
                }
                i13--;
                c13 = 0;
                c14 = 1;
            }
            if (iAbs > yItem) {
                int i17 = iAbs - yItem;
                int iMax = iArr[c11] - ((Math.max(this.f99948f.nextInt(i17), i17 >> 1) * i12) / Math.abs(i12));
                iArr[c11] = iMax;
                iArr[3] = Math.abs(iMax - yCenter);
                m106325l(listTxt, i11 + 1);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 51;
            layoutParams.leftMargin = iArr[c12];
            layoutParams.topMargin = iArr[c11];
            addView(view, layoutParams);
            view.startAnimation(m106317d(iArr, xCenter, yCenter, this.f99949g));
            i11++;
            c13 = 0;
        }
    }

    /* renamed from: c */
    public boolean m106316c(String keyword) {
        if (this.f99944b.size() < 10) {
            return this.f99944b.add(keyword);
        }
        return false;
    }

    /* renamed from: d */
    public AnimationSet m106317d(int[] xy2, int xCenter, int yCenter, int type) {
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(f99941y);
        if (type == 1) {
            animationSet.addAnimation(f99942z);
            animationSet.addAnimation(f99923B);
            animationSet.addAnimation(new TranslateAnimation(((xy2[0] + (xy2[2] >> 1)) - xCenter) << 1, 0.0f, (xy2[1] - yCenter) << 1, 0.0f));
        } else if (type == 2) {
            animationSet.addAnimation(f99922A);
            animationSet.addAnimation(f99924C);
            animationSet.addAnimation(new TranslateAnimation(0.0f, ((xy2[0] + (xy2[2] >> 1)) - xCenter) << 1, 0.0f, (xy2[1] - yCenter) << 1));
        } else if (type == 4) {
            animationSet.addAnimation(f99922A);
            animationSet.addAnimation(f99926E);
            animationSet.addAnimation(new TranslateAnimation(0.0f, (-xy2[0]) + xCenter, 0.0f, (-xy2[1]) + yCenter));
        } else if (type == 3) {
            animationSet.addAnimation(f99942z);
            animationSet.addAnimation(f99925D);
            animationSet.addAnimation(new TranslateAnimation((-xy2[0]) + xCenter, 0.0f, (-xy2[1]) + yCenter, 0.0f));
        }
        animationSet.setDuration(this.f99952j);
        return animationSet;
    }

    /* renamed from: f */
    public final void m106319f() {
        this.f99951i = 0L;
        this.f99952j = 800L;
        this.f99948f = new Random();
        this.f99944b = new Vector<>(10);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        f99941y = AnimationUtils.loadInterpolator(getContext(), R.anim.decelerate_interpolator);
        f99942z = new AlphaAnimation(0.0f, 1.0f);
        f99922A = new AlphaAnimation(1.0f, 0.0f);
        f99923B = new ScaleAnimation(2.0f, 1.0f, 2.0f, 1.0f);
        f99924C = new ScaleAnimation(1.0f, 2.0f, 1.0f, 2.0f);
        f99925D = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
        f99926E = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
    }

    public long getDuration() {
        return this.f99952j;
    }

    public Vector<String> getKeywords() {
        return this.f99944b;
    }

    /* renamed from: j */
    public void m106323j() {
        this.f99944b.clear();
    }

    /* renamed from: k */
    public final boolean m106324k() {
        Vector<String> vector;
        if (this.f99945c <= 0 || this.f99946d <= 0 || (vector = this.f99944b) == null || vector.size() <= 0 || !this.f99947e) {
            return false;
        }
        this.f99947e = false;
        this.f99951i = System.currentTimeMillis();
        int i11 = this.f99945c >> 1;
        int i12 = this.f99946d >> 1;
        int size = this.f99944b.size();
        int i13 = this.f99945c / size;
        int i14 = this.f99946d / size;
        LinkedList<Integer> linkedList = new LinkedList<>();
        LinkedList<Integer> linkedList2 = new LinkedList<>();
        for (int i15 = 0; i15 < size; i15++) {
            linkedList.add(Integer.valueOf(i15 * i13));
            linkedList2.add(Integer.valueOf((i15 * i14) + (i14 >> 2)));
        }
        LinkedList<TextView> linkedList3 = new LinkedList<>();
        LinkedList<TextView> linkedList4 = new LinkedList<>();
        int i16 = 0;
        while (i16 < size) {
            String str = this.f99944b.get(i16);
            int iNextInt = this.f99948f.nextInt(7864319) | (-16777216);
            int[] iArrM106321h = m106321h(this.f99948f, linkedList, linkedList2, i13);
            int iNextInt2 = this.f99948f.nextInt(11) + 15;
            int i17 = size;
            TextView textView = new TextView(getContext());
            textView.setOnClickListener(this.f99943a);
            textView.setText(str);
            textView.setTextColor(iNextInt);
            textView.setTextSize(2, iNextInt2);
            textView.setGravity(17);
            int iCeil = (int) Math.ceil(textView.getPaint().measureText(str));
            iArrM106321h[2] = iCeil;
            int i18 = iArrM106321h[0];
            int i19 = i18 + iCeil;
            int i21 = this.f99945c;
            int i22 = i13 >> 1;
            if (i19 > i21 - i22) {
                iArrM106321h[0] = ((i21 - iCeil) - i13) + this.f99948f.nextInt(i22);
            } else if (i18 == 0) {
                iArrM106321h[0] = Math.max(this.f99948f.nextInt(i13), i13 / 3);
            }
            iArrM106321h[3] = Math.abs(iArrM106321h[1] - i12);
            textView.setTag(iArrM106321h);
            if (iArrM106321h[1] > i12) {
                linkedList4.add(textView);
            } else {
                linkedList3.add(textView);
            }
            i16++;
            size = i17;
        }
        m106314a(linkedList3, i11, i12, i14);
        m106314a(linkedList4, i11, i12, i14);
        return true;
    }

    public void setDuration(long duration) {
        this.f99952j = duration;
    }

    public void setOnItemClickListener(View.OnClickListener listener) {
        this.f99943a = listener;
    }

    public KeywordsFlow(Context context, AttributeSet attrs) {
        super(context, attrs);
        m106319f();
    }

    /* renamed from: b */
    public final void m106315b() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            TextView textView = (TextView) getChildAt(childCount);
            if (textView.getVisibility() == 8) {
                removeView(textView);
            } else {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                AnimationSet animationSetM106317d = m106317d(new int[]{layoutParams.leftMargin, layoutParams.topMargin, textView.getWidth()}, this.f99945c >> 1, this.f99946d >> 1, this.f99950h);
                textView.startAnimation(animationSetM106317d);
                animationSetM106317d.setAnimationListener(new AnimationAnimationListenerC26035a(textView));
            }
        }
    }

    /* renamed from: e */
    public boolean m106318e(int animType) {
        if (System.currentTimeMillis() - this.f99951i > this.f99952j) {
            this.f99947e = true;
            if (animType == 1) {
                this.f99949g = 1;
                this.f99950h = 4;
            } else if (animType == 2) {
                this.f99949g = 3;
                this.f99950h = 2;
            }
            m106315b();
            return m106324k();
        }
        return false;
    }

    /* renamed from: i */
    public void m106322i() {
        removeAllViews();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int width = getWidth();
        int height = getHeight();
        if (this.f99945c == width && this.f99946d == height) {
            return;
        }
        this.f99945c = width;
        this.f99946d = height;
        m106324k();
    }

    public KeywordsFlow(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m106319f();
    }
}
