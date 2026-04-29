package com.chaoxing.mobile.group.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.group.bean.BaseTopChooseClassItem;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.CourseGroupClassSearchActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.settings.C22002o;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTopicListTitleBarDialog<T extends BaseTopChooseClassItem> extends Dialog {

    /* renamed from: i */
    public static final int f56951i = 36929;

    /* renamed from: a */
    public RecyclerView f56952a;

    /* renamed from: b */
    public List<T> f56953b;

    /* renamed from: c */
    public Context f56954c;

    /* renamed from: d */
    public CourseTopicListTitleBarDialog<T>.C15975f f56955d;

    /* renamed from: e */
    public boolean f56956e;

    /* renamed from: f */
    public int f56957f;

    /* renamed from: g */
    public String f56958g;

    /* renamed from: h */
    public InterfaceC15974e f56959h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$a */
    public class ViewOnClickListenerC15970a implements View.OnClickListener {
        public ViewOnClickListenerC15970a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseTopicListTitleBarDialog.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$b */
    public class ViewOnClickListenerC15971b implements View.OnClickListener {
        public ViewOnClickListenerC15971b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseTopicListTitleBarDialog.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$c */
    public class ViewOnClickListenerC15972c implements View.OnClickListener {
        public ViewOnClickListenerC15972c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseTopicListTitleBarDialog.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$d */
    public class ViewOnClickListenerC15973d implements View.OnClickListener {
        public ViewOnClickListenerC15973d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseTopicListTitleBarDialog.this.m61816i();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$e */
    public interface InterfaceC15974e<T> {
        /* renamed from: a */
        void mo49479a(T item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$f */
    public class C15975f extends BaseArrayRecyclerViewAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog$f$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ BaseTopChooseClassItem f56967a;

            public a(final BaseTopChooseClassItem val$item) {
                this.f56967a = val$item;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CourseTopicListTitleBarDialog.this.m61818k(this.f56967a);
                if (CourseTopicListTitleBarDialog.this.f56959h != null) {
                    CourseTopicListTitleBarDialog.this.f56959h.mo49479a(this.f56967a);
                }
                CourseTopicListTitleBarDialog.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15975f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
        /* renamed from: u */
        public int mo26339u(int position) {
            return 0;
        }

        public /* synthetic */ C15975f(CourseTopicListTitleBarDialog courseTopicListTitleBarDialog, ViewOnClickListenerC15970a viewOnClickListenerC15970a) {
            this();
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
        /* renamed from: r */
        public int mo26338r() {
            return CourseTopicListTitleBarDialog.this.f56953b.size();
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
        /* renamed from: x */
        public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) {
            BaseTopChooseClassItem baseTopChooseClassItem = (BaseTopChooseClassItem) CourseTopicListTitleBarDialog.this.f56953b.get(position);
            if (baseTopChooseClassItem == null) {
                return;
            }
            TextView textView = ((SelectClassViewHolder) holder).f56960a;
            textView.setText(baseTopChooseClassItem.getbName());
            if (baseTopChooseClassItem.isSelect()) {
                textView.setTextColor(CourseTopicListTitleBarDialog.this.f56954c.getResources().getColor(C8207R.color.blue_0099ff));
            } else {
                textView.setTextColor(CourseTopicListTitleBarDialog.this.f56954c.getResources().getColor(C8207R.color.color_333333));
            }
            textView.setOnClickListener(new a(baseTopChooseClassItem));
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
        /* renamed from: y */
        public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
            return new SelectClassViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_top_select_class, (ViewGroup) null));
        }
    }

    public CourseTopicListTitleBarDialog(@NonNull Context context) {
        this(context, 0);
    }

    /* renamed from: e */
    public void m61813e(List<T> clazzs) {
        if (C33960f.m137141q(clazzs)) {
            this.f56953b.addAll(clazzs);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SelectClassViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f56960a;

        /* renamed from: b */
        public View f56961b;

        public SelectClassViewHolder(View itemView) {
            super(itemView);
            this.f56961b = itemView;
            this.f56960a = (TextView) itemView.findViewById(C8207R.id.tvName);
        }
    }

    public CourseTopicListTitleBarDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        this.f56953b = new ArrayList();
        this.f56956e = true;
        this.f56957f = 36929;
        this.f56954c = context;
    }

    /* renamed from: h */
    public static CourseGroupClassItem m61812h(String courseId, int role) {
        CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
        courseGroupClassItem.setName(C8104e.m30969l().m30979m().getResources().getString(C8207R.string.all_class));
        courseGroupClassItem.setbId(-1);
        courseGroupClassItem.setbName(C8104e.m30969l().m30979m().getResources().getString(C8207R.string.all_class));
        courseGroupClassItem.setCourseId(courseId);
        courseGroupClassItem.setRule(role);
        courseGroupClassItem.setClassId("-1");
        return courseGroupClassItem;
    }

    /* renamed from: f */
    public final void m61814f(List<T> clazzs) {
        T t11;
        if (clazzs == null || clazzs.isEmpty() || (t11 = clazzs.get(0)) == null || !(t11 instanceof CourseGroupClassItem)) {
            return;
        }
        CourseGroupClassItem courseGroupClassItem = (CourseGroupClassItem) t11;
        this.f56953b.add(m61812h(courseGroupClassItem.getCourseId(), courseGroupClassItem.getRule()));
    }

    /* renamed from: g */
    public final ArrayList<T> m61815g() {
        ArrayList<T> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < this.f56953b.size(); i11++) {
            T t11 = this.f56953b.get(i11);
            if (t11 == null || !(t11 instanceof CourseGroupClassItem) || !C26117w.m106852d(((CourseGroupClassItem) t11).getClassId(), "-1")) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public void m61817j(Intent data) {
        BaseTopChooseClassItem baseTopChooseClassItem;
        InterfaceC15974e interfaceC15974e;
        if (data == null || (baseTopChooseClassItem = (BaseTopChooseClassItem) data.getParcelableExtra("selectClass")) == null || (interfaceC15974e = this.f56959h) == null) {
            return;
        }
        interfaceC15974e.mo49479a(baseTopChooseClassItem);
    }

    /* renamed from: k */
    public void m61818k(T item) {
        if (this.f56953b.isEmpty() || item == null) {
            return;
        }
        for (T t11 : this.f56953b) {
            if (t11.getbId() == item.getbId()) {
                t11.setSelect(true);
            } else {
                t11.setSelect(false);
            }
        }
    }

    /* renamed from: l */
    public void m61819l(List<T> clazzs) {
        this.f56953b.clear();
        m61814f(clazzs);
        if (C33960f.m137141q(clazzs)) {
            this.f56953b.addAll(clazzs);
        }
    }

    /* renamed from: m */
    public void m61820m(InterfaceC15974e onClassSelectListener) {
        this.f56959h = onClassSelectListener;
    }

    /* renamed from: n */
    public void m61821n(int searchClassRequestCode) {
        this.f56957f = searchClassRequestCode;
    }

    /* renamed from: o */
    public void m61822o(String searchKeyWord) {
        this.f56958g = searchKeyWord;
    }

    /* renamed from: p */
    public void m61823p(boolean showSearch) {
        this.f56956e = showSearch;
    }

    /* renamed from: i */
    public final void m61816i() {
        ArrayList<T> arrayListM61815g = m61815g();
        Intent intent = new Intent(getContext(), (Class<?>) CourseGroupClassSearchActivity.class);
        intent.putParcelableArrayListExtra("classInfos", arrayListM61815g);
        Context context = this.f56954c;
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, this.f56957f);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.dialog_course_topiclist);
        m61824q();
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.gvClass);
        this.f56952a = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f56954c, 3));
        findViewById(C8207R.id.topBarView).setOnClickListener(new ViewOnClickListenerC15970a());
        findViewById(C8207R.id.view).setOnClickListener(new ViewOnClickListenerC15971b());
        findViewById(C8207R.id.llContainer).setOnClickListener(new ViewOnClickListenerC15972c());
        this.f56955d = new C15975f(this, null);
        if (this.f56956e) {
            View viewInflate = LayoutInflater.from(this.f56954c).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            SearchBar searchBar = (SearchBar) viewInflate.findViewById(C8207R.id.searchBar);
            if (!C26117w.m106867s(this.f56958g)) {
                searchBar.setSearchText(this.f56958g);
            } else {
                searchBar.setSearchText(C8207R.string.class_group_search_hint);
            }
            searchBar.m87454d((int) C6514d.m23592a(this.f56954c, 10.0f), (int) C6514d.m23592a(this.f56954c, 4.0f), (int) C6514d.m23592a(this.f56954c, 9.0f), (int) C6514d.m23592a(this.f56954c, 4.0f));
            viewInflate.setOnClickListener(new ViewOnClickListenerC15973d());
            this.f56955d.m47210q(viewInflate);
        }
        this.f56952a.setAdapter(this.f56955d);
    }

    /* renamed from: q */
    public final void m61824q() {
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else if (C22002o.m87784a().m87790f(getContext())) {
            C8163b.m31317j(getWindow(), -16777216, false);
        } else {
            C8163b.m31317j(getWindow(), -1, true);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
