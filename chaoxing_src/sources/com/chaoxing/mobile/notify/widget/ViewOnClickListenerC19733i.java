package com.chaoxing.mobile.notify.widget;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.bean.NoticeSelectSendTypeInfoList;
import com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.widget.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19733i extends PopupWindow implements View.OnClickListener {

    /* renamed from: j */
    public static final String f72539j = "NoticeSettingPopupWindow";

    /* renamed from: a */
    public Context f72540a;

    /* renamed from: b */
    public View f72541b;

    /* renamed from: c */
    public LinearLayout f72542c;

    /* renamed from: d */
    public TextView f72543d;

    /* renamed from: e */
    public List<NoticeSelectSendTypeInfoList> f72544e = new ArrayList();

    /* renamed from: f */
    public List<NoticeSelectSenderInfo> f72545f = new ArrayList();

    /* renamed from: g */
    public b f72546g;

    /* renamed from: h */
    public int f72547h;

    /* renamed from: i */
    public NestedScrollView f72548i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.i$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                ViewOnClickListenerC19733i.this.f72548i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ViewGroup.LayoutParams layoutParams = ViewOnClickListenerC19733i.this.f72548i.getLayoutParams();
                C6335d.m22919d().m23008u().mo22909i(ViewOnClickListenerC19733i.f72539j, " onGlobalLayout... " + ViewOnClickListenerC19733i.this.f72542c.getMeasuredHeight() + " screenHeight: " + ViewOnClickListenerC19733i.this.f72547h + " params.height: " + layoutParams.height);
                layoutParams.height = Math.min(ViewOnClickListenerC19733i.this.f72542c.getMeasuredHeight(), ViewOnClickListenerC19733i.this.f72547h / 2);
                ViewOnClickListenerC19733i.this.f72548i.setLayoutParams(layoutParams);
                ViewOnClickListenerC19733i.this.f72548i.requestLayout();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(ViewOnClickListenerC19733i.f72539j, "onGlobalLayout error: ", e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.i$b */
    public interface b {
        /* renamed from: a */
        void mo76402a(NoticeSelectSenderInfo selectSenderInfo);

        /* renamed from: b */
        void mo76403b(NoticeSelectSendTypeInfoList info);
    }

    /* renamed from: e */
    public final void m77721e() {
        Iterator<NoticeSelectSendTypeInfoList> it = this.f72544e.iterator();
        while (it.hasNext()) {
            it.next().setChecked(0);
        }
    }

    /* renamed from: f */
    public final void m77722f() {
        Iterator<NoticeSelectSenderInfo> it = this.f72545f.iterator();
        while (it.hasNext()) {
            it.next().setChecked(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77723g(final int type, final NoticeSelectSendTypeInfoList info, final NoticeSelectSenderInfo senderInfo, boolean isAddLine) {
        String str;
        TextView textView = new TextView(this.f72540a);
        textView.setGravity(17);
        textView.setTextSize(2, 17.0f);
        textView.setHeight((int) C6514d.m23592a(this.f72540a, 56.0f));
        if (type == 0) {
            textView.setText(info.getSendName());
            str = info.getChecked() == 1 ? WheelView.f45509w : "#333333";
        } else {
            if (type == 1) {
                textView.setText(senderInfo.getName());
                if (senderInfo.getChecked() == 1) {
                }
            }
        }
        textView.setTextColor(Color.parseColor(str));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewOnClickListenerC19733i.m77717a(this.f72535a, type, info, senderInfo, view);
            }
        });
        this.f72542c.addView(textView);
        if (isAddLine) {
            View view = new View(this.f72540a);
            view.setLayoutParams(new RelativeLayout.LayoutParams(-1, (int) C6514d.m23593b(this.f72540a, 5)));
            view.setBackgroundColor(Color.parseColor("#ebebeb"));
            this.f72542c.addView(view);
        }
    }

    /* renamed from: h */
    public void m77724h(b onMenuItemClickListener) {
        this.f72546g = onMenuItemClickListener;
    }

    /* renamed from: i */
    public void m77725i(List<NoticeSelectSendTypeInfoList> mSelectSendTypeList) {
        this.f72544e = mSelectSendTypeList;
    }

    /* renamed from: j */
    public void m77726j(List<NoticeSelectSenderInfo> mSelectSenderList) {
        this.f72545f = mSelectSenderList;
    }

    /* renamed from: k */
    public void m77727k(int type) {
        this.f72542c.removeAllViews();
        if (type == 0) {
            if (!C33960f.m137131g(this.f72544e)) {
                int i11 = 0;
                while (i11 < this.f72544e.size()) {
                    m77723g(type, this.f72544e.get(i11), null, i11 < this.f72544e.size() - 1);
                    i11++;
                }
            }
        } else if (type == 1 && !C33960f.m137131g(this.f72545f)) {
            int i12 = 0;
            while (i12 < this.f72545f.size()) {
                m77723g(type, null, this.f72545f.get(i12), i12 < this.f72545f.size() - 1);
                i12++;
            }
        }
        this.f72548i.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    public ViewOnClickListenerC19733i(Context context) {
        this.f72540a = context;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f72547h = displayMetrics.heightPixels;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.notice_setting_menu_layout, (ViewGroup) null);
        this.f72541b = viewInflate;
        this.f72542c = (LinearLayout) viewInflate.findViewById(C8207R.id.option_layout);
        this.f72548i = (NestedScrollView) this.f72541b.findViewById(C8207R.id.view_nested_scroll);
        this.f72543d = (TextView) this.f72541b.findViewById(C8207R.id.tvCancel);
        this.f72541b.setOnClickListener(this);
        this.f72543d.setOnClickListener(this);
        setContentView(this.f72541b);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    /* renamed from: a */
    public static /* synthetic */ void m77717a(ViewOnClickListenerC19733i viewOnClickListenerC19733i, int i11, NoticeSelectSendTypeInfoList noticeSelectSendTypeInfoList, NoticeSelectSenderInfo noticeSelectSenderInfo, View view) {
        viewOnClickListenerC19733i.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        viewOnClickListenerC19733i.dismiss();
        if (viewOnClickListenerC19733i.f72546g != null) {
            if (i11 == 0) {
                viewOnClickListenerC19733i.m77721e();
                noticeSelectSendTypeInfoList.setChecked(1);
                viewOnClickListenerC19733i.f72546g.mo76403b(noticeSelectSendTypeInfoList);
            } else if (i11 == 1) {
                viewOnClickListenerC19733i.m77722f();
                noticeSelectSenderInfo.setChecked(1);
                viewOnClickListenerC19733i.f72546g.mo76402a(noticeSelectSenderInfo);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.equals(this.f72543d) || view.equals(this.f72541b)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
