package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.omarea.Scene;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class k9 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFpsSession h;
    public final /* synthetic */ FpsWatchSession i;
    public final /* synthetic */ String j;
    public final /* synthetic */ v80 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(ActivityFpsSession activityFpsSession, FpsWatchSession fpsWatchSession, String str, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = activityFpsSession;
        this.i = fpsWatchSession;
        this.j = str;
        this.k = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new k9(this.h, this.i, this.j, this.k, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x042c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0400  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        String str;
        ActivityFpsSession activityFpsSession;
        Object R;
        Object L1;
        m00 m00Var2;
        int i;
        int i2;
        m00 m00Var3 = m00.c;
        int i3 = this.g;
        if (i3 == 0) {
            xk1.B1(obj);
            String k = dl1.k(new StringBuilder(), this.j, ".csv");
            ex0[] ex0VarArr = ActivityFpsSession.R0;
            ActivityFpsSession activityFpsSession2 = this.h;
            activityFpsSession2.getClass();
            Long l = this.i.sessionId;
            xk1.z(l, "item.sessionId");
            long longValue = l.longValue();
            h81 h81Var = activityFpsSession2.M0;
            h81Var.getClass();
            StringBuilder sb = new StringBuilder();
            try {
                SQLiteDatabase g = h81Var.g();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(longValue);
                Cursor rawQuery = g.rawQuery("select a.fps, a.jank, a.big_jank, a.max_ftime, a.cpu_loads, a.cpu_frequencies, b.cycles, a.cpu_temperature, a.ddr_freq, a.gpu_load, a.gpu_frequency, a.capacity, a.temperature, a.bat_current, a.voltage, a.id from fps_record as a left join perf_event as b on a.id = b.id where a.session = ?", new String[]{sb2.toString()});
                xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                ArrayList k2 = h81Var.k(longValue);
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                while (i4 < 5) {
                    if (i4 >= k2.size()) {
                        break;
                    }
                    m00Var = m00Var3;
                    try {
                        ArrayList j = h81Var.j(((fp1) k2.get(i4)).f159a, longValue, ((fp1) k2.get(i4)).a());
                        int G0 = xk1.G0(sq.Y1(j, 10));
                        h81 h81Var2 = h81Var;
                        if (G0 < 16) {
                            G0 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
                        Iterator it = j.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            linkedHashMap.put(Long.valueOf(((ep1) next).b), next);
                            it = it;
                            longValue = longValue;
                        }
                        arrayList.add(linkedHashMap);
                        i4++;
                        h81Var = h81Var2;
                        m00Var3 = m00Var;
                        longValue = longValue;
                    } catch (Exception e) {
                        e = e;
                        str = k;
                        activityFpsSession = activityFpsSession2;
                        e.printStackTrace();
                        String sb3 = sb.toString();
                        xk1.z(sb3, "builder.toString()");
                        File file = new File(sg0.f545a + "/" + str);
                        byte[] bytes = sb3.getBytes(gv.f197a);
                        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                        sg0.f(file, bytes);
                        R = Boolean.TRUE;
                        if (R instanceof se1) {
                        }
                        if (xk1.g(R, Boolean.TRUE)) {
                        }
                        j40 j40Var = za0.f763a;
                        y01 y01Var = a11.f10a;
                        j9 j9Var = new j9(this.k, null);
                        this.g = 1;
                        L1 = q30.L1(y01Var, j9Var, this);
                        m00Var2 = m00Var;
                        if (L1 == m00Var2) {
                        }
                        return ur1.f627a;
                    }
                }
                m00Var = m00Var3;
                f30 f30Var = f30.f142a;
                boolean g2 = xk1.g(f30.u(), "root");
                int i5 = 0;
                boolean z = true;
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(4);
                    xk1.z(string, "cursor.getString(4)");
                    ArrayList m = h81.m(string);
                    String string2 = rawQuery.getString(5);
                    xk1.z(string2, "cursor.getString(5)");
                    ArrayList l2 = h81.l(string2);
                    String string3 = rawQuery.getString(6);
                    int i6 = i5;
                    xk1.z(string3, "cursor.getString(6)");
                    ArrayList l3 = h81.l(string3);
                    if (z) {
                        sb.append("FPS,JANK,BigJANK,Max FrameTime(ms),CPU(%),");
                        int size = m.size();
                        str = k;
                        activityFpsSession = activityFpsSession2;
                        i = i6;
                        for (int i7 = 0; i7 < size; i7++) {
                            try {
                                sb.append("CPU");
                                sb.append(i7);
                                sb.append("(%),");
                                i++;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                String sb32 = sb.toString();
                                xk1.z(sb32, "builder.toString()");
                                File file2 = new File(sg0.f545a + "/" + str);
                                byte[] bytes2 = sb32.getBytes(gv.f197a);
                                xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
                                sg0.f(file2, bytes2);
                                R = Boolean.TRUE;
                                if (R instanceof se1) {
                                }
                                if (xk1.g(R, Boolean.TRUE)) {
                                }
                                j40 j40Var2 = za0.f763a;
                                y01 y01Var2 = a11.f10a;
                                j9 j9Var2 = new j9(this.k, null);
                                this.g = 1;
                                L1 = q30.L1(y01Var2, j9Var2, this);
                                m00Var2 = m00Var;
                                if (L1 == m00Var2) {
                                }
                                return ur1.f627a;
                            }
                        }
                        for (int i8 = 0; i8 < i; i8++) {
                            sb.append("CPU");
                            sb.append(i8);
                            sb.append("(MHz),");
                        }
                        if (g2) {
                            for (int i9 = 0; i9 < i; i9++) {
                                sb.append("CPU");
                                sb.append(i9);
                                sb.append("(M Cycles),");
                            }
                        }
                        sb.append("CPU(℃),DDR(Mbps),GPU(%),GPU(MHz),Battery(%),Battery(℃),Current(mA),Battery(volt),Power(mW)");
                        int size2 = arrayList.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            sb.append(",");
                            sb.append(((fp1) k2.get(i10)).a());
                            sb.append("(%)");
                            sb.append(",");
                            sb.append(((fp1) k2.get(i10)).a());
                            sb.append("(cpus)");
                        }
                    } else {
                        str = k;
                        activityFpsSession = activityFpsSession2;
                        i = i6;
                    }
                    sb.append("\n");
                    sb.append(rawQuery.getString(0));
                    sb.append(",");
                    sb.append(rawQuery.getInt(1));
                    sb.append(",");
                    sb.append(rawQuery.getInt(2));
                    sb.append(",");
                    String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(rawQuery.getDouble(3))}, 1));
                    xk1.z(format, "format(format, *args)");
                    sb.append(format);
                    sb.append(",");
                    Object[] objArr = new Object[1];
                    double d = 0.0d;
                    while (m.iterator().hasNext()) {
                        d += ((Number) r1.next()).floatValue();
                        k2 = k2;
                        arrayList = arrayList;
                    }
                    ArrayList arrayList2 = k2;
                    ArrayList arrayList3 = arrayList;
                    objArr[0] = Double.valueOf(d / i);
                    String format2 = String.format("%.1f", Arrays.copyOf(objArr, 1));
                    xk1.z(format2, "format(format, *args)");
                    sb.append(format2);
                    sb.append(",");
                    for (int i11 = 0; i11 < i; i11++) {
                        String format3 = String.format("%.1f", Arrays.copyOf(new Object[]{m.get(i11)}, 1));
                        xk1.z(format3, "format(format, *args)");
                        sb.append(format3);
                        sb.append(",");
                    }
                    for (int i12 = 0; i12 < i; i12++) {
                        Object obj2 = l2.get(i12);
                        xk1.z(obj2, "cpuFrequencies[c]");
                        sb.append(((Number) obj2).intValue());
                        sb.append(",");
                    }
                    if (g2) {
                        for (int i13 = 0; i13 < i; i13++) {
                            Object obj3 = l3.get(i13);
                            xk1.z(obj3, "cpuCycles[c]");
                            sb.append(Math.max(((Number) obj3).intValue(), 0));
                            sb.append(",");
                        }
                    }
                    String format4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(rawQuery.getFloat(7))}, 1));
                    xk1.z(format4, "format(format, *args)");
                    sb.append(format4);
                    sb.append(",");
                    sb.append(rawQuery.getInt(8));
                    sb.append(",");
                    String format5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(rawQuery.getFloat(9))}, 1));
                    xk1.z(format5, "format(format, *args)");
                    sb.append(format5);
                    sb.append(",");
                    sb.append(rawQuery.getInt(10));
                    sb.append(",");
                    sb.append(rawQuery.getInt(11));
                    sb.append(",");
                    String format6 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(rawQuery.getFloat(12))}, 1));
                    xk1.z(format6, "format(format, *args)");
                    sb.append(format6);
                    sb.append(",");
                    int i14 = rawQuery.getInt(13);
                    float f = rawQuery.getFloat(14);
                    sb.append(i14);
                    sb.append(",");
                    sb.append(f);
                    sb.append(",");
                    sb.append((int) (f * i14));
                    long j2 = rawQuery.getLong(15);
                    int size3 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        ArrayList arrayList4 = arrayList3;
                        ep1 ep1Var = (ep1) ((Map) arrayList4.get(i15)).get(Long.valueOf(j2));
                        if (ep1Var != null) {
                            sb.append(",");
                            i2 = size3;
                            sb.append(ep1Var.i);
                            sb.append(",");
                            sb.append(ep1Var.c);
                        } else {
                            i2 = size3;
                            sb.append(",0,");
                        }
                        i15++;
                        arrayList3 = arrayList4;
                        size3 = i2;
                    }
                    i5 = i;
                    k2 = arrayList2;
                    activityFpsSession2 = activityFpsSession;
                    k = str;
                    arrayList = arrayList3;
                    z = false;
                }
                str = k;
                activityFpsSession = activityFpsSession2;
                rawQuery.close();
            } catch (Exception e3) {
                e = e3;
                m00Var = m00Var3;
            }
            String sb322 = sb.toString();
            xk1.z(sb322, "builder.toString()");
            try {
                File file22 = new File(sg0.f545a + "/" + str);
                byte[] bytes22 = sb322.getBytes(gv.f197a);
                xk1.z(bytes22, "this as java.lang.String).getBytes(charset)");
                sg0.f(file22, bytes22);
                R = Boolean.TRUE;
            } catch (Throwable th) {
                R = xk1.R(th);
            }
            if (R instanceof se1) {
                R = null;
            }
            if (xk1.g(R, Boolean.TRUE)) {
                fq fqVar = Scene.e;
                String string4 = activityFpsSession.getString(R.string.fps_export_success);
                xk1.z(string4, "getString(R.string.fps_export_success)");
                nv1.Y(string4, 0);
            } else {
                fq fqVar2 = Scene.e;
                String string5 = activityFpsSession.getString(R.string.fps_export_fail);
                xk1.z(string5, "getString(R.string.fps_export_fail)");
                nv1.Y(string5, 0);
            }
            j40 j40Var22 = za0.f763a;
            y01 y01Var22 = a11.f10a;
            j9 j9Var22 = new j9(this.k, null);
            this.g = 1;
            L1 = q30.L1(y01Var22, j9Var22, this);
            m00Var2 = m00Var;
            if (L1 == m00Var2) {
                return m00Var2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((k9) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
