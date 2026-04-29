package com.chaoxing.mobile.main.branch;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.WXNoticeResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import org.json.JSONArray;
import org.json.JSONObject;
import p860pj.C38998b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeStatusSetHelper implements LifecycleOwner {

    /* renamed from: a */
    public LifecycleRegistry f60180a;

    /* renamed from: b */
    public C38998b f60181b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.NoticeStatusSetHelper$a */
    public class C16921a implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f60182a;

        /* renamed from: b */
        public final /* synthetic */ Account f60183b;

        /* renamed from: c */
        public final /* synthetic */ ResponseResult f60184c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC16925e f60185d;

        public C16921a(final Context val$mContext, final Account val$user, final ResponseResult val$result, final InterfaceC16925e val$callback) {
            this.f60182a = val$mContext;
            this.f60183b = val$user;
            this.f60184c = val$result;
            this.f60185d = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult responseResult) {
            if (responseResult != null) {
                NoticeStatusSetHelper.this.m65520d(this.f60182a, this.f60183b, responseResult.getRawData(), this.f60184c);
            } else {
                this.f60184c.setResult(0);
                this.f60184c.setMsg("操作失败");
            }
            InterfaceC16925e interfaceC16925e = this.f60185d;
            if (interfaceC16925e != null) {
                interfaceC16925e.mo65512a(this.f60184c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.NoticeStatusSetHelper$b */
    public class C16922b implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f60187a;

        /* renamed from: b */
        public final /* synthetic */ Account f60188b;

        /* renamed from: c */
        public final /* synthetic */ ResponseResult f60189c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC16925e f60190d;

        public C16922b(final Context val$mContext, final Account val$user, final ResponseResult val$result, final InterfaceC16925e val$callback) {
            this.f60187a = val$mContext;
            this.f60188b = val$user;
            this.f60189c = val$result;
            this.f60190d = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult responseResult) {
            if (responseResult != null) {
                NoticeStatusSetHelper.this.m65520d(this.f60187a, this.f60188b, responseResult.getRawData(), this.f60189c);
            } else {
                this.f60189c.setResult(0);
                this.f60189c.setMsg("操作失败");
            }
            InterfaceC16925e interfaceC16925e = this.f60190d;
            if (interfaceC16925e != null) {
                interfaceC16925e.mo65512a(this.f60189c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.NoticeStatusSetHelper$c */
    public class C16923c implements Observer<ResponseResult<WXNoticeResult>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC16925e f60192a;

        public C16923c(final InterfaceC16925e val$callback) {
            this.f60192a = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult<WXNoticeResult> data) {
            InterfaceC16925e interfaceC16925e = this.f60192a;
            if (interfaceC16925e != null) {
                interfaceC16925e.mo65512a(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.NoticeStatusSetHelper$d */
    public class C16924d implements Observer<ResponseResult<WXNoticeResult>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC16925e f60194a;

        public C16924d(final InterfaceC16925e val$callback) {
            this.f60194a = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult<WXNoticeResult> result) {
            InterfaceC16925e interfaceC16925e = this.f60194a;
            if (interfaceC16925e != null) {
                interfaceC16925e.mo65512a(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.NoticeStatusSetHelper$e */
    public interface InterfaceC16925e {
        /* renamed from: a */
        void mo65512a(ResponseResult result);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f60180a;
    }

    public NoticeStatusSetHelper() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f60180a = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        this.f60181b = new C38998b();
    }

    /* renamed from: b */
    public void m65518b(Context mContext, InterfaceC16925e callback) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        this.f60181b.m159030d(accountM97969F.getPuid()).observe(this, new C16921a(mContext, accountM97969F, new ResponseResult(), callback));
    }

    /* renamed from: c */
    public void m65519c(InterfaceC16925e callback) {
        this.f60181b.m159029c(AccountManager.m97946E().m97969F().getPuid()).observe(this, new C16923c(callback));
    }

    /* renamed from: d */
    public final void m65520d(Context mContext, Account user, String resultData, ResponseResult result) {
        if (C26117w.m106867s(resultData)) {
            result.setResult(0);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(resultData);
            int iOptInt = jSONObject.optInt("result");
            result.setResult(iOptInt);
            if (iOptInt == 1) {
                JSONArray jSONArray = jSONObject.optJSONObject("msg").getJSONArray("entities");
                if (jSONArray.length() > 0) {
                    C16961r.f60297b = jSONArray.getJSONObject(0).optInt("notification_display_style");
                    C16961r.m65663f(mContext, C16961r.f60301f + user.getUid(), C16961r.f60297b);
                    return;
                }
                return;
            }
            result.setMsg(jSONObject.optString("errorMsg"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m65521e(Context mContext, final int status, InterfaceC16925e callback) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        this.f60181b.m159031e(accountM97969F.getPuid(), status).observe(this, new C16922b(mContext, accountM97969F, new ResponseResult(), callback));
    }

    /* renamed from: f */
    public void m65522f(int state, InterfaceC16925e callback) {
        this.f60181b.m159033g(AccountManager.m97946E().m97969F().getPuid(), state).observe(this, new C16924d(callback));
    }
}
