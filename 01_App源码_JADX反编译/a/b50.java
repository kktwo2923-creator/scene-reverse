package a;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.omarea.Scene;
import com.omarea.common.ui.InputView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivitySwap;
import java.io.Serializable;
import java.util.Locale;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class b50 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b50(Object obj, int i, Serializable serializable, int i2) {
        this.c = i2;
        this.f = obj;
        this.d = i;
        this.e = serializable;
    }

    public /* synthetic */ b50(Object obj, Object obj2, int i, int i2) {
        this.c = i2;
        this.f = obj;
        this.e = obj2;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap Z;
        String sb;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((c50) this.f).b.k(this.d, this.e);
                return;
            case 1:
                ((ka1) this.f).k(this.d, this.e);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                sn snVar = (sn) this.f;
                tb1 tb1Var = (tb1) this.e;
                int i = this.d;
                ExecutorService executorService = tb1.q;
                xk1.A(snVar, "$buffers");
                xk1.A(tb1Var, "this$0");
                try {
                    try {
                        Z = xk1.Z((Bitmap) snVar.d, tb1Var.d, true);
                    } catch (Exception unused) {
                        synchronized (tb1Var.i) {
                            snVar.E();
                            tb1Var.j = null;
                        }
                    }
                    if (Z == null) {
                        throw new IllegalStateException("fastBlur returned null");
                    }
                    tb1Var.a(Z, (Bitmap) snVar.e);
                    if (!tb1Var.f) {
                        tb1Var.f = true;
                        int pixel = Bitmap.createScaledBitmap((Bitmap) snVar.e, 1, 1, true).getPixel(0, 0);
                        Log.d("RealtimeBlur", "dark=" + tb1Var.b + " mixed=#" + Integer.toHexString(pixel) + " capture=" + ((Bitmap) snVar.d).getWidth() + "x" + ((Bitmap) snVar.d).getHeight());
                    }
                    synchronized (tb1Var.i) {
                        try {
                            if (i == tb1Var.l) {
                                tb1Var.j = snVar;
                            } else {
                                snVar.E();
                            }
                        } finally {
                        }
                    }
                    tb1Var.k = false;
                    tb1Var.f580a.post(new le1(i, tb1Var));
                    return;
                } catch (Throwable th) {
                    tb1Var.k = false;
                    throw th;
                }
            case 3:
                ActivitySwap activitySwap = (ActivitySwap) this.f;
                String str = (String) this.e;
                ex0[] ex0VarArr = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                xk1.A(str, "$algorithm");
                sm1 sm1Var = activitySwap.Q;
                sm1Var.getClass();
                boolean d2 = am1.d2(lx0.d("/proc/swaps"), "/block/zram0");
                int i2 = this.d;
                if ((d2 && !xk1.g(str, sm1.a())) || i2 != sm1.h()) {
                    Timer w = activitySwap.w();
                    f30.m("swapoff /dev/block/zram0\n");
                    w.cancel();
                }
                fq fqVar = Scene.e;
                nv1.M(new yg(activitySwap, 3));
                if (sm1.h() != i2 || ((str.length() > 0 && !xk1.g(str, sm1.a())) || !am1.d2(lx0.d("/proc/swaps"), "/block/zram0"))) {
                    lx0 lx0Var = lx0.f363a;
                    lx0.l("/sys/block/zram0/max_comp_streams", "4");
                    String k = sm1Var.k();
                    f30 f30Var = f30.f142a;
                    f30.m("swapoff /dev/block/zram0");
                    lx0.l("/sys/block/zram0/reset", "1");
                    if (str.length() > 0) {
                        lx0.l("/sys/block/zram0/comp_algorithm", str);
                    }
                    if (k.length() > 0 && !xk1.g(k, "none")) {
                        String str2 = sm1Var.c;
                        if (mz.p(str2)) {
                            lx0.l(str2, k);
                        }
                    }
                    if (i2 > 2047) {
                        sb = dl1.d(i2, "M");
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i2 * 1024 * 1024);
                        sb = sb2.toString();
                    }
                    lx0.l("/sys/block/zram0/disksize", sb);
                    f30.m("mkswap /dev/block/zram0 >/dev/null 2>&1\nswapon -p 0 /dev/block/zram0 >/dev/null 2>&1\n");
                }
                activitySwap.V.b();
                nv1.M(new yg(activitySwap, 4));
                return;
            default:
                InputView inputView = (InputView) this.f;
                n1 n1Var = (n1) this.e;
                xk1.A(inputView, "$macInput");
                xk1.A(n1Var, "this$0");
                CharSequence D2 = am1.D2(inputView.getText());
                Pattern compile = Pattern.compile("-");
                xk1.z(compile, "compile(pattern)");
                xk1.A(D2, "input");
                String replaceAll = compile.matcher(D2).replaceAll(":");
                xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                Locale locale = Locale.ENGLISH;
                String l = dl1.l(locale, "ENGLISH", replaceAll, locale, "this as java.lang.String).toLowerCase(locale)");
                Pattern compile2 = Pattern.compile("[\\w\\d]{2}:[\\w\\d]{2}:[\\w\\d]{2}:[\\w\\d]{2}:[\\w\\d]{2}:[\\w\\d]{2}$", 66);
                xk1.z(compile2, "compile(pattern, ensureUnicodeCase(option.value))");
                if (!compile2.matcher(l).matches()) {
                    Context context = n1Var.b;
                    dl1.r(context, R.string.dialog_mac_invalid, context, 1);
                    return;
                }
                int i3 = this.d;
                String str3 = "mac=\"" + l + "\"\n" + (i3 == 1 ? xk1.s0(n1Var.b, R.raw.change_mac_1) : i3 == 2 ? xk1.s0(n1Var.b, R.raw.change_mac_2) : xk1.s0(n1Var.b, R.raw.change_mac_1));
                xk1.A(str3, "shell");
                f30 f30Var2 = f30.f142a;
                if (xk1.g(f30.m(str3), "error")) {
                    Context context2 = n1Var.b;
                    dl1.r(context2, R.string.dialog_mac_modify_fail, context2, 0);
                    return;
                } else {
                    Context context3 = n1Var.b;
                    dl1.r(context3, R.string.dialog_mac_modify_ok, context3, 0);
                    fq fqVar2 = Scene.e;
                    nv1.P("wifi_mac", l);
                    return;
                }
        }
    }
}
