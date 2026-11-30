package a;

import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.MagiskModuleUnofficial;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class bi1 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47a;
    public final /* synthetic */ nu0 b;

    public /* synthetic */ bi1(nu0 nu0Var, int i) {
        this.f47a = i;
        this.b = nu0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        hw0 hw0Var;
        int size;
        int i = this.f47a;
        ArrayList arrayList = null;
        nu0 nu0Var = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ji1 ji1Var = (ji1) nu0Var;
                xk1.A(ji1Var, "this$0");
                return ji1Var.k(ga1.j().concat("/scene-announcement"), "");
            case 1:
                ji1 ji1Var2 = (ji1) nu0Var;
                xk1.A(ji1Var2, "this$0");
                jw0 n = ji1.n();
                if (n == null) {
                    return "";
                }
                try {
                    String concat = ga1.j().concat("/payment-wechat");
                    jw0 jw0Var = new jw0();
                    Locale p = ji1Var2.p();
                    if (p != null) {
                        jw0Var.o(p.getLanguage(), "locale");
                    }
                    jw0Var.o(n, "device_info");
                    String obj = am1.D2(ji1Var2.g(jw0Var, concat)).toString();
                    if (obj.length() > 0) {
                        return obj;
                    }
                    return null;
                } catch (Exception unused) {
                    Log.e("Scene", "Cloud Request(wechat), Fail!");
                    return null;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ji1 ji1Var3 = (ji1) nu0Var;
                xk1.A(ji1Var3, "this$0");
                jw0 n2 = ji1.n();
                if (n2 == null) {
                    return "";
                }
                try {
                    String concat2 = ga1.j().concat("/payment-alipay");
                    jw0 jw0Var2 = new jw0();
                    Locale p2 = ji1Var3.p();
                    if (p2 != null) {
                        jw0Var2.o(p2.getLanguage(), "locale");
                    }
                    jw0Var2.o(n2, "device_info");
                    String obj2 = am1.D2(ji1Var3.g(jw0Var2, concat2)).toString();
                    if (obj2.length() > 0) {
                        return obj2;
                    }
                    return null;
                } catch (Exception unused2) {
                    Log.e("Scene", "Cloud Request(alipay), Fail!");
                    return null;
                }
            default:
                xg1 xg1Var = (xg1) nu0Var;
                xk1.A(xg1Var, "this$0");
                String k = xg1Var.k(ga1.j().concat("/scene-magisk-modules"), "");
                if (k.length() > 0) {
                    if (k.length() > 0) {
                        hw0Var = new hw0(k);
                        size = hw0Var == null ? hw0Var.f227a.size() : 0;
                        if (size > 0) {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < size; i2++) {
                                xk1.x(hw0Var);
                                MagiskModuleUnofficial q = xg1.q(hw0Var.c(i2));
                                if (q != null) {
                                    arrayList.add(q);
                                }
                            }
                        }
                    }
                    hw0Var = null;
                    if (hw0Var == null) {
                    }
                    if (size > 0) {
                    }
                }
                return arrayList;
        }
    }
}
