package cn.fly.commons.eventrecoder;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3395v;
import cn.fly.commons.InterfaceC3394u;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.FileLocker;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class EventRecorder implements PublicMemberKeeper {

    /* renamed from: a */
    private static File f5040a;

    /* renamed from: b */
    private static FileOutputStream f5041b;

    public static final synchronized void addBegin(String str, String str2) {
        m6808a(str + " " + str2 + " 0\n");
    }

    public static final synchronized void addEnd(String str, String str2) {
        m6808a(str + " " + str2 + " 1\n");
    }

    public static final synchronized String checkRecord(final String str) {
        final LinkedList linkedList = new LinkedList();
        m6807a(new InterfaceC3394u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.3
            @Override // cn.fly.commons.InterfaceC3394u
            /* renamed from: a */
            public boolean mo6237a(FileLocker fileLocker) {
                int iIndexOf;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(EventRecorder.f5040a), "utf-8"));
                    for (String line = bufferedReader.readLine(); !TextUtils.isEmpty(line); line = bufferedReader.readLine()) {
                        String[] strArrSplit = line.split(" ");
                        if (str.equals(strArrSplit[0])) {
                            if ("0".equals(strArrSplit[2])) {
                                linkedList.add(strArrSplit[1]);
                            } else if ("1".equals(strArrSplit[2]) && (iIndexOf = linkedList.indexOf(strArrSplit[1])) != -1) {
                                linkedList.remove(iIndexOf);
                            }
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
                return false;
            }
        });
        if (linkedList.size() <= 0) {
            return null;
        }
        return (String) linkedList.get(0);
    }

    public static final synchronized void clear() {
        m6807a(new InterfaceC3394u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.4
            @Override // cn.fly.commons.InterfaceC3394u
            /* renamed from: a */
            public boolean mo6237a(FileLocker fileLocker) {
                try {
                    EventRecorder.f5041b.close();
                    EventRecorder.f5040a.delete();
                    File unused = EventRecorder.f5040a = new File(FlySDK.getContext().getFilesDir(), ".mrecord");
                    EventRecorder.f5040a.createNewFile();
                    FileOutputStream unused2 = EventRecorder.f5041b = new FileOutputStream(EventRecorder.f5040a, true);
                    return false;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7936w(th2);
                    return false;
                }
            }
        });
    }

    public static final synchronized void prepare() {
        m6807a(new InterfaceC3394u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.1
            @Override // cn.fly.commons.InterfaceC3394u
            /* renamed from: a */
            public boolean mo6237a(FileLocker fileLocker) {
                try {
                    File unused = EventRecorder.f5040a = new File(FlySDK.getContext().getFilesDir(), ".mrecord");
                    if (!EventRecorder.f5040a.exists()) {
                        EventRecorder.f5040a.createNewFile();
                    }
                    FileOutputStream unused2 = EventRecorder.f5041b = new FileOutputStream(EventRecorder.f5040a, true);
                    return false;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7936w(th2);
                    return false;
                }
            }
        });
    }

    /* renamed from: a */
    private static final void m6807a(InterfaceC3394u interfaceC3394u) {
        C3395v.m6948a(new File(FlySDK.getContext().getFilesDir(), C3395v.f5136a), interfaceC3394u);
    }

    /* renamed from: a */
    private static final void m6808a(final String str) {
        m6807a(new InterfaceC3394u() { // from class: cn.fly.commons.eventrecoder.EventRecorder.2
            @Override // cn.fly.commons.InterfaceC3394u
            /* renamed from: a */
            public boolean mo6237a(FileLocker fileLocker) {
                try {
                    EventRecorder.f5041b.write(str.getBytes("utf-8"));
                    EventRecorder.f5041b.flush();
                    return false;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7936w(th2);
                    return false;
                }
            }
        });
    }
}
