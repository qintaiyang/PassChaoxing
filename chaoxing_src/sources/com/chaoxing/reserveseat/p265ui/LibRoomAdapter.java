package com.chaoxing.reserveseat.p265ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.LibraryRoom;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LibRoomAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f90449a;

    /* renamed from: b */
    public LayoutInflater f90450b;

    /* renamed from: c */
    public List<LibraryRoom> f90451c;

    /* renamed from: d */
    public InterfaceC24002b f90452d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reserveseat.ui.LibRoomAdapter$a */
    public class ViewOnClickListenerC24001a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LibraryRoom f90453a;

        public ViewOnClickListenerC24001a(LibraryRoom libraryRoom) {
            this.f90453a = libraryRoom;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (LibRoomAdapter.this.f90452d != null) {
                LibRoomAdapter.this.f90452d.mo97833a(this.f90453a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.LibRoomAdapter$b */
    public interface InterfaceC24002b {
        /* renamed from: a */
        void mo97833a(LibraryRoom libraryRoom);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.LibRoomAdapter$c */
    public static class C24003c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f90455a;

        /* renamed from: b */
        public TextView f90456b;

        /* renamed from: c */
        public View f90457c;

        public C24003c(View view) {
            super(view);
            this.f90455a = (TextView) view.findViewById(C23985R.id.tv_roomId);
            this.f90456b = (TextView) view.findViewById(C23985R.id.tv_enable_num);
            this.f90457c = view;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<LibraryRoom> list = this.f90451c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m97860o(InterfaceC24002b interfaceC24002b) {
        this.f90452d = interfaceC24002b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new C24003c(this.f90450b.inflate(C23985R.layout.item_room_view, (ViewGroup) null));
    }

    public LibRoomAdapter(Context context, List<LibraryRoom> list) {
        this.f90449a = context;
        this.f90450b = LayoutInflater.from(context);
        this.f90451c = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C24003c c24003c = (C24003c) viewHolder;
        LibraryRoom libraryRoom = this.f90451c.get(i11);
        c24003c.f90455a.setText(libraryRoom.getPosition() + libraryRoom.getRname());
        if (libraryRoom.getCanApmCount() > 0) {
            c24003c.f90457c.setBackgroundResource(C23985R.drawable.blue_solid_corner_0099ff);
            c24003c.f90456b.setText("可预约" + libraryRoom.getCanApmCount());
        } else {
            c24003c.f90457c.setBackgroundResource(C23985R.drawable.gray_solid_corner_bcbcbc);
            c24003c.f90456b.setText("预约已满");
        }
        c24003c.f90457c.setOnClickListener(new ViewOnClickListenerC24001a(libraryRoom));
    }
}
