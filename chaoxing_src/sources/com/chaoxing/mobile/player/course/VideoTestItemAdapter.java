package com.chaoxing.mobile.player.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.course.model.TestOptionItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoTestItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75546a;

    /* renamed from: b */
    public List<TestOptionItem> f75547b = new ArrayList();

    /* renamed from: c */
    public HashMap<Integer, Boolean> f75548c;

    /* renamed from: d */
    public String f75549d;

    /* renamed from: e */
    public InterfaceC20535b f75550e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.VideoTestItemAdapter$a */
    public class ViewOnClickListenerC20534a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f75551a;

        /* renamed from: b */
        public final /* synthetic */ int f75552b;

        /* renamed from: c */
        public final /* synthetic */ TestOptionItem f75553c;

        public ViewOnClickListenerC20534a(final boolean val$canChooseMore, final int val$selectedPosition, final TestOptionItem val$item) {
            this.f75551a = val$canChooseMore;
            this.f75552b = val$selectedPosition;
            this.f75553c = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean z11 = false;
            if (!this.f75551a) {
                VideoTestItemAdapter.this.m81319p();
                VideoTestItemAdapter.this.f75548c.put(Integer.valueOf(this.f75552b), Boolean.TRUE);
            } else {
                boolean zBooleanValue = VideoTestItemAdapter.this.f75548c.get(Integer.valueOf(this.f75552b)).booleanValue();
                VideoTestItemAdapter.this.f75548c.put(Integer.valueOf(this.f75552b), Boolean.valueOf(!zBooleanValue));
                if (zBooleanValue && VideoTestItemAdapter.this.f75550e != null) {
                    VideoTestItemAdapter.this.f75550e.mo81322a(this.f75552b, this.f75551a, this.f75553c);
                    z11 = true;
                }
            }
            VideoTestItemAdapter.this.notifyDataSetChanged();
            if (this.f75551a && z11) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (VideoTestItemAdapter.this.f75550e != null) {
                VideoTestItemAdapter.this.f75550e.mo81323b(this.f75552b, this.f75551a, this.f75553c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoTestItemAdapter$b */
    public interface InterfaceC20535b {
        /* renamed from: a */
        void mo81322a(int position, boolean isMoreChoose, TestOptionItem item);

        /* renamed from: b */
        void mo81323b(int position, boolean isMoreChoose, TestOptionItem item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoTestItemAdapter$c */
    public class C20536c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f75555a;

        public C20536c(View itemView) {
            super(itemView);
            this.f75555a = (CheckBox) itemView.findViewById(C8207R.id.cb_answer);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TestOptionItem> list = this.f75547b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20536c(LayoutInflater.from(this.f75546a).inflate(C8207R.layout.item_video_test, parent, false));
    }

    /* renamed from: p */
    public final void m81319p() {
        this.f75548c = new HashMap<>();
        for (int i11 = 0; i11 < this.f75547b.size(); i11++) {
            this.f75548c.put(Integer.valueOf(i11), Boolean.FALSE);
        }
    }

    /* renamed from: q */
    public void m81320q(List<TestOptionItem> options, String questionType) {
        this.f75547b.clear();
        if (options != null && !options.isEmpty()) {
            this.f75547b.addAll(options);
        }
        this.f75549d = questionType;
        m81319p();
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m81321r(InterfaceC20535b itemListener) {
        this.f75550e = itemListener;
    }

    public VideoTestItemAdapter(Context context) {
        this.f75546a = context;
        m81319p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        boolean z11;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20536c c20536c = (C20536c) holder;
        TestOptionItem testOptionItem = this.f75547b.get(position);
        if ("单选题".equals(this.f75549d)) {
            c20536c.f75555a.setButtonDrawable(C8207R.drawable.button_answer);
            c20536c.f75555a.setTextSize(2, 15.0f);
            c20536c.f75555a.setText(testOptionItem.getName() + "、" + testOptionItem.getDescription());
        } else {
            if ("多选题".equals(this.f75549d)) {
                c20536c.f75555a.setButtonDrawable(C8207R.drawable.checkbox_answer);
                c20536c.f75555a.setTextSize(2, 15.0f);
                c20536c.f75555a.setText(testOptionItem.getName() + "、" + testOptionItem.getDescription());
                z11 = true;
                c20536c.f75555a.setChecked(this.f75548c.get(Integer.valueOf(position)).booleanValue());
                c20536c.itemView.setOnClickListener(new ViewOnClickListenerC20534a(z11, position, testOptionItem));
            }
            if ("判断题".equals(this.f75549d)) {
                c20536c.f75555a.setButtonDrawable(C8207R.drawable.button_answer);
                c20536c.f75555a.setTextSize(2, 15.0f);
                c20536c.f75555a.setText(testOptionItem.getName() + "、" + testOptionItem.getDescription());
            }
        }
        z11 = false;
        c20536c.f75555a.setChecked(this.f75548c.get(Integer.valueOf(position)).booleanValue());
        c20536c.itemView.setOnClickListener(new ViewOnClickListenerC20534a(z11, position, testOptionItem));
    }
}
