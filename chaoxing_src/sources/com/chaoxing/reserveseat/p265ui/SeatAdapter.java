package com.chaoxing.reserveseat.p265ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.Seat;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SeatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f90527a;

    /* renamed from: b */
    public LayoutInflater f90528b;

    /* renamed from: c */
    public List<Seat> f90529c;

    /* renamed from: d */
    public List<Seat> f90530d;

    /* renamed from: e */
    public InterfaceC24015b f90531e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reserveseat.ui.SeatAdapter$a */
    public class ViewOnClickListenerC24014a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Seat f90532a;

        public ViewOnClickListenerC24014a(Seat seat) {
            this.f90532a = seat;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (SeatAdapter.this.f90531e != null) {
                SeatAdapter.this.f90531e.mo97918a(this.f90532a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.SeatAdapter$b */
    public interface InterfaceC24015b {
        /* renamed from: a */
        void mo97918a(Seat seat);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.SeatAdapter$c */
    public static class C24016c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f90534a;

        /* renamed from: b */
        public TextView f90535b;

        public C24016c(View view) {
            super(view);
            this.f90534a = view;
            this.f90535b = (TextView) view.findViewById(C23985R.id.tvSeatNo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Seat> list = this.f90529c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new C24016c(this.f90528b.inflate(C23985R.layout.item_seat_view, (ViewGroup) null));
    }

    /* renamed from: p */
    public InterfaceC24015b m97922p() {
        return this.f90531e;
    }

    /* renamed from: q */
    public void m97923q(InterfaceC24015b interfaceC24015b) {
        this.f90531e = interfaceC24015b;
    }

    public SeatAdapter(Context context, List<Seat> list, List<Seat> list2) {
        this.f90527a = context;
        this.f90528b = LayoutInflater.from(context);
        this.f90529c = list;
        this.f90530d = list2;
    }

    /* renamed from: o */
    public final boolean m97921o(List<Seat> list, Seat seat) {
        Iterator<Seat> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getSid() == seat.getSid()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C24016c c24016c = (C24016c) viewHolder;
        Seat seat = this.f90529c.get(i11);
        c24016c.f90535b.setText(seat.getSnumber() + "");
        if (seat.getEnable() == 0) {
            c24016c.f90535b.setBackgroundResource(C23985R.drawable.seat_unselect);
        } else if (m97921o(this.f90530d, seat)) {
            c24016c.f90535b.setBackgroundResource(C23985R.drawable.seat_selected);
        } else {
            c24016c.f90535b.setBackgroundResource(C23985R.drawable.seat_selectable);
        }
        c24016c.f90535b.setOnClickListener(new ViewOnClickListenerC24014a(seat));
    }
}
