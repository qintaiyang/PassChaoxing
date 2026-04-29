package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.greenrobot.eventbus.EventBus;
import p514df.C32548f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16737x1 {

    /* renamed from: a */
    public Context f59599a;

    /* renamed from: b */
    public LiveParams f59600b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.x1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f59601a;

        public a(final PopupWindow val$pw) {
            this.f59601a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f59601a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.x1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ f f59603a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f59604b;

        public b(final f val$callback, final PopupWindow val$pw) {
            this.f59603a = val$callback;
            this.f59604b = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C16737x1.this.m64917e(1, this.f59603a);
            this.f59604b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.x1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ f f59606a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f59607b;

        public c(final f val$callback, final PopupWindow val$pw) {
            this.f59606a = val$callback;
            this.f59607b = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C16737x1.this.m64917e(0, this.f59606a);
            this.f59607b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.x1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f59609a;

        public d(final PopupWindow val$pw) {
            this.f59609a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f59609a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.x1$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$flag;

        public e(final int val$flag) {
            this.val$flag = val$flag;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM106677j = C26107m.m106677j(C21883s.m87329xd(C16737x1.this.f59600b.getStreamName(), C16737x1.this.f59600b.getVdoid(), 4, this.val$flag));
                C6335d.m22919d().mo22905d(C16669n1.f59435a, "Live Response End Live : result = " + strM106677j);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.x1$f */
    public interface f {
        /* renamed from: a */
        void mo64439a();
    }

    /* renamed from: c */
    public void m64915c(View parent, final f callback) {
        m64916d(parent, callback, null);
    }

    /* renamed from: e */
    public void m64917e(final int flag, f callback) {
        if (flag != -1) {
            new Thread(new e(flag)).start();
        }
        EventBus.getDefault().post(new C32548f(1));
        if (callback != null) {
            callback.mo64439a();
        }
    }

    /* renamed from: b */
    public boolean m64914b() {
        LiveParams liveParams = this.f59600b;
        return liveParams != null && "39".equals(liveParams.getSource());
    }

    /* renamed from: d */
    public void m64916d(View parent, final f callback, PopupWindow.OnDismissListener onDismissListener) {
        View viewInflate = LayoutInflater.from(this.f59599a).inflate(C8207R.layout.pw_end_live_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setOnDismissListener(onDismissListener);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new a(popupWindow));
        popupWindow.showAtLocation(parent, 17, 0, 0);
        ((Button) viewInflate.findViewById(C8207R.id.btn_option2)).setOnClickListener(new b(callback, popupWindow));
        if (m64914b()) {
            viewInflate.findViewById(C8207R.id.option2).setVisibility(8);
        }
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn_option3);
        button.setOnClickListener(new c(callback, popupWindow));
        if (m64914b()) {
            button.setText(C8207R.string.live_stop_not_review2);
        }
        ((Button) viewInflate.findViewById(C8207R.id.btn_cancel)).setOnClickListener(new d(popupWindow));
    }

    public C16737x1(Context context, LiveParams liveParams) {
        this.f59599a = context;
        this.f59600b = liveParams;
    }
}
