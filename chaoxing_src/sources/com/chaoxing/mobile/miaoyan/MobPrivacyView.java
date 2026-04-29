package com.chaoxing.mobile.miaoyan;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.miaoyan.MobPrivacyView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1088xj.C41412d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MobPrivacyView extends LinearLayout {

    /* renamed from: a */
    public ImageView f61391a;

    /* renamed from: b */
    public TextView f61392b;

    /* renamed from: c */
    public InterfaceC17174b f61393c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.miaoyan.MobPrivacyView$a */
    public class C17173a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f61394a;

        public C17173a(final String val$text) {
            this.f61394a = val$text;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099FF"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (MobPrivacyView.this.m66621e(C8207R.string.cx_shanyan_privacy_policy).equals(this.f61394a)) {
                if (MobPrivacyView.this.f61393c != null) {
                    MobPrivacyView.this.f61393c.mo66626b();
                }
            } else if (MobPrivacyView.this.m66621e(C8207R.string.cx_shanyan_user_agreement).equals(this.f61394a)) {
                if (MobPrivacyView.this.f61393c != null) {
                    MobPrivacyView.this.f61393c.mo66625a();
                }
            } else if (MobPrivacyView.this.m66621e(C8207R.string.cx_shanyan_yidong_privacy).equals(this.f61394a)) {
                if (MobPrivacyView.this.f61393c != null) {
                    MobPrivacyView.this.f61393c.mo66627c(1);
                }
            } else if (MobPrivacyView.this.m66621e(C8207R.string.cx_shanyan_liantong_privacy).equals(this.f61394a)) {
                if (MobPrivacyView.this.f61393c != null) {
                    MobPrivacyView.this.f61393c.mo66627c(2);
                }
            } else if (MobPrivacyView.this.m66621e(C8207R.string.cx_shanyan_dianxin_privacy).equals(this.f61394a) && MobPrivacyView.this.f61393c != null) {
                MobPrivacyView.this.f61393c.mo66627c(3);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.miaoyan.MobPrivacyView$b */
    public interface InterfaceC17174b {
        /* renamed from: a */
        void mo66625a();

        /* renamed from: b */
        void mo66626b();

        /* renamed from: c */
        void mo66627c(int operatorType);
    }

    public MobPrivacyView(Context context) {
        this(context, null);
    }

    public MobPrivacyView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final SpannableString m66620d(String text) {
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new C17173a(text), 0, text.length(), 33);
        return spannableString;
    }

    /* renamed from: e */
    public final String m66621e(@StringRes int res) {
        return "《" + getContext().getString(res) + "》";
    }

    /* renamed from: g */
    public boolean m66623g() {
        return this.f61391a.isSelected();
    }

    /* renamed from: h */
    public final void m66624h() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getContext().getString(C8207R.string.cx_shanyan_agree_privacy));
        spannableStringBuilder.append((CharSequence) m66620d(m66621e(C8207R.string.cx_shanyan_privacy_policy)));
        spannableStringBuilder.append((CharSequence) getContext().getString(C8207R.string.cx_shanyan_and));
        spannableStringBuilder.append((CharSequence) m66620d(m66621e(C8207R.string.cx_shanyan_user_agreement)));
        String operatorPrivacy = getOperatorPrivacy();
        if (!TextUtils.isEmpty(operatorPrivacy)) {
            spannableStringBuilder.append((CharSequence) getContext().getString(C8207R.string.cx_shanyan_and2));
            spannableStringBuilder.append((CharSequence) m66620d(operatorPrivacy));
        }
        spannableStringBuilder.append((CharSequence) getContext().getString(C8207R.string.cx_shanyan_authorization));
        this.f61392b.setText(new SpannableString(spannableStringBuilder));
        this.f61392b.setMovementMethod(LinkMovementMethod.getInstance());
        this.f61392b.setImportantForAccessibility(2);
    }

    public void setOnPrivacyClickListener(InterfaceC17174b onPrivacyClickListener) {
        this.f61393c = onPrivacyClickListener;
    }

    public MobPrivacyView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(0);
        m66622f();
        m66624h();
    }

    /* renamed from: a */
    public static /* synthetic */ void m66617a(MobPrivacyView mobPrivacyView, View view) {
        mobPrivacyView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        mobPrivacyView.f61391a.setSelected(!mobPrivacyView.f61391a.isSelected());
        TextView textView = mobPrivacyView.f61392b;
        textView.announceForAccessibility(textView.getText());
        NBSActionInstrumentation.onClickEventExit();
    }

    private String getOperatorPrivacy() {
        int iM167711a = C41412d.m167711a();
        if (iM167711a == 1) {
            return m66621e(C8207R.string.cx_shanyan_yidong_privacy);
        }
        if (iM167711a == 2) {
            return m66621e(C8207R.string.cx_shanyan_liantong_privacy);
        }
        if (iM167711a == 3) {
            return m66621e(C8207R.string.cx_shanyan_dianxin_privacy);
        }
        return "";
    }

    /* renamed from: f */
    public final void m66622f() {
        View.inflate(getContext(), C8207R.layout.view_mob_privacy, this);
        this.f61391a = (ImageView) findViewById(C8207R.id.iv_privacy);
        this.f61391a.setOnClickListener(new View.OnClickListener() { // from class: xj.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobPrivacyView.m66617a(this.f150655a, view);
            }
        });
        TextView textView = (TextView) findViewById(C8207R.id.tv_privacy);
        this.f61392b = textView;
        textView.setHighlightColor(Color.parseColor("#00000000"));
    }
}
