package com.chaoxing.aivoiceui.p176ui.chat;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DiffUtil;
import com.chaoxing.aicommon.AiEmptyObserver;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aicore.persistent.message.C5279k;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.AiChatViewModel;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import java.util.ArrayList;
import java.util.List;
import p257k5.C6099a;
import p343s5.C7202o;
import p343s5.C7203p;
import p343s5.C7210w;
import p363u5.AbstractC7372a;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.AbstractC7392u;
import p363u5.C7376e;
import p363u5.C7379h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatViewModel extends AndroidViewModel {

    /* renamed from: h */
    public static final int f16068h = 20;

    /* renamed from: a */
    public final MediatorLiveData<C6099a> f16069a;

    /* renamed from: b */
    public final MediatorLiveData<C5479b> f16070b;

    /* renamed from: c */
    public final MediatorLiveData<List<AiAnalysisFile>> f16071c;

    /* renamed from: d */
    public final MediatorLiveData<AiChannelVisible> f16072d;

    /* renamed from: e */
    public final MediatorLiveData<AiGuideCategory> f16073e;

    /* renamed from: f */
    public final List<AbstractC7384m> f16074f;

    /* renamed from: g */
    public final List<AbstractC7384m> f16075g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiChatViewModel$a */
    public class C5478a extends DiffUtil.Callback {

        /* renamed from: a */
        public final /* synthetic */ List f16076a;

        /* renamed from: b */
        public final /* synthetic */ List f16077b;

        public C5478a(List list, List list2) {
            this.f16076a = list;
            this.f16077b = list2;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int i9, int i10) {
            return TextUtils.equals(((AbstractC7384m) this.f16076a.get(i9)).m24708n(), ((AbstractC7384m) this.f16077b.get(i10)).m24706m());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i9, int i10) {
            return TextUtils.equals(((AbstractC7384m) this.f16076a.get(i9)).m24700j(), ((AbstractC7384m) this.f16077b.get(i10)).m24700j());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.f16077b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return this.f16076a.size();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiChatViewModel$b */
    public static class C5479b {

        /* renamed from: a */
        public List<AbstractC7384m> f16079a;

        /* renamed from: b */
        public boolean f16080b = true;

        /* renamed from: c */
        public boolean f16081c;
    }

    /* renamed from: c */
    public void m17459c(AiTipMessage aiTipMessage) {
        int i9 = 0;
        while (true) {
            if (i9 >= this.f16074f.size()) {
                i9 = -1;
                break;
            } else if (this.f16074f.get(i9).m24692f() < aiTipMessage.m24692f()) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 != -1) {
            this.f16074f.add(i9, aiTipMessage);
            m17480x(true);
        }
    }

    /* renamed from: u */
    public int m17477u(String str) {
        for (int i9 = 0; i9 < this.f16074f.size(); i9++) {
            if (TextUtils.equals(str, this.f16074f.get(i9).m24700j())) {
                return i9;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m17448a(AiChatViewModel aiChatViewModel, LiveData liveData, boolean z9, C6099a c6099a) {
        aiChatViewModel.f16069a.removeSource(liveData);
        c6099a.m20455e(z9);
        if (c6099a.m20451a() == null) {
            c6099a.m20456f(new ArrayList());
        }
        if (!z9) {
            aiChatViewModel.f16074f.clear();
            AiPrologue.m18143j(c6099a.m20451a());
        }
        aiChatViewModel.f16074f.addAll(c6099a.m20451a());
        aiChatViewModel.f16069a.postValue(c6099a);
    }

    /* renamed from: A */
    public final void m17449A(AbstractC7384m abstractC7384m) {
        if (this.f16074f.isEmpty()) {
            return;
        }
        AbstractC7384m abstractC7384m2 = this.f16074f.get(0);
        if (!(abstractC7384m2 instanceof C7379h) || abstractC7384m2.m24692f() >= abstractC7384m.m24692f()) {
            return;
        }
        ((C7379h) abstractC7384m2).m24640L0(false);
        abstractC7384m2.m24685b0();
    }

    /* renamed from: B */
    public void m17450B(AiGuideCategory aiGuideCategory) {
        this.f16073e.postValue(aiGuideCategory);
    }

    /* renamed from: D */
    public void m17452D() {
        if (this.f16075g.isEmpty()) {
            return;
        }
        C5467c.m17329a().mo1984m();
        for (AbstractC7384m abstractC7384m : this.f16075g) {
            abstractC7384m.m24689d0(MessageReadState.unread);
            abstractC7384m.m24685b0();
        }
        this.f16075g.clear();
        m17480x(false);
    }

    /* renamed from: E */
    public void m17453E(AbstractC7384m abstractC7384m, MessageSetting messageSetting) {
        if (messageSetting == null) {
            messageSetting = new MessageSetting();
        }
        if (abstractC7384m.m24694g() == 1) {
            if (this.f16074f.remove(abstractC7384m)) {
                m17480x(messageSetting.m16091e());
                return;
            }
            return;
        }
        int iIndexOf = this.f16074f.indexOf(abstractC7384m);
        if (iIndexOf < 0) {
            return;
        }
        if (messageSetting.m16088b() == MessageSetting.Part.extra) {
            AbstractC7384m abstractC7384m2 = this.f16074f.get(iIndexOf);
            abstractC7384m2.m24679X(abstractC7384m.m24698i());
            abstractC7384m2.m24685b0();
        } else {
            this.f16074f.remove(iIndexOf);
            this.f16074f.add(iIndexOf, abstractC7384m);
            abstractC7384m.m24685b0();
        }
        m17480x(messageSetting.m16091e());
    }

    /* renamed from: F */
    public boolean m17454F(AiAssistMessage aiAssistMessage) {
        int iIndexOf = this.f16074f.indexOf(aiAssistMessage);
        if (iIndexOf == -1) {
            return false;
        }
        AbstractC7384m abstractC7384m = this.f16074f.get(iIndexOf);
        MessageExtra messageExtra = abstractC7384m.m24698i() == null ? new MessageExtra() : abstractC7384m.m24698i();
        abstractC7384m.m24679X(messageExtra);
        List<MessageImageInfo> arrayList = messageExtra.getImageInfos() == null ? new ArrayList<>() : messageExtra.getImageInfos();
        messageExtra.setImageInfos(arrayList);
        if (!arrayList.contains(aiAssistMessage.m16160F0())) {
            arrayList.add(aiAssistMessage.m16160F0());
            C7202o.m24115N(getApplication(), abstractC7384m).observeForever(new AiEmptyObserver());
        }
        return iIndexOf == 0;
    }

    /* renamed from: G */
    public void m17455G(AiAssistMessage aiAssistMessage) {
        int iIndexOf = this.f16074f.indexOf(aiAssistMessage);
        if (iIndexOf == -1) {
            return;
        }
        AbstractC7384m abstractC7384m = this.f16074f.get(iIndexOf);
        if (abstractC7384m instanceof AiAnswerWaitMessage) {
            AiAnswerWaitMessage aiAnswerWaitMessage = (AiAnswerWaitMessage) abstractC7384m;
            aiAnswerWaitMessage.m16149y0(aiAssistMessage.m16163I0());
            aiAnswerWaitMessage.m16150z0(aiAssistMessage.m16164J0());
            aiAnswerWaitMessage.m24685b0();
            m17480x(false);
        }
    }

    /* renamed from: H */
    public void m17456H(AiAssistMessage aiAssistMessage) {
        int iIndexOf = this.f16074f.indexOf(aiAssistMessage);
        if (iIndexOf == -1) {
            return;
        }
        AbstractC7384m abstractC7384m = this.f16074f.get(iIndexOf);
        List<AiRelationQuestion> listM16161G0 = aiAssistMessage.m16161G0();
        C5279k.m16117f(abstractC7384m, listM16161G0);
        abstractC7384m.m24691e0(aiAssistMessage.m24664F());
        if (abstractC7384m.m24717s() == null || abstractC7384m.m24717s().m16224f()) {
            if (!aiAssistMessage.m24664F() && listM16161G0 != null && !listM16161G0.isEmpty()) {
                MessageCenter.m16064q().m16069E(abstractC7384m, new MessageSetting(true));
            } else {
                abstractC7384m.m24685b0();
                m17480x(false);
            }
        }
    }

    /* renamed from: e */
    public void m17461e(boolean z9) {
        this.f16074f.clear();
    }

    /* renamed from: f */
    public void m17462f() {
        for (AbstractC7384m abstractC7384m : this.f16074f) {
            if (abstractC7384m instanceof AbstractC7392u) {
                AbstractC7392u abstractC7392u = (AbstractC7392u) abstractC7384m;
                if (abstractC7392u.m24754A0().getFollowupList() != null && !abstractC7392u.m24754A0().getFollowupList().isEmpty()) {
                    abstractC7392u.m24699i0(false);
                    abstractC7392u.m24685b0();
                }
            }
        }
    }

    /* renamed from: g */
    public void m17463g(AbstractC7384m abstractC7384m) {
        if (this.f16074f.remove(abstractC7384m)) {
            m17480x(true);
        }
    }

    /* renamed from: h */
    public DiffUtil.DiffResult m17464h(List<AbstractC7384m> list, List<AbstractC7384m> list2) {
        return DiffUtil.calculateDiff(new C5478a(list2, list));
    }

    /* renamed from: i */
    public C7376e m17465i() {
        for (AbstractC7384m abstractC7384m : this.f16074f) {
            if (abstractC7384m instanceof C7376e) {
                return (C7376e) abstractC7384m;
            }
        }
        return null;
    }

    /* renamed from: j */
    public AiAnswerWaitMessage m17466j() {
        for (AbstractC7384m abstractC7384m : this.f16074f) {
            if (abstractC7384m instanceof AiAnswerWaitMessage) {
                return (AiAnswerWaitMessage) abstractC7384m;
            }
        }
        return null;
    }

    /* renamed from: k */
    public AbstractC7384m m17467k(String str) {
        for (AbstractC7384m abstractC7384m : this.f16074f) {
            if (TextUtils.equals(abstractC7384m.m24700j(), str)) {
                return abstractC7384m;
            }
        }
        return null;
    }

    /* renamed from: l */
    public AbstractC7384m m17468l() {
        for (AbstractC7384m abstractC7384m : this.f16074f) {
            if (abstractC7384m.m24666I()) {
                return abstractC7384m;
            }
        }
        return null;
    }

    /* renamed from: m */
    public MediatorLiveData<AiGuideCategory> m17469m() {
        return this.f16073e;
    }

    /* renamed from: n */
    public MediatorLiveData<AiChannelVisible> m17470n() {
        return this.f16072d;
    }

    /* renamed from: o */
    public MediatorLiveData<List<AiAnalysisFile>> m17471o() {
        return this.f16071c;
    }

    /* renamed from: p */
    public long m17472p() {
        if (this.f16074f.isEmpty()) {
            return 0L;
        }
        return this.f16074f.get(r0.size() - 1).m24692f();
    }

    /* renamed from: q */
    public MediatorLiveData<C5479b> m17473q() {
        return this.f16070b;
    }

    /* renamed from: r */
    public LiveData<C6099a> m17474r() {
        return this.f16069a;
    }

    /* renamed from: s */
    public List<AbstractC7384m> m17475s() {
        return this.f16074f;
    }

    /* renamed from: t */
    public void m17476t(C7203p c7203p, final boolean z9) {
        final LiveData<C6099a> liveDataM24164f = c7203p.f22626i ? C7210w.m24164f(getApplication(), c7203p) : C7202o.m24142y(getApplication(), c7203p);
        this.f16069a.addSource(liveDataM24164f, new Observer() { // from class: l7.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiChatViewModel.m17448a(this.f19071a, liveDataM24164f, z9, (C6099a) obj);
            }
        });
    }

    /* renamed from: v */
    public boolean m17478v() {
        return !this.f16074f.isEmpty() && (this.f16074f.get(0) instanceof AiAnswerWaitMessage);
    }

    /* renamed from: w */
    public boolean m17479w(@NonNull AbstractC7384m abstractC7384m) {
        if ((abstractC7384m instanceof AbstractC7375d) || (abstractC7384m instanceof AiAnswerWaitMessage)) {
            return false;
        }
        if (abstractC7384m.m24719t() == MessageStreamState.interrupt || abstractC7384m.m24717s() == null) {
            return true;
        }
        return abstractC7384m.m24717s().m16224f();
    }

    /* renamed from: x */
    public final void m17480x(boolean z9) {
        C5479b c5479b = new C5479b();
        c5479b.f16079a = new ArrayList(this.f16074f);
        c5479b.f16081c = z9;
        this.f16070b.postValue(c5479b);
    }

    /* renamed from: y */
    public final void m17481y(AbstractC7384m abstractC7384m) {
        if (abstractC7384m instanceof C7376e) {
            ((C7376e) abstractC7384m).m24619E0(!"WAKE".equals(r3.m24618D0().getAskType()));
            C7376e c7376eM17465i = m17465i();
            if (c7376eM17465i != null) {
                c7376eM17465i.m24619E0(false);
                c7376eM17465i.m24685b0();
            }
        }
    }

    public AiChatViewModel(@NonNull Application application) {
        super(application);
        this.f16069a = new MediatorLiveData<>();
        this.f16070b = new MediatorLiveData<>();
        this.f16071c = new MediatorLiveData<>();
        this.f16072d = new MediatorLiveData<>();
        this.f16073e = new MediatorLiveData<>();
        this.f16074f = new ArrayList();
        this.f16075g = new ArrayList(1);
    }

    /* renamed from: C */
    public void m17451C(AbstractC7384m abstractC7384m, boolean z9) {
        if (abstractC7384m.mo16144E() && (abstractC7384m instanceof AbstractC7372a) && !this.f16075g.contains(abstractC7384m)) {
            this.f16075g.add(abstractC7384m);
            if (z9 && abstractC7384m.m24717s() != null) {
                if (!abstractC7384m.m24668K()) {
                    abstractC7384m.m24689d0(MessageReadState.reading);
                }
                abstractC7384m.m24717s().m16232n();
            } else {
                abstractC7384m.m24689d0(MessageReadState.reading);
                abstractC7384m.m24685b0();
                m17480x(false);
                C5467c.m17329a().mo1980i(abstractC7384m);
            }
        }
    }

    /* renamed from: I */
    public void m17457I(String str, TencentFlowingTTS.State state) {
        AbstractC7384m abstractC7384mM17467k = m17467k(str);
        if (abstractC7384mM17467k != null && this.f16075g.contains(abstractC7384mM17467k) && state != TencentFlowingTTS.State.start) {
            this.f16075g.remove(abstractC7384mM17467k);
            if (abstractC7384mM17467k.m24712p() == MessageReadState.reading) {
                abstractC7384mM17467k.m24689d0(MessageReadState.unread);
                abstractC7384mM17467k.m24685b0();
                m17480x(false);
            }
        }
    }

    /* renamed from: b */
    public void m17458b(AbstractC7384m abstractC7384m) {
        boolean z9;
        m17449A(abstractC7384m);
        m17481y(abstractC7384m);
        int iIndexOf = this.f16074f.indexOf(abstractC7384m);
        boolean z10 = false;
        if (iIndexOf == -1) {
            this.f16074f.add(0, abstractC7384m);
        } else {
            this.f16074f.remove(iIndexOf);
            if (abstractC7384m instanceof C7379h) {
                iIndexOf = 0;
            }
            this.f16074f.add(iIndexOf, abstractC7384m);
            abstractC7384m.m24685b0();
        }
        if (iIndexOf != -1 && iIndexOf != 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            m17482z(abstractC7384m);
        }
        if ((abstractC7384m instanceof AbstractC7375d) || (abstractC7384m instanceof AiAnswerWaitMessage)) {
            z10 = true;
        }
        m17480x(z10);
        if (z9 && !this.f16075g.isEmpty() && !this.f16075g.contains(abstractC7384m)) {
            m17452D();
        }
    }

    /* renamed from: d */
    public boolean m17460d() {
        AiAnswerWaitMessage aiAnswerWaitMessageM17466j = m17466j();
        if (aiAnswerWaitMessageM17466j == null) {
            return false;
        }
        AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.force_stop);
        aiErrorMessageM16123c.m24680Y(aiAnswerWaitMessageM17466j.m24700j());
        aiErrorMessageM16123c.m24693f0(aiAnswerWaitMessageM17466j.m24715r());
        aiErrorMessageM16123c.m24716r0(aiAnswerWaitMessageM17466j.m24661A());
        aiErrorMessageM16123c.m24718s0(aiAnswerWaitMessageM17466j.m24662B());
        aiErrorMessageM16123c.m24687c0(aiAnswerWaitMessageM17466j.m24710o());
        MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: z */
    public final void m17482z(AbstractC7384m abstractC7384m) {
        AbstractC7384m abstractC7384mM17468l = m17468l();
        if (abstractC7384mM17468l != null) {
            abstractC7384mM17468l.m24697h0(false);
            abstractC7384mM17468l.m24685b0();
        }
        abstractC7384m.m24697h0(true);
    }
}
