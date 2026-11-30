package a;

import android.app.ActivityManager;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.CpuChartBarView;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ji0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ li0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji0(li0 li0Var, kz kzVar) {
        super(2, kzVar);
        this.h = li0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ji0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ur1 ur1Var = ur1.f627a;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            final li0 li0Var = this.h;
            int i2 = li0Var.s + 1;
            li0Var.s = i2;
            li0Var.s = i2 % 4;
            int i3 = 0;
            if (li0Var.l < 1) {
                li0Var.r.getClass();
                li0Var.l = rt.f();
                ArrayList d = rt.d();
                xk1.z(d, "cpuFrequencyUtils.clusterInfo");
                li0Var.m = d;
                CpuChartBarView cpuChartBarView = li0Var.e;
                if (cpuChartBarView != null) {
                    cpuChartBarView.setMaxHistory(li0Var.l);
                    cpuChartBarView.setMinAlpha(225);
                    cpuChartBarView.setMaxAlpha(225);
                    cpuChartBarView.setAccentColor(cpuChartBarView.getContext().getColor(R.color.colorSecondary));
                }
                CpuChartBarView cpuChartBarView2 = li0Var.f;
                if (cpuChartBarView2 != null) {
                    cpuChartBarView2.setMaxHistory(2);
                    cpuChartBarView2.setMinAlpha(225);
                    cpuChartBarView2.setMaxAlpha(225);
                    cpuChartBarView2.setAccentColor(cpuChartBarView2.getContext().getColor(R.color.colorSecondary));
                }
                int i4 = li0Var.l;
                Integer[] numArr = new Integer[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    numArr[i5] = new Integer(0);
                }
                li0Var.x = numArr;
                int size = li0Var.m.size();
                Integer[] numArr2 = new Integer[size];
                for (int i6 = 0; i6 < size; i6++) {
                    numArr2[i6] = new Integer(0);
                }
                li0Var.y = numArr2;
            }
            li0Var.o.getClass();
            final j41 c = l41.c();
            if (c != null) {
                Double[] dArr = c.f270a;
                int i7 = li0Var.l;
                int i8 = 0;
                while (true) {
                    Throwable th = null;
                    if (i8 < i7) {
                        Integer[] numArr3 = li0Var.x;
                        if (numArr3 == null) {
                            xk1.C1("coreLoads");
                            throw null;
                        }
                        numArr3[i8] = new Integer((int) dArr[i8].doubleValue());
                        i8++;
                    } else {
                        Iterator it = li0Var.m.iterator();
                        int i9 = 0;
                        int i10 = 0;
                        while (it.hasNext()) {
                            int i11 = i9 + 1;
                            String[] strArr = (String[]) it.next();
                            int length = strArr.length;
                            int i12 = i3;
                            while (i3 < length) {
                                String str = strArr[i3];
                                Integer[] numArr4 = li0Var.x;
                                if (numArr4 == null) {
                                    xk1.C1("coreLoads");
                                    throw null;
                                }
                                i12 = Math.max(i12, numArr4[i10].intValue());
                                i10++;
                                i3++;
                                th = null;
                            }
                            Throwable th2 = th;
                            Integer[] numArr5 = li0Var.y;
                            if (numArr5 == null) {
                                xk1.C1("clustersLoad");
                                throw th2;
                            }
                            numArr5[i9] = new Integer(i12);
                            th = th2;
                            i9 = i11;
                            i3 = 0;
                        }
                        final cd1 cd1Var = new cd1();
                        int size2 = li0Var.m.size();
                        for (int intValue = ((Number) li0Var.v.a()).intValue(); intValue < size2; intValue++) {
                            if (cd1Var.c != 0) {
                                Integer[] numArr6 = li0Var.y;
                                if (numArr6 == null) {
                                    xk1.C1("clustersLoad");
                                    throw null;
                                }
                                if (numArr6[intValue].intValue() <= 1) {
                                }
                            }
                            cd1Var.c = Math.max(c.b[intValue].intValue(), cd1Var.c);
                        }
                        final double d2 = c.e;
                        final ed1 ed1Var = new ed1();
                        if (li0Var.s != 0) {
                            ym1 ym1Var = jt0.c;
                            ed1Var.c = jt0.e();
                        }
                        jt0.g(5000L);
                        if (ed1Var.c == null) {
                            ed1Var.c = jt0.f292a + "℃";
                        }
                        fq fqVar = Scene.e;
                        nv1.M(new Runnable() { // from class: a.hi0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i13;
                                li0 li0Var2 = li0.this;
                                xk1.A(li0Var2, "this$0");
                                cd1 cd1Var2 = cd1Var;
                                xk1.A(cd1Var2, "$cpuMaxFreq");
                                j41 j41Var = c;
                                xk1.A(j41Var, "$data");
                                ed1 ed1Var2 = ed1Var;
                                xk1.A(ed1Var2, "$batState");
                                TextView textView = li0Var2.d;
                                if (textView != null) {
                                    textView.setText(String.valueOf(cd1Var2.c / 1000));
                                }
                                CpuChartBarView cpuChartBarView3 = li0Var2.e;
                                if (cpuChartBarView3 != null) {
                                    Integer[] numArr7 = li0Var2.x;
                                    if (numArr7 == null) {
                                        xk1.C1("coreLoads");
                                        throw null;
                                    }
                                    cpuChartBarView3.setData(numArr7);
                                }
                                CpuChartBarView cpuChartBarView4 = li0Var2.f;
                                if (cpuChartBarView4 != null) {
                                    cpuChartBarView4.a(100.0f, 100.0f - j41Var.d);
                                }
                                TextView textView2 = li0Var2.g;
                                if (textView2 != null) {
                                    int i14 = j41Var.c;
                                    textView2.setText(i14 > -1 ? String.valueOf(i14) : "--");
                                }
                                TextView textView3 = li0Var2.h;
                                if (textView3 != null) {
                                    textView3.setText((CharSequence) ed1Var2.c);
                                }
                                if (!((Boolean) li0Var2.t.a()).booleanValue()) {
                                    TextView textView4 = li0Var2.i;
                                    if (textView4 == null) {
                                        return;
                                    }
                                    double d3 = d2;
                                    textView4.setText(d3 >= 100.0d ? String.valueOf((int) d3) : String.valueOf(d3));
                                    return;
                                }
                                if (li0Var2.w % 3 == 1) {
                                    ActivityManager activityManager = li0Var2.j;
                                    xk1.x(activityManager);
                                    activityManager.getMemoryInfo(li0Var2.k);
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    ActivityManager activityManager2 = li0Var2.j;
                                    xk1.x(activityManager2);
                                    activityManager2.getMemoryInfo(memoryInfo);
                                    long j = 1024;
                                    int i15 = (int) ((memoryInfo.totalMem / j) / 1024.0f);
                                    if (((Boolean) li0Var2.p.a()).booleanValue() && ((Boolean) li0Var2.b.a()).booleanValue()) {
                                        i21 i21Var = (i21) q30.r1(new ki0(li0Var2, null));
                                        i13 = (i21Var.b + i21Var.c) / 1024;
                                    } else {
                                        i13 = (int) ((memoryInfo.availMem / j) / 1024.0f);
                                    }
                                    TextView textView5 = li0Var2.i;
                                    if (textView5 != null) {
                                        textView5.setText((((i15 - i13) * 100) / i15) + "%");
                                    }
                                }
                                li0Var2.w++;
                            }
                        });
                    }
                }
            }
            if (ur1Var == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ji0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
