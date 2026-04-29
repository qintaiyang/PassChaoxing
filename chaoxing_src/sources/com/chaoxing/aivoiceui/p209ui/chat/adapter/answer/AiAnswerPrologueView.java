package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.InterfaceC37621c;
import p1147z6.C41879b;
import p599g7.C33265d;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerPrologueView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17958a;

    /* renamed from: b */
    public TextView f17959b;

    /* renamed from: c */
    public SwipeRecyclerView f17960c;

    /* renamed from: d */
    public ItemCommonAdapter f17961d;

    /* renamed from: e */
    public final ItemCommonDecoration f17962e;

    /* renamed from: f */
    public C40449h f17963f;

    /* renamed from: g */
    public InterfaceC37685f f17964g;

    public AiAnswerPrologueView(Context context) {
        this(context, null);
    }

    public AiAnswerPrologueView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: h */
    private void m21002h() {
        this.f17960c.setVisibility(8);
    }

    private void setPrologue(C40449h c40449h) {
        this.f17958a.setTypeface(Typeface.defaultFromStyle(0));
        C33265d.m135034f().mo137480k(this.f17958a, c40449h.m164419w0() == null ? "" : c40449h.m164419w0());
    }

    private void setPrologue3(C40449h c40449h) {
        this.f17958a.setText(c40449h.m164419w0());
        if (c40449h.m164408B0() != null) {
            this.f17962e.m21049a(true);
            this.f17961d.m21046n(new ArrayList(c40449h.m164408B0()));
            this.f17960c.setBackground(m21003d(-525571, 6.0f));
            int iM18810a = (int) C5659d.m18810a(getContext(), 5.0f);
            this.f17960c.setPadding(0, iM18810a, 0, iM18810a);
            this.f17960c.setVisibility(0);
        }
    }

    private void setPrologue4(C40449h c40449h) {
        this.f17958a.setText(c40449h.m164419w0());
        if (c40449h.m164422z0() != null) {
            this.f17962e.m21049a(true);
            ArrayList arrayList = new ArrayList();
            if (c40449h.m164422z0().size() > 4) {
                arrayList.addAll(c40449h.m164422z0().subList(0, 4));
                this.f17959b.setVisibility(0);
            } else {
                arrayList.addAll(c40449h.m164422z0());
                this.f17959b.setVisibility(8);
            }
            this.f17961d.m21046n(new ArrayList(arrayList));
            this.f17960c.setBackground(m21003d(-525571, 6.0f));
            int iM18810a = (int) C5659d.m18810a(getContext(), 5.0f);
            this.f17960c.setPadding(0, iM18810a, 0, iM18810a);
            this.f17960c.setVisibility(0);
        }
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        Object item = this.f17961d.getItem(i11);
        if (item instanceof AiGuideQuestion) {
            m21004i((AiGuideQuestion) item);
        } else if (item instanceof StudentAffairsRobot) {
            m21006k((StudentAffairsRobot) item);
        } else if (item instanceof FindAgent) {
            m21005j((FindAgent) item);
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        this.f17963f = (C40449h) abstractC40454m;
        this.f17964g = interfaceC37685f;
        m21002h();
        if (this.f17963f.m164421y0() == 0) {
            setPrologue(this.f17963f);
            return;
        }
        if (this.f17963f.m164421y0() == 1) {
            setPrologue2(this.f17963f);
        } else if (this.f17963f.m164421y0() == 2) {
            setPrologue3(this.f17963f);
        } else if (this.f17963f.m164421y0() == 3) {
            setPrologue4(this.f17963f);
        }
    }

    /* renamed from: d */
    public Drawable m21003d(@ColorInt int i11, float f11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C5659d.m18810a(getContext(), f11));
        gradientDrawable.setColor(i11);
        return gradientDrawable;
    }

    /* renamed from: i */
    public final void m21004i(AiGuideQuestion aiGuideQuestion) {
        InterfaceC37685f interfaceC37685f = this.f17964g;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20766t2(this.f17963f, aiGuideQuestion.getTitle());
        }
    }

    public AiAnswerPrologueView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        ItemCommonDecoration.C6029a c6029a = new ItemCommonDecoration.C6029a();
        c6029a.f18024a = C5659d.m18810a(getContext(), 1.0f);
        c6029a.f18025b = C5659d.m18810a(getContext(), 10.0f);
        c6029a.f18026c = -788741;
        this.f17962e = new ItemCommonDecoration(getContext(), 8, c6029a);
        m21000e();
    }

    /* renamed from: e */
    private void m21000e() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_prologue, this);
        this.f17958a = (TextView) viewInflate.findViewById(C5947R.id.tv_content);
        this.f17960c = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_suggest_question);
        TextView textView = (TextView) viewInflate.findViewById(C5947R.id.tv_more);
        this.f17959b = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f18051a.m21001g(view);
            }
        });
        this.f17960c.setOnItemClickListener(this);
        this.f17960c.addItemDecoration(this.f17962e);
        this.f17960c.setLayoutManager(new LinearLayoutManager(getContext()));
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17961d = itemCommonAdapter;
        this.f17960c.setAdapter(itemCommonAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m21001g(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17959b && this.f17963f.m164421y0() == 3) {
            C41879b.m169325b().mo91650v(getContext());
        }
        NBSActionInstrumentation.onClickEventExit();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setPrologue2(C40449h c40449h) {
        if (TextUtils.isEmpty(c40449h.m164419w0())) {
            this.f17958a.setTypeface(Typeface.defaultFromStyle(1));
            this.f17958a.setText(C5947R.string.cxai_say_to_me);
        } else {
            this.f17958a.setTypeface(Typeface.defaultFromStyle(0));
            C33265d.m135034f().mo137480k(this.f17958a, c40449h.m164419w0());
        }
        if (c40449h.m164407A0() != null) {
            this.f17962e.m21049a(false);
            this.f17961d.m21046n(new ArrayList(c40449h.m164407A0()));
            this.f17960c.setBackground(null);
            this.f17960c.setPadding(0, 0, 0, 0);
            this.f17960c.setVisibility(0);
        }
    }

    /* renamed from: j */
    public final void m21005j(FindAgent findAgent) {
        C41879b.m169325b().mo91651w(getContext(), findAgent.getName(), findAgent.getVisitUrl());
    }

    /* renamed from: k */
    public final void m21006k(StudentAffairsRobot studentAffairsRobot) {
        C41879b.m169325b().mo91647s(getContext(), studentAffairsRobot);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
