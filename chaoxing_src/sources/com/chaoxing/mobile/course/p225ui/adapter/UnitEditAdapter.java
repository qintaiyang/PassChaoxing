package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.UnitCourseItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UnitEditAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f40903a;

    /* renamed from: b */
    public List<UnitCourseItem> f40904b;

    /* renamed from: c */
    public InterfaceC11921g f40905c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$a */
    public class ViewOnClickListenerC11915a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40906a;

        public ViewOnClickListenerC11915a(final CourseUnit val$item) {
            this.f40906a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (UnitEditAdapter.this.f40905c != null) {
                UnitEditAdapter.this.f40905c.mo45172b(this.f40906a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$b */
    public class C11916b implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40908a;

        public C11916b(final CourseUnit val$item) {
            this.f40908a = val$item;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (UnitEditAdapter.this.f40905c != null) {
                UnitEditAdapter.this.f40905c.mo45171a(s11.toString(), this.f40908a);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$c */
    public class ViewOnClickListenerC11917c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C11920f f40910a;

        public ViewOnClickListenerC11917c(final C11920f val$holder) {
            this.f40910a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f40910a.f40917a.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$d */
    public class ViewOnClickListenerC11918d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C11920f f40912a;

        public ViewOnClickListenerC11918d(final C11920f val$holder) {
            this.f40912a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f40912a.f40917a.setFocusable(true);
            this.f40912a.f40917a.setFocusableInTouchMode(true);
            this.f40912a.f40917a.requestFocus();
            EditText editText = this.f40912a.f40917a;
            editText.setSelection(editText.length());
            C8162a.m31305e(this.f40912a.f40917a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$e */
    public class ViewOnFocusChangeListenerC11919e implements View.OnFocusChangeListener {

        /* renamed from: a */
        public final /* synthetic */ C11920f f40914a;

        /* renamed from: b */
        public final /* synthetic */ TextWatcher f40915b;

        public ViewOnFocusChangeListenerC11919e(final C11920f val$holder, final TextWatcher val$textWatcher) {
            this.f40914a = val$holder;
            this.f40915b = val$textWatcher;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (hasFocus) {
                this.f40914a.f40917a.addTextChangedListener(this.f40915b);
                this.f40914a.f40920d.setVisibility(0);
            } else {
                this.f40914a.f40917a.removeTextChangedListener(this.f40915b);
                this.f40914a.f40920d.setVisibility(8);
                C8162a.m31301a(this.f40914a.f40917a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$f */
    public class C11920f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public EditText f40917a;

        /* renamed from: b */
        public ImageView f40918b;

        /* renamed from: c */
        public ImageView f40919c;

        /* renamed from: d */
        public ImageView f40920d;

        public C11920f(View view) {
            super(view);
            this.f40917a = (EditText) view.findViewById(C8207R.id.tv_label);
            this.f40918b = (ImageView) view.findViewById(C8207R.id.iv_delete);
            this.f40919c = (ImageView) view.findViewById(C8207R.id.iv_sort);
            this.f40920d = (ImageView) view.findViewById(C8207R.id.iv_clear);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.UnitEditAdapter$g */
    public interface InterfaceC11921g {
        /* renamed from: a */
        void mo45171a(String newName, CourseUnit item);

        /* renamed from: b */
        void mo45172b(CourseUnit item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f40904b.size();
    }

    /* renamed from: o */
    public UnitCourseItem m45857o(int position) {
        return this.f40904b.get(position);
    }

    /* renamed from: p */
    public final void m45858p(C11920f holder, CourseUnit item) {
        holder.f40920d.setVisibility(8);
        holder.f40917a.setText(item.getUnitName());
        C11916b c11916b = new C11916b(item);
        holder.f40920d.setOnClickListener(new ViewOnClickListenerC11917c(holder));
        holder.f40917a.setFocusable(false);
        holder.f40917a.setOnClickListener(new ViewOnClickListenerC11918d(holder));
        holder.f40917a.setOnFocusChangeListener(new ViewOnFocusChangeListenerC11919e(holder, c11916b));
    }

    /* renamed from: q */
    public void m45859q(InterfaceC11921g itemOperationClickListener) {
        this.f40905c = itemOperationClickListener;
    }

    /* renamed from: r */
    public final void m45860r(C11920f holder, CourseUnit item, int position) {
        holder.f40919c.setVisibility(8);
        if (getItemCount() > 1) {
            holder.f40918b.setVisibility(0);
        } else {
            holder.f40918b.setVisibility(8);
        }
        holder.f40918b.setOnClickListener(new ViewOnClickListenerC11915a(item));
        m45858p(holder, item);
    }

    public UnitEditAdapter(Context context, List<UnitCourseItem> list) {
        this.f40903a = context;
        this.f40904b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        CourseUnit unit = m45857o(position).getUnit();
        if (holder instanceof C11920f) {
            m45860r((C11920f) holder, unit, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C11920f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.teach_course_edit_unit_item, parent, false));
    }
}
