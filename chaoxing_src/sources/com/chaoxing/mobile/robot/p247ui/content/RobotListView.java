package com.chaoxing.mobile.robot.p247ui.content;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.robot.bean.ContentEntity;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotListView extends BaseContentView {

    /* renamed from: a */
    public SwipeRecyclerView f80392a;

    /* renamed from: b */
    public RobotListAdapter f80393b;

    /* renamed from: c */
    public final List<ContentEntity> f80394c;

    public RobotListView(Context context) {
        this(context, null);
    }

    public RobotListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setData(List<ContentEntity> datas) {
        this.f80394c.clear();
        this.f80394c.addAll(datas);
        this.f80393b.notifyDataSetChanged();
    }

    public RobotListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f80394c = new ArrayList();
        m86235a();
    }

    /* renamed from: a */
    private void m86235a() {
        View.inflate(getContext(), C8207R.layout.view_robot_list_view, this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_robot);
        this.f80392a = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RobotListAdapter robotListAdapter = new RobotListAdapter(getContext(), this.f80394c);
        this.f80393b = robotListAdapter;
        this.f80392a.setAdapter(robotListAdapter);
    }
}
