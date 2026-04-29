package com.chaoxing.mobile.study.account.privacy;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserPrivacyView extends LinearLayout {

    /* renamed from: a */
    public CheckBox f81558a;

    /* renamed from: b */
    public TextView f81559b;

    /* renamed from: c */
    public InterfaceC22107c f81560c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.privacy.UserPrivacyView$a */
    public class C22105a implements CompoundButton.OnCheckedChangeListener {
        public C22105a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            UserPrivacyView.this.f81559b.announceForAccessibility(UserPrivacyView.this.f81559b.getText());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.privacy.UserPrivacyView$b */
    public class C22106b extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f81562a;

        public C22106b(final String val$text) {
            this.f81562a = val$text;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099FF"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (UserPrivacyView.this.getContext().getString(C8207R.string.login_agree_policy).equals(this.f81562a)) {
                if (UserPrivacyView.this.f81560c != null) {
                    UserPrivacyView.this.f81560c.mo87920b();
                }
            } else if (UserPrivacyView.this.getContext().getString(C8207R.string.login_agree_agreement).equals(this.f81562a) && UserPrivacyView.this.f81560c != null) {
                UserPrivacyView.this.f81560c.mo87919a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.privacy.UserPrivacyView$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC22107c {
        /* renamed from: a */
        void mo87919a();

        /* renamed from: b */
        void mo87920b();
    }

    public UserPrivacyView(Context context) {
        this(context, null);
    }

    public UserPrivacyView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public final SpannableString m88068c(String text) {
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new C22106b(text), 0, text.length(), 33);
        return spannableString;
    }

    /* renamed from: d */
    public final void m88069d() {
        CheckBox checkBox = new CheckBox(getContext());
        this.f81558a = checkBox;
        checkBox.setBackgroundColor(Color.parseColor("#00000000"));
        this.f81558a.setButtonDrawable((Drawable) null);
        this.f81558a.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.checkbox_permission, 0, 0, 0);
        this.f81558a.setFocusable(false);
        this.f81558a.setOnCheckedChangeListener(new C22105a());
        int iM23592a = (int) C6514d.m23592a(getContext(), 6.0f);
        this.f81558a.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
        addView(this.f81558a, new ViewGroup.LayoutParams(-2, -2));
        TextView textView = new TextView(getContext());
        this.f81559b = textView;
        textView.setTextColor(Color.parseColor("#999999"));
        this.f81559b.setTextSize(2, 12.0f);
        this.f81559b.setHighlightColor(Color.parseColor("#00000000"));
        addView(this.f81559b, new ViewGroup.LayoutParams(-2, -2));
    }

    /* renamed from: e */
    public boolean m88070e() {
        return this.f81558a.isChecked();
    }

    /* renamed from: f */
    public final void m88071f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getContext().getString(C8207R.string.login_agree_tip));
        spannableStringBuilder.append((CharSequence) m88068c(getContext().getString(C8207R.string.login_agree_policy)));
        spannableStringBuilder.append((CharSequence) getContext().getString(C8207R.string.login_agree_and));
        spannableStringBuilder.append((CharSequence) m88068c(getContext().getString(C8207R.string.login_agree_agreement)));
        this.f81559b.setText(new SpannableString(spannableStringBuilder));
        this.f81559b.setMovementMethod(LinkMovementMethod.getInstance());
        this.f81559b.setImportantForAccessibility(2);
    }

    public int getCheckBoxWidth() {
        return this.f81558a.getMeasuredWidth();
    }

    public void setOnPrivacyClickListener(InterfaceC22107c onPrivacyClickListener) {
        this.f81560c = onPrivacyClickListener;
    }

    public UserPrivacyView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(0);
        setGravity(16);
        m88069d();
        m88071f();
    }
}
