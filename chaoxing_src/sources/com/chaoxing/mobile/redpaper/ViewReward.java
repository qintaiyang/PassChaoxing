package com.chaoxing.mobile.redpaper;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewReward extends RelativeLayout {

    /* renamed from: l */
    public static final int f76258l = 0;

    /* renamed from: m */
    public static final int f76259m = 1;

    /* renamed from: n */
    public static final int f76260n = 2;

    /* renamed from: a */
    public Handler f76261a;

    /* renamed from: b */
    public View f76262b;

    /* renamed from: c */
    public Button f76263c;

    /* renamed from: d */
    public TextView f76264d;

    /* renamed from: e */
    public int f76265e;

    /* renamed from: f */
    public String f76266f;

    /* renamed from: g */
    public String f76267g;

    /* renamed from: h */
    public int f76268h;

    /* renamed from: i */
    public RedPaperParam f76269i;

    /* renamed from: j */
    public InterfaceC20768e f76270j;

    /* renamed from: k */
    public boolean f76271k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.ViewReward$a */
    public class ViewOnClickListenerC20764a implements View.OnClickListener {
        public ViewOnClickListenerC20764a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewReward.this.f76270j != null) {
                ViewReward.this.f76270j.mo82154a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.ViewReward$b */
    public class ViewOnClickListenerC20765b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f76273a;

        public ViewOnClickListenerC20765b(final int val$redPaperCount) {
            this.f76273a = val$redPaperCount;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewReward.this.f76269i == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(ViewReward.this.getContext(), (Class<?>) RedPaperListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("byUid", ViewReward.this.f76266f);
            bundle.putString("byPuid", ViewReward.this.f76267g);
            bundle.putInt("category", ViewReward.this.f76268h);
            bundle.putString("sid", ViewReward.this.f76269i.getSid());
            bundle.putInt("redPaperCount", this.f76273a);
            intent.putExtras(bundle);
            ViewReward.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.ViewReward$c */
    public class ViewOnClickListenerC20766c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f76275a;

        public ViewOnClickListenerC20766c(final int val$redPaperCount) {
            this.f76275a = val$redPaperCount;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewReward.this.f76269i == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(ViewReward.this.getContext(), (Class<?>) RedPaperListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("byUid", ViewReward.this.f76266f);
            bundle.putString("byPuid", ViewReward.this.f76267g);
            bundle.putInt("category", ViewReward.this.f76268h);
            bundle.putString("sid", ViewReward.this.f76269i.getSid());
            bundle.putInt("redPaperCount", this.f76275a);
            intent.putExtras(bundle);
            ViewReward.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.ViewReward$d */
    public class ViewOnClickListenerC20767d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f76277a;

        public ViewOnClickListenerC20767d(final int val$redPaperCount) {
            this.f76277a = val$redPaperCount;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewReward.this.f76269i == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(ViewReward.this.getContext(), (Class<?>) RedPaperListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("byUid", ViewReward.this.f76266f);
            bundle.putString("byPuid", ViewReward.this.f76267g);
            bundle.putInt("category", ViewReward.this.f76268h);
            bundle.putString("sid", ViewReward.this.f76269i.getSid());
            bundle.putInt("redPaperCount", this.f76277a);
            intent.putExtras(bundle);
            ViewReward.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.ViewReward$e */
    public interface InterfaceC20768e {
        /* renamed from: a */
        void mo82154a();
    }

    public ViewReward(Context context) {
        this(context, null);
    }

    /* renamed from: j */
    public void m82150j(String uId, String puid, int category, RedPaperParam param) {
        m82149i(0, uId, puid, category, param);
    }

    public ViewReward(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public void m82146f() {
        View view = this.f76262b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: i */
    public void m82149i(int style, String uId, String puid, int category, RedPaperParam param) {
        this.f76265e = style;
        this.f76266f = uId;
        this.f76267g = puid;
        this.f76268h = category;
        this.f76269i = param;
        m82147g(style, getContext());
    }

    /* renamed from: k */
    public final void m82151k(List<RedPaper> redPaperList, final int redPaperCount) {
        int i11 = this.f76265e;
        if (i11 == 1) {
            this.f76264d.setText(String.format(getContext().getString(C8207R.string.how_user_reward), Integer.valueOf(redPaperCount)));
            this.f76264d.setVisibility(0);
            this.f76264d.setOnClickListener(new ViewOnClickListenerC20765b(redPaperCount));
            return;
        }
        if (i11 == 2) {
            this.f76264d.setText(String.format(getContext().getString(C8207R.string.how_user_reward), Integer.valueOf(redPaperCount)));
            this.f76264d.setVisibility(0);
            this.f76264d.setOnClickListener(new ViewOnClickListenerC20766c(redPaperCount));
            return;
        }
        if (redPaperList.isEmpty()) {
            this.f76264d.setVisibility(8);
            return;
        }
        String str = "";
        for (int i12 = 0; i12 < redPaperList.size() - 1 && i12 < 2; i12++) {
            str = str + redPaperList.get(i12).getName() + ", ";
        }
        String str2 = str + redPaperList.get(redPaperList.size() - 1).getName();
        String string = getContext().getString(C8207R.string.user_reward);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" ");
        sb2.append(redPaperCount > 3 ? "等" : "");
        sb2.append(redPaperCount);
        sb2.append(string);
        String string2 = sb2.toString();
        SpannableString spannableString = new SpannableString(str2 + string2);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#333333")), 0, str2.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(WheelView.f45509w)), str2.length(), str2.length() + string2.length(), 33);
        this.f76264d.setText(spannableString);
        this.f76264d.setVisibility(0);
        this.f76264d.setOnClickListener(new ViewOnClickListenerC20767d(redPaperCount));
    }

    /* renamed from: l */
    public void m82152l() {
        View view = this.f76262b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: m */
    public void m82153m() {
        RedPaperParam redPaperParam = this.f76269i;
        if (redPaperParam == null || C26117w.m106865q(redPaperParam.getSid())) {
            return;
        }
        m82148h(getContext().getApplicationContext());
    }

    public void setOnRewardListener(InterfaceC20768e onRewardListener) {
        this.f76270j = onRewardListener;
    }

    public ViewReward(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f76261a = new Handler();
    }

    /* renamed from: g */
    public final void m82147g(int style, Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (style != 1 && style != 2) {
            this.f76262b = layoutInflaterFrom.inflate(C8207R.layout.view_reward, (ViewGroup) this, true);
        } else {
            this.f76262b = layoutInflaterFrom.inflate(C8207R.layout.view_reward_redpaper, (ViewGroup) this, true);
        }
        this.f76262b.setOnClickListener(null);
        Button button = (Button) this.f76262b.findViewById(C8207R.id.btn_reward);
        this.f76263c = button;
        button.setOnClickListener(new ViewOnClickListenerC20764a());
        if (style != 1) {
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f76267g)) {
                this.f76263c.setVisibility(8);
            } else {
                this.f76263c.setVisibility(0);
            }
        }
        TextView textView = (TextView) this.f76262b.findViewById(C8207R.id.tv_content);
        this.f76264d = textView;
        textView.setVisibility(8);
    }

    /* renamed from: h */
    public final void m82148h(final Context context) {
    }
}
