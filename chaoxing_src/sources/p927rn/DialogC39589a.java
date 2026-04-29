package p927rn;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rn.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC39589a extends Dialog implements View.OnClickListener, InterfaceC37621c {

    /* renamed from: a */
    public SwipeRecyclerView f143649a;

    /* renamed from: b */
    public b f143650b;

    /* renamed from: c */
    public TextView f143651c;

    /* renamed from: d */
    public List<c> f143652d;

    /* renamed from: e */
    public a f143653e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rn.a$a */
    public interface a {
        /* renamed from: a */
        void mo160016a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rn.a$b */
    public static class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public Context f143654a;

        /* renamed from: b */
        public List<c> f143655b;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<c> list = this.f143655b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int position) {
            return new d(LayoutInflater.from(this.f143654a).inflate(C8207R.layout.item_main_video_option, parent, false));
        }

        public b(Context context, List<c> optionList) {
            this.f143654a = context;
            this.f143655b = optionList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof d) {
                c cVar = this.f143655b.get(position);
                d dVar = (d) holder;
                dVar.f143658a.setImageResource(cVar.f143656a);
                dVar.f143659b.setText(cVar.f143657b);
            }
        }
    }

    public DialogC39589a(@NonNull Context context) {
        this(context, C8207R.style.StudyTheme_Dialog);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rn.a$c */
    public static class c {

        /* renamed from: a */
        @DrawableRes
        public int f143656a;

        /* renamed from: b */
        public String f143657b;

        public c(@DrawableRes int imageId, String title) {
            this.f143656a = imageId;
            this.f143657b = title;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rn.a$d */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f143658a;

        /* renamed from: b */
        public TextView f143659b;

        public d(@NonNull View itemView) {
            super(itemView);
            this.f143658a = (ImageView) itemView.findViewById(C8207R.id.iv_option);
            this.f143659b = (TextView) itemView.findViewById(C8207R.id.tv_option_title);
        }
    }

    public DialogC39589a(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        this.f143652d = new ArrayList();
    }

    /* renamed from: e */
    private void m160576e() {
        ((LinearLayout) findViewById(C8207R.id.ll_option_container)).setBackground(m160577b());
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_options);
        this.f143649a = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f143649a.setOnItemClickListener(this);
        b bVar = new b(getContext(), this.f143652d);
        this.f143650b = bVar;
        this.f143649a.setAdapter(bVar);
        TextView textView = (TextView) findViewById(C8207R.id.tv_option_cancel);
        this.f143651c = textView;
        textView.setBackground(m160578c());
        this.f143651c.setOnClickListener(this);
    }

    /* renamed from: b */
    public final Drawable m160577b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        float fM23592a = (int) C6514d.m23592a(getContext(), 10.0f);
        gradientDrawable.setCornerRadii(new float[]{fM23592a, fM23592a, fM23592a, fM23592a, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: c */
    public final Drawable m160578c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F5F6F8"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 28.0f));
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: f */
    public void m160579f(a listener) {
        this.f143653e = listener;
    }

    /* renamed from: d */
    private void m160575d() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        dismiss();
        a aVar = this.f143653e;
        if (aVar != null) {
            aVar.mo160016a(adapterPosition);
        }
    }

    /* renamed from: g */
    public void m160580g(List<c> optionItemList) {
        show();
        if (this.f143650b != null) {
            this.f143652d.clear();
            this.f143652d.addAll(optionItemList);
            this.f143650b.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tv_option_cancel) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.dialog_main_bottom_option);
        m160575d();
        m160576e();
    }
}
