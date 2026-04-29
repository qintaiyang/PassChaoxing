package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.umeng.analytics.pro.C30777bt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHAKE_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23198n extends AbstractC22898a {

    /* renamed from: k */
    public SensorManager f85601k;

    /* renamed from: l */
    public Sensor f85602l;

    /* renamed from: m */
    public int f85603m;

    /* renamed from: n */
    public int f85604n;

    /* renamed from: o */
    public b f85605o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.n$b */
    public class b implements SensorEventListener {
        public b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            if (event.sensor.getType() == 1) {
                float[] fArr = event.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                if ((Math.abs(f11) > 17.0f || Math.abs(f12) > 17.0f || Math.abs(f13) > 17.0f) && C23198n.this.f85603m == 1 && C23198n.this.f85604n != 1) {
                    C23198n c23198n = C23198n.this;
                    c23198n.m91917r(c23198n.f84532c, C23198n.this.m93008K(1));
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    /* renamed from: M */
    private void m93007M(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("enable");
            this.f85603m = iOptInt;
            if (iOptInt == 1) {
                m93010N();
            } else {
                m93011O();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: K */
    public final String m93008K(int shakeState) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("shakeState", shakeState);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: L */
    public final void m93009L() {
        SensorManager sensorManager = (SensorManager) this.f84530a.getSystemService(C30777bt.f117979ac);
        this.f85601k = sensorManager;
        this.f85602l = sensorManager.getDefaultSensor(1);
    }

    /* renamed from: N */
    public final void m93010N() {
        if (this.f85605o == null) {
            this.f85605o = new b();
        }
        this.f85601k.registerListener(this.f85605o, this.f85602l, 3);
    }

    /* renamed from: O */
    public final void m93011O() {
        b bVar = this.f85605o;
        if (bVar != null) {
            this.f85601k.unregisterListener(bVar, this.f85602l);
            this.f85605o = null;
        }
    }

    public C23198n(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85604n = -1;
        m93009L();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93007M(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        super.mo91914o();
        this.f85604n = 1;
        m93011O();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: p */
    public void mo91915p() {
        super.mo91915p();
        this.f85604n = 0;
        m93010N();
    }
}
