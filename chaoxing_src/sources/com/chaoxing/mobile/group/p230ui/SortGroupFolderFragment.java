package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.util.C26115u;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SortGroupFolderFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: g */
    public final int f53720g = 1;

    /* renamed from: h */
    public View f53721h;

    /* renamed from: i */
    public DragSortListView f53722i;

    /* renamed from: j */
    public Button f53723j;

    /* renamed from: k */
    public TextView f53724k;

    /* renamed from: l */
    public Button f53725l;

    /* renamed from: m */
    public ArrayList<GroupFolder> f53726m;

    /* renamed from: n */
    public C15340b f53727n;

    /* renamed from: o */
    public boolean f53728o;

    /* renamed from: p */
    public View f53729p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SortGroupFolderFragment$a */
    public class C15339a implements DragSortListView.InterfaceC29071j {
        public C15339a() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
        /* renamed from: U */
        public void mo27104U(int from, int to2) {
            if (from == to2) {
                return;
            }
            SortGroupFolderFragment.this.f53728o = true;
            SortGroupFolderFragment.this.f53726m.add(to2, (GroupFolder) SortGroupFolderFragment.this.f53726m.remove(from));
            SortGroupFolderFragment.this.f53727n.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SortGroupFolderFragment$b */
    public class C15340b extends AbstractC26085a<GroupFolder> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.SortGroupFolderFragment$b$a */
        public class a {

            /* renamed from: a */
            public TextView f53732a;

            public a() {
            }
        }

        public C15340b(Context context, List<GroupFolder> dataList) {
            super(context, dataList);
        }

        @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            a aVar;
            if (convertView == null) {
                aVar = new a();
                viewInflate = this.f100183c.inflate(C8207R.layout.move_folder_item_layout, (ViewGroup) null);
                aVar.f53732a = (TextView) viewInflate.findViewById(C8207R.id.tvName);
                viewInflate.setTag(aVar);
            } else {
                viewInflate = convertView;
                aVar = (a) convertView.getTag();
            }
            Object item = getItem(position);
            if (item instanceof GroupFolder) {
                aVar.f53732a.setText(((GroupFolder) item).getName());
                return viewInflate;
            }
            if (item instanceof FolderInfo) {
                aVar.f53732a.setText(((FolderInfo) item).getFolderName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SortGroupFolderFragment$c */
    public class C15341c implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15341c() {
        }

        public /* synthetic */ C15341c(SortGroupFolderFragment sortGroupFolderFragment, C15339a c15339a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            SortGroupFolderFragment.this.getLoaderManager().destroyLoader(1);
            SortGroupFolderFragment.this.f53729p.setVisibility(8);
            if (data.getResult() != 1) {
                if (!SortGroupFolderFragment.this.isAdded() || C26115u.m106829l(data.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(SortGroupFolderFragment.this.getActivity(), data.getErrorMsg()).m23623s();
                return;
            }
            if (SortGroupFolderFragment.this.isAdded() && !C26115u.m106829l(data.getMsg())) {
                C6518a.m23606k(SortGroupFolderFragment.this.getActivity(), data.getMsg()).m23623s();
            }
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("folders", SortGroupFolderFragment.this.f53726m);
            SortGroupFolderFragment.this.getActivity().setResult(-1, intent);
            SortGroupFolderFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            SortGroupFolderFragment.this.f53729p.setVisibility(0);
            return new DepDataLoader(SortGroupFolderFragment.this.getActivity(), args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: C9 */
    private void m59244C9(View rootView) {
        this.f53722i = (DragSortListView) rootView.findViewById(C8207R.id.listView);
        this.f53724k = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f53723j = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f53725l = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f53729p = rootView.findViewById(C8207R.id.vsWait);
        this.f53724k.setText("文件夹排序");
        this.f53723j.setVisibility(0);
        this.f53723j.setOnClickListener(this);
        this.f53725l.setVisibility(0);
        this.f53725l.setText("完成");
        this.f53725l.setOnClickListener(this);
    }

    /* renamed from: B9 */
    public final String m59250B9() {
        ArrayList<GroupFolder> arrayList = this.f53726m;
        if (arrayList == null || arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<GroupFolder> it = this.f53726m.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getId());
            sb2.append(",");
        }
        sb2.deleteCharAt(sb2.length() - 1);
        return sb2.toString();
    }

    /* renamed from: A9 */
    public final String m59249A9() {
        return AccountManager.m97946E().m97969F().getUid();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f53726m = new ArrayList<>();
        C15340b c15340b = new C15340b(getActivity(), this.f53726m);
        this.f53727n = c15340b;
        this.f53722i.setAdapter((ListAdapter) c15340b);
        this.f53722i.setDropListener(new C15339a());
        ArrayList parcelableArrayList = getArguments().getParcelableArrayList("folders");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            this.f53726m.addAll(parcelableArrayList);
            this.f53727n.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f53723j)) {
            getActivity().finish();
        } else if (v11.equals(this.f53725l)) {
            if (this.f53728o) {
                m59251z9();
            } else {
                getActivity().finish();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        this.f53721h = view;
        if (view == null) {
            View viewInflate = inflater.inflate(C8207R.layout.folder_sort_layout, (ViewGroup) null);
            this.f53721h = viewInflate;
            m59244C9(viewInflate);
        }
        ViewGroup viewGroup = (ViewGroup) this.f53721h.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f53721h);
        }
        View view2 = this.f53721h;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: z9 */
    public final void m59251z9() {
        getLoaderManager().destroyLoader(1);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87089hd(m59249A9(), m59250B9()));
        getLoaderManager().initLoader(1, bundle, new C15341c(this, null));
    }
}
