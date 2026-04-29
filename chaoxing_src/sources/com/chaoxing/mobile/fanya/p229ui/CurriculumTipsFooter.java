package com.chaoxing.mobile.fanya.p229ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CurriculumTipsFooter extends RelativeLayout {

    /* renamed from: a */
    public View f43909a;

    /* renamed from: b */
    public TextView f43910b;

    /* renamed from: c */
    public InterfaceC12817b f43911c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CurriculumTipsFooter$a */
    public class C12816a extends ClickableSpan {
        public C12816a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (CurriculumTipsFooter.this.f43911c != null) {
                CurriculumTipsFooter.this.f43911c.mo49580a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CurriculumTipsFooter$b */
    public interface InterfaceC12817b {
        /* renamed from: a */
        void mo49580a();
    }

    public CurriculumTipsFooter(Context context) {
        this(context, null);
    }

    public CurriculumTipsFooter(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m49577b() {
        if (this.f43909a.getVisibility() != 8) {
            this.f43909a.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m49578c() {
        if (this.f43909a.getVisibility() != 0) {
            this.f43909a.setVisibility(0);
        }
    }

    /* renamed from: d */
    public final void m49579d() throws Resources.NotFoundException {
        this.f43910b.setVisibility(0);
        String string = getResources().getString(C8207R.string.curriculum_tips);
        String string2 = getResources().getString(C8207R.string.curriculum_tips1);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new C12816a(), string.length(), string.length() + string2.length(), 18);
        this.f43910b.setMovementMethod(LinkMovementMethod.getInstance());
        this.f43910b.setHighlightColor(getResources().getColor(R.color.transparent));
        this.f43910b.setText(spannableString);
    }

    public void setClickListener(InterfaceC12817b clickListener) {
        this.f43911c = clickListener;
    }

    public CurriculumTipsFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.curriculum_tips_footer, this);
        this.f43909a = findViewById(C8207R.id.content_view);
        this.f43910b = (TextView) findViewById(C8207R.id.tv_curriculum_tips);
        m49579d();
    }
}
