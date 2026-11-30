package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.Arrays;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class eh extends TimerTask {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivitySwap d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;

    public /* synthetic */ eh(ActivitySwap activitySwap, int i, long j, int i2) {
        this.c = i2;
        this.d = activitySwap;
        this.e = i;
        this.f = j;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = this.c;
        final int i2 = 1;
        long j = this.f;
        int i3 = this.e;
        final ActivitySwap activitySwap = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                activitySwap.Q.getClass();
                int g = sm1.g();
                float currentTimeMillis = ((i3 - g) / (System.currentTimeMillis() - j)) * 1000;
                final StringBuilder sb = new StringBuilder();
                String string = activitySwap.getString(R.string.swap_recycling_swapfile);
                String m = dl1.m(new Object[]{Float.valueOf(currentTimeMillis)}, 1, " " + g + "/" + i3 + "MB (%.1fMB/s)\n", "format(format, *args)");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(m);
                sb.append(sb2.toString());
                if (currentTimeMillis > 0.0f) {
                    sb.append(activitySwap.getString(R.string.swap_recycling_estimate) + " " + ((int) (g / currentTimeMillis)) + "秒");
                } else {
                    sb.append(activitySwap.getString(R.string.swap_recycling_waiting));
                }
                fq fqVar = Scene.e;
                final int i4 = 0;
                nv1.M(new Runnable() { // from class: a.dh
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i4;
                        StringBuilder sb3 = sb;
                        ActivitySwap activitySwap2 = activitySwap;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(activitySwap2, "this$0");
                                xk1.A(sb3, "$tipStr");
                                ta1 ta1Var = activitySwap2.N;
                                if (ta1Var == null) {
                                    xk1.C1("processBarDialog");
                                    throw null;
                                }
                                String sb4 = sb3.toString();
                                xk1.z(sb4, "tipStr.toString()");
                                ta1Var.b(sb4);
                                return;
                            default:
                                xk1.A(activitySwap2, "this$0");
                                xk1.A(sb3, "$tipStr");
                                ta1 ta1Var2 = activitySwap2.N;
                                if (ta1Var2 == null) {
                                    xk1.C1("processBarDialog");
                                    throw null;
                                }
                                String sb5 = sb3.toString();
                                xk1.z(sb5, "tipStr.toString()");
                                ta1Var2.b(sb5);
                                return;
                        }
                    }
                });
                break;
            default:
                activitySwap.Q.getClass();
                int j2 = sm1.j();
                float currentTimeMillis2 = ((i3 - j2) / (System.currentTimeMillis() - j)) * 1000;
                final StringBuilder sb3 = new StringBuilder();
                String format = String.format(activitySwap.getString(R.string.swap_recycling_zram) + " " + j2 + "/" + i3 + "MB (%.1fMB/s)\n", Arrays.copyOf(new Object[]{Float.valueOf(currentTimeMillis2)}, 1));
                xk1.z(format, "format(format, *args)");
                sb3.append(format);
                if (currentTimeMillis2 > 0.0f) {
                    sb3.append(activitySwap.getString(R.string.swap_recycling_estimate) + " " + ((int) (j2 / currentTimeMillis2)) + "秒");
                } else {
                    sb3.append(activitySwap.getString(R.string.swap_recycling_waiting));
                }
                fq fqVar2 = Scene.e;
                nv1.M(new Runnable() { // from class: a.dh
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i2;
                        StringBuilder sb32 = sb3;
                        ActivitySwap activitySwap2 = activitySwap;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(activitySwap2, "this$0");
                                xk1.A(sb32, "$tipStr");
                                ta1 ta1Var = activitySwap2.N;
                                if (ta1Var == null) {
                                    xk1.C1("processBarDialog");
                                    throw null;
                                }
                                String sb4 = sb32.toString();
                                xk1.z(sb4, "tipStr.toString()");
                                ta1Var.b(sb4);
                                return;
                            default:
                                xk1.A(activitySwap2, "this$0");
                                xk1.A(sb32, "$tipStr");
                                ta1 ta1Var2 = activitySwap2.N;
                                if (ta1Var2 == null) {
                                    xk1.C1("processBarDialog");
                                    throw null;
                                }
                                String sb5 = sb32.toString();
                                xk1.z(sb5, "tipStr.toString()");
                                ta1Var2.b(sb5);
                                return;
                        }
                    }
                });
                break;
        }
    }
}
