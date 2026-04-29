package com.chaoxing.reserveseat.p265ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.reserveseat.C23985R;
import com.chaoxing.reserveseat.model.ReserveInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyFinishReserveAdapter extends ArrayAdapter<ReserveInfo> {

    /* renamed from: c */
    public static int f90458c = C23985R.layout.item_my_finish_reserve;

    /* renamed from: a */
    public Context f90459a;

    /* renamed from: b */
    public LayoutInflater f90460b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReserveType {
        STATE_NOTEND(0),
        STATE_NORMALEND(1),
        STATE_CANCEL(2),
        STATE_BREACH(3),
        STATE_EARLYLEAVE(4);

        private int state;

        public int getState() {
            return this.state;
        }

        ReserveType(int i11) {
            this.state = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.ui.MyFinishReserveAdapter$a */
    public static class C24004a {

        /* renamed from: a */
        public TextView f90461a;

        /* renamed from: b */
        public TextView f90462b;

        /* renamed from: c */
        public TextView f90463c;

        /* renamed from: d */
        public TextView f90464d;

        /* renamed from: e */
        public final void m97868e(View view) {
            this.f90461a = (TextView) view.findViewById(C23985R.id.tvFinish_time);
            this.f90462b = (TextView) view.findViewById(C23985R.id.tvFinish_address);
            this.f90463c = (TextView) view.findViewById(C23985R.id.tvFinish_seat);
            this.f90464d = (TextView) view.findViewById(C23985R.id.tvFinish_status);
        }

        public C24004a(View view) {
            m97868e(view);
        }
    }

    public MyFinishReserveAdapter(Context context, List<ReserveInfo> list) {
        super(context, f90458c, list);
        this.f90459a = context;
        this.f90460b = LayoutInflater.from(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int i11, @Nullable View view, @NonNull ViewGroup viewGroup) {
        C24004a c24004a;
        if (view == null) {
            view = this.f90460b.inflate(f90458c, (ViewGroup) null);
            c24004a = new C24004a(view);
            view.setTag(c24004a);
        } else {
            c24004a = (C24004a) view.getTag();
        }
        ReserveInfo reserveInfo = (ReserveInfo) getItem(i11);
        c24004a.f90461a.setText(C24017a.m97927c(reserveInfo.getStime(), reserveInfo.getEtime()));
        c24004a.f90462b.setText(C24017a.m97925a(reserveInfo));
        c24004a.f90463c.setText(reserveInfo.getSnumber() + "");
        int endstate = reserveInfo.getEndstate();
        String string = this.f90459a.getString(C23985R.string.state_finish);
        if (endstate == ReserveType.STATE_NOTEND.getState()) {
            string = this.f90459a.getString(C23985R.string.state_start);
        } else if (endstate == ReserveType.STATE_NORMALEND.getState()) {
            string = this.f90459a.getString(C23985R.string.state_finish);
        } else if (endstate == ReserveType.STATE_CANCEL.getState()) {
            string = this.f90459a.getString(C23985R.string.state_cancel);
        } else if (endstate == ReserveType.STATE_BREACH.getState()) {
            string = this.f90459a.getString(C23985R.string.state_breach);
        } else if (endstate == ReserveType.STATE_EARLYLEAVE.getState()) {
            string = this.f90459a.getString(C23985R.string.state_finish_early);
        }
        c24004a.f90463c.setText(reserveInfo.getSnumber() + "");
        c24004a.f90464d.setText(string);
        return view;
    }
}
