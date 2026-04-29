package com.chaoxing.library.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatTextView;
import ie.C33968n;
import ie.InterfaceC33966l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ActionView extends AppCompatTextView {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.widget.ActionView$a */
    public class C8167a implements InterfaceC33966l<Drawable> {

        /* renamed from: a */
        public final /* synthetic */ int f26567a;

        public C8167a(final int val$resId) {
            this.f26567a = val$resId;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Drawable run() throws Throwable {
            if (this.f26567a != 0) {
                return ActionView.this.getResources().getDrawable(this.f26567a);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.widget.ActionView$b */
    public class C8168b implements InterfaceC33966l<String> {

        /* renamed from: a */
        public final /* synthetic */ int f26569a;

        public C8168b(final int val$resId) {
            this.f26569a = val$resId;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String run() throws Throwable {
            if (this.f26569a != 0) {
                return ActionView.this.getResources().getString(this.f26569a);
            }
            return null;
        }
    }

    public ActionView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m31329e() {
        setActionIcon((Drawable) null);
        setActionText((String) null);
    }

    public void setActionIcon(@DrawableRes final int resId) {
        setCompoundDrawablesWithIntrinsicBounds((Drawable) C33968n.m137220a(null, new C8167a(resId)), (Drawable) null, (Drawable) null, (Drawable) null);
        if (m31330f()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public void setActionText(@StringRes final int resId) {
        setText((String) C33968n.m137220a(null, new C8168b(resId)));
        if (m31330f()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public ActionView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ActionView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: f */
    public boolean m31330f() {
        Drawable[] compoundDrawables = getCompoundDrawables();
        if (compoundDrawables[0] != null || compoundDrawables[1] != null || compoundDrawables[2] != null || compoundDrawables[3] != null || getText().length() != 0) {
            return false;
        }
        return true;
    }

    public void setActionIcon(final Drawable drawable) {
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        if (m31330f()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public void setActionText(final String text) {
        setText(text);
        if (m31330f()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }
}
