package com.chad.library.adapter.base;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.util.Linkify;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaseViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public final SparseArray<View> f16760a;

    /* renamed from: b */
    public final HashSet<Integer> f16761b;

    /* renamed from: c */
    public final LinkedHashSet<Integer> f16762c;

    /* renamed from: d */
    public final LinkedHashSet<Integer> f16763d;

    /* renamed from: e */
    public BaseQuickAdapter f16764e;

    /* renamed from: f */
    @Deprecated
    public View f16765f;

    /* renamed from: g */
    public Object f16766g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseViewHolder$a */
    public class ViewOnClickListenerC5640a implements View.OnClickListener {
        public ViewOnClickListenerC5640a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BaseViewHolder.this.f16764e.m18626u0() != null) {
                BaseViewHolder.this.f16764e.m18626u0().m18643a(BaseViewHolder.this.f16764e, view, BaseViewHolder.this.m18684p());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseViewHolder$b */
    public class ViewOnLongClickListenerC5641b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC5641b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            boolean z11;
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (BaseViewHolder.this.f16764e.m18629v0() != null && BaseViewHolder.this.f16764e.m18629v0().m18644a(BaseViewHolder.this.f16764e, view, BaseViewHolder.this.m18684p())) {
                z11 = true;
            } else {
                z11 = false;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return z11;
        }
    }

    /* renamed from: Z */
    public BaseViewHolder m18678Z(Typeface typeface, int... iArr) {
        for (int i11 : iArr) {
            TextView textView = (TextView) m18688t(i11);
            textView.setTypeface(typeface);
            textView.setPaintFlags(textView.getPaintFlags() | 128);
        }
        return this;
    }

    /* renamed from: l */
    public BaseViewHolder m18680l(@IdRes int i11) {
        this.f16762c.add(Integer.valueOf(i11));
        View viewM18688t = m18688t(i11);
        if (viewM18688t != null) {
            if (!viewM18688t.isClickable()) {
                viewM18688t.setClickable(true);
            }
            viewM18688t.setOnClickListener(new ViewOnClickListenerC5640a());
        }
        return this;
    }

    /* renamed from: m */
    public BaseViewHolder m18681m(@IdRes int i11) {
        this.f16763d.add(Integer.valueOf(i11));
        View viewM18688t = m18688t(i11);
        if (viewM18688t != null) {
            if (!viewM18688t.isLongClickable()) {
                viewM18688t.setLongClickable(true);
            }
            viewM18688t.setOnLongClickListener(new ViewOnLongClickListenerC5641b());
        }
        return this;
    }

    /* renamed from: n */
    public Object m18682n() {
        return this.f16766g;
    }

    /* renamed from: o */
    public HashSet<Integer> m18683o() {
        return this.f16762c;
    }

    @Deprecated
    /* renamed from: q */
    public View m18685q() {
        return this.f16765f;
    }

    /* renamed from: r */
    public HashSet<Integer> m18686r() {
        return this.f16763d;
    }

    /* renamed from: s */
    public Set<Integer> m18687s() {
        return this.f16761b;
    }

    /* renamed from: t */
    public <T extends View> T m18688t(@IdRes int i11) {
        T t11 = (T) this.f16760a.get(i11);
        if (t11 != null) {
            return t11;
        }
        T t12 = (T) this.itemView.findViewById(i11);
        this.f16760a.put(i11, t12);
        return t12;
    }

    /* renamed from: w */
    public BaseViewHolder m18691w(BaseQuickAdapter baseQuickAdapter) {
        this.f16764e = baseQuickAdapter;
        return this;
    }

    /* renamed from: y */
    public void m18693y(Object obj) {
        this.f16766g = obj;
    }

    public BaseViewHolder(View view) {
        super(view);
        this.f16760a = new SparseArray<>();
        this.f16762c = new LinkedHashSet<>();
        this.f16763d = new LinkedHashSet<>();
        this.f16761b = new HashSet<>();
        this.f16765f = view;
    }

    /* renamed from: A */
    public BaseViewHolder m18653A(@IdRes int i11, @DrawableRes int i12) {
        m18688t(i11).setBackgroundResource(i12);
        return this;
    }

    /* renamed from: B */
    public BaseViewHolder m18654B(@IdRes int i11, boolean z11) {
        KeyEvent.Callback callbackM18688t = m18688t(i11);
        if (callbackM18688t instanceof Checkable) {
            ((Checkable) callbackM18688t).setChecked(z11);
        }
        return this;
    }

    /* renamed from: C */
    public BaseViewHolder m18655C(@IdRes int i11, boolean z11) {
        int i12;
        View viewM18688t = m18688t(i11);
        if (z11) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        viewM18688t.setVisibility(i12);
        return this;
    }

    /* renamed from: D */
    public BaseViewHolder m18656D(@IdRes int i11, Bitmap bitmap) {
        ((ImageView) m18688t(i11)).setImageBitmap(bitmap);
        return this;
    }

    /* renamed from: E */
    public BaseViewHolder m18657E(@IdRes int i11, Drawable drawable) {
        ((ImageView) m18688t(i11)).setImageDrawable(drawable);
        return this;
    }

    /* renamed from: F */
    public BaseViewHolder m18658F(@IdRes int i11, @DrawableRes int i12) {
        ((ImageView) m18688t(i11)).setImageResource(i12);
        return this;
    }

    /* renamed from: G */
    public BaseViewHolder m18659G(@IdRes int i11, int i12) {
        ((ProgressBar) m18688t(i11)).setMax(i12);
        return this;
    }

    /* renamed from: H */
    public BaseViewHolder m18660H(@IdRes int i11) {
        m18680l(i11);
        m18681m(i11);
        this.f16761b.add(Integer.valueOf(i11));
        return this;
    }

    /* renamed from: I */
    public BaseViewHolder m18661I(@IdRes int i11, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        ((CompoundButton) m18688t(i11)).setOnCheckedChangeListener(onCheckedChangeListener);
        return this;
    }

    @Deprecated
    /* renamed from: J */
    public BaseViewHolder m18662J(@IdRes int i11, View.OnClickListener onClickListener) {
        m18688t(i11).setOnClickListener(onClickListener);
        return this;
    }

    @Deprecated
    /* renamed from: K */
    public BaseViewHolder m18663K(@IdRes int i11, AdapterView.OnItemClickListener onItemClickListener) {
        ((AdapterView) m18688t(i11)).setOnItemClickListener(onItemClickListener);
        return this;
    }

    /* renamed from: L */
    public BaseViewHolder m18664L(@IdRes int i11, AdapterView.OnItemLongClickListener onItemLongClickListener) {
        ((AdapterView) m18688t(i11)).setOnItemLongClickListener(onItemLongClickListener);
        return this;
    }

    /* renamed from: M */
    public BaseViewHolder m18665M(@IdRes int i11, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        ((AdapterView) m18688t(i11)).setOnItemSelectedListener(onItemSelectedListener);
        return this;
    }

    @Deprecated
    /* renamed from: N */
    public BaseViewHolder m18666N(@IdRes int i11, View.OnLongClickListener onLongClickListener) {
        m18688t(i11).setOnLongClickListener(onLongClickListener);
        return this;
    }

    @Deprecated
    /* renamed from: O */
    public BaseViewHolder m18667O(@IdRes int i11, View.OnTouchListener onTouchListener) {
        m18688t(i11).setOnTouchListener(onTouchListener);
        return this;
    }

    /* renamed from: P */
    public BaseViewHolder m18668P(@IdRes int i11, int i12) {
        ((ProgressBar) m18688t(i11)).setProgress(i12);
        return this;
    }

    /* renamed from: Q */
    public BaseViewHolder m18669Q(@IdRes int i11, int i12, int i13) {
        ProgressBar progressBar = (ProgressBar) m18688t(i11);
        progressBar.setMax(i13);
        progressBar.setProgress(i12);
        return this;
    }

    /* renamed from: R */
    public BaseViewHolder m18670R(@IdRes int i11, float f11) {
        ((RatingBar) m18688t(i11)).setRating(f11);
        return this;
    }

    /* renamed from: S */
    public BaseViewHolder m18671S(@IdRes int i11, float f11, int i12) {
        RatingBar ratingBar = (RatingBar) m18688t(i11);
        ratingBar.setMax(i12);
        ratingBar.setRating(f11);
        return this;
    }

    /* renamed from: T */
    public BaseViewHolder m18672T(@IdRes int i11, int i12, Object obj) {
        m18688t(i11).setTag(i12, obj);
        return this;
    }

    /* renamed from: U */
    public BaseViewHolder m18673U(@IdRes int i11, Object obj) {
        m18688t(i11).setTag(obj);
        return this;
    }

    /* renamed from: V */
    public BaseViewHolder m18674V(@IdRes int i11, @StringRes int i12) {
        ((TextView) m18688t(i11)).setText(i12);
        return this;
    }

    /* renamed from: W */
    public BaseViewHolder m18675W(@IdRes int i11, CharSequence charSequence) {
        ((TextView) m18688t(i11)).setText(charSequence);
        return this;
    }

    /* renamed from: X */
    public BaseViewHolder m18676X(@IdRes int i11, @ColorInt int i12) {
        ((TextView) m18688t(i11)).setTextColor(i12);
        return this;
    }

    /* renamed from: Y */
    public BaseViewHolder m18677Y(@IdRes int i11, Typeface typeface) {
        TextView textView = (TextView) m18688t(i11);
        textView.setTypeface(typeface);
        textView.setPaintFlags(textView.getPaintFlags() | 128);
        return this;
    }

    /* renamed from: a0 */
    public BaseViewHolder m18679a0(@IdRes int i11, boolean z11) {
        int i12;
        View viewM18688t = m18688t(i11);
        if (z11) {
            i12 = 0;
        } else {
            i12 = 4;
        }
        viewM18688t.setVisibility(i12);
        return this;
    }

    /* renamed from: p */
    public final int m18684p() {
        if (getLayoutPosition() >= this.f16764e.m18604k0()) {
            return getLayoutPosition() - this.f16764e.m18604k0();
        }
        return 0;
    }

    /* renamed from: u */
    public BaseViewHolder m18689u(@IdRes int i11) {
        Linkify.addLinks((TextView) m18688t(i11), 15);
        return this;
    }

    /* renamed from: v */
    public BaseViewHolder m18690v(@IdRes int i11, Adapter adapter) {
        ((AdapterView) m18688t(i11)).setAdapter(adapter);
        return this;
    }

    /* renamed from: x */
    public BaseViewHolder m18692x(@IdRes int i11, float f11) {
        m18688t(i11).setAlpha(f11);
        return this;
    }

    /* renamed from: z */
    public BaseViewHolder m18694z(@IdRes int i11, @ColorInt int i12) {
        m18688t(i11).setBackgroundColor(i12);
        return this;
    }
}
