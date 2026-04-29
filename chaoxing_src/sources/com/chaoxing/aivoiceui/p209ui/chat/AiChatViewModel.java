package com.chaoxing.aivoiceui.p209ui.chat;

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
import com.chaoxing.aicore.persistent.message.C5805k;
import com.chaoxing.aicore.persistent.message.C5807m;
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
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.AiChatViewModel;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import java.util.ArrayList;
import java.util.List;
import p707k5.C35263a;
import p942s5.C40005o;
import p942s5.C40006p;
import p942s5.C40013w;
import p978u5.AbstractC40442a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.AbstractC40462u;
import p978u5.C40446e;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatViewModel extends AndroidViewModel {

    /* renamed from: h */
    public static final int f17795h = 20;

    /* renamed from: a */
    public final MediatorLiveData<C35263a> f17796a;

    /* renamed from: b */
    public final MediatorLiveData<C6005b> f17797b;

    /* renamed from: c */
    public final MediatorLiveData<List<AiAnalysisFile>> f17798c;

    /* renamed from: d */
    public final MediatorLiveData<AiChannelVisible> f17799d;

    /* renamed from: e */
    public final MediatorLiveData<AiGuideCategory> f17800e;

    /* renamed from: f */
    public final List<AbstractC40454m> f17801f;

    /* renamed from: g */
    public final List<AbstractC40454m> f17802g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiChatViewModel$a */
    public class C6004a extends DiffUtil.Callback {

        /* renamed from: a */
        public final /* synthetic */ List f17803a;

        /* renamed from: b */
        public final /* synthetic */ List f17804b;

        public C6004a(List list, List list2) {
            this.f17803a = list;
            this.f17804b = list2;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int i11, int i12) {
            return TextUtils.equals(((AbstractC40454m) this.f17803a.get(i11)).m164486n(), ((AbstractC40454m) this.f17804b.get(i12)).m164484m());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i11, int i12) {
            return TextUtils.equals(((AbstractC40454m) this.f17803a.get(i11)).m164478j(), ((AbstractC40454m) this.f17804b.get(i12)).m164478j());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.f17804b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return this.f17803a.size();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiChatViewModel$b */
    public static class C6005b {

        /* renamed from: a */
        public List<AbstractC40454m> f17806a;

        /* renamed from: b */
        public boolean f17807b = true;

        /* renamed from: c */
        public boolean f17808c;
    }

    /* renamed from: c */
    public void m20718c(AiTipMessage aiTipMessage) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f17801f.size()) {
                i11 = -1;
                break;
            } else if (this.f17801f.get(i11).m164470f() < aiTipMessage.m164470f()) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1) {
            this.f17801f.add(i11, aiTipMessage);
            m20739x(true);
        }
    }

    /* renamed from: u */
    public int m20736u(String str) {
        for (int i11 = 0; i11 < this.f17801f.size(); i11++) {
            if (TextUtils.equals(str, this.f17801f.get(i11).m164478j())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m20707a(AiChatViewModel aiChatViewModel, LiveData liveData, boolean z11, C35263a c35263a) {
        aiChatViewModel.f17796a.removeSource(liveData);
        c35263a.m140342e(z11);
        if (c35263a.m140338a() == null) {
            c35263a.m140343f(new ArrayList());
        }
        if (!z11) {
            aiChatViewModel.f17801f.clear();
            AiPrologue.m21393j(c35263a.m140338a());
        }
        aiChatViewModel.f17801f.addAll(c35263a.m140338a());
        aiChatViewModel.f17796a.postValue(c35263a);
    }

    /* renamed from: A */
    public final void m20708A(AbstractC40454m abstractC40454m) {
        if (this.f17801f.isEmpty()) {
            return;
        }
        AbstractC40454m abstractC40454m2 = this.f17801f.get(0);
        if (!(abstractC40454m2 instanceof C40449h) || abstractC40454m2.m164470f() >= abstractC40454m.m164470f()) {
            return;
        }
        ((C40449h) abstractC40454m2).m164418L0(false);
        abstractC40454m2.m164463b0();
    }

    /* renamed from: B */
    public void m20709B(AiGuideCategory aiGuideCategory) {
        this.f17800e.postValue(aiGuideCategory);
    }

    /* renamed from: D */
    public void m20711D() {
        if (this.f17802g.isEmpty()) {
            return;
        }
        C5993c.m20588a().mo4021m();
        for (AbstractC40454m abstractC40454m : this.f17802g) {
            abstractC40454m.m164467d0(MessageReadState.unread);
            abstractC40454m.m164463b0();
        }
        this.f17802g.clear();
        m20739x(false);
    }

    /* renamed from: E */
    public void m20712E(AbstractC40454m abstractC40454m, MessageSetting messageSetting) {
        if (messageSetting == null) {
            messageSetting = new MessageSetting();
        }
        if (abstractC40454m.m164472g() == 1) {
            if (this.f17801f.remove(abstractC40454m)) {
                m20739x(messageSetting.m19351e());
                return;
            }
            return;
        }
        int iIndexOf = this.f17801f.indexOf(abstractC40454m);
        if (iIndexOf < 0) {
            return;
        }
        if (messageSetting.m19348b() == MessageSetting.Part.extra) {
            AbstractC40454m abstractC40454m2 = this.f17801f.get(iIndexOf);
            abstractC40454m2.m164457X(abstractC40454m.m164476i());
            abstractC40454m2.m164463b0();
        } else {
            this.f17801f.remove(iIndexOf);
            this.f17801f.add(iIndexOf, abstractC40454m);
            abstractC40454m.m164463b0();
        }
        m20739x(messageSetting.m19351e());
    }

    /* renamed from: F */
    public boolean m20713F(AiAssistMessage aiAssistMessage) {
        int iIndexOf = this.f17801f.indexOf(aiAssistMessage);
        if (iIndexOf == -1) {
            return false;
        }
        AbstractC40454m abstractC40454m = this.f17801f.get(iIndexOf);
        MessageExtra messageExtra = abstractC40454m.m164476i() == null ? new MessageExtra() : abstractC40454m.m164476i();
        abstractC40454m.m164457X(messageExtra);
        List<MessageImageInfo> arrayList = messageExtra.getImageInfos() == null ? new ArrayList<>() : messageExtra.getImageInfos();
        messageExtra.setImageInfos(arrayList);
        if (!arrayList.contains(aiAssistMessage.m19420F0())) {
            arrayList.add(aiAssistMessage.m19420F0());
            C40005o.m162630N(getApplication(), abstractC40454m).observeForever(new AiEmptyObserver());
        }
        return iIndexOf == 0;
    }

    /* renamed from: G */
    public void m20714G(AiAssistMessage aiAssistMessage) {
        int iIndexOf = this.f17801f.indexOf(aiAssistMessage);
        if (iIndexOf == -1) {
            return;
        }
        AbstractC40454m abstractC40454m = this.f17801f.get(iIndexOf);
        if (abstractC40454m instanceof AiAnswerWaitMessage) {
            AiAnswerWaitMessage aiAnswerWaitMessage = (AiAnswerWaitMessage) abstractC40454m;
            aiAnswerWaitMessage.m19409y0(aiAssistMessage.m19423I0());
            aiAnswerWaitMessage.m19410z0(aiAssistMessage.m19424J0());
            aiAnswerWaitMessage.m164463b0();
            m20739x(false);
        }
    }

    /* renamed from: H */
    public void m20715H(AiAssistMessage aiAssistMessage) {
        int iIndexOf = this.f17801f.indexOf(aiAssistMessage);
        if (iIndexOf == -1) {
            return;
        }
        AbstractC40454m abstractC40454m = this.f17801f.get(iIndexOf);
        List<AiRelationQuestion> listM19421G0 = aiAssistMessage.m19421G0();
        C5805k.m19377f(abstractC40454m, listM19421G0);
        abstractC40454m.m164469e0(aiAssistMessage.m164442F());
        if (abstractC40454m.m164495s() == null || abstractC40454m.m164495s().m19484f()) {
            if (!aiAssistMessage.m164442F() && listM19421G0 != null && !listM19421G0.isEmpty()) {
                MessageCenter.m19324q().m19329E(abstractC40454m, new MessageSetting(true));
            } else {
                abstractC40454m.m164463b0();
                m20739x(false);
            }
        }
    }

    /* renamed from: e */
    public void m20720e(boolean z11) {
        this.f17801f.clear();
    }

    /* renamed from: f */
    public void m20721f() {
        for (AbstractC40454m abstractC40454m : this.f17801f) {
            if (abstractC40454m instanceof AbstractC40462u) {
                AbstractC40462u abstractC40462u = (AbstractC40462u) abstractC40454m;
                if (abstractC40462u.m164532A0().getFollowupList() != null && !abstractC40462u.m164532A0().getFollowupList().isEmpty()) {
                    abstractC40462u.m164477i0(false);
                    abstractC40462u.m164463b0();
                }
            }
        }
    }

    /* renamed from: g */
    public void m20722g(AbstractC40454m abstractC40454m) {
        if (this.f17801f.remove(abstractC40454m)) {
            m20739x(true);
        }
    }

    /* renamed from: h */
    public DiffUtil.DiffResult m20723h(List<AbstractC40454m> list, List<AbstractC40454m> list2) {
        return DiffUtil.calculateDiff(new C6004a(list2, list));
    }

    /* renamed from: i */
    public C40446e m20724i() {
        for (AbstractC40454m abstractC40454m : this.f17801f) {
            if (abstractC40454m instanceof C40446e) {
                return (C40446e) abstractC40454m;
            }
        }
        return null;
    }

    /* renamed from: j */
    public AiAnswerWaitMessage m20725j() {
        for (AbstractC40454m abstractC40454m : this.f17801f) {
            if (abstractC40454m instanceof AiAnswerWaitMessage) {
                return (AiAnswerWaitMessage) abstractC40454m;
            }
        }
        return null;
    }

    /* renamed from: k */
    public AbstractC40454m m20726k(String str) {
        for (AbstractC40454m abstractC40454m : this.f17801f) {
            if (TextUtils.equals(abstractC40454m.m164478j(), str)) {
                return abstractC40454m;
            }
        }
        return null;
    }

    /* renamed from: l */
    public AbstractC40454m m20727l() {
        for (AbstractC40454m abstractC40454m : this.f17801f) {
            if (abstractC40454m.m164444I()) {
                return abstractC40454m;
            }
        }
        return null;
    }

    /* renamed from: m */
    public MediatorLiveData<AiGuideCategory> m20728m() {
        return this.f17800e;
    }

    /* renamed from: n */
    public MediatorLiveData<AiChannelVisible> m20729n() {
        return this.f17799d;
    }

    /* renamed from: o */
    public MediatorLiveData<List<AiAnalysisFile>> m20730o() {
        return this.f17798c;
    }

    /* renamed from: p */
    public long m20731p() {
        if (this.f17801f.isEmpty()) {
            return 0L;
        }
        return this.f17801f.get(r0.size() - 1).m164470f();
    }

    /* renamed from: q */
    public MediatorLiveData<C6005b> m20732q() {
        return this.f17797b;
    }

    /* renamed from: r */
    public LiveData<C35263a> m20733r() {
        return this.f17796a;
    }

    /* renamed from: s */
    public List<AbstractC40454m> m20734s() {
        return this.f17801f;
    }

    /* renamed from: t */
    public void m20735t(C40006p c40006p, final boolean z11) {
        final LiveData<C35263a> liveDataM162679f = c40006p.f145900i ? C40013w.m162679f(getApplication(), c40006p) : C40005o.m162657y(getApplication(), c40006p);
        this.f17796a.addSource(liveDataM162679f, new Observer() { // from class: l7.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiChatViewModel.m20707a(this.f137949a, liveDataM162679f, z11, (C35263a) obj);
            }
        });
    }

    /* renamed from: v */
    public boolean m20737v() {
        return !this.f17801f.isEmpty() && (this.f17801f.get(0) instanceof AiAnswerWaitMessage);
    }

    /* renamed from: w */
    public boolean m20738w(@NonNull AbstractC40454m abstractC40454m) {
        if ((abstractC40454m instanceof AbstractC40445d) || (abstractC40454m instanceof AiAnswerWaitMessage)) {
            return false;
        }
        if (abstractC40454m.m164497t() == MessageStreamState.interrupt || abstractC40454m.m164495s() == null) {
            return true;
        }
        return abstractC40454m.m164495s().m19484f();
    }

    /* renamed from: x */
    public final void m20739x(boolean z11) {
        C6005b c6005b = new C6005b();
        c6005b.f17806a = new ArrayList(this.f17801f);
        c6005b.f17808c = z11;
        this.f17797b.postValue(c6005b);
    }

    /* renamed from: y */
    public final void m20740y(AbstractC40454m abstractC40454m) {
        if (abstractC40454m instanceof C40446e) {
            ((C40446e) abstractC40454m).m164397E0(!"WAKE".equals(r3.m164396D0().getAskType()));
            C40446e c40446eM20724i = m20724i();
            if (c40446eM20724i != null) {
                c40446eM20724i.m164397E0(false);
                c40446eM20724i.m164463b0();
            }
        }
    }

    public AiChatViewModel(@NonNull Application application) {
        super(application);
        this.f17796a = new MediatorLiveData<>();
        this.f17797b = new MediatorLiveData<>();
        this.f17798c = new MediatorLiveData<>();
        this.f17799d = new MediatorLiveData<>();
        this.f17800e = new MediatorLiveData<>();
        this.f17801f = new ArrayList();
        this.f17802g = new ArrayList(1);
    }

    /* renamed from: C */
    public void m20710C(AbstractC40454m abstractC40454m, boolean z11) {
        if (abstractC40454m.mo19404E() && (abstractC40454m instanceof AbstractC40442a) && !this.f17802g.contains(abstractC40454m)) {
            this.f17802g.add(abstractC40454m);
            if (z11 && abstractC40454m.m164495s() != null) {
                if (!abstractC40454m.m164446K()) {
                    abstractC40454m.m164467d0(MessageReadState.reading);
                }
                abstractC40454m.m164495s().m19492n();
            } else {
                abstractC40454m.m164467d0(MessageReadState.reading);
                abstractC40454m.m164463b0();
                m20739x(false);
                C5993c.m20588a().mo4017i(abstractC40454m);
            }
        }
    }

    /* renamed from: I */
    public void m20716I(String str, TencentFlowingTTS.State state) {
        AbstractC40454m abstractC40454mM20726k = m20726k(str);
        if (abstractC40454mM20726k != null && this.f17802g.contains(abstractC40454mM20726k) && state != TencentFlowingTTS.State.start) {
            this.f17802g.remove(abstractC40454mM20726k);
            if (abstractC40454mM20726k.m164490p() == MessageReadState.reading) {
                abstractC40454mM20726k.m164467d0(MessageReadState.unread);
                abstractC40454mM20726k.m164463b0();
                m20739x(false);
            }
        }
    }

    /* renamed from: b */
    public void m20717b(AbstractC40454m abstractC40454m) {
        boolean z11;
        m20708A(abstractC40454m);
        m20740y(abstractC40454m);
        int iIndexOf = this.f17801f.indexOf(abstractC40454m);
        boolean z12 = false;
        if (iIndexOf == -1) {
            this.f17801f.add(0, abstractC40454m);
        } else {
            this.f17801f.remove(iIndexOf);
            if (abstractC40454m instanceof C40449h) {
                iIndexOf = 0;
            }
            this.f17801f.add(iIndexOf, abstractC40454m);
            abstractC40454m.m164463b0();
        }
        if (iIndexOf != -1 && iIndexOf != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            m20741z(abstractC40454m);
        }
        if ((abstractC40454m instanceof AbstractC40445d) || (abstractC40454m instanceof AiAnswerWaitMessage)) {
            z12 = true;
        }
        m20739x(z12);
        if (z11 && !this.f17802g.isEmpty() && !this.f17802g.contains(abstractC40454m)) {
            m20711D();
        }
    }

    /* renamed from: d */
    public boolean m20719d() {
        AiAnswerWaitMessage aiAnswerWaitMessageM20725j = m20725j();
        if (aiAnswerWaitMessageM20725j == null) {
            return false;
        }
        AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
        aiErrorMessageM19383c.m164458Y(aiAnswerWaitMessageM20725j.m164478j());
        aiErrorMessageM19383c.m164471f0(aiAnswerWaitMessageM20725j.m164493r());
        aiErrorMessageM19383c.m164494r0(aiAnswerWaitMessageM20725j.m164439A());
        aiErrorMessageM19383c.m164496s0(aiAnswerWaitMessageM20725j.m164440B());
        aiErrorMessageM19383c.m164465c0(aiAnswerWaitMessageM20725j.m164488o());
        MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: z */
    public final void m20741z(AbstractC40454m abstractC40454m) {
        AbstractC40454m abstractC40454mM20727l = m20727l();
        if (abstractC40454mM20727l != null) {
            abstractC40454mM20727l.m164475h0(false);
            abstractC40454mM20727l.m164463b0();
        }
        abstractC40454m.m164475h0(true);
    }
}
