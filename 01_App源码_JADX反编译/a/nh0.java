package a;

import android.app.ActivityManager;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.FloatMonitorBatteryView;
import com.omarea.ui.FloatMonitorChartView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class nh0 extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ rh0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh0(rh0 rh0Var, kz kzVar) {
        super(2, kzVar);
        this.i = rh0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        nh0 nh0Var = new nh0(this.i, kzVar);
        nh0Var.h = obj;
        return nh0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x04fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x04fc -> B:6:0x04ff). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        l00 l00Var;
        nh0 nh0Var;
        int i;
        char c;
        boolean z0;
        j41 c2;
        l00 l00Var2;
        nh0 nh0Var2;
        ad1 ad1Var;
        Object obj2;
        rh0 rh0Var;
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        Object obj3;
        Double[] dArr;
        CharSequence charSequence;
        int i2;
        int i3;
        Iterator it;
        ad1 ad1Var2;
        Iterator it2;
        String str3;
        String str4;
        rh0 rh0Var2;
        SpannableStringBuilder spannableStringBuilder2;
        int i4;
        String str5;
        String str6;
        Integer[] numArr;
        int intValue;
        StringBuilder sb;
        SpannableStringBuilder spannableStringBuilder3;
        String str7;
        Object obj4 = m00.c;
        int i5 = this.g;
        int i6 = 1;
        if (i5 == 0) {
            xk1.B1(obj);
            l00Var = (l00) this.h;
            nh0Var = this;
            z0 = q30.z0(l00Var);
            Object obj5 = ur1.f627a;
            if (!z0) {
            }
        } else if (i5 == 1) {
            l00Var = (l00) this.h;
            xk1.B1(obj);
            nh0Var = this;
            i = 1;
            nh0Var.h = l00Var;
            c = 2;
            nh0Var.g = 2;
            if (q30.I(1000L, nh0Var) == obj4) {
            }
            i6 = i;
            z0 = q30.z0(l00Var);
            Object obj52 = ur1.f627a;
            if (!z0) {
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l00Var = (l00) this.h;
            xk1.B1(obj);
            nh0Var = this;
            i = 1;
            c = 2;
            i6 = i;
            z0 = q30.z0(l00Var);
            Object obj522 = ur1.f627a;
            if (!z0) {
                nh0Var.h = l00Var;
                nh0Var.g = i6;
                String str8 = "  ";
                rh0 rh0Var3 = nh0Var.i;
                rh0Var3.getClass();
                int i7 = 0;
                if (rh0Var3.q < i6) {
                    rh0Var3.b.getClass();
                    rh0Var3.q = rt.f();
                    ArrayList d = rt.d();
                    xk1.z(d, "cpuUtil.clusterInfo");
                    rh0Var3.s = d;
                    int i8 = rh0Var3.q;
                    Integer[] numArr2 = new Integer[i8];
                    for (int i9 = 0; i9 < i8; i9++) {
                        numArr2[i9] = new Integer(0);
                    }
                    int size = rh0Var3.s.size();
                    Double[] dArr2 = new Double[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        dArr2[i10] = new Double(0.0d);
                    }
                    rh0Var3.z = dArr2;
                    int size2 = rh0Var3.s.size();
                    Integer[] numArr3 = new Integer[size2];
                    for (int i11 = 0; i11 < size2; i11++) {
                        numArr3[i11] = new Integer(0);
                    }
                    rh0Var3.A = numArr3;
                }
                boolean z = rh0Var3.r;
                l41 l41Var = rh0Var3.w;
                if (z) {
                    l41Var.getClass();
                    c2 = l41.b();
                } else {
                    l41Var.getClass();
                    c2 = l41.c();
                }
                if (c2 == null) {
                    l00Var2 = l00Var;
                    i = i6;
                    nh0Var2 = nh0Var;
                    obj3 = obj522;
                } else {
                    Double[] dArr3 = c2.f270a;
                    String d2 = dl1.d(c2.c, "MHz");
                    int i12 = c2.d;
                    Iterator it3 = rh0Var3.s.iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        int i14 = i13 + 1;
                        String[] strArr = (String[]) it3.next();
                        int intValue2 = c2.b[i13].intValue();
                        l00 l00Var3 = l00Var;
                        Iterator it4 = it3;
                        int i15 = i12;
                        nh0 nh0Var3 = nh0Var;
                        int i16 = 0;
                        double d3 = 0.0d;
                        for (int length = strArr.length; i16 < length; length = length) {
                            d3 = Math.max(d3, dArr3[Integer.parseInt(strArr[i16])].doubleValue());
                            i16++;
                            obj4 = obj4;
                        }
                        Object obj6 = obj4;
                        if ((i7 == 0 || d3 >= 2.0d) && intValue2 > i7) {
                            i7 = intValue2;
                        }
                        Integer[] numArr4 = rh0Var3.A;
                        if (numArr4 == null) {
                            xk1.C1("clustersFreq");
                            throw null;
                        }
                        numArr4[i13] = new Integer(intValue2);
                        Double[] dArr4 = rh0Var3.z;
                        if (dArr4 == null) {
                            xk1.C1("clustersLoad");
                            throw null;
                        }
                        dArr4[i13] = new Double(d3);
                        i13 = i14;
                        l00Var = l00Var3;
                        it3 = it4;
                        nh0Var = nh0Var3;
                        i12 = i15;
                        obj4 = obj6;
                    }
                    Object obj7 = obj4;
                    l00Var2 = l00Var;
                    final int i17 = i12;
                    nh0Var2 = nh0Var;
                    String valueOf = String.valueOf(i7);
                    ad1 ad1Var3 = new ad1();
                    double d4 = 0.0d;
                    for (Double d5 : dArr3) {
                        d4 = d5.doubleValue() + d4;
                    }
                    double length2 = d4 / dArr3.length;
                    ad1Var3.c = length2;
                    if (length2 < 0.0d) {
                        ad1Var3.c = 0.0d;
                    }
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    if (rh0Var3.r && (c2 instanceof g41)) {
                        boolean z2 = rh0Var3.c && ((g41) c2).g.length >= rh0Var3.q;
                        long currentTimeMillis = System.currentTimeMillis();
                        String str9 = "";
                        obj2 = obj522;
                        str = valueOf;
                        if (rh0Var3.y == null || currentTimeMillis - 0 > 5000) {
                            ActivityManager activityManager = rh0Var3.m;
                            xk1.x(activityManager);
                            activityManager.getMemoryInfo(rh0Var3.n);
                            rh0Var3.o = (int) (r3.totalMem / 1024.0f);
                            Long i18 = rh0Var3.v.i();
                            if (rh0Var3.o != 0) {
                                f30 f30Var = f30.f142a;
                                if (xk1.g(f30.u(), "basic")) {
                                    dArr = dArr3;
                                    str2 = d2;
                                    int i19 = (int) (r3.availMem / 1024.0f);
                                    rh0Var3.p = i19;
                                    int i20 = rh0Var3.o;
                                    rh0Var3.y = rh0.c("#RAM  " + (((i20 - i19) * 100) / i20) + "%");
                                } else {
                                    i21 i21Var = (i21) q30.r1(new kh0(rh0Var3, null));
                                    if (((Boolean) rh0Var3.x.a()).booleanValue()) {
                                        i2 = i21Var.b + i21Var.c;
                                        dArr = dArr3;
                                        str2 = d2;
                                    } else {
                                        dArr = dArr3;
                                        str2 = d2;
                                        i2 = (int) (r3.availMem / 1024.0f);
                                    }
                                    rh0Var3.p = i2;
                                    String d6 = dl1.d((int) ((((((rh0Var3.o + i21Var.d) - i2) - i21Var.e) - (i18 != null ? i18.longValue() : 0L)) / rh0Var3.o) * 100.0f), "%");
                                    int i21 = rh0Var3.o;
                                    rh0Var3.y = rh0.c("#RAM  " + (((i21 - rh0Var3.p) * 100) / i21) + "% " + d6);
                                }
                                charSequence = rh0Var3.y;
                                xk1.x(charSequence);
                                spannableStringBuilder4.append(charSequence);
                                g41 g41Var = (g41) c2;
                                i3 = g41Var.f;
                                if (i3 > -1) {
                                    spannableStringBuilder4.append((CharSequence) "\n DDR  ");
                                    spannableStringBuilder4.append((CharSequence) String.valueOf(i3));
                                }
                                spannableStringBuilder4.append((CharSequence) "\n");
                                double d7 = g41Var.i;
                                if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                                    spannableStringBuilder4.append((CharSequence) rh0.c("#CPU  " + d7 + "℃"));
                                    spannableStringBuilder4.append((CharSequence) "\n");
                                }
                                it = rh0Var3.s.iterator();
                                int i22 = 0;
                                while (it.hasNext()) {
                                    int i23 = i22 + 1;
                                    String[] strArr2 = (String[]) it.next();
                                    if (i22 != 0) {
                                        spannableStringBuilder4.append((CharSequence) "\n");
                                    }
                                    if (!(strArr2.length == 0)) {
                                        it2 = it;
                                        try {
                                            str5 = strArr2[0];
                                            str6 = strArr2[strArr2.length - 1];
                                            i4 = i23;
                                            try {
                                                numArr = rh0Var3.A;
                                            } catch (Exception unused) {
                                                ad1Var2 = ad1Var3;
                                                str3 = str9;
                                                str4 = str8;
                                                rh0Var2 = rh0Var3;
                                            }
                                        } catch (Exception unused2) {
                                            ad1Var2 = ad1Var3;
                                        }
                                        if (numArr != null) {
                                            try {
                                                intValue = numArr[i22].intValue() / 1000;
                                                sb = new StringBuilder();
                                                ad1Var2 = ad1Var3;
                                            } catch (Exception unused3) {
                                                ad1Var2 = ad1Var3;
                                            }
                                            try {
                                                sb.append("#");
                                                sb.append(str5);
                                                sb.append("~");
                                                sb.append(str6);
                                                sb.append(str8);
                                                sb.append(intValue);
                                                sb.append("MHz");
                                                spannableStringBuilder4.append((CharSequence) rh0.c(sb.toString()));
                                                StringBuilder sb2 = new StringBuilder(str9);
                                                if (z2) {
                                                    try {
                                                        int length3 = strArr2.length;
                                                        int i24 = 0;
                                                        while (i24 < length3) {
                                                            String str10 = strArr2[i24];
                                                            sb2.append("\n");
                                                            rh0Var2 = rh0Var3;
                                                            SpannableStringBuilder spannableStringBuilder5 = spannableStringBuilder4;
                                                            try {
                                                                double doubleValue = dArr[Integer.parseInt(str10)].doubleValue();
                                                                if (doubleValue >= 0.0d) {
                                                                    if (doubleValue < 10.0d) {
                                                                        sb2.append(str8);
                                                                    } else if (doubleValue < 100.0d) {
                                                                        sb2.append(" ");
                                                                    }
                                                                    sb2.append((int) doubleValue);
                                                                    sb2.append("%  ");
                                                                    sb2.append(((g41) c2).g[Integer.parseInt(str10)].intValue() / 1000);
                                                                    sb2.append("M");
                                                                } else {
                                                                    sb2.append("  ×");
                                                                }
                                                                i24++;
                                                                rh0Var3 = rh0Var2;
                                                                spannableStringBuilder4 = spannableStringBuilder5;
                                                            } catch (Exception unused4) {
                                                                str3 = str9;
                                                                str4 = str8;
                                                                spannableStringBuilder2 = spannableStringBuilder5;
                                                            }
                                                        }
                                                        rh0Var2 = rh0Var3;
                                                        spannableStringBuilder3 = spannableStringBuilder4;
                                                    } catch (Exception unused5) {
                                                        rh0Var2 = rh0Var3;
                                                        str3 = str9;
                                                        str4 = str8;
                                                        spannableStringBuilder2 = spannableStringBuilder4;
                                                        spannableStringBuilder4 = spannableStringBuilder2;
                                                        str8 = str4;
                                                        it = it2;
                                                        i22 = i4;
                                                        ad1Var3 = ad1Var2;
                                                        str9 = str3;
                                                        rh0Var3 = rh0Var2;
                                                    }
                                                } else {
                                                    rh0Var2 = rh0Var3;
                                                    spannableStringBuilder3 = spannableStringBuilder4;
                                                    try {
                                                        int length4 = strArr2.length;
                                                        int i25 = 0;
                                                        while (i25 < length4) {
                                                            try {
                                                                str7 = strArr2[i25];
                                                                sb2.append("\nCPU");
                                                                sb2.append(str7);
                                                                sb2.append(str8);
                                                                str3 = str9;
                                                                str4 = str8;
                                                            } catch (Exception unused6) {
                                                                str3 = str9;
                                                                str4 = str8;
                                                            }
                                                            try {
                                                                double doubleValue2 = dArr[Integer.parseInt(str7)].doubleValue();
                                                                if (doubleValue2 >= 0.0d) {
                                                                    if (doubleValue2 < 10.0d) {
                                                                        sb2.append(" ");
                                                                    }
                                                                    sb2.append((int) doubleValue2);
                                                                    sb2.append("%");
                                                                } else {
                                                                    sb2.append("  ×");
                                                                }
                                                                i25++;
                                                                str8 = str4;
                                                                str9 = str3;
                                                            } catch (Exception unused7) {
                                                                spannableStringBuilder2 = spannableStringBuilder3;
                                                                spannableStringBuilder4 = spannableStringBuilder2;
                                                                str8 = str4;
                                                                it = it2;
                                                                i22 = i4;
                                                                ad1Var3 = ad1Var2;
                                                                str9 = str3;
                                                                rh0Var3 = rh0Var2;
                                                            }
                                                        }
                                                    } catch (Exception unused8) {
                                                        str3 = str9;
                                                        str4 = str8;
                                                        spannableStringBuilder2 = spannableStringBuilder3;
                                                        spannableStringBuilder4 = spannableStringBuilder2;
                                                        str8 = str4;
                                                        it = it2;
                                                        i22 = i4;
                                                        ad1Var3 = ad1Var2;
                                                        str9 = str3;
                                                        rh0Var3 = rh0Var2;
                                                    }
                                                }
                                                str3 = str9;
                                                str4 = str8;
                                                try {
                                                    spannableStringBuilder2 = spannableStringBuilder3;
                                                    try {
                                                        spannableStringBuilder2.append((CharSequence) sb2.toString());
                                                    } catch (Exception unused9) {
                                                    }
                                                } catch (Exception unused10) {
                                                    spannableStringBuilder2 = spannableStringBuilder3;
                                                    spannableStringBuilder4 = spannableStringBuilder2;
                                                    str8 = str4;
                                                    it = it2;
                                                    i22 = i4;
                                                    ad1Var3 = ad1Var2;
                                                    str9 = str3;
                                                    rh0Var3 = rh0Var2;
                                                }
                                            } catch (Exception unused11) {
                                                str3 = str9;
                                                str4 = str8;
                                                rh0Var2 = rh0Var3;
                                                spannableStringBuilder2 = spannableStringBuilder4;
                                                spannableStringBuilder4 = spannableStringBuilder2;
                                                str8 = str4;
                                                it = it2;
                                                i22 = i4;
                                                ad1Var3 = ad1Var2;
                                                str9 = str3;
                                                rh0Var3 = rh0Var2;
                                            }
                                            spannableStringBuilder4 = spannableStringBuilder2;
                                            str8 = str4;
                                            it = it2;
                                            i22 = i4;
                                            ad1Var3 = ad1Var2;
                                            str9 = str3;
                                            rh0Var3 = rh0Var2;
                                        } else {
                                            ad1Var2 = ad1Var3;
                                            str3 = str9;
                                            str4 = str8;
                                            rh0Var2 = rh0Var3;
                                            spannableStringBuilder2 = spannableStringBuilder4;
                                            xk1.C1("clustersFreq");
                                            try {
                                                throw null;
                                            } catch (Exception unused12) {
                                                continue;
                                            }
                                        }
                                        spannableStringBuilder4 = spannableStringBuilder2;
                                        str8 = str4;
                                        it = it2;
                                        i22 = i4;
                                        ad1Var3 = ad1Var2;
                                        str9 = str3;
                                        rh0Var3 = rh0Var2;
                                    } else {
                                        ad1Var2 = ad1Var3;
                                        it2 = it;
                                    }
                                    str3 = str9;
                                    str4 = str8;
                                    rh0Var2 = rh0Var3;
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                    i4 = i23;
                                    spannableStringBuilder4 = spannableStringBuilder2;
                                    str8 = str4;
                                    it = it2;
                                    i22 = i4;
                                    ad1Var3 = ad1Var2;
                                    str9 = str3;
                                    rh0Var3 = rh0Var2;
                                }
                                ad1Var = ad1Var3;
                                rh0Var = rh0Var3;
                                spannableStringBuilder = spannableStringBuilder4;
                                i = 1;
                                double d8 = c2.e;
                                spannableStringBuilder.append((CharSequence) "\n");
                                String format = String.format("#FPS  " + d8, Arrays.copyOf(new Object[0], 0));
                                xk1.z(format, "format(format, *args)");
                                spannableStringBuilder.append((CharSequence) rh0.c(format));
                                spannableStringBuilder.append((CharSequence) "\n");
                                ym1 ym1Var = jt0.c;
                                spannableStringBuilder.append((CharSequence) rh0.c("#PWR  ".concat(jt0.e())));
                            }
                        }
                        dArr = dArr3;
                        str2 = d2;
                        charSequence = rh0Var3.y;
                        if (charSequence == null) {
                            charSequence = "";
                        }
                        spannableStringBuilder4.append(charSequence);
                        g41 g41Var2 = (g41) c2;
                        i3 = g41Var2.f;
                        if (i3 > -1) {
                        }
                        spannableStringBuilder4.append((CharSequence) "\n");
                        double d72 = g41Var2.i;
                        if (!xk1.g(gk0.f.g(), Boolean.TRUE)) {
                        }
                        it = rh0Var3.s.iterator();
                        int i222 = 0;
                        while (it.hasNext()) {
                        }
                        ad1Var = ad1Var3;
                        rh0Var = rh0Var3;
                        spannableStringBuilder = spannableStringBuilder4;
                        i = 1;
                        double d82 = c2.e;
                        spannableStringBuilder.append((CharSequence) "\n");
                        String format2 = String.format("#FPS  " + d82, Arrays.copyOf(new Object[0], 0));
                        xk1.z(format2, "format(format, *args)");
                        spannableStringBuilder.append((CharSequence) rh0.c(format2));
                        spannableStringBuilder.append((CharSequence) "\n");
                        ym1 ym1Var2 = jt0.c;
                        spannableStringBuilder.append((CharSequence) rh0.c("#PWR  ".concat(jt0.e())));
                    } else {
                        ad1Var = ad1Var3;
                        obj2 = obj522;
                        rh0Var = rh0Var3;
                        spannableStringBuilder = spannableStringBuilder4;
                        str = valueOf;
                        str2 = d2;
                        i = 1;
                    }
                    jt0.g(5000L);
                    final double d9 = jt0.f292a;
                    fq fqVar = Scene.e;
                    final rh0 rh0Var4 = rh0Var;
                    final SpannableStringBuilder spannableStringBuilder6 = spannableStringBuilder;
                    final ad1 ad1Var4 = ad1Var;
                    final String str11 = str;
                    final String str12 = str2;
                    nv1.M(new Runnable() { // from class: a.jh0
                        @Override // java.lang.Runnable
                        public final void run() {
                            rh0 rh0Var5 = rh0.this;
                            xk1.A(rh0Var5, "this$0");
                            SpannableStringBuilder spannableStringBuilder7 = spannableStringBuilder6;
                            xk1.A(spannableStringBuilder7, "$textBuilder");
                            ad1 ad1Var5 = ad1Var4;
                            xk1.A(ad1Var5, "$cpuLoad");
                            String str13 = str11;
                            xk1.A(str13, "$cpuFreq");
                            String str14 = str12;
                            xk1.A(str14, "$gpuFreq");
                            TextView textView = rh0Var5.l;
                            if (textView != null) {
                                if (!rh0Var5.r) {
                                    spannableStringBuilder7 = null;
                                }
                                textView.setText(spannableStringBuilder7);
                            }
                            FloatMonitorChartView floatMonitorChartView = rh0Var5.e;
                            xk1.x(floatMonitorChartView);
                            floatMonitorChartView.a(100.0f, (float) (100 - ad1Var5.c));
                            TextView textView2 = rh0Var5.f;
                            xk1.x(textView2);
                            if (str13.length() > 3) {
                                str13 = str13.substring(0, str13.length() - 3);
                                xk1.z(str13, "this as java.lang.String…ing(startIndex, endIndex)");
                            } else if (str13.length() == 0) {
                                str13 = "0";
                            }
                            textView2.setText(str13.concat("MHz"));
                            TextView textView3 = rh0Var5.h;
                            xk1.x(textView3);
                            textView3.setText(str14);
                            int i26 = i17;
                            if (i26 > -1) {
                                FloatMonitorChartView floatMonitorChartView2 = rh0Var5.g;
                                xk1.x(floatMonitorChartView2);
                                floatMonitorChartView2.a(100.0f, 100.0f - i26);
                            }
                            FloatMonitorBatteryView floatMonitorBatteryView = rh0Var5.i;
                            xk1.x(floatMonitorBatteryView);
                            int i27 = 100 - ((int) (((100.0d - jt0.f) * 100.0d) / 100.0d));
                            floatMonitorBatteryView.l = i27;
                            double d10 = d9;
                            floatMonitorBatteryView.t = d10;
                            floatMonitorBatteryView.m = i27;
                            floatMonitorBatteryView.invalidate();
                            TextView textView4 = rh0Var5.j;
                            xk1.x(textView4);
                            textView4.setText(d10 + "℃");
                            TextView textView5 = rh0Var5.k;
                            xk1.x(textView5);
                            textView5.setText(jt0.f + "%" + (jt0.i == 2 ? "+" : ""));
                        }
                    });
                    obj3 = obj2;
                    obj4 = obj7;
                }
                if (obj3 == obj4) {
                    return obj4;
                }
                l00Var = l00Var2;
                nh0Var = nh0Var2;
                nh0Var.h = l00Var;
                c = 2;
                nh0Var.g = 2;
                if (q30.I(1000L, nh0Var) == obj4) {
                    return obj4;
                }
                i6 = i;
                z0 = q30.z0(l00Var);
                Object obj5222 = ur1.f627a;
                if (!z0) {
                    return obj5222;
                }
            }
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((nh0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
