package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.c;
import p219g7.C5915d;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;
import p363u5.C7379h;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerPrologueView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16231a;

    /* renamed from: b */
    public TextView f16232b;

    /* renamed from: c */
    public SwipeRecyclerView f16233c;

    /* renamed from: d */
    public ItemCommonAdapter f16234d;

    /* renamed from: e */
    public final ItemCommonDecoration f16235e;

    /* renamed from: f */
    public C7379h f16236f;

    /* renamed from: g */
    public InterfaceC6246f f16237g;

    public AiAnswerPrologueView(Context context) {
        this(context, null);
    }

    public AiAnswerPrologueView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: h */
    private void m17748h() {
        this.f16233c.setVisibility(8);
    }

    private void setPrologue(C7379h c7379h) {
        this.f16231a.setTypeface(Typeface.defaultFromStyle(0));
        C5915d.m19955f().k(this.f16231a, c7379h.m24641w0() == null ? "" : c7379h.m24641w0());
    }

    private void setPrologue3(C7379h c7379h) {
        this.f16231a.setText(c7379h.m24641w0());
        if (c7379h.m24630B0() != null) {
            this.f16235e.m17798a(true);
            this.f16234d.m17795n(new ArrayList(c7379h.m24630B0()));
            this.f16233c.setBackground(m17750d(-525571, 6.0f));
            int iM15540a = (int) C5133d.m15540a(getContext(), 5.0f);
            this.f16233c.setPadding(0, iM15540a, 0, iM15540a);
            this.f16233c.setVisibility(0);
        }
    }

    private void setPrologue4(C7379h c7379h) {
        this.f16231a.setText(c7379h.m24641w0());
        if (c7379h.m24644z0() != null) {
            this.f16235e.m17798a(true);
            ArrayList arrayList = new ArrayList();
            if (c7379h.m24644z0().size() > 4) {
                arrayList.addAll(c7379h.m24644z0().subList(0, 4));
                this.f16232b.setVisibility(0);
            } else {
                arrayList.addAll(c7379h.m24644z0());
                this.f16232b.setVisibility(8);
            }
            this.f16234d.m17795n(new ArrayList(arrayList));
            this.f16233c.setBackground(m17750d(-525571, 6.0f));
            int iM15540a = (int) C5133d.m15540a(getContext(), 5.0f);
            this.f16233c.setPadding(0, iM15540a, 0, iM15540a);
            this.f16233c.setVisibility(0);
        }
    }

    /* renamed from: a */
    public void m17749a(View view, int i9) {
        Object item = this.f16234d.getItem(i9);
        if (item instanceof AiGuideQuestion) {
            m17751i((AiGuideQuestion) item);
        } else if (item instanceof StudentAffairsRobot) {
            m17753k((StudentAffairsRobot) item);
        } else if (item instanceof FindAgent) {
            m17752j((FindAgent) item);
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        this.f16236f = (C7379h) abstractC7384m;
        this.f16237g = interfaceC6246f;
        m17748h();
        if (this.f16236f.m24643y0() == 0) {
            setPrologue(this.f16236f);
            return;
        }
        if (this.f16236f.m24643y0() == 1) {
            setPrologue2(this.f16236f);
        } else if (this.f16236f.m24643y0() == 2) {
            setPrologue3(this.f16236f);
        } else if (this.f16236f.m24643y0() == 3) {
            setPrologue4(this.f16236f);
        }
    }

    /* renamed from: d */
    public Drawable m17750d(@ColorInt int i9, float f10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C5133d.m15540a(getContext(), f10));
        gradientDrawable.setColor(i9);
        return gradientDrawable;
    }

    /* renamed from: i */
    public final void m17751i(AiGuideQuestion aiGuideQuestion) {
        InterfaceC6246f interfaceC6246f = this.f16237g;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17507t2(this.f16236f, aiGuideQuestion.getTitle());
        }
    }

    public AiAnswerPrologueView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        ItemCommonDecoration.C5503a c5503a = new ItemCommonDecoration.C5503a();
        c5503a.f16297a = C5133d.m15540a(getContext(), 1.0f);
        c5503a.f16298b = C5133d.m15540a(getContext(), 10.0f);
        c5503a.f16299c = -788741;
        this.f16235e = new ItemCommonDecoration(getContext(), 8, c5503a);
        m17746e();
    }

    /* renamed from: e */
    private void m17746e() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_prologue, this);
        this.f16231a = (TextView) viewInflate.findViewById(C5421R.id.tv_content);
        this.f16233c = viewInflate.findViewById(C5421R.id.rv_suggest_question);
        TextView textView = (TextView) viewInflate.findViewById(C5421R.id.tv_more);
        this.f16232b = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f16324a.m17747g(view);
            }
        });
        this.f16233c.setOnItemClickListener(this);
        this.f16233c.addItemDecoration(this.f16235e);
        this.f16233c.setLayoutManager(new LinearLayoutManager(getContext()));
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16234d = itemCommonAdapter;
        this.f16233c.setAdapter(itemCommonAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m17747g(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16232b && this.f16236f.m24643y0() == 3) {
            C7910b.m26178b().mo26172v(getContext());
        }
        NBSActionInstrumentation.onClickEventExit();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setPrologue2(C7379h c7379h) {
        if (TextUtils.isEmpty(c7379h.m24641w0())) {
            this.f16231a.setTypeface(Typeface.defaultFromStyle(1));
            this.f16231a.setText(C5421R.string.cxai_say_to_me);
        } else {
            this.f16231a.setTypeface(Typeface.defaultFromStyle(0));
            C5915d.m19955f().k(this.f16231a, c7379h.m24641w0());
        }
        if (c7379h.m24629A0() != null) {
            this.f16235e.m17798a(false);
            this.f16234d.m17795n(new ArrayList(c7379h.m24629A0()));
            this.f16233c.setBackground(null);
            this.f16233c.setPadding(0, 0, 0, 0);
            this.f16233c.setVisibility(0);
        }
    }

    /* renamed from: j */
    public final void m17752j(FindAgent findAgent) {
        C7910b.m26178b().mo26173w(getContext(), findAgent.getName(), findAgent.getVisitUrl());
    }

    /* renamed from: k */
    public final void m17753k(StudentAffairsRobot studentAffairsRobot) {
        C7910b.m26178b().mo26169s(getContext(), studentAffairsRobot);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
