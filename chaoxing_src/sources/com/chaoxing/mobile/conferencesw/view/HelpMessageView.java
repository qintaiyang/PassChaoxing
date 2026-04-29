package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.HelpMessage;
import com.chaoxing.mobile.conferencesw.view.HelpMessageItemView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HelpMessageView extends RelativeLayout {

    /* renamed from: a */
    public HelpMessageItemView.InterfaceC11359a f38573a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.HelpMessageView$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC11360a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC11360a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            HelpMessageView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            HelpMessageView.this.m43638c();
        }
    }

    public HelpMessageView(Context context) {
        super(context);
    }

    public HelpMessageView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public final void m43636a(HelpMessageItemView itemView, int width, int marginTop, int marginLeft) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, (int) C6514d.m23592a(getContext(), 44.0f));
        layoutParams.topMargin = marginTop;
        layoutParams.leftMargin = marginLeft;
        addView(itemView, layoutParams);
    }

    public void setListener(HelpMessageItemView.InterfaceC11359a listener) {
        this.f38573a = listener;
    }

    public HelpMessageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: b */
    public final void m43637b() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC11360a());
    }

    /* renamed from: c */
    public void m43638c() {
        int iM23592a;
        if (getMeasuredWidth() == 0) {
            m43637b();
            return;
        }
        C6335d.m22919d().mo22909i(getClass().getSimpleName(), "--------updateView-------");
        int measuredWidth = getMeasuredWidth();
        removeAllViews();
        List<HelpMessage> listM41959R3 = LessonOnlineManager.m41732W3(getContext()).m41959R3();
        if (listM41959R3 != null && !listM41959R3.isEmpty()) {
            int size = listM41959R3.size();
            int iM23592a2 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                HelpMessage helpMessage = listM41959R3.get(i11);
                HelpMessageItemView helpMessageItemView = new HelpMessageItemView(getContext());
                helpMessageItemView.setData(helpMessage);
                helpMessageItemView.setListener(this.f38573a);
                int i12 = size - i11;
                if (i12 >= 3) {
                    float f11 = i12 - 3;
                    int iM23592a3 = (int) (measuredWidth - (C6514d.m23592a(getContext(), 10.0f) * f11));
                    iM23592a2 = (int) (iM23592a2 + C6514d.m23592a(getContext(), 8.0f));
                    m43636a(helpMessageItemView, iM23592a3, iM23592a2, (int) (f11 * C6514d.m23592a(getContext(), 5.0f)));
                    C6335d.m22919d().mo22909i(getClass().getSimpleName(), "--------updateView-------width===" + iM23592a3 + "-------marginTop===" + iM23592a2);
                } else {
                    if (size > 3) {
                        iM23592a = (int) (iM23592a2 + (C6514d.m23592a(getContext(), 54.0f) * (3 - i12)));
                    } else {
                        iM23592a = (int) (iM23592a2 + (C6514d.m23592a(getContext(), 54.0f) * i11));
                    }
                    m43636a(helpMessageItemView, measuredWidth, iM23592a, 0);
                    C6335d.m22919d().mo22909i(getClass().getSimpleName(), "--------updateView-------width===" + measuredWidth + "-------marginTop===" + iM23592a2);
                }
            }
        }
    }
}
