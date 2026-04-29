package com.chaoxing.reader;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23865q extends C23719g {

    /* renamed from: u */
    public static final int f89487u = 1;

    /* renamed from: v */
    public static final int f89488v = 2;

    /* renamed from: w */
    public static final int f89489w = 3;

    /* renamed from: x */
    public static final int f89490x = 4;

    /* renamed from: y */
    public static final int f89491y = 5;

    /* renamed from: z */
    public static final String f89492z = "q";

    /* renamed from: k */
    public final View f89493k;

    /* renamed from: l */
    public final ImageView f89494l;

    /* renamed from: m */
    public final ImageView f89495m;

    /* renamed from: n */
    public final LayoutInflater f89496n;

    /* renamed from: o */
    public final Context f89497o;

    /* renamed from: p */
    public int f89498p;

    /* renamed from: q */
    public ViewGroup f89499q;

    /* renamed from: r */
    public LinearLayout f89500r;

    /* renamed from: s */
    public ArrayList<C23505a> f89501s;

    /* renamed from: t */
    public Rect f89502t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.q$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View.OnClickListener f89503a;

        /* renamed from: b */
        public final /* synthetic */ LinearLayout f89504b;

        public a(final View.OnClickListener val$listener, final LinearLayout val$container) {
            this.f89503a = val$listener;
            this.f89504b = val$container;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f89503a.onClick(this.f89504b);
            C23865q.this.f88413c.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: x */
    public void m96780x(int readMode) {
        if (readMode == 1) {
            this.f89494l.setImageResource(C25727R.drawable.arrow_up_night);
            this.f89495m.setImageResource(C25727R.drawable.arrow_down_night);
            this.f89500r.setBackgroundResource(C25727R.drawable.popup_night);
        } else {
            this.f89494l.setImageResource(C25727R.drawable.arrow_up);
            this.f89495m.setImageResource(C25727R.drawable.arrow_down);
            this.f89500r.setBackgroundResource(C25727R.drawable.popup);
        }
    }

    /* renamed from: r */
    public void m96774r(C23505a action) {
        this.f89501s.add(action);
    }

    /* renamed from: s */
    public final void m96775s() {
        this.f89499q.removeAllViews();
        if (this.f88418h == 1) {
            this.f89499q.addView(this.f88417g);
            return;
        }
        for (int i11 = 0; i11 < this.f89501s.size(); i11++) {
            String strM94566d = this.f89501s.get(i11).m94566d();
            Drawable drawableM94563a = this.f89501s.get(i11).m94563a();
            View.OnClickListener onClickListenerM94564b = this.f89501s.get(i11).m94564b();
            Object objM94565c = this.f89501s.get(i11).m94565c();
            View viewM96776t = m96776t(strM94566d, drawableM94563a, onClickListenerM94564b);
            viewM96776t.setTag(objM94565c);
            viewM96776t.setFocusable(true);
            viewM96776t.setClickable(true);
            this.f89499q.addView(viewM96776t);
        }
    }

    /* renamed from: t */
    public final View m96776t(String title, Drawable icon, final View.OnClickListener listener) {
        LinearLayout linearLayout = (LinearLayout) this.f89496n.inflate(C25727R.layout.action_item, (ViewGroup) null);
        ImageView imageView = (ImageView) linearLayout.findViewById(C25727R.id.icon);
        TextView textView = (TextView) linearLayout.findViewById(C25727R.id.title);
        if (icon != null) {
            imageView.setImageDrawable(icon);
        }
        if (title != null) {
            textView.setText(title);
        }
        if (listener != null) {
            linearLayout.setOnClickListener(new a(listener, linearLayout));
        }
        return linearLayout;
    }

    /* renamed from: u */
    public int m96777u() {
        return this.f88416f.getDefaultDisplay().getHeight() - this.f89502t.bottom;
    }

    /* renamed from: v */
    public void m96778v(int animStyle) {
        this.f89498p = animStyle;
    }

    /* renamed from: w */
    public final void m96779w(int screenWidth, int requestedX, boolean onTop) {
        int measuredWidth = requestedX - (this.f89494l.getMeasuredWidth() / 2);
        int i11 = this.f89498p;
        if (i11 == 1) {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Left : C25727R.style.Animations_PopDownMenu_Left);
            return;
        }
        if (i11 == 2) {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Right : C25727R.style.Animations_PopDownMenu_Right);
            return;
        }
        if (i11 == 3) {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Center : C25727R.style.Animations_PopDownMenu_Center);
            return;
        }
        if (i11 == 4) {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Reflect : C25727R.style.Animations_PopDownMenu_Reflect);
            return;
        }
        if (i11 != 5) {
            return;
        }
        int i12 = screenWidth / 4;
        if (measuredWidth <= i12) {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Left : C25727R.style.Animations_PopDownMenu_Left);
        } else if (measuredWidth <= i12 || measuredWidth >= i12 * 3) {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Right : C25727R.style.Animations_PopDownMenu_Right);
        } else {
            this.f88413c.setAnimationStyle(onTop ? C25727R.style.Animations_PopUpMenu_Center : C25727R.style.Animations_PopDownMenu_Center);
        }
    }

    /* renamed from: z */
    public final void m96782z(int whichArrow, int requestedX) {
        int i11 = C25727R.id.arrow_up;
        ImageView imageView = whichArrow == i11 ? this.f89494l : this.f89495m;
        ImageView imageView2 = whichArrow == i11 ? this.f89495m : this.f89494l;
        int measuredWidth = this.f89494l.getMeasuredWidth();
        imageView.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = requestedX - (measuredWidth / 2);
        imageView2.setVisibility(4);
    }

    public C23865q(View anchor, View av2) {
        super(anchor, av2);
        this.f89501s = new ArrayList<>();
        Context context = anchor.getContext();
        this.f89497o = context;
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f89496n = layoutInflater;
        ViewGroup viewGroup = (ViewGroup) layoutInflater.inflate(C25727R.layout.popup, (ViewGroup) null);
        this.f89493k = viewGroup;
        this.f89495m = (ImageView) viewGroup.findViewById(C25727R.id.arrow_down);
        this.f89494l = (ImageView) viewGroup.findViewById(C25727R.id.arrow_up);
        m95835j(viewGroup);
        this.f89499q = (ViewGroup) viewGroup.findViewById(C25727R.id.tracks);
        this.f89500r = (LinearLayout) viewGroup.findViewById(C25727R.id.f98430sc);
        this.f89498p = 5;
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        this.f89502t = new Rect(i11, iArr[1], anchor.getWidth() + i11, iArr[1] + anchor.getHeight());
    }

    /* renamed from: y */
    public void m96781y() {
        int i11;
        boolean z11;
        int i12;
        int i13;
        m95830e();
        m96775s();
        this.f89493k.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f89493k.measure(-2, -2);
        int measuredHeight = this.f89493k.getMeasuredHeight();
        int measuredWidth = this.f89493k.getMeasuredWidth();
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f89492z;
        abstractC6346oM22919d.mo22909i(str, "rootHeight:" + measuredHeight + ", rootWidth:" + measuredWidth);
        int width = this.f88416f.getDefaultDisplay().getWidth();
        int measuredWidth2 = this.f89494l.getMeasuredWidth();
        if (measuredWidth > width) {
            this.f89493k.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.f89493k.measure(-1, -2);
            measuredHeight = this.f89493k.getMeasuredHeight();
            measuredWidth = this.f89493k.getMeasuredWidth();
            C6335d.m22919d().mo22909i(str, "rootHeight:" + measuredHeight + ", rootWidth:" + measuredWidth);
        }
        int iCenterX = this.f89502t.centerX();
        int i14 = measuredWidth - measuredWidth2;
        if (iCenterX < i14) {
            C6335d.m22919d().mo22909i("QuickAction", "xPos:0, anchorCenterX:" + iCenterX + ", (rootWidth - arrowWidth):" + i14);
            i11 = 0;
        } else {
            if (width - iCenterX < i14) {
                i11 = width - measuredWidth;
            } else {
                i11 = iCenterX - (measuredWidth / 2);
            }
            C6335d.m22919d().mo22909i("QuickAction", "xPos:" + i11);
        }
        int i15 = this.f89502t.top;
        int iM96777u = m96777u();
        if (i15 > iM96777u) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (measuredHeight > i15) {
                this.f89500r.getLayoutParams().height = i15 - this.f88412b.getHeight();
                i12 = 15;
            } else {
                i12 = this.f89502t.top - measuredHeight;
            }
        } else {
            int i16 = this.f89502t.bottom;
            if (measuredHeight > iM96777u) {
                this.f89500r.getLayoutParams().height = iM96777u;
            }
            i12 = i16;
        }
        int i17 = i12 - this.f88419i;
        if (z11) {
            i13 = C25727R.id.arrow_down;
        } else {
            i13 = C25727R.id.arrow_up;
        }
        m96782z(i13, this.f89502t.centerX() - i11);
        m96779w(width, this.f89502t.centerX(), z11);
        this.f88413c.showAtLocation(this.f88412b, 0, i11, i17);
        C6778g.m24682d().m24684b(this.f88413c);
    }
}
