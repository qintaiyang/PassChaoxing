package com.taobao.accs.p440ut.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.chaoxing.mobile.login.C16774n;
import com.iflytek.cloud.msc.module.z895z;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Monitor(module = "accs", monitorPoint = "netperformance")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NetPerformanceMonitor extends BaseMonitor {

    /* renamed from: a */
    private long f115094a;

    @Dimension
    public int accs_sdk_version;

    @Dimension
    public int accs_type;

    /* renamed from: b */
    private long f115095b;

    /* renamed from: c */
    private long f115096c;
    public long check_command_time;
    public long check_process_time;
    public long check_routing_ack_time;
    public long check_routing_msg_time;
    public long check_space_time;
    public long control_msg_time;

    /* renamed from: d */
    private long f115097d;
    public String data_id;
    public String device_id;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long distribute_to_service_time;

    /* renamed from: e */
    private long f115098e;

    @Dimension
    public int error_code;

    /* renamed from: f */
    private long f115099f;

    @Dimension
    public String fail_reasons;

    /* renamed from: g */
    private long f115100g;

    @Dimension
    public String host;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long in_queue_time;

    @Dimension
    public int msgType;
    public long real_to_bz_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long receive_accs_to_call_time;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long receive_agoo_to_call_time;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long receive_to_call_back_time;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long receive_to_distribute_time;

    @Dimension
    public String ret;

    @Dimension
    public int retry_times;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long send_to_receive_time;

    @Dimension
    public String service_id = "none";
    public long service_recv;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long service_to_recv_time;
    public long start_service;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long start_to_enter_queue_time;
    public long take_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long talk_to_send_time;
    public long thread_schedule_time;
    public long to_tnet_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long total_time;

    public void setFailReason(String str) {
        this.fail_reasons = str;
    }

    /* renamed from: a */
    private long m122460a(long j11, long j12) {
        if (j11 <= 0 || j12 <= 0) {
            return 0L;
        }
        return j12 - j11;
    }

    @Override // com.taobao.accs.utl.BaseMonitor, anet.channel.statist.StatObject
    public boolean beforeCommit() {
        if (this.real_to_bz_date == 0) {
            this.real_to_bz_date = this.f115097d;
        }
        this.accs_sdk_version = 221;
        this.total_time = m122460a(this.f115094a, this.real_to_bz_date);
        this.start_to_enter_queue_time = m122460a(this.f115094a, this.f115095b);
        this.in_queue_time = m122460a(this.f115095b, this.take_date);
        this.talk_to_send_time = m122460a(this.take_date, this.to_tnet_date);
        this.send_to_receive_time = m122460a(this.to_tnet_date, this.f115096c);
        this.receive_to_distribute_time = m122460a(this.f115096c, this.f115097d);
        this.distribute_to_service_time = m122460a(this.f115097d, this.start_service);
        this.service_to_recv_time = m122460a(this.start_service, this.service_recv);
        this.receive_to_call_back_time = m122460a(this.service_recv, this.real_to_bz_date);
        this.receive_accs_to_call_time = m122460a(this.f115098e, this.f115099f);
        this.receive_agoo_to_call_time = m122460a(this.f115098e, this.f115100g);
        if ("accs-impaas".equals(this.service_id)) {
            ALog.m122467e("pref", z895z.TAG_NETPERF, "dataid", this.data_id, "total_time", Long.valueOf(this.total_time), "before_queue", Long.valueOf(this.start_to_enter_queue_time), "in_queue", Long.valueOf(this.in_queue_time), "send", Long.valueOf(this.talk_to_send_time), "recv", Long.valueOf(this.send_to_receive_time), "distribute", Long.valueOf(this.receive_to_distribute_time), "startservice", Long.valueOf(this.distribute_to_service_time), "servicerecv", Long.valueOf(this.service_to_recv_time), "tobiz", Long.valueOf(this.receive_to_call_back_time));
        }
        return super.beforeCommit();
    }

    public void setConnType(int i11) {
        this.accs_type = i11;
    }

    public void setDataId(String str) {
        this.data_id = str;
    }

    public void setDeviceId(String str) {
        this.device_id = str;
    }

    public void setFailReason(int i11) {
        this.error_code = i11;
        if (i11 == -4) {
            setFailReason("msg too large");
            return;
        }
        if (i11 == -3) {
            setFailReason("service not available");
            return;
        }
        if (i11 == -2) {
            setFailReason("param error");
            return;
        }
        if (i11 == -1) {
            setFailReason("network fail");
        } else if (i11 != 200) {
            if (i11 != 300) {
                setFailReason(String.valueOf(i11));
            } else {
                setFailReason("app not bind");
            }
        }
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setMsgType(int i11) {
        this.msgType = i11;
    }

    public void setRet(boolean z11) {
        this.ret = z11 ? "y" : C16774n.f59671j;
    }

    public void setServiceId(String str) {
        this.service_id = str;
    }

    public void onEnterQueueData() {
        this.f115095b = System.currentTimeMillis();
    }

    public void onRecAck() {
        this.f115096c = System.currentTimeMillis();
    }

    public void onReceiveData() {
        this.f115098e = System.currentTimeMillis();
    }

    public void onSend() {
        this.f115094a = System.currentTimeMillis();
    }

    public void onSendData() {
        this.to_tnet_date = System.currentTimeMillis();
    }

    public void onTakeFromQueue() {
        this.take_date = System.currentTimeMillis();
    }

    public void onToAccsTime() {
        this.f115099f = System.currentTimeMillis();
    }

    public void onToAgooTime() {
        this.f115100g = System.currentTimeMillis();
    }

    public void onToBizDate() {
        this.f115097d = System.currentTimeMillis();
    }
}
