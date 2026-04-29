package cc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.C3179e;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.album.bean.AlbumFolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p573fc.C33040b;
import p573fc.InterfaceC33039a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: cc.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3179e {

    /* renamed from: a */
    public PopupWindow f3852a;

    /* renamed from: b */
    public a f3853b;

    /* renamed from: c */
    public d f3854c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: cc.e$a */
    public static class a extends RecyclerView.Adapter<c> {

        /* renamed from: a */
        public List<AlbumFolder> f3855a;

        /* renamed from: b */
        public InterfaceC42011a f3856b;

        /* renamed from: c */
        public InterfaceC33039a f3857c = new C33040b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: cc.e$a$a, reason: collision with other inner class name */
        public interface InterfaceC42011a {
            /* renamed from: a */
            void mo5439a(AlbumFolder albumFolder);
        }

        /* renamed from: q */
        public final void m5451q(int i11) {
            int i12 = 0;
            while (i12 < this.f3855a.size()) {
                this.f3855a.get(i12).setSelected(i11 == i12);
                i12++;
            }
            notifyDataSetChanged();
            InterfaceC42011a interfaceC42011a = this.f3856b;
            if (interfaceC42011a != null) {
                interfaceC42011a.mo5439a(this.f3855a.get(i11));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<AlbumFolder> list = this.f3855a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: o */
        public void m5449o(@NonNull c cVar, final int i11) {
            AlbumFolder albumFolder = this.f3855a.get(i11);
            cVar.f3861b.setText(albumFolder.getBucketName());
            cVar.f3862c.setText(String.valueOf(albumFolder.getAlbumCount()));
            cVar.f3863d.setVisibility(albumFolder.isSelected() ? 0 : 4);
            cVar.itemView.setSelected(albumFolder.isSelected());
            this.f3857c.mo134258b(cVar.f3860a.getContext(), cVar.f3860a, albumFolder.getCoverUri(), C7441R.drawable.cx_gallery_bg_no_pictures);
            cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: cc.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3179e.a.m5448n(this.f3850a, i11, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(C7441R.layout.cx_gallery_item_album_folder, viewGroup, false));
        }

        /* renamed from: r */
        public void m5452r(List<AlbumFolder> list) {
            this.f3855a = list;
            notifyDataSetChanged();
        }

        /* renamed from: s */
        public void m5453s(InterfaceC42011a interfaceC42011a) {
            this.f3856b = interfaceC42011a;
        }

        /* renamed from: n */
        public static /* synthetic */ void m5448n(a aVar, int i11, View view) {
            aVar.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            aVar.m5451q(i11);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            m5449o((c) viewHolder, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.e$d */
    public interface d {
        /* renamed from: a */
        void mo5454a(AlbumFolder albumFolder);

        void onDismiss();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.e$b */
    public static class b extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public Paint f3858a;

        /* renamed from: b */
        public int f3859b;

        public b(int i11, int i12) {
            this.f3859b = i11 <= 0 ? 2 : i11;
            Paint paint = new Paint(1);
            this.f3858a = paint;
            paint.setColor(i12);
            this.f3858a.setStyle(Paint.Style.FILL);
        }

        public final void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
            Canvas canvas2;
            int paddingLeft = recyclerView.getPaddingLeft();
            int measuredWidth = recyclerView.getMeasuredWidth() - recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = recyclerView.getChildAt(i11);
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                int i12 = this.f3859b + bottom;
                Paint paint = this.f3858a;
                if (paint != null) {
                    canvas2 = canvas;
                    canvas2.drawRect(paddingLeft, bottom, measuredWidth, i12, paint);
                } else {
                    canvas2 = canvas;
                }
                i11++;
                canvas = canvas2;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            rect.set(0, 0, 0, this.f3859b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.onDraw(canvas, recyclerView, state);
            drawHorizontal(canvas, recyclerView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.e$c */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f3860a;

        /* renamed from: b */
        public TextView f3861b;

        /* renamed from: c */
        public TextView f3862c;

        /* renamed from: d */
        public ImageView f3863d;

        public c(View view) {
            super(view);
            this.f3860a = (ImageView) view.findViewById(C7441R.id.iv_cover);
            this.f3861b = (TextView) view.findViewById(C7441R.id.tv_folder_name);
            this.f3862c = (TextView) view.findViewById(C7441R.id.tv_file_num);
            this.f3863d = (ImageView) view.findViewById(C7441R.id.iv_selected);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m5440a(C3179e c3179e) {
        d dVar = c3179e.f3854c;
        if (dVar != null) {
            dVar.onDismiss();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m5441b(C3179e c3179e, AlbumFolder albumFolder) {
        d dVar = c3179e.f3854c;
        if (dVar != null) {
            dVar.mo5454a(albumFolder);
        }
        c3179e.m5443d();
    }

    /* renamed from: d */
    public void m5443d() {
        PopupWindow popupWindow = this.f3852a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: e */
    public boolean m5444e() {
        PopupWindow popupWindow = this.f3852a;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: f */
    public void m5445f(List<AlbumFolder> list) {
        this.f3853b.m5452r(list);
    }

    /* renamed from: g */
    public void m5446g(d dVar) {
        this.f3854c = dVar;
    }

    /* renamed from: h */
    public void m5447h(View view) {
        PopupWindow popupWindow = this.f3852a;
        if (popupWindow != null) {
            popupWindow.showAsDropDown(view, 0, 0);
        }
    }

    public C3179e(Context context, int i11) {
        View viewInflate = LayoutInflater.from(context).inflate(C7441R.layout.cx_gallery_window_album_folder, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, i11);
        this.f3852a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#77000000")));
        this.f3852a.setFocusable(true);
        this.f3852a.setAnimationStyle(C7441R.style.cx_gallery_anim_popwindow);
        this.f3852a.setOutsideTouchable(true);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C7441R.id.rv_folder);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.addItemDecoration(new b((int) C6514d.m23592a(context, 0.5f), Color.parseColor("#e5e5e5")));
        recyclerView.setHasFixedSize(true);
        a aVar = new a();
        this.f3853b = aVar;
        recyclerView.setAdapter(aVar);
        this.f3853b.m5453s(new a.InterfaceC42011a() { // from class: cc.a
            @Override // cc.C3179e.a.InterfaceC42011a
            /* renamed from: a */
            public final void mo5439a(AlbumFolder albumFolder) {
                C3179e.m5441b(this.f3847a, albumFolder);
            }
        });
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: cc.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3179e.m5442c(this.f3848a, view);
            }
        });
        this.f3852a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: cc.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C3179e.m5440a(this.f3849a);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ void m5442c(C3179e c3179e, View view) {
        c3179e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c3179e.m5443d();
        NBSActionInstrumentation.onClickEventExit();
    }
}
