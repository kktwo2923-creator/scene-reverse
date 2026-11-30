package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class de extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityPowerBench h;
    public final /* synthetic */ v80 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ActivityPowerBench activityPowerBench, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = activityPowerBench;
        this.i = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new de(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object R;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityPowerBench activityPowerBench = this.h;
            x81 x81Var = activityPowerBench.I;
            if (x81Var == null) {
                xk1.C1("session");
                throw null;
            }
            String D = activityPowerBench.D(x81Var);
            y81 G = activityPowerBench.G();
            ArrayList arrayList = activityPowerBench.H;
            boolean[] zArr = activityPowerBench.S;
            x81 x81Var2 = activityPowerBench.I;
            if (x81Var2 == null) {
                xk1.C1("session");
                throw null;
            }
            int i2 = x81Var2.g;
            G.getClass();
            xk1.A(arrayList, "records");
            xk1.A(zArr, "targetCPU");
            StringBuilder sb = new StringBuilder();
            int size = ((w81) ww.w2(arrayList)).b().size();
            for (int i3 = 0; i3 < size; i3++) {
                sb.append("CPU" + i3 + "(M Cycles),");
            }
            sb.append("CPU(℃),Power(mW),-#I(mW),Efficiency by cycles(%),Efficiency by score(%)");
            ArrayList arrayList2 = new ArrayList(zArr.length);
            int length = zArr.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                int i6 = i5 + 1;
                arrayList2.add(zArr[i4] ? Integer.valueOf(i5) : null);
                i4++;
                i5 = i6;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    arrayList3.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            double d = 0.0d;
            double d2 = 0.0d;
            while (it2.hasNext()) {
                w81 w81Var = (w81) it2.next();
                ArrayList a2 = w81Var.a();
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                for (Object obj2 : a2) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    ((Number) obj2).intValue();
                    Iterator it3 = it2;
                    if (arrayList3.contains(Integer.valueOf(i7))) {
                        arrayList4.add(obj2);
                    }
                    i7 = i8;
                    it2 = it3;
                }
                Iterator it4 = it2;
                Iterator it5 = arrayList4.iterator();
                int i9 = 0;
                while (it5.hasNext()) {
                    i9 += ((Number) it5.next()).intValue();
                }
                int i10 = w81Var.c - i2;
                if (i10 > 0) {
                    m00 m00Var2 = m00Var;
                    double d3 = i10;
                    double d4 = i9 / d3;
                    ActivityPowerBench activityPowerBench2 = activityPowerBench;
                    double d5 = w81Var.f / d3;
                    if (d4 > d) {
                        d = d4;
                    }
                    if (d5 > d2) {
                        d2 = d5;
                        activityPowerBench = activityPowerBench2;
                        m00Var = m00Var2;
                        it2 = it4;
                    } else {
                        activityPowerBench = activityPowerBench2;
                        m00Var = m00Var2;
                        it2 = it4;
                    }
                } else {
                    it2 = it4;
                }
            }
            m00 m00Var3 = m00Var;
            ActivityPowerBench activityPowerBench3 = activityPowerBench;
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                w81 w81Var2 = (w81) it6.next();
                sb.append("\n");
                Iterator it7 = w81Var2.a().iterator();
                while (it7.hasNext()) {
                    Integer num = (Integer) it7.next();
                    xk1.z(num, "cpu");
                    sb.append(num.intValue());
                    sb.append(",");
                }
                sb.append(w81Var2.e);
                sb.append(",");
                sb.append(w81Var2.c);
                sb.append(",");
                sb.append(w81Var2.c - i2);
                sb.append(",");
                ArrayList a3 = w81Var2.a();
                ArrayList arrayList5 = new ArrayList();
                int i11 = 0;
                for (Object obj3 : a3) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    ((Number) obj3).intValue();
                    if (arrayList3.contains(Integer.valueOf(i11))) {
                        arrayList5.add(obj3);
                    }
                    i11 = i12;
                }
                Iterator it8 = arrayList5.iterator();
                int i13 = 0;
                while (it8.hasNext()) {
                    i13 += ((Number) it8.next()).intValue();
                }
                int i14 = w81Var2.c - i2;
                if (i14 > 0) {
                    double d6 = i14;
                    Iterator it9 = it6;
                    ActivityPowerBench activityPowerBench4 = activityPowerBench3;
                    double d7 = 100;
                    sb.append((int) (((i13 / d6) * d7) / d));
                    sb.append(",");
                    sb.append((int) (((w81Var2.f / d6) * d7) / d2));
                    it6 = it9;
                    i2 = i2;
                    activityPowerBench3 = activityPowerBench4;
                } else {
                    sb.append(",");
                }
            }
            ActivityPowerBench activityPowerBench5 = activityPowerBench3;
            String sb2 = sb.toString();
            xk1.z(sb2, "builder.toString()");
            try {
                File file = new File(sg0.f545a + "/" + D + ".csv");
                byte[] bytes = sb2.getBytes(gv.f197a);
                xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                sg0.f(file, bytes);
                R = Boolean.TRUE;
            } catch (Throwable th) {
                R = xk1.R(th);
            }
            Object obj4 = R;
            if (obj4 instanceof se1) {
                obj4 = null;
            }
            if (xk1.g(obj4, Boolean.TRUE)) {
                fq fqVar = Scene.e;
                String string = activityPowerBench5.getString(R.string.fps_export_success);
                xk1.z(string, "getString(R.string.fps_export_success)");
                nv1.Y(string, 0);
            } else {
                fq fqVar2 = Scene.e;
                String string2 = activityPowerBench5.getString(R.string.fps_export_fail);
                xk1.z(string2, "getString(R.string.fps_export_fail)");
                nv1.Y(string2, 0);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            ce ceVar = new ce(this.i, null);
            this.g = 1;
            if (q30.L1(y01Var, ceVar, this) == m00Var3) {
                return m00Var3;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((de) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
