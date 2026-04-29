package com.chaoxing.mobile.note.p238ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.util.Linkify;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RecycleViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public SparseArray<View> f65203a;

    /* renamed from: b */
    public View f65204b;

    /* renamed from: c */
    public Context f65205c;

    /* renamed from: I */
    public RecycleViewHolder m70977I(Typeface typeface, int... viewIds) {
        for (int i11 : viewIds) {
            TextView textView = (TextView) m70980m(i11);
            textView.setTypeface(typeface);
            textView.setPaintFlags(textView.getPaintFlags() | 128);
        }
        return this;
    }

    /* renamed from: j */
    public static RecycleViewHolder m70967j(Context context, View itemView) {
        return new RecycleViewHolder(context, itemView);
    }

    /* renamed from: l */
    public View m70979l() {
        return this.f65204b;
    }

    /* renamed from: m */
    public <T extends View> T m70980m(int i11) {
        T t11 = (T) this.f65203a.get(i11);
        if (t11 != null) {
            return t11;
        }
        T t12 = (T) this.f65204b.findViewById(i11);
        this.f65203a.put(i11, t12);
        return t12;
    }

    public RecycleViewHolder(Context context, View itemView) {
        super(itemView);
        this.f65205c = context;
        this.f65204b = itemView;
        this.f65203a = new SparseArray<>();
    }

    /* renamed from: k */
    public static RecycleViewHolder m70968k(Context context, ViewGroup parent, int layoutId) {
        return new RecycleViewHolder(context, LayoutInflater.from(context).inflate(layoutId, parent, false));
    }

    /* renamed from: A */
    public RecycleViewHolder m70969A(int viewId, int progress, int max) {
        ProgressBar progressBar = (ProgressBar) m70980m(viewId);
        progressBar.setMax(max);
        progressBar.setProgress(progress);
        return this;
    }

    /* renamed from: B */
    public RecycleViewHolder m70970B(int viewId, float rating) {
        ((RatingBar) m70980m(viewId)).setRating(rating);
        return this;
    }

    /* renamed from: C */
    public RecycleViewHolder m70971C(int viewId, float rating, int max) {
        RatingBar ratingBar = (RatingBar) m70980m(viewId);
        ratingBar.setMax(max);
        ratingBar.setRating(rating);
        return this;
    }

    /* renamed from: D */
    public RecycleViewHolder m70972D(int viewId, int key, Object tag) {
        m70980m(viewId).setTag(key, tag);
        return this;
    }

    /* renamed from: E */
    public RecycleViewHolder m70973E(int viewId, Object tag) {
        m70980m(viewId).setTag(tag);
        return this;
    }

    /* renamed from: F */
    public RecycleViewHolder m70974F(int viewId, String text) {
        ((TextView) m70980m(viewId)).setText(text);
        return this;
    }

    /* renamed from: G */
    public RecycleViewHolder m70975G(int viewId, int textColor) {
        ((TextView) m70980m(viewId)).setTextColor(textColor);
        return this;
    }

    /* renamed from: H */
    public RecycleViewHolder m70976H(int viewId, int textColorRes) {
        ((TextView) m70980m(viewId)).setTextColor(this.f65205c.getResources().getColor(textColorRes));
        return this;
    }

    /* renamed from: J */
    public RecycleViewHolder m70978J(int viewId, boolean visible) {
        int i11;
        View viewM70980m = m70980m(viewId);
        if (visible) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        viewM70980m.setVisibility(i11);
        return this;
    }

    /* renamed from: n */
    public RecycleViewHolder m70981n(int viewId) {
        Linkify.addLinks((TextView) m70980m(viewId), 15);
        return this;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: o */
    public RecycleViewHolder m70982o(int viewId, float value) {
        m70980m(viewId).setAlpha(value);
        return this;
    }

    /* renamed from: p */
    public RecycleViewHolder m70983p(int viewId, int color) {
        m70980m(viewId).setBackgroundColor(color);
        return this;
    }

    /* renamed from: q */
    public RecycleViewHolder m70984q(int viewId, int backgroundRes) {
        m70980m(viewId).setBackgroundResource(backgroundRes);
        return this;
    }

    /* renamed from: r */
    public RecycleViewHolder m70985r(int viewId, boolean checked) {
        ((Checkable) m70980m(viewId)).setChecked(checked);
        return this;
    }

    /* renamed from: s */
    public RecycleViewHolder m70986s(int viewId, Bitmap bitmap) {
        ((ImageView) m70980m(viewId)).setImageBitmap(bitmap);
        return this;
    }

    /* renamed from: t */
    public RecycleViewHolder m70987t(int viewId, Drawable drawable) {
        ((ImageView) m70980m(viewId)).setImageDrawable(drawable);
        return this;
    }

    /* renamed from: u */
    public RecycleViewHolder m70988u(int viewId, int resId) {
        ((ImageView) m70980m(viewId)).setImageResource(resId);
        return this;
    }

    /* renamed from: v */
    public RecycleViewHolder m70989v(int viewId, int max) {
        ((ProgressBar) m70980m(viewId)).setMax(max);
        return this;
    }

    /* renamed from: w */
    public RecycleViewHolder m70990w(int viewId, View.OnClickListener listener) {
        m70980m(viewId).setOnClickListener(listener);
        return this;
    }

    /* renamed from: x */
    public RecycleViewHolder m70991x(int viewId, View.OnLongClickListener listener) {
        m70980m(viewId).setOnLongClickListener(listener);
        return this;
    }

    /* renamed from: y */
    public RecycleViewHolder m70992y(int viewId, View.OnTouchListener listener) {
        m70980m(viewId).setOnTouchListener(listener);
        return this;
    }

    /* renamed from: z */
    public RecycleViewHolder m70993z(int viewId, int progress) {
        ((ProgressBar) m70980m(viewId)).setProgress(progress);
        return this;
    }
}
