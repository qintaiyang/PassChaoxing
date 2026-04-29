package com.chaoxing.core.util;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.kyleduo.switchbutton.SwitchButton;
import java.lang.reflect.Field;
import va.InterfaceC40700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6784m {
    /* renamed from: d */
    public static boolean m24768d(SwitchButton switchButton) {
        if (switchButton == null) {
            return false;
        }
        return switchButton.isChecked();
    }

    /* renamed from: e */
    public static void m24769e(SwitchButton switchButton, boolean check) {
        if (switchButton == null) {
            return;
        }
        switchButton.setChecked(check);
    }

    /* renamed from: f */
    public static void m24770f(View view, boolean clickable) {
        if (view != null) {
            view.setClickable(clickable);
        }
    }

    /* renamed from: g */
    public static void m24771g(View view, boolean enabled) {
        if (view != null) {
            view.setEnabled(enabled);
        }
    }

    /* renamed from: h */
    public static void m24772h(TextView view, CharSequence text) {
        if (view != null) {
            if (text == null) {
                text = "";
            }
            view.setHint(text);
        }
    }

    /* renamed from: i */
    public static void m24773i(ImageView view, @DrawableRes int res) {
        if (view != null) {
            view.setImageResource(res);
        }
    }

    /* renamed from: j */
    public static void m24774j(View view, View.OnClickListener onClickListener) {
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: l */
    public static void m24776l(View view, CharSequence text) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (text == null) {
                text = "";
            }
            textView.setText(text);
        }
    }

    /* renamed from: m */
    public static void m24777m(View view, String text) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (text == null) {
                text = "";
            }
            textView.setText(text);
        }
    }

    /* renamed from: n */
    public static void m24778n(View view, int visibility) {
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    /* renamed from: o */
    public static void m24779o(View view, boolean visibility) {
        m24778n(view, visibility ? 0 : 8);
    }

    /* renamed from: a */
    public static final int m24765a(Context context, String name) {
        return context.getResources().getIdentifier(name, "id", context.getPackageName());
    }

    /* renamed from: b */
    public static <T extends View> void m24766b(Activity mActivity) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        View viewM24760j;
        for (Field field : mActivity.getClass().getFields()) {
            if (View.class.isAssignableFrom(field.getType())) {
                InterfaceC40700a interfaceC40700a = (InterfaceC40700a) field.getAnnotation(InterfaceC40700a.class);
                if (interfaceC40700a != null) {
                    viewM24760j = C6783l.m24760j(mActivity, m24765a(mActivity, interfaceC40700a.value()));
                } else {
                    viewM24760j = null;
                }
                if (viewM24760j == null) {
                    viewM24760j = C6783l.m24760j(mActivity, m24765a(mActivity, field.getName()));
                }
                try {
                    field.set(mActivity, viewM24760j);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: c */
    public static <T extends View> void m24767c(T view, Context mContext) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        View viewM24761k;
        for (Field field : view.getClass().getFields()) {
            if (View.class.isAssignableFrom(field.getType())) {
                InterfaceC40700a interfaceC40700a = (InterfaceC40700a) field.getAnnotation(InterfaceC40700a.class);
                if (interfaceC40700a != null) {
                    viewM24761k = C6783l.m24761k(view, m24765a(mContext, interfaceC40700a.value()));
                } else {
                    viewM24761k = null;
                }
                if (viewM24761k == null) {
                    viewM24761k = C6783l.m24761k(view, m24765a(mContext, field.getName()));
                }
                try {
                    field.set(view, viewM24761k);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: k */
    public static void m24775k(View view, View.OnClickListener onClickListener) {
        m24774j(view, onClickListener);
    }
}
