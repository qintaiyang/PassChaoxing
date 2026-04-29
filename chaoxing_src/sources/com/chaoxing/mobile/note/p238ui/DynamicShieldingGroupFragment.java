package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.DataListLoaderFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.note.p238ui.C18524j;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicShieldingGroupFragment extends DataListLoaderFragment<Group> implements C18524j.b, AdapterView.OnItemClickListener {

    /* renamed from: w */
    public static final int f63571w = 6;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.DynamicShieldingGroupFragment$a */
    public class C17701a implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public Group f63572a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(DynamicShieldingGroupFragment.this.f36707s, args, String.class);
            }
            return null;
        }

        public C17701a(Group group) {
            this.f63572a = group;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            DynamicShieldingGroupFragment.this.f36697i.destroyLoader(6);
            DynamicShieldingGroupFragment.this.f36700l.setVisibility(8);
            if (data != null && data.getResult() == 1) {
                DynamicShieldingGroupFragment.this.f36696h.remove(this.f63572a);
                DynamicShieldingGroupFragment.this.f36704p.notifyDataSetChanged();
            } else {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，关闭动态中该内容失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(DynamicShieldingGroupFragment.this.f36707s, errorMsg).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    private void updateTitle() {
        this.f36698j.setVisibility(8);
    }

    /* renamed from: F9 */
    public final void m69090F9(Group group) {
        try {
            this.f36697i.destroyLoader(6);
            this.f36700l.setVisibility(0);
            String strM86774M = C21883s.m86774M(Integer.parseInt(group.getId()), AccountManager.m97946E().m97969F().getUid(), 1);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86774M);
            this.f36697i.initLoader(6, bundle, new C17701a(group));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18524j.b
    /* renamed from: T5 */
    public void mo69091T5(Group group) {
        if (group == null) {
            return;
        }
        m69090F9(group);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: p9 */
    public BaseAdapter mo41420p9() {
        C18524j c18524j = new C18524j(this.f36696h, this.f36707s);
        c18524j.m72736c(this);
        return c18524j;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: q9 */
    public Class<Group> mo41421q9() {
        return Group.class;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: s9 */
    public String mo41423s9(int pageNo, int pageSize) {
        return C21883s.m86994b8(this.f36707s, pageNo, pageSize, 100);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36702n.setTipText("暂无被屏蔽小组");
        updateTitle();
        this.f36699k.setOnItemClickListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position >= 0 && position <= this.f36696h.size()) {
            Group group = (Group) this.f36699k.getItemAtPosition(position);
            C14125v.m54296k(this.f36707s, group.getId(), group.getBbsid(), group.getName());
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: v9 */
    public void mo41426v9() {
        updateTitle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }
}
