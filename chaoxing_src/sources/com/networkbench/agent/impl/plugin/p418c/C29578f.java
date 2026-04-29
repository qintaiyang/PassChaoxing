package com.networkbench.agent.impl.plugin.p418c;

import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import com.networkbench.agent.impl.harvest.NBSUploadDataInterface;
import com.networkbench.agent.impl.harvest.p406a.C29412e;
import com.networkbench.agent.impl.harvest.p406a.C29418k;
import com.networkbench.agent.impl.logtrack.SendLogRunnable;
import com.networkbench.agent.impl.util.C29679ad;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p427a.C29673g;
import com.taobao.accs.common.Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import l30.C37317b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29578f extends SendLogRunnable implements NBSUploadDataInterface {

    /* renamed from: a */
    private static final String f111653a = "NBSAgent.LogTrackSendLogRunnable";

    /* renamed from: b */
    private static final String f111654b = ".copy";

    /* renamed from: c */
    private C29418k f111655c;

    /* renamed from: d */
    private InitUrlConnection f111656d;

    /* renamed from: e */
    private String f111657e;

    /* renamed from: f */
    private String f111658f;

    /* renamed from: g */
    private List<String> f111659g;

    /* renamed from: h */
    private int f111660h;

    /* renamed from: b */
    private boolean m118946b(File file) {
        ByteArrayOutputStream byteArrayOutputStream;
        Closeable closeable = null;
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i11);
                        }
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray == null) {
                            byteArray = new byte[0];
                        }
                        String strM119543a = "";
                        if (byteArray.length != 0) {
                            if (C29705p.m119822v().f112239C) {
                                strM119543a = C29682ag.m119619b(C29673g.m119413a(byteArray)).toUpperCase();
                            } else {
                                strM119543a = C29679ad.m119543a(byteArray);
                                Logger.debug(f111653a, "not sm bodyAbstract:" + strM119543a);
                            }
                        }
                        boolean zM118942a = m118942a(m118943a(m118944b(file.getName()), byteArray, m118939a(file.getName(), strM119543a)));
                        m118941a(fileInputStream);
                        m118941a(byteArrayOutputStream);
                        return zM118942a;
                    } catch (FileNotFoundException e11) {
                        e = e11;
                        closeable = fileInputStream;
                        Logger.error(f111653a, "doSendFileByAction error", e);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = fileInputStream;
                        Logger.error(f111653a, "doSendFileByAction error", th);
                        return false;
                    }
                } catch (FileNotFoundException e12) {
                    e = e12;
                    byteArrayOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
            } finally {
                m118941a(closeable);
                m118941a(byteArrayOutputStream);
            }
        } catch (FileNotFoundException e13) {
            e = e13;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: a */
    public void m118949a(String[] strArr) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
            for (String str : strArr) {
                String string = Long.toString(simpleDateFormat.parse(str).getTime());
                Logger.debug(f111653a, "add file " + string);
                this.f111659g.add(string);
            }
        } catch (Throwable th2) {
            Logger.error(f111653a, "parse date error", th2);
        }
    }

    /* renamed from: c */
    private void m118947c(byte[] bArr) {
        if (bArr != null) {
            try {
                if (new JSONObject(new String(bArr)).getJSONObject("result").getInt(Constants.KEY_ERROR_CODE) == 465) {
                    Harvest.getInstance().getHarvester().immediatelyInitMobileAgent();
                }
            } catch (Throwable th2) {
                Logger.debug(f111653a, "response data error:", th2);
            }
        }
    }

    public C29578f(C29418k c29418k, String str, String str2, String str3, String str4, String str5, String[] strArr) {
        String str6;
        this.f111655c = c29418k;
        this.f111656d = new InitUrlConnection(str, str2, str3);
        if (str4 == null) {
            str6 = "";
        } else {
            str6 = str4;
        }
        this.f111657e = str6;
        this.f111658f = (str5 != null ? str5 : "").toUpperCase();
        this.f111659g = new ArrayList();
        m118949a(strArr);
        Logger.debug(f111653a, "taskId is:" + str4 + ", secretKey is:" + str5);
    }

    @Override // com.networkbench.agent.impl.harvest.NBSUploadDataInterface
    public boolean isEnableUpload() {
        return C29705p.m119822v().m119869aF();
    }

    @Override // com.networkbench.agent.impl.logtrack.SendLogRunnable
    public void sendLog(File file) throws IOException {
        boolean zM118946b;
        if (isEnableUpload()) {
            zM118946b = m118946b(file);
        } else {
            zM118946b = false;
        }
        Logger.debug(f111653a, "upload log file result is：" + zM118946b + ", logFileName:" + file.getName());
        finish();
        if (file.getName().contains(".copy")) {
            if (zM118946b) {
                C29682ag.m119600a(file.length(), m118938a(file));
            }
            file.delete();
        } else if (zM118946b) {
            file.delete();
        }
    }

    /* renamed from: a */
    private String m118938a(File file) {
        String str = file.getParent() + File.separator + m118948a(file.getName());
        Logger.debug(f111653a, "real src path is:" + str);
        return str;
    }

    /* renamed from: a */
    private HashMap<String, String> m118939a(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("X-Task-Id", this.f111657e);
        if (C29705p.m119822v().f112239C) {
            map.put(C29412e.f111115a, this.f111658f.toUpperCase());
            Logger.debug(f111653a, "sm encrypt key is: " + this.f111658f);
        } else {
            map.put("SecretKey", this.f111658f);
            Logger.debug(f111653a, "log secretKey not encrypt");
        }
        map.put(ConfigurationName.BODY_ABSTRACT, str2);
        map.put("X-File-Date", m118948a(str));
        return map;
    }

    /* renamed from: a */
    public String m118948a(String str) {
        String[] strArrSplit;
        return (!str.contains(".copy") || (strArrSplit = str.split(".copy")) == null || strArrSplit.length <= 0) ? str : strArrSplit[0];
    }

    /* renamed from: a */
    private void m118941a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                Logger.error(f111653a, "closeStream failed", th2);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: a */
    private byte[] m118943a(java.lang.String r9, byte[] r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.networkbench.agent.impl.plugin.p418c.C29578f.m118943a(java.lang.String, byte[], java.util.Map):byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m118944b(String str) {
        int i11;
        String strM118948a = m118948a(str);
        if (strM118948a == null) {
            Logger.error(f111653a, "error formatLogFile is null");
            return "";
        }
        if (this.f111659g.size() > 0) {
            List<String> list = this.f111659g;
            i11 = list.get(list.size() - 1).equals(strM118948a) ? 1 : 0;
        }
        return MessageFormat.format("{0}&completed={1}", this.f111655c.mo118345a(), Integer.valueOf(i11));
    }

    /* renamed from: b */
    private void m118945b(byte[] bArr) {
        try {
            if (bArr != null) {
                Harvest.getInstance().getHarvester().doDisabledTimeout(TimeUnit.MINUTES.toMillis(new JSONObject(new String(bArr)).getInt("disabledTimeout")));
            } else {
                m118940a();
            }
        } catch (Throwable th2) {
            Logger.debug(f111653a, "response data error:", th2);
            m118940a();
        }
    }

    /* renamed from: a */
    private boolean m118942a(byte[] bArr) {
        boolean z11;
        if (bArr != null) {
            String str = new String(bArr);
            z11 = !C29713x.m120074c(str);
            Logger.debug(f111653a, "response data is:" + str);
        } else {
            z11 = false;
        }
        if (this.f111660h == 409) {
            m118945b(bArr);
        }
        if (this.f111660h == 200) {
            m118947c(bArr);
        }
        return z11;
    }

    /* renamed from: a */
    private void m118940a() {
        Harvest.getInstance().getHarvester().doDisabledTimeout(TimeUnit.DAYS.toMillis(1L));
    }
}
