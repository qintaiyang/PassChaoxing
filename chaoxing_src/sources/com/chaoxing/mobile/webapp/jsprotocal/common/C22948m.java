package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import com.chaoxing.mobile.chat.p217ui.search.ClientSearchType;
import com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel;
import com.chaoxing.mobile.note.bean.NoteListData;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.bean.ClientSearchResultBean;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.WebClient;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SEARCH_LOCAL_DATA_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22948m extends AbstractC22898a {

    /* renamed from: k */
    public String f84753k;

    /* renamed from: l */
    public LifecycleOwner f84754l;

    /* renamed from: m */
    public MessageSearchViewModel f84755m;

    /* renamed from: n */
    public NoteListViewModel f84756n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.m$a */
    public class a implements Observer<List<ChatSearchBean>> {

        /* renamed from: a */
        public final /* synthetic */ int f84757a;

        /* renamed from: b */
        public final /* synthetic */ String f84758b;

        public a(final int val$type, final String val$searchWords) {
            this.f84757a = val$type;
            this.f84758b = val$searchWords;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ChatSearchBean> chatSearchBeans) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("list", C41243d.m166798a().m107913D(chatSearchBeans));
                jSONObject.put("type", this.f84757a);
                jSONObject.put("searchWords", this.f84758b);
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "loadSearchGroupChatExecutor = ");
                C22948m.this.m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "loadSearchGroupChatExecutor e= " + e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.m$b */
    public class b implements Observer<List<ChatSearchBean>> {

        /* renamed from: a */
        public final /* synthetic */ int f84760a;

        /* renamed from: b */
        public final /* synthetic */ String f84761b;

        public b(final int val$type, final String val$searchWords) {
            this.f84760a = val$type;
            this.f84761b = val$searchWords;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ChatSearchBean> chatSearchBeans) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("list", C41243d.m166798a().m107913D(chatSearchBeans));
                jSONObject.put("type", this.f84760a);
                jSONObject.put("searchWords", this.f84761b);
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "searchMessageRecordFromExecutor = ");
                C22948m.this.m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "searchMessageRecordFromExecutor = eeee" + e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.m$c */
    public class c implements Observer<List<ChatSearchBean>> {

        /* renamed from: a */
        public final /* synthetic */ int f84763a;

        /* renamed from: b */
        public final /* synthetic */ String f84764b;

        public c(final int val$type, final String val$searchWords) {
            this.f84763a = val$type;
            this.f84764b = val$searchWords;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ChatSearchBean> chatSearchBeans) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("list", C41243d.m166798a().m107913D(chatSearchBeans));
                jSONObject.put("type", this.f84763a);
                jSONObject.put("searchWords", this.f84764b);
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "loadSearchContactSingleChatExecutor = ");
                C22948m.this.m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "loadSearchContactSingleChatExecutor = eeee" + e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.m$d */
    public class d implements Observer<List<NoticeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f84766a;

        /* renamed from: b */
        public final /* synthetic */ int f84767b;

        /* renamed from: c */
        public final /* synthetic */ String f84768c;

        /* renamed from: d */
        public final /* synthetic */ int f84769d;

        public d(final int val$pageSize, final int val$page, final String val$searchWords, final int val$type) {
            this.f84766a = val$pageSize;
            this.f84767b = val$page;
            this.f84768c = val$searchWords;
            this.f84769d = val$type;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoticeInfo> chatSearchBeans) {
            ClientSearchResultBean clientSearchResultBean = new ClientSearchResultBean();
            clientSearchResultBean.setNoticeList(chatSearchBeans);
            clientSearchResultBean.setLastPage((chatSearchBeans == null || chatSearchBeans.size() < this.f84766a) ? 1 : 0);
            clientSearchResultBean.setPageCount(this.f84767b);
            clientSearchResultBean.setSearchWords(this.f84768c);
            clientSearchResultBean.setType(this.f84769d);
            clientSearchResultBean.setPageSize(this.f84766a);
            C22948m.this.m91916q(C41243d.m166798a().m107913D(clientSearchResultBean));
            C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, " searchNoticeInfoFromExecutor = ");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.m$e */
    public class e implements Observer<NoteListData> {

        /* renamed from: a */
        public final /* synthetic */ int f84771a;

        /* renamed from: b */
        public final /* synthetic */ String f84772b;

        public e(final int val$type, final String val$searchWords) {
            this.f84771a = val$type;
            this.f84772b = val$searchWords;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteListData noteListData) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (noteListData != null && noteListData.getNoteList() != null) {
                    jSONObject.put("notes", C41243d.m166798a().m107913D(noteListData.getNoteList()));
                }
                if (noteListData != null && noteListData.getList_notebook() != null) {
                    jSONObject.put("notebooks", C41243d.m166798a().m107913D(noteListData.getList_notebook()));
                }
                jSONObject.put("type", this.f84771a);
                jSONObject.put("searchWords", this.f84772b);
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "searchNoteListFromExecutor = ");
                C22948m.this.m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                C6335d.m22919d().m23008u().mo22909i(C22948m.this.f84753k, "searchNoteListFromExecutor = eeee" + e11);
            }
        }
    }

    public C22948m(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84753k = "CLIENT_SEARCH_LOCAL_DATA_LIST";
    }

    /* renamed from: H */
    public void m92168H(String searchWords, int type) {
        if (TextUtils.isEmpty(searchWords)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f84753k, "getChatGroupList = " + searchWords);
        C8768q1.m33732N0().m33830N1(m91909j(), searchWords).observe(this.f84754l, new a(type, searchWords));
    }

    /* renamed from: I */
    public final void m92169I(String searchWords, int type) {
        if (TextUtils.isEmpty(searchWords)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f84753k, "getContact = " + searchWords);
        C8768q1.m33732N0().m33828M1(m91909j(), searchWords).observe(this.f84754l, new c(type, searchWords));
    }

    /* renamed from: J */
    public void m92170J(String searchWords, int type) {
        if (TextUtils.isEmpty(searchWords)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f84753k, "getMessageRecord = " + searchWords);
        if (this.f84755m == null) {
            this.f84755m = new MessageSearchViewModel(m91909j().getApplication());
        }
        this.f84755m.m38367m(searchWords).observe(this.f84754l, new b(type, searchWords));
    }

    /* renamed from: K */
    public final void m92171K(int type, String searchWords) {
        if (TextUtils.isEmpty(searchWords)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f84753k, "getNoteList = " + searchWords);
        if (this.f84756n == null) {
            this.f84756n = (NoteListViewModel) new ViewModelProvider(m91910k()).get(NoteListViewModel.class);
        }
        this.f84756n.m73811h1(searchWords).observe(this.f84754l, new e(type, searchWords));
    }

    /* renamed from: L */
    public final void m92172L(int type, String searchWords, int page, int pageSize) {
        if (TextUtils.isEmpty(searchWords)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(this.f84753k, "getNoticeList = " + searchWords);
        C19073m.m75081t(C6759c.m24570a()).m75093L(searchWords, page * pageSize, pageSize).observe(this.f84754l, new d(pageSize, page, searchWords, type));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(String value) {
        int iOptInt;
        WebAppViewerFragment webAppViewerFragmentM91910k;
        if (!TextUtils.isEmpty(value)) {
            C6335d.m22919d().m23008u().mo22909i(this.f84753k, "execute = " + value);
            int iOptInt2 = -1;
            int iOptInt3 = 0;
            String strOptString = null;
            try {
                JSONObject jSONObject = new JSONObject(value);
                strOptString = jSONObject.optString("searchWords");
                iOptInt2 = jSONObject.optInt("type", -1);
                iOptInt = jSONObject.optInt("page", 0);
                try {
                    iOptInt3 = jSONObject.optInt("pageSize", 0);
                } catch (JSONException e11) {
                    e = e11;
                    C6335d.m22919d().m23008u().mo22907e(this.f84753k, "JSONException e = " + e);
                    webAppViewerFragmentM91910k = m91910k();
                    this.f84754l = webAppViewerFragmentM91910k;
                    if (webAppViewerFragmentM91910k != null) {
                    }
                }
            } catch (JSONException e12) {
                e = e12;
                iOptInt = 0;
            }
            webAppViewerFragmentM91910k = m91910k();
            this.f84754l = webAppViewerFragmentM91910k;
            if (webAppViewerFragmentM91910k != null) {
                m91916q("获取数据失败");
                return;
            }
            if (iOptInt2 == ClientSearchType.CLIENT_SEARCH_TYPE_CONTACT_SINGLE_CHAT.getType()) {
                m92169I(strOptString, iOptInt2);
                return;
            }
            if (iOptInt2 == ClientSearchType.CLIENT_SEARCH_TYPE_GROUP_CHAT.getType()) {
                m92168H(strOptString, iOptInt2);
                return;
            }
            if (iOptInt2 == ClientSearchType.CLIENT_SEARCH_TYPE_MESSAGE_RECORD.getType()) {
                m92170J(strOptString, iOptInt2);
            } else if (iOptInt2 == ClientSearchType.CLIENT_SEARCH_TYPE_NOTICE.getType()) {
                m92172L(iOptInt2, strOptString, iOptInt, iOptInt3);
            } else if (iOptInt2 == ClientSearchType.CLIENT_SEARCH_TYPE_NOTE.getType()) {
                m92171K(iOptInt2, strOptString);
            }
        }
    }
}
