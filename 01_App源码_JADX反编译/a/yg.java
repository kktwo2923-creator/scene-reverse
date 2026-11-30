package a;

import android.content.SharedPreferences;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.Iterator;
import java.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class yg implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivitySwap d;

    public /* synthetic */ yg(ActivitySwap activitySwap, int i) {
        this.c = i;
        this.d = activitySwap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        int i = this.c;
        ActivitySwap activitySwap = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                SharedPreferences sharedPreferences = activitySwap.O;
                if (sharedPreferences == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                sharedPreferences.edit().putBoolean("swap", false).apply();
                SharedPreferences sharedPreferences2 = activitySwap.O;
                if (sharedPreferences2 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                activitySwap.R.getClass();
                mz.R(sharedPreferences2);
                f30 f30Var = f30.f142a;
                f30.m("sync\nsleep 2\nsvc power reboot || reboot");
                return;
            case 1:
                ex0[] ex0VarArr2 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                activitySwap.V.b();
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                ta1 ta1Var = activitySwap.N;
                if (ta1Var == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                String string = activitySwap.getString(R.string.file_creating);
                xk1.z(string, "getString(R.string.file_creating)");
                ta1Var.b(string);
                return;
            case 3:
                ex0[] ex0VarArr4 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                ta1 ta1Var2 = activitySwap.N;
                if (ta1Var2 == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                String string2 = activitySwap.getString(R.string.zram_resizing);
                xk1.z(string2, "getString(R.string.zram_resizing)");
                ta1Var2.b(string2);
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                ta1 ta1Var3 = activitySwap.N;
                if (ta1Var3 != null) {
                    ta1Var3.a();
                    return;
                } else {
                    xk1.C1("processBarDialog");
                    throw null;
                }
            case 5:
                ex0[] ex0VarArr6 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                SharedPreferences sharedPreferences3 = activitySwap.O;
                if (sharedPreferences3 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                int i2 = sharedPreferences3.getInt("swap_priority", -2);
                sm1 sm1Var = activitySwap.Q;
                if (i2 == 0) {
                    sm1Var.getClass();
                    Iterator it = sm1.c().iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (am1.z2(str, "/block/zram0 ") || am1.z2(str, "/dev/block/zram0 ")) {
                            try {
                                num = Integer.valueOf(Integer.parseInt((String) ww.Q2(am1.w2(str, new String[]{" "}, 0, 6)).get(4)));
                            } catch (Exception unused) {
                            }
                            if (num != null && num.intValue() < 0) {
                                Timer w = activitySwap.w();
                                f30.m("swapoff /dev/block/zram0\n");
                                w.cancel();
                            }
                        }
                    }
                    num = null;
                    if (num != null) {
                        Timer w2 = activitySwap.w();
                        f30.m("swapoff /dev/block/zram0\n");
                        w2.cancel();
                    }
                }
                SharedPreferences sharedPreferences4 = activitySwap.O;
                if (sharedPreferences4 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                String l = sm1Var.l(i2, sharedPreferences4.getBoolean("swap_use_loop", false));
                int i3 = 1;
                if (l.length() > 0) {
                    fq fqVar = Scene.e;
                    nv1.Y(l, 1);
                }
                activitySwap.V.b();
                fq fqVar2 = Scene.e;
                nv1.M(new wd(activitySwap.W, i3));
                ta1 ta1Var4 = activitySwap.N;
                if (ta1Var4 != null) {
                    ta1Var4.a();
                    return;
                } else {
                    xk1.C1("processBarDialog");
                    throw null;
                }
            default:
                ex0[] ex0VarArr7 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                SharedPreferences sharedPreferences5 = activitySwap.O;
                if (sharedPreferences5 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                sharedPreferences5.edit().putBoolean("swap", false).apply();
                ta1 ta1Var5 = activitySwap.N;
                if (ta1Var5 == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                ta1Var5.a();
                activitySwap.V.b();
                return;
        }
    }
}
