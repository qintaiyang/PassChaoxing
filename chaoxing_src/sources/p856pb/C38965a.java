package p856pb;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38965a {

    /* renamed from: a */
    public Context f141935a;

    /* renamed from: b */
    public View f141936b;

    /* renamed from: c */
    public e f141937c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: pb.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f141938a;

        public a(final PopupWindow val$popupWindow) {
            this.f141938a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C38965a.this.f141937c != null) {
                C38965a.this.f141937c.mo25890a();
                this.f141938a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: pb.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f141940a;

        public b(final PopupWindow val$popupWindow) {
            this.f141940a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C38965a.this.f141937c != null) {
                C38965a.this.f141937c.mo25891b();
                this.f141940a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: pb.a$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f141942a;

        public c(final PopupWindow val$popupWindow) {
            this.f141942a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f141942a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: pb.a$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f141944a;

        public d(final PopupWindow val$popupWindow) {
            this.f141944a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f141944a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pb.a$e */
    public interface e {
        /* renamed from: a */
        void mo25890a();

        /* renamed from: b */
        void mo25891b();
    }

    /* renamed from: b */
    public void m158946b(e optionListener) {
        this.f141937c = optionListener;
    }

    /* renamed from: c */
    public void m158947c() {
        View viewInflate = LayoutInflater.from(this.f141935a).inflate(C8207R.layout.course_chapter_transfer_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_course_class);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tv_other);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tv_cancel);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlpop);
        textView.setOnClickListener(new a(popupWindow));
        textView2.setOnClickListener(new b(popupWindow));
        textView3.setOnClickListener(new c(popupWindow));
        viewFindViewById.setOnClickListener(new d(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(this.f141936b, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    public C38965a(Context context, View parentView) {
        this.f141935a = context;
        this.f141936b = parentView;
    }
}
