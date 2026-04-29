package p049bp;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiLocalDataNew;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.RequesterType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p520dp.C32634a;
import p520dp.C32635b;
import p520dp.C32636c;
import p520dp.C32637d;
import p943s6.AbstractC40017b;
import p958t6.AbstractC40203g;
import p958t6.C40200d;
import p958t6.C40210n;
import p958t6.InterfaceC40207k;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40452k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3010b extends AbstractC40017b<AbstractC40454m> {

    /* renamed from: c */
    public static final String[] f3243c = {"搜索", "找一下"};

    /* renamed from: d */
    public static final String f3244d = "打开";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bp.b$a */
    public class a implements AbstractC40203g.a<List<AiLocalResource>> {

        /* renamed from: a */
        public final /* synthetic */ int f3245a;

        /* renamed from: b */
        public final /* synthetic */ String f3246b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC40445d f3247c;

        /* renamed from: d */
        public final /* synthetic */ String f3248d;

        /* renamed from: e */
        public final /* synthetic */ C5929s f3249e;

        public a(final int val$localSearchType, final String val$commandWord, final AbstractC40445d val$askMessage, final String val$waitMsgId, final C5929s val$requestParam) {
            this.f3245a = val$localSearchType;
            this.f3246b = val$commandWord;
            this.f3247c = val$askMessage;
            this.f3248d = val$waitMsgId;
            this.f3249e = val$requestParam;
        }

        @Override // p958t6.AbstractC40203g.a
        /* renamed from: a */
        public void mo4555a() {
            C3010b.this.m20160d(this.f3248d);
        }

        @Override // p958t6.AbstractC40203g.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo4556b(List<AiLocalResource> resourceList) {
            if (resourceList == null || resourceList.isEmpty()) {
                C3010b.this.m4553p(this.f3245a, this.f3246b, this.f3247c, this.f3248d, this.f3249e);
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (resourceList.size() > 2) {
                arrayList.addAll(resourceList.subList(0, 2));
            } else {
                arrayList.addAll(resourceList);
            }
            C40452k c40452kM19387g = C5807m.m19387g(this.f3248d);
            AiLocalDataNew aiLocalDataNew = new AiLocalDataNew();
            aiLocalDataNew.setNewData(true);
            aiLocalDataNew.setAnswer("为您找到以下信息");
            aiLocalDataNew.setDataList(arrayList);
            c40452kM19387g.m164435y0(aiLocalDataNew);
            MessageCenter.m19324q().m19338v(c40452kM19387g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bp.b$b */
    public class b implements C40200d.a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40445d f3251a;

        /* renamed from: b */
        public final /* synthetic */ String f3252b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f3253c;

        public b(final AbstractC40445d val$askMessage, final String val$waitMsgId, final C5929s val$requestParam) {
            this.f3251a = val$askMessage;
            this.f3252b = val$waitMsgId;
            this.f3253c = val$requestParam;
        }

        @Override // p958t6.C40200d.a
        /* renamed from: a */
        public void mo4558a(List<InterfaceC40207k> taskList) {
            ArrayList arrayList = new ArrayList();
            List list = null;
            for (InterfaceC40207k interfaceC40207k : taskList) {
                if (interfaceC40207k instanceof C32634a) {
                    list = (List) ((C32634a) interfaceC40207k).f146472c;
                } else if (interfaceC40207k instanceof C32635b) {
                    list = (List) ((C32635b) interfaceC40207k).f146472c;
                } else if (interfaceC40207k instanceof C32636c) {
                    list = (List) ((C32636c) interfaceC40207k).f146472c;
                }
                if (list != null && !list.isEmpty()) {
                    AiLocalResource aiLocalResource = (AiLocalResource) list.get(0);
                    if (!C3010b.m4548l(arrayList, aiLocalResource)) {
                        arrayList.add(aiLocalResource);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                C3010b.this.m4552o(this.f3251a, this.f3252b, this.f3253c);
                return;
            }
            C40452k c40452kM19387g = C5807m.m19387g(this.f3252b);
            AiLocalDataNew aiLocalDataNew = new AiLocalDataNew();
            aiLocalDataNew.setNewData(true);
            aiLocalDataNew.setAnswer("为您找到以下信息");
            aiLocalDataNew.setDataList(arrayList);
            c40452kM19387g.m164435y0(aiLocalDataNew);
            MessageCenter.m19324q().m19338v(c40452kM19387g);
        }

        @Override // p958t6.C40200d.a
        public void onCancel() {
            C3010b.this.m20160d(this.f3252b);
        }
    }

    public C3010b() {
        super(RequesterType.local);
    }

    /* renamed from: l */
    public static boolean m4548l(List<AiLocalResource> dataList, AiLocalResource compareObject) {
        Iterator<AiLocalResource> it = dataList.iterator();
        while (it.hasNext()) {
            if (Objects.equals(compareObject.getResource().getKey(), it.next().getResource().getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static String m4549m(String question) {
        if (!TextUtils.isEmpty(question)) {
            for (String str : f3243c) {
                if (question.contains(str)) {
                    return str;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: n */
    public static String m4550n(String question) {
        if (!TextUtils.isEmpty(question) && question.contains(f3244d)) {
            return f3244d;
        }
        return null;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        int i11;
        String str;
        String strMo164391w0 = askMessage.mo164391w0();
        String strM4549m = m4549m(strMo164391w0);
        String strM4550n = m4550n(strMo164391w0);
        if (!TextUtils.isEmpty(strM4550n)) {
            i11 = 1;
        } else if (!TextUtils.isEmpty(strM4549m)) {
            i11 = 0;
        } else {
            i11 = -1;
        }
        if (i11 > 0) {
            if (!TextUtils.isEmpty(strM4550n)) {
                str = strM4550n;
            } else {
                str = strM4549m;
            }
            m4554q(i11, str, askMessage, waitMsgId, requestParam);
            return;
        }
        m4552o(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: o */
    public final void m4552o(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        m20159c(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: p */
    public final void m4553p(int localSearchType, String commandWord, AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        String strMo164391w0 = askMessage.mo164391w0();
        String strSubstring = strMo164391w0.substring(strMo164391w0.indexOf(commandWord) + commandWord.length());
        C40200d c40200dM163370d = C40210n.m163365f().m163370d();
        if (localSearchType == 1) {
            c40200dM163370d.m163352h(C32634a.class, new Object[0]);
        } else if (localSearchType == 0) {
            c40200dM163370d.m163352h(C32634a.class, new Object[0]);
            c40200dM163370d.m163352h(C32635b.class, new Object[0]);
            c40200dM163370d.m163352h(C32636c.class, new Object[0]);
        }
        c40200dM163370d.mo163350c(strSubstring);
        c40200dM163370d.m163354k(new b(askMessage, waitMsgId, requestParam));
    }

    /* renamed from: q */
    public final void m4554q(int localSearchType, String commandWord, AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        String strMo164391w0 = askMessage.mo164391w0();
        String strSubstring = strMo164391w0.substring(strMo164391w0.indexOf(commandWord) + commandWord.length());
        C32637d c32637d = (C32637d) C40210n.m163365f().m163369c(C32637d.class, null, new Object[0]);
        c32637d.mo163350c(strSubstring);
        c32637d.m163356h(new a(localSearchType, commandWord, askMessage, waitMsgId, requestParam));
    }
}
