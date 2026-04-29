package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMarketFooter extends LinearLayout {

    /* renamed from: a */
    public View f46502a;

    /* renamed from: b */
    public TextView f46503b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.GroupMarketFooter$a */
    public class C13526a extends ClickableSpan {
        public C13526a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (!CommonUtils.isFastClick()) {
                GroupMarketFooter.this.m52113e();
                GroupMarketFooter.this.m52114f();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    public GroupMarketFooter(Context context) {
        super(context);
        m52112d(context);
    }

    /* renamed from: c */
    public void m52111c() {
        this.f46502a.setVisibility(8);
    }

    /* renamed from: f */
    public final void m52114f() {
        SpannableString spannableString = new SpannableString("更多热门优质小组尽在小组广场>>");
        spannableString.setSpan(new ForegroundColorSpan(-16737793), 10, 16, 33);
        spannableString.setSpan(new C13526a(), 10, 16, 18);
        this.f46503b.setMovementMethod(LinkMovementMethod.getInstance());
        this.f46503b.setText(spannableString);
    }

    /* renamed from: g */
    public void m52115g() {
        this.f46502a.setVisibility(0);
    }

    public GroupMarketFooter(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m52112d(context);
    }

    /* renamed from: d */
    public void m52112d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.footer_group_market, (ViewGroup) this, true);
        this.f46502a = viewInflate;
        this.f46503b = (TextView) viewInflate.findViewById(C8207R.id.tv_tip);
        m52114f();
    }

    /* renamed from: e */
    public final void m52113e() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("小组广场");
        webViewerParams.setUrl(C2986a.f3179e + "app/circle/market");
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getContext().startActivity(intent);
    }

    public GroupMarketFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m52112d(context);
    }
}
