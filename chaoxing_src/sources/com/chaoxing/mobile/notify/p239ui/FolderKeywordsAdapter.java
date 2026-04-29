package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.bean.NoticeFilter;
import com.chaoxing.mobile.notify.p239ui.FolderKeywordsAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderKeywordsAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public final Context f70213a;

    /* renamed from: b */
    public final List<NoticeFilter> f70214b;

    /* renamed from: c */
    public InterfaceC19199b f70215c;

    /* renamed from: d */
    public View f70216d;

    /* renamed from: e */
    public View f70217e;

    /* renamed from: h */
    public boolean f70220h;

    /* renamed from: f */
    public final int f70218f = 0;

    /* renamed from: g */
    public final int f70219g = 1;

    /* renamed from: i */
    public int f70221i = 3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.FolderKeywordsAdapter$a */
    public class C19198a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f70222a;

        /* renamed from: b */
        public TextView f70223b;

        /* renamed from: c */
        public ImageView f70224c;

        /* renamed from: d */
        public ImageView f70225d;

        /* renamed from: e */
        public ImageView f70226e;

        /* renamed from: f */
        public TextView f70227f;

        /* renamed from: g */
        public TextView f70228g;

        /* renamed from: h */
        public ImageView f70229h;

        /* renamed from: i */
        public ImageView f70230i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.FolderKeywordsAdapter$a$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeFilter f70232a;

            /* renamed from: b */
            public final /* synthetic */ int f70233b;

            public a(final NoticeFilter val$info, final int val$position) {
                this.f70232a = val$info;
                this.f70233b = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (FolderKeywordsAdapter.this.f70215c != null) {
                    FolderKeywordsAdapter.this.f70215c.mo75631a(this.f70232a, this.f70233b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.FolderKeywordsAdapter$a$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeFilter f70235a;

            /* renamed from: b */
            public final /* synthetic */ int f70236b;

            public b(final NoticeFilter val$info, final int val$position) {
                this.f70235a = val$info;
                this.f70236b = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (FolderKeywordsAdapter.this.f70215c != null) {
                    FolderKeywordsAdapter.this.f70215c.mo75632b(this.f70235a, this.f70236b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C19198a(@NonNull View itemView) {
            super(itemView);
            if (itemView == FolderKeywordsAdapter.this.f70216d) {
                this.f70222a = (TextView) itemView.findViewById(C8207R.id.tvKeyword);
                this.f70223b = (TextView) itemView.findViewById(C8207R.id.tvContain);
                this.f70224c = (ImageView) itemView.findViewById(C8207R.id.ivEdit);
                this.f70225d = (ImageView) itemView.findViewById(C8207R.id.ivDelete);
                return;
            }
            this.f70226e = (ImageView) itemView.findViewById(C8207R.id.ivCondition);
            this.f70227f = (TextView) itemView.findViewById(C8207R.id.tvKeyword);
            this.f70228g = (TextView) itemView.findViewById(C8207R.id.tvContain);
            this.f70229h = (ImageView) itemView.findViewById(C8207R.id.ivEdit);
            this.f70230i = (ImageView) itemView.findViewById(C8207R.id.ivDelete);
        }

        /* renamed from: l */
        public void m75630l(final NoticeFilter info, final int position) {
            Context context;
            int i11;
            Context context2;
            int i12;
            if (position == 0) {
                this.f70222a.setText(info.getKeyword());
                TextView textView = this.f70223b;
                if (info.getKeywordType() == 0) {
                    context2 = FolderKeywordsAdapter.this.f70213a;
                    i12 = C8207R.string.notice_include;
                } else {
                    context2 = FolderKeywordsAdapter.this.f70213a;
                    i12 = C8207R.string.notice_exclude;
                }
                textView.setText(context2.getString(i12));
                this.f70224c.setOnClickListener(new a(info, position));
                this.f70225d.setOnClickListener(new b(info, position));
                return;
            }
            if (info.getLogic() == 0) {
                this.f70226e.setBackground(FolderKeywordsAdapter.this.f70213a.getResources().getDrawable(C8207R.drawable.icon_condition_and));
            } else {
                this.f70226e.setBackground(FolderKeywordsAdapter.this.f70213a.getResources().getDrawable(C8207R.drawable.icon_condition_or));
            }
            this.f70227f.setText(info.getKeyword());
            TextView textView2 = this.f70228g;
            if (info.getKeywordType() == 0) {
                context = FolderKeywordsAdapter.this.f70213a;
                i11 = C8207R.string.notice_include;
            } else {
                context = FolderKeywordsAdapter.this.f70213a;
                i11 = C8207R.string.notice_exclude;
            }
            textView2.setText(context.getString(i11));
            this.f70229h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FolderKeywordsAdapter.C19198a.m75629k(this.f71927a, info, position, view);
                }
            });
            this.f70230i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FolderKeywordsAdapter.C19198a.m75628j(this.f71938a, info, position, view);
                }
            });
        }

        /* renamed from: j */
        public static /* synthetic */ void m75628j(C19198a c19198a, NoticeFilter noticeFilter, int i11, View view) {
            c19198a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (FolderKeywordsAdapter.this.f70215c != null) {
                FolderKeywordsAdapter.this.f70215c.mo75632b(noticeFilter, i11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: k */
        public static /* synthetic */ void m75629k(C19198a c19198a, NoticeFilter noticeFilter, int i11, View view) {
            c19198a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (FolderKeywordsAdapter.this.f70215c != null) {
                FolderKeywordsAdapter.this.f70215c.mo75631a(noticeFilter, i11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.FolderKeywordsAdapter$b */
    public interface InterfaceC19199b {
        /* renamed from: a */
        void mo75631a(NoticeFilter info, int position);

        /* renamed from: b */
        void mo75632b(NoticeFilter info, int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 0) {
            this.f70216d = LayoutInflater.from(this.f70213a).inflate(C8207R.layout.item_notice_ffirst_folder_keywords, parent, false);
            return new C19198a(this.f70216d);
        }
        this.f70217e = LayoutInflater.from(this.f70213a).inflate(C8207R.layout.item_notice_folder_keywords, parent, false);
        return new C19198a(this.f70217e);
    }

    /* renamed from: s */
    public void m75627s(boolean isShowOnlyThree) {
        m75626r(isShowOnlyThree, 3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<NoticeFilter> list = this.f70214b;
        if (list == null) {
            return 0;
        }
        boolean z11 = this.f70220h;
        int size = list.size();
        return z11 ? Math.min(size, this.f70221i) : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    /* renamed from: q */
    public void m75625q(InterfaceC19199b onItemClickListener) {
        this.f70215c = onItemClickListener;
    }

    /* renamed from: r */
    public void m75626r(boolean isShowOnlyThree, int count) {
        this.f70220h = isShowOnlyThree;
        this.f70221i = count;
    }

    public FolderKeywordsAdapter(Context context, List<NoticeFilter> dataList) {
        this.f70213a = context;
        this.f70214b = dataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((C19198a) holder).m75630l(this.f70214b.get(position), position);
    }
}
