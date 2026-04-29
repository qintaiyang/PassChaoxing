package com.chaoxing.mobile.login.personalInfo;

import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.model.Account;
import de.C32518b;
import de.C32535s;
import p744lj.InterfaceC37470d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.personalInfo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16823a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.a$a */
    public class a implements Observer<C32518b<ResponseResult<AttentionState>>> {

        /* renamed from: a */
        public final /* synthetic */ b f59832a;

        public a(final b val$callback) {
            this.f59832a = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<AttentionState>> response) {
            if (response.m132376g() || response.m132373d()) {
                ResponseResult<AttentionState> responseResult = response.f125855c;
                if (responseResult == null) {
                    responseResult = new ResponseResult<>();
                    responseResult.setErrorMsg("数据加载失败了");
                }
                if (responseResult.getData() == null) {
                    responseResult.setData(new AttentionState());
                }
                b bVar = this.f59832a;
                if (bVar != null) {
                    bVar.mo37986a(responseResult);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.a$b */
    public interface b {
        /* renamed from: a */
        void mo37986a(ResponseResult<AttentionState> result);
    }

    /* renamed from: a */
    public void m65151a(LifecycleOwner owner, Account userInfo, b callback) {
        ((InterfaceC37470d) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153987g(userInfo.getUid(), userInfo.getPuid()).observe(owner, new a(callback));
    }
}
