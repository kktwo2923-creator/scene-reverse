package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class c9 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFpsSession h;
    public final /* synthetic */ long i;
    public final /* synthetic */ v80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(ActivityFpsSession activityFpsSession, long j, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = activityFpsSession;
        this.i = j;
        this.j = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new c9(this.h, this.i, this.j, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x02b3, code lost:
    
        r2 = new java.util.ArrayList();
        r4 = r3.size();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02be, code lost:
    
        if (r6 >= r4) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02ca, code lost:
    
        if (((java.lang.Boolean) r7.get(r6)).booleanValue() != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02cc, code lost:
    
        if (r6 <= 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02da, code lost:
    
        if (((java.lang.Boolean) r7.get(r6 - 1)).booleanValue() != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02e2, code lost:
    
        if (r6 >= (r3.size() - 1)) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02f0, code lost:
    
        if (((java.lang.Boolean) r7.get(r6 + 1)).booleanValue() == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02fd, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02f2, code lost:
    
        r2.add(((a.gr1) r3.get(r6)).c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0305, code lost:
    
        if (r2.isEmpty() == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0307, code lost:
    
        r0 = new a.z71(0, 4, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x031a, code lost:
    
        if (r2.size() < r3.size()) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x032b, code lost:
    
        r4 = r15.g();
        r7 = "select time, app_name, package_name, version, sdk_int, platform, machine, scheme, model, market_model, mode, working_mode, remark, view_size, surface_view from session where id = ?";
        r3 = new java.lang.StringBuilder();
        r3.append(r13);
        r3 = r4.rawQuery("select time, app_name, package_name, version, sdk_int, platform, machine, scheme, model, market_model, mode, working_mode, remark, view_size, surface_view from session where id = ?", new java.lang.String[]{r3.toString()});
        a.xk1.z(r3, "database.rawQuery(\n     … sessionId)\n            )");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x034f, code lost:
    
        if (r3.moveToNext() != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0368, code lost:
    
        r17 = r3.getLong(0);
        r1 = r3.getString(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0375, code lost:
    
        r7 = r3.getString(2);
        r8 = r3.getString(3);
        r20 = r3.getInt(4);
        r6 = r3.getString(5);
        r5 = r3.getString(6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x038a, code lost:
    
        r4 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x038d, code lost:
    
        r12 = r3.getString(7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0393, code lost:
    
        r4 = r3.getString(8);
        r28 = r3.getString(9);
        r9 = r3.getString(10);
        r10 = r3.getString(11);
        r11 = r3.getString(12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03b1, code lost:
    
        if (r11 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03b3, code lost:
    
        r11 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03b5, code lost:
    
        r30 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03bd, code lost:
    
        r11 = r3.getString(13);
        r11 = r3.getString(14);
        r3.close();
        r3 = r15.g();
        a.xk1.z(r3, "database");
        r3 = a.h81.i(r3);
        r11 = new java.util.ArrayList();
        r3 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03ea, code lost:
    
        if (r3.hasNext() == false) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03ec, code lost:
    
        r39 = r13;
        r13 = r3.next();
        r14 = (java.lang.String) r13;
        r33 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03fd, code lost:
    
        if (a.xk1.g(r14, "id") != false) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0405, code lost:
    
        if (a.xk1.g(r14, "session") != false) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0407, code lost:
    
        r11.add(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x040a, code lost:
    
        r3 = r33;
        r13 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x040f, code lost:
    
        r39 = r13;
        r3 = a.ww.B2(r11, ",", null, null, null, 62);
        r15.g().beginTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0428, code lost:
    
        a.xk1.z(r7, "packageName");
        a.xk1.z(r1, "appName");
        a.xk1.z(r8, "version");
        a.xk1.z(r6, "platform");
        a.xk1.z(r5, "machine");
        a.xk1.z(r12, "scheme");
        a.xk1.z(r4, "model");
        a.xk1.z(r9, "mode");
        a.xk1.z(r10, "workingMode");
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0455, code lost:
    
        r1 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0483, code lost:
    
        r5 = r15.a(r7, r1, r8, r20, r6, r5, r12, r4, r28, r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0489, code lost:
    
        if (r5 < 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x048b, code lost:
    
        r15.g().execSQL("update session set time = ?, remark = ?, modified_from = ? where id = ?", new java.lang.Object[]{java.lang.Long.valueOf(r17), r30, java.lang.Long.valueOf(r39), java.lang.Long.valueOf(r5)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04b3, code lost:
    
        r15.V(r5, r11, r11);
        r7 = r15.g().rawQuery("select max(id) from fps_record", null);
        a.xk1.z(r7, "database.rawQuery(\"selec…) from fps_record\", null)");
        r7.moveToNext();
        r9 = r7.getLong(0);
        r7.close();
        r15.g().execSQL("create temp table clip_transition_ids(id integer primary key)");
        r7 = a.ww.u2(r2).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04e6, code lost:
    
        if (r7.hasNext() == false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x04e8, code lost:
    
        r11 = (java.util.List) r7.next();
        r15.g().execSQL("insert into clip_transition_ids values " + a.ww.B2(r11, ",", null, null, a.yk0.f, 30));
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0517, code lost:
    
        r15.g().execSQL("insert into fps_record(id, session, " + r3 + ") select id + " + r9 + ", " + r5 + ", " + r3 + " from fps_record where session = " + r39 + " and id not in (select id from clip_transition_ids)");
        r7 = r15.g();
        r8 = new java.lang.StringBuilder();
        r8.append("insert into perf_event(id, session, cycles, instructions, ddr_freq, mem_available) select id + ");
        r8.append(r9);
        r8.append(", ");
        r8.append(r5);
        r8.append(", cycles, instructions, ddr_freq, mem_available from perf_event where session = ");
        r8.append(r39);
        r8.append(" and id not in (select id from clip_transition_ids)");
        r7.execSQL(r8.toString());
        r15.g().execSQL("insert into threads(rid, session, tid, duration, wait, interval, load, comm, cpus, cpu, pcount) select rid + " + r9 + ", " + r5 + ", tid, duration, wait, interval, load, comm, cpus, cpu, pcount from threads where session = " + r39 + " and rid not in (select id from clip_transition_ids)");
        r15.g().execSQL("drop table clip_transition_ids");
        r15.n(r5, 0.0d);
        r15.g().setTransactionSuccessful();
        r0 = new a.z71(r5, 0, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x05c4, code lost:
    
        r15.g().endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x05dc, code lost:
    
        throw new java.lang.Exception("createSession failed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0514, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05e4, code lost:
    
        r1.g().endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x05eb, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x05cf, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x05d0, code lost:
    
        r1 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x05dd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x05de, code lost:
    
        r1 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x03b8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03b9, code lost:
    
        r43 = "@Scene";
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x05ec, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x05ed, code lost:
    
        r43 = "@Scene";
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0351, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0359, code lost:
    
        r0 = new a.z71(0, 6, 1);
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0362, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0363, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0062, code lost:
    
        r2 = r7;
        r43 = "@Scene";
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x035f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0360, code lost:
    
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0321, code lost:
    
        r0 = new a.z71(0, 5, 1);
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0327, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0291 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x063d A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [a.h81] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r2v0, types: [a.m00] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [long] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v50 */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        Object obj2;
        ActivityFpsSession activityFpsSession;
        ?? r4;
        z71 z71Var;
        int i;
        y01 y01Var;
        b9 b9Var;
        Object obj3;
        ArrayList k;
        ArrayList arrayList;
        ArrayList arrayList2;
        float f;
        Iterator it;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        ?? r2 = m00.c;
        int i3 = this.g;
        if (i3 == 0) {
            xk1.B1(obj);
            ActivityFpsSession activityFpsSession2 = this.h;
            h81 h81Var = activityFpsSession2.M0;
            long j = this.i;
            h81Var.getClass();
            ?? r7 = 0;
            try {
                k = h81Var.k(j);
            } catch (Exception e) {
                e = e;
                obj2 = r2;
                activityFpsSession = activityFpsSession2;
            }
            if (k.size() < 2) {
                Log.e("@Scene", "clipTransition: 会话 " + j + " 缺少线程负载数据，无法识别转场");
                z71Var = new z71(0L, 2, 1);
                obj2 = r2;
                activityFpsSession = activityFpsSession2;
            } else {
                List M2 = ww.M2(k, 2);
                int i4 = 10;
                try {
                    arrayList = new ArrayList(sq.Y1(M2, 10));
                    Iterator it2 = M2.iterator();
                    while (it2.hasNext()) {
                        try {
                            fp1 fp1Var = (fp1) it2.next();
                            ArrayList j2 = h81Var.j(fp1Var.f159a, j, fp1Var.a());
                            int G0 = xk1.G0(sq.Y1(j2, i4));
                            if (G0 < 16) {
                                G0 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
                            for (Iterator it3 = j2.iterator(); it3.hasNext(); it3 = it3) {
                                ep1 ep1Var = (ep1) it3.next();
                                activityFpsSession = activityFpsSession2;
                                try {
                                    linkedHashMap.put(Long.valueOf(ep1Var.b), Double.valueOf(ep1Var.i));
                                    it2 = it2;
                                    activityFpsSession2 = activityFpsSession;
                                } catch (Exception e2) {
                                    e = e2;
                                    obj2 = r2;
                                    String str = "@Scene";
                                    r2 = 0;
                                    r4 = 7;
                                    Log.e(str, "clipTransition " + e.getMessage());
                                    i = 1;
                                    z71Var = new z71(r2, r4, 1);
                                    j40 j40Var = za0.f763a;
                                    y01Var = a11.f10a;
                                    b9Var = new b9(this.j, z71Var, activityFpsSession, null);
                                    this.g = i;
                                    obj3 = obj2;
                                    if (q30.L1(y01Var, b9Var, this) == obj3) {
                                    }
                                    return ur1.f627a;
                                }
                            }
                            arrayList.add(linkedHashMap);
                            it2 = it2;
                            activityFpsSession2 = activityFpsSession2;
                            i4 = 10;
                        } catch (Exception e3) {
                            e = e3;
                            activityFpsSession = activityFpsSession2;
                        }
                    }
                    activityFpsSession = activityFpsSession2;
                    arrayList2 = new ArrayList();
                    SQLiteDatabase g = h81Var.g();
                    StringBuilder sb = new StringBuilder();
                    sb.append(j);
                    int i5 = 0;
                    Cursor rawQuery = g.rawQuery("select id, fps, gpu_load from fps_record where session = ? order by id", new String[]{sb.toString()});
                    xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                    while (rawQuery.moveToNext()) {
                        arrayList2.add(new gr1(Long.valueOf(rawQuery.getLong(i5)), Float.valueOf(rawQuery.getFloat(1)), Float.valueOf(rawQuery.getFloat(2))));
                        i5 = 0;
                    }
                    rawQuery.close();
                } catch (Exception e4) {
                    e = e4;
                    obj2 = r2;
                    activityFpsSession = activityFpsSession2;
                }
                if (arrayList2.size() < 10) {
                    z71Var = new z71(0L, 3, 1);
                    obj2 = r2;
                } else {
                    r4 = arrayList2.iterator();
                    try {
                    } catch (Exception e5) {
                        e = e5;
                    }
                    if (!r4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float floatValue = ((Number) ((gr1) r4.next()).e).floatValue();
                    while (r4.hasNext()) {
                        floatValue = Math.max(floatValue, ((Number) ((gr1) r4.next()).e).floatValue());
                    }
                    ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(Float.valueOf(((Number) ((gr1) it4.next()).d).floatValue()));
                    }
                    List K2 = ww.K2(arrayList3);
                    float floatValue2 = ((Number) K2.get(K2.size() / 2)).floatValue() * 0.6f;
                    ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList2, 10));
                    Iterator it5 = arrayList2.iterator();
                    int i6 = 0;
                    Object obj4 = r2;
                    while (true) {
                        obj2 = obj4;
                        if (!it5.hasNext()) {
                            break;
                        }
                        try {
                            Object next = it5.next();
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                xk1.A1();
                                throw null;
                            }
                            try {
                                gr1 gr1Var = (gr1) next;
                                long longValue = ((Number) gr1Var.c).longValue();
                                float floatValue3 = ((Number) gr1Var.d).floatValue();
                                float floatValue4 = ((Number) gr1Var.e).floatValue();
                                if (floatValue3 < floatValue2) {
                                    f = floatValue2;
                                    if (i6 >= 3) {
                                        it = it5;
                                        if (i6 < arrayList2.size() - 3 && !arrayList.isEmpty()) {
                                            Iterator it6 = arrayList.iterator();
                                            while (it6.hasNext()) {
                                                Iterator it7 = it6;
                                                Double d = (Double) ((Map) it6.next()).get(Long.valueOf(longValue));
                                                if ((d != null ? d.doubleValue() : 0.0d) < 45.0d) {
                                                    it6 = it7;
                                                }
                                            }
                                        }
                                    } else {
                                        it = it5;
                                    }
                                    z = true;
                                    if (floatValue > 0.0f && i6 > 0) {
                                        i2 = i6 - 1;
                                        if (floatValue3 < ((Number) ((gr1) arrayList2.get(i2)).d).floatValue() * 0.7f && floatValue4 < ((Number) ((gr1) arrayList2.get(i2)).e).floatValue() * 0.3f) {
                                            z2 = true;
                                            if (!z && !z2) {
                                                z3 = false;
                                                arrayList4.add(Boolean.valueOf(z3));
                                                floatValue2 = f;
                                                obj4 = obj2;
                                                i6 = i7;
                                                it5 = it;
                                            }
                                            z3 = true;
                                            arrayList4.add(Boolean.valueOf(z3));
                                            floatValue2 = f;
                                            obj4 = obj2;
                                            i6 = i7;
                                            it5 = it;
                                        }
                                    }
                                    z2 = false;
                                    if (!z) {
                                        z3 = false;
                                        arrayList4.add(Boolean.valueOf(z3));
                                        floatValue2 = f;
                                        obj4 = obj2;
                                        i6 = i7;
                                        it5 = it;
                                    }
                                    z3 = true;
                                    arrayList4.add(Boolean.valueOf(z3));
                                    floatValue2 = f;
                                    obj4 = obj2;
                                    i6 = i7;
                                    it5 = it;
                                } else {
                                    f = floatValue2;
                                    it = it5;
                                }
                                z = false;
                                if (floatValue > 0.0f) {
                                    i2 = i6 - 1;
                                    if (floatValue3 < ((Number) ((gr1) arrayList2.get(i2)).d).floatValue() * 0.7f) {
                                        z2 = true;
                                        if (!z) {
                                        }
                                        z3 = true;
                                        arrayList4.add(Boolean.valueOf(z3));
                                        floatValue2 = f;
                                        obj4 = obj2;
                                        i6 = i7;
                                        it5 = it;
                                    }
                                }
                                z2 = false;
                                if (!z) {
                                }
                                z3 = true;
                                arrayList4.add(Boolean.valueOf(z3));
                                floatValue2 = f;
                                obj4 = obj2;
                                i6 = i7;
                                it5 = it;
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                        String str2 = "@Scene";
                        r2 = 0;
                        r4 = 7;
                        Log.e(str2, "clipTransition " + e.getMessage());
                        i = 1;
                        z71Var = new z71(r2, r4, 1);
                    }
                }
            }
            i = 1;
            j40 j40Var2 = za0.f763a;
            y01Var = a11.f10a;
            b9Var = new b9(this.j, z71Var, activityFpsSession, null);
            this.g = i;
            obj3 = obj2;
            if (q30.L1(y01Var, b9Var, this) == obj3) {
                return obj3;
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
        return ((c9) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
