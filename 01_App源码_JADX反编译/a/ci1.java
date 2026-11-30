package a;

import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.DeviceBindInfo;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class ci1 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;

    public /* synthetic */ ci1(ji1 ji1Var, String str, int i) {
        this.f78a = i;
        this.b = ji1Var;
        this.c = str;
    }

    public /* synthetic */ ci1(sn snVar, String str) {
        this.f78a = 2;
        this.c = str;
        this.b = snVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f78a;
        String str = this.c;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ji1 ji1Var = (ji1) obj;
                xk1.A(ji1Var, "this$0");
                xk1.A(str, "$uid");
                try {
                    jw0 n = ji1.n();
                    String concat = ga1.j().concat("/account-devices");
                    jw0 jw0Var = new jw0();
                    Locale p = ji1Var.p();
                    if (p != null) {
                        jw0Var.o(p.getLanguage(), "locale");
                    }
                    jw0Var.o(n, "device_info");
                    jw0Var.o(str, "uid");
                    jw0Var.o("", "password");
                    String obj2 = am1.D2(ji1Var.g(jw0Var, concat)).toString();
                    if (obj2.length() <= 0) {
                        return null;
                    }
                    try {
                        ArrayList arrayList = new ArrayList();
                        hw0 hw0Var = new hw0(obj2);
                        int size = hw0Var.f227a.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            jw0 c = hw0Var.c(i2);
                            DeviceBindInfo deviceBindInfo = new DeviceBindInfo();
                            deviceBindInfo.setItem(c);
                            String h = c.h("device_id");
                            String h2 = c.f295a.containsKey("product_model") ? c.h("product_model") : "";
                            if (h2.length() == 0) {
                                h2 = h;
                            }
                            deviceBindInfo.setCurrent(c.b("current"));
                            deviceBindInfo.setName(h2);
                            deviceBindInfo.setId(h);
                            arrayList.add(deviceBindInfo);
                        }
                        return arrayList;
                    } catch (Exception e) {
                        e.toString();
                        return null;
                    }
                } catch (Exception unused) {
                    Log.e("Scene", "Cloud Request(exchangeCode), Fail!");
                    return null;
                }
            case 1:
                ji1 ji1Var2 = (ji1) obj;
                xk1.A(ji1Var2, "this$0");
                xk1.A(str, "$uid");
                try {
                    long time = new Date().getTime();
                    String str2 = ga1.j() + "/account-exist?t=" + time;
                    jw0 jw0Var2 = new jw0();
                    Locale p2 = ji1Var2.p();
                    if (p2 != null) {
                        jw0Var2.o(p2.getLanguage(), "locale");
                    }
                    jw0Var2.o(str, "uid");
                    jw0Var2.f295a.put("request_time", Long.valueOf(time));
                    String obj3 = am1.D2(ji1Var2.g(jw0Var2, str2)).toString();
                    if (obj3.length() > 0 && xk1.g(obj3, "true")) {
                        return Boolean.TRUE;
                    }
                } catch (Exception unused2) {
                    Log.e("Scene", "Cloud Request(account exist), Fail!");
                }
                return Boolean.FALSE;
            default:
                sn snVar = (sn) obj;
                xk1.A(str, "$cmd");
                xk1.A(snVar, "this$0");
                f30 f30Var = f30.f142a;
                return Boolean.valueOf(f30.v((j30) snVar.d, str));
        }
    }
}
