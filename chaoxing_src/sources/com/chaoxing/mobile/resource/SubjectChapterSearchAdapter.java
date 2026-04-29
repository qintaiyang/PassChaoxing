package com.chaoxing.mobile.resource;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectChapterSearchAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f77233a;

    /* renamed from: b */
    public List<Chapter> f77234b;

    /* renamed from: c */
    public InterfaceC21049b f77235c;

    /* renamed from: d */
    public String f77236d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectChapterSearchAdapter$a */
    public class ViewOnClickListenerC21048a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f77237a;

        public ViewOnClickListenerC21048a(final Chapter val$chapter) {
            this.f77237a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SubjectChapterSearchAdapter.this.f77235c != null) {
                SubjectChapterSearchAdapter.this.f77235c.mo83037a(this.f77237a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectChapterSearchAdapter$b */
    public interface InterfaceC21049b {
        /* renamed from: a */
        void mo83037a(Chapter chapter);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectChapterSearchAdapter$c */
    public static class C21050c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f77239a;

        public C21050c(View itemView) {
            super(itemView);
            this.f77239a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Chapter> list = this.f77234b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m83035o(InterfaceC21049b clickListener) {
        this.f77235c = clickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C21050c(LayoutInflater.from(this.f77233a).inflate(C8207R.layout.item_subject_chapter_search, parent, false));
    }

    /* renamed from: p */
    public void m83036p(String searchKey) {
        if (searchKey == null) {
            searchKey = "";
        }
        this.f77236d = searchKey;
    }

    public SubjectChapterSearchAdapter(Context context, List<Chapter> chapters) {
        this.f77233a = context;
        this.f77234b = chapters;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int length;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C21050c c21050c = (C21050c) holder;
        Chapter chapter = this.f77234b.get(position);
        String name = chapter.getName();
        SpannableString spannableString = new SpannableString(name);
        int iIndexOf = name.indexOf(this.f77236d);
        String str = this.f77236d;
        if (str == null) {
            length = 0;
        } else {
            length = str.length();
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, length + iIndexOf, 33);
        c21050c.f77239a.setText(spannableString);
        c21050c.itemView.setOnClickListener(new ViewOnClickListenerC21048a(chapter));
    }
}
