package com.chaoxing.mobile.robot.p247ui;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.robot.bean.ContentEntity;
import com.chaoxing.mobile.robot.bean.ResultEntity;
import com.chaoxing.mobile.robot.bean.RobotEntity;
import com.chaoxing.mobile.robot.p247ui.C21817i;
import com.chaoxing.mobile.robot.p247ui.content.RobotCoverView;
import com.chaoxing.mobile.robot.p247ui.content.RobotListView;
import com.chaoxing.mobile.robot.p247ui.content.RobotTextView;
import java.util.List;
import p1090xl.C41428a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.robot.ui.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21816h {

    /* renamed from: a */
    public Context f80404a;

    /* renamed from: b */
    public RelativeLayout f80405b;

    /* renamed from: a */
    public final void m86253a(List<ContentEntity> contents) {
        this.f80405b.removeAllViews();
        RobotListView robotListView = new RobotListView(this.f80404a);
        this.f80405b.addView(robotListView);
        robotListView.setData(contents);
    }

    /* renamed from: b */
    public final void m86254b(List<ContentEntity> contents) {
        if (contents == null || contents.size() <= 0) {
            return;
        }
        ContentEntity contentEntity = contents.get(0);
        m86259g(contentEntity.getContentTitle());
        C41428a.m167732a(this.f80404a, contentEntity.getContentUrl());
    }

    /* renamed from: c */
    public void m86255c() {
        this.f80405b.removeAllViews();
        this.f80405b.addView(new RobotCoverView(this.f80404a));
    }

    /* renamed from: d */
    public final void m86256d(String dataType, List<ContentEntity> contents) {
        if ("event".equals(dataType) || "text".equals(dataType)) {
            m86253a(contents);
        } else if (C21817i.c.f80412c.equals(dataType) || C21817i.c.f80413d.equals(dataType)) {
            m86254b(contents);
        }
    }

    /* renamed from: e */
    public void m86257e(RobotEntity entity) {
        ResultEntity result;
        List<ContentEntity> data;
        if (entity == null || (result = entity.getResult()) == null) {
            return;
        }
        String dataType = result.getDataType();
        if (TextUtils.isEmpty(dataType) || (data = result.getData()) == null) {
            return;
        }
        m86256d(dataType, data);
    }

    /* renamed from: f */
    public void m86258f(int resId) {
        this.f80405b.removeAllViews();
        RobotTextView robotTextView = new RobotTextView(this.f80404a);
        robotTextView.m86237b(resId);
        this.f80405b.addView(robotTextView);
    }

    /* renamed from: g */
    public void m86259g(String content) {
        this.f80405b.removeAllViews();
        RobotTextView robotTextView = new RobotTextView(this.f80404a);
        robotTextView.m86238c(content);
        this.f80405b.addView(robotTextView);
    }

    /* renamed from: h */
    public void m86260h() {
        this.f80405b.removeAllViews();
    }

    public C21816h(Context context, RelativeLayout contentContainer) {
        this.f80404a = context;
        this.f80405b = contentContainer;
    }
}
