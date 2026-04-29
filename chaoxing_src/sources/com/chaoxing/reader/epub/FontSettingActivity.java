package com.chaoxing.reader.epub;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.FontDownloadAdapter;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23883h;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.FontUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import mq.C37802a;
import mq.C37803b;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FontSettingActivity extends AppCompatActivity {

    /* renamed from: f */
    public static final String f87827f = "font_object_id";

    /* renamed from: g */
    public static final String f87828g = "success";

    /* renamed from: h */
    public static final String f87829h = "FontSettingActivity";

    /* renamed from: a */
    public final List<BookFont> f87830a = new ArrayList();

    /* renamed from: b */
    public FontDownloadAdapter f87831b;

    /* renamed from: c */
    public HandlerC23604b f87832c;

    /* renamed from: d */
    public View f87833d;

    /* renamed from: e */
    public String f87834e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.FontSettingActivity$a */
    public class C23603a implements Callback {
        public C23603a() {
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            if (response.body() != null) {
                FontSettingActivity.this.m95322i5(response.body().string());
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.FontSettingActivity$b */
    public static class HandlerC23604b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        WeakReference<FontSettingActivity> weakReference;

        public HandlerC23604b(FontSettingActivity activity) {
            this.weakReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            FontSettingActivity fontSettingActivity = this.weakReference.get();
            if (fontSettingActivity != null && !fontSettingActivity.isFinishing()) {
                List list = (List) msg.obj;
                if (!C23893r.m97227e(list)) {
                    fontSettingActivity.f87830a.clear();
                    fontSettingActivity.f87830a.addAll(list);
                    fontSettingActivity.m95318c5();
                    fontSettingActivity.f87831b.m95294u(fontSettingActivity.m95320f5());
                    fontSettingActivity.f87831b.notifyDataSetChanged();
                    fontSettingActivity.f87833d.setVisibility(8);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m95309O4(FontSettingActivity fontSettingActivity, int i11) {
        BookFont bookFont = fontSettingActivity.f87830a.get(i11);
        if (i11 == 0) {
            fontSettingActivity.m95324l5("");
        } else {
            fontSettingActivity.m95324l5(bookFont.getObjectId());
        }
    }

    /* renamed from: c5 */
    public final void m95318c5() {
        BookFont bookFont = new BookFont();
        bookFont.setName(getResources().getString(C23502R.string.lib_reader_default_font));
        this.f87830a.add(0, bookFont);
    }

    /* renamed from: f5 */
    public final int m95320f5() {
        if (!TextUtils.isEmpty(this.f87834e) && !C23893r.m97227e(this.f87830a)) {
            for (int i11 = 0; i11 < this.f87830a.size(); i11++) {
                if (this.f87834e.equals(this.f87830a.get(i11).getObjectId())) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* renamed from: i5 */
    public final void m95322i5(String json) {
        if (TextUtils.isEmpty(json)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(json);
            if (jSONObject.getString("msg").equals("success")) {
                String string = new JSONObject(jSONObject.getString("data")).getString("list");
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    BookFont bookFont = new BookFont();
                    bookFont.setDownloadLink(jSONObject2.getString("downloadLink"));
                    bookFont.setName(jSONObject2.getString("name"));
                    bookFont.setSuffix(jSONObject2.getString("suffix"));
                    bookFont.setId(jSONObject2.getInt("id"));
                    if (jSONObject2.has("image_2x")) {
                        bookFont.setImage_2x(jSONObject2.getString("image_2x"));
                    }
                    if (jSONObject2.has("image_3x")) {
                        bookFont.setImage_3x(jSONObject2.getString("image_3x"));
                    }
                    bookFont.setObjectId(jSONObject2.getString("objectId"));
                    bookFont.setFileSize(jSONObject2.getInt("fileSize"));
                    arrayList.add(bookFont);
                }
                FontUtil.m96842g(this, string);
                Message messageObtainMessage = this.f87832c.obtainMessage();
                messageObtainMessage.obj = arrayList;
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e11) {
            Log.e(f87829h, Log.getStackTraceString(e11));
        }
    }

    /* renamed from: j5 */
    public final void m95323j5(String json) {
        if (TextUtils.isEmpty(json)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(json);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                BookFont bookFont = new BookFont();
                bookFont.setDownloadLink(jSONObject.getString("downloadLink"));
                bookFont.setName(jSONObject.getString("name"));
                bookFont.setSuffix(jSONObject.getString("suffix"));
                bookFont.setId(jSONObject.getInt("id"));
                if (jSONObject.has("image_2x")) {
                    bookFont.setImage_2x(jSONObject.getString("image_2x"));
                }
                if (jSONObject.has("image_3x")) {
                    bookFont.setImage_3x(jSONObject.getString("image_3x"));
                }
                bookFont.setObjectId(jSONObject.getString("objectId"));
                bookFont.setFileSize(jSONObject.getInt("fileSize"));
                arrayList.add(bookFont);
            }
            Message messageObtainMessage = this.f87832c.obtainMessage();
            messageObtainMessage.obj = arrayList;
            messageObtainMessage.sendToTarget();
        } catch (Exception e11) {
            this.f87833d.setVisibility(8);
            Log.e(f87829h, Log.getStackTraceString(e11));
        }
    }

    /* renamed from: l5 */
    public final void m95324l5(String fontId) {
        Intent intent = new Intent();
        intent.putExtra("fontId", fontId);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: n5 */
    public final void m95325n5() {
        View viewFindViewById = findViewById(C23502R.id.place_holder_view);
        if (C23881f.m97043b(getApplicationContext())) {
            int iM97052k = C23881f.m97052k(getApplicationContext());
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, iM97052k);
            }
            layoutParams.height = iM97052k;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m95310Q4(FontSettingActivity fontSettingActivity, View view) {
        fontSettingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fontSettingActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h5 */
    private void m95317h5() {
        this.f87834e = getIntent().getStringExtra(f87827f);
        this.f87833d = findViewById(C23502R.id.pb_loading);
        this.f87832c = new HandlerC23604b(this);
        findViewById(C23502R.id.ib_left).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FontSettingActivity.m95310Q4(this.f88095a, view);
            }
        });
        ((TextView) findViewById(C23502R.id.tv_title)).setText(getResources().getString(C23502R.string.lib_reader_font_settings));
        m95325n5();
        RecyclerView recyclerView = (RecyclerView) findViewById(C23502R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        m95321g5();
        FontDownloadAdapter fontDownloadAdapter = new FontDownloadAdapter(this.f87830a, getResources().getDisplayMetrics().density);
        this.f87831b = fontDownloadAdapter;
        recyclerView.setAdapter(fontDownloadAdapter);
        this.f87831b.m95295v(new FontDownloadAdapter.InterfaceC23602c() { // from class: com.chaoxing.reader.epub.o1
            @Override // com.chaoxing.reader.epub.FontDownloadAdapter.InterfaceC23602c
            /* renamed from: a */
            public final void mo95308a(int i11) {
                FontSettingActivity.m95309O4(this.f88118a, i11);
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m95319e5() {
        if (C23883h.m97086g(this)) {
            this.f87833d.setVisibility(0);
            C37803b.m155472a().m155473b(C37802a.m155464a(CReader.get().getUserPuid(), 1, 100), new C23603a());
        }
    }

    /* renamed from: g5 */
    public final void m95321g5() {
        m95323j5(FontUtil.m96838c(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        C23881f.m97066y(this, false, false);
        super.onCreate(savedInstanceState);
        setContentView(C23502R.layout.lib_reader_font_settings);
        m95317h5();
        m95319e5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
