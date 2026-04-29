package p1158zi;

import am.C0164d;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ConversationSearchActivity;
import com.chaoxing.mobile.chat.p217ui.SelectMessageToAddMemberActivity;
import com.chaoxing.mobile.chat.util.LogcatUtils;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.hyphenate.chat.EMMessage;
import is.InterfaceC34955a;
import is.InterfaceC34956b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41942a implements InterfaceC34956b {

    /* renamed from: b */
    public static final String f152304b = "ContactCallBackImp";

    /* renamed from: a */
    public a f152305a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zi.a$a */
    public class a implements C21097f.g0 {

        /* renamed from: a */
        public InterfaceC34955a f152306a;

        public a(InterfaceC34955a listener) {
            this.f152306a = listener;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            InterfaceC34955a interfaceC34955a = this.f152306a;
            if (interfaceC34955a != null) {
                interfaceC34955a.mo99688a(C21097f.m83252H().m83264C());
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
            InterfaceC34955a interfaceC34955a = this.f152306a;
            if (interfaceC34955a != null) {
                interfaceC34955a.onStart();
            }
        }
    }

    @Override // is.InterfaceC34956b
    /* renamed from: a */
    public void mo138829a() {
        if (this.f152305a != null) {
            C21097f.m83252H().m83276P(this.f152305a);
        }
    }

    @Override // is.InterfaceC34956b
    /* renamed from: e */
    public void mo138833e(Context context, InterfaceC34955a listener) {
        this.f152305a = new a(listener);
        C21097f.m83252H().m83269I(context);
        C21097f.m83252H().m83283W(this.f152305a);
    }

    @Override // is.InterfaceC34956b
    /* renamed from: g */
    public void mo138835g(Activity mActivity, int requestCode) {
        if (mActivity == null) {
            return;
        }
        Intent intent = mActivity.getIntent();
        if (intent == null) {
            intent = new Intent(mActivity, (Class<?>) ConversationSearchActivity.class);
        } else {
            intent.setClass(mActivity, ConversationSearchActivity.class);
        }
        intent.putExtra(C0164d.f693a, 61);
        intent.putExtra(C0164d.f695b, mActivity.getString(C8207R.string.search));
        mActivity.startActivityForResult(intent, requestCode);
    }

    @Override // is.InterfaceC34956b
    /* renamed from: h */
    public List<String> mo138836h(String groupId) {
        List<EMMessage> listM33728H1;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(groupId) && (listM33728H1 = C8768q1.m33728H1(groupId)) != null) {
            Iterator<EMMessage> it = listM33728H1.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getMsgId());
                if (arrayList.size() >= 30) {
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // is.InterfaceC34956b
    /* renamed from: b */
    public void mo138830b(Fragment fragment, String groupId, List<String> selectedMessage, int requestCode) {
        if (!TextUtils.isEmpty(groupId) && fragment != null) {
            Intent intent = new Intent(fragment.getContext(), (Class<?>) SelectMessageToAddMemberActivity.class);
            intent.putExtra("groupId", groupId);
            intent.putStringArrayListExtra("selectedMessage", (ArrayList) selectedMessage);
            fragment.startActivityForResult(intent, requestCode);
        }
    }

    @Override // is.InterfaceC34956b
    /* renamed from: c */
    public void mo138831c(Context context) {
        C21097f.m83252H().m83269I(context);
    }

    @Override // is.InterfaceC34956b
    /* renamed from: d */
    public List<Clazz> mo138832d(Context context) {
        return C8698c2.m32992l(context).m33003m();
    }

    @Override // is.InterfaceC34956b
    /* renamed from: f */
    public void mo138834f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LogcatUtils.m38119t().m38122C(jCurrentTimeMillis - 172800000, jCurrentTimeMillis, "部门描述错误-主动上传", false);
    }
}
