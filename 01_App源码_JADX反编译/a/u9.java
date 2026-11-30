package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class u9 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFpsSession h;
    public final /* synthetic */ Long i;
    public final /* synthetic */ FpsWatchSession j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(ActivityFpsSession activityFpsSession, Long l, FpsWatchSession fpsWatchSession, kz kzVar) {
        super(2, kzVar);
        this.h = activityFpsSession;
        this.i = l;
        this.j = fpsWatchSession;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u9(this.h, this.i, this.j, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02a1 A[Catch: Exception -> 0x02a6, LOOP:3: B:105:0x029b->B:108:0x02a1, LOOP_END, TryCatch #10 {Exception -> 0x02a6, blocks: (B:106:0x029b, B:108:0x02a1, B:110:0x02a8), top: B:105:0x029b }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0160 A[Catch: Exception -> 0x0169, LOOP:0: B:42:0x015a->B:45:0x0160, LOOP_END, TryCatch #4 {Exception -> 0x0169, blocks: (B:43:0x015a, B:45:0x0160, B:47:0x0166), top: B:42:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019b A[Catch: Exception -> 0x01a4, LOOP:1: B:53:0x0195->B:56:0x019b, LOOP_END, TryCatch #11 {Exception -> 0x01a4, blocks: (B:54:0x0195, B:56:0x019b, B:58:0x01a1), top: B:53:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d6 A[Catch: Exception -> 0x01df, LOOP:2: B:64:0x01d0->B:67:0x01d6, LOOP_END, TryCatch #8 {Exception -> 0x01df, blocks: (B:65:0x01d0, B:67:0x01d6, B:69:0x01dc), top: B:64:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0266  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var;
        ur1 ur1Var;
        double d;
        double d2;
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str;
        Cursor rawQuery;
        int i9;
        Cursor rawQuery2;
        Cursor rawQuery3;
        Cursor rawQuery4;
        int O;
        int m1;
        m00 m00Var2 = m00.c;
        int i10 = this.g;
        ur1 ur1Var2 = ur1.f627a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
            return ur1Var2;
        }
        xk1.B1(obj);
        ActivityFpsSession activityFpsSession = this.h;
        h81 h81Var = activityFpsSession.M0;
        Long l = this.i;
        xk1.z(l, "sessionId");
        FpsWatchSession o = h81Var.o(l.longValue());
        if (o == null) {
            return ur1Var2;
        }
        long longValue = l.longValue();
        h81 h81Var2 = activityFpsSession.M0;
        a81 h = h81Var2.h(longValue);
        long K = h81Var2.K(l.longValue());
        b81 Q = h81Var2.Q(l.longValue());
        long longValue2 = l.longValue();
        h81Var2.getClass();
        try {
            O = h81Var2.O(longValue2);
            m1 = xk1.m1(O * 0.05f);
        } catch (Exception unused) {
            m00Var = m00Var2;
            ur1Var = ur1Var2;
        }
        if (O > 100) {
            SQLiteDatabase g = h81Var2.g();
            ur1Var = ur1Var2;
            try {
                String[] strArr = new String[2];
                m00Var = m00Var2;
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(longValue2);
                    strArr[0] = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m1);
                    strArr[1] = sb2.toString();
                    Cursor rawQuery5 = g.rawQuery("select avg(fps) from (select * from (select fps from fps_record where session = ?) order by fps asc LIMIT ?)", strArr);
                    xk1.z(rawQuery5, "database.rawQuery(\n     …      )\n                )");
                    d = rawQuery5.moveToNext() ? rawQuery5.getDouble(0) : 0.0d;
                    try {
                        rawQuery5.close();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    d = 0.0d;
                    d2 = d;
                    float w = Q != null ? Q.n : h81Var2.w(l.longValue());
                    if (Q != null) {
                    }
                    long longValue3 = l.longValue();
                    h81Var2.getClass();
                    SQLiteDatabase g2 = h81Var2.g();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(longValue3);
                    int i11 = 0;
                    rawQuery4 = g2.rawQuery("select avg(bat_current) from fps_record where session = ?", new String[]{sb3.toString()});
                    xk1.z(rawQuery4, "database.rawQuery(\n     … sessionId)\n            )");
                    i3 = 0;
                    while (rawQuery4.moveToNext()) {
                    }
                    rawQuery4.close();
                    int i12 = i3;
                    long longValue4 = l.longValue();
                    h81Var2.getClass();
                    SQLiteDatabase g3 = h81Var2.g();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(longValue4);
                    int i13 = 0;
                    rawQuery3 = g3.rawQuery("select max(bat_current) from fps_record where session = ?", new String[]{sb4.toString()});
                    xk1.z(rawQuery3, "database.rawQuery(\n     … sessionId)\n            )");
                    i4 = 0;
                    while (rawQuery3.moveToNext()) {
                    }
                    rawQuery3.close();
                    int i14 = i4;
                    long longValue5 = l.longValue();
                    h81Var2.getClass();
                    SQLiteDatabase g4 = h81Var2.g();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(longValue5);
                    int i15 = 0;
                    rawQuery2 = g4.rawQuery("select min(bat_current) from fps_record where session = ?", new String[]{sb5.toString()});
                    xk1.z(rawQuery2, "database.rawQuery(\n     … sessionId)\n            )");
                    i5 = 0;
                    while (rawQuery2.moveToNext()) {
                    }
                    rawQuery2.close();
                    int i16 = i5;
                    float E = Q != null ? Q.c : h81Var2.E(l.longValue());
                    float F = Q != null ? Q.b : h81Var2.F(l.longValue());
                    float B = Q != null ? Q.f41a : h81Var2.B(l.longValue());
                    double C = Q != null ? Q.e : h81Var2.C(l.longValue());
                    double M = Q != null ? Q.j : h81Var2.M(l.longValue());
                    double N = Q != null ? Q.i : h81Var2.N(l.longValue());
                    double L = Q != null ? Q.h : h81Var2.L(l.longValue());
                    int J = Q != null ? Q.f : h81Var2.J(l.longValue());
                    int q = Q != null ? Q.g : h81Var2.q(l.longValue());
                    long longValue6 = l.longValue();
                    h81Var2.getClass();
                    SQLiteDatabase g5 = h81Var2.g();
                    String[] strArr2 = new String[1];
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(longValue6);
                    i6 = 0;
                    strArr2[0] = sb6.toString();
                    rawQuery = g5.rawQuery("select max(max_ftime) from fps_record where session = ?", strArr2);
                    xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                    i9 = 0;
                    while (rawQuery.moveToNext()) {
                        try {
                        } catch (Exception unused4) {
                            i7 = i9;
                            i8 = i7;
                            str = activityFpsSession.N0;
                            if (str.length() == 0) {
                            }
                            activityFpsSession.O0 = ((Object) str) + "(" + o.packageVersion + ")";
                            j40 j40Var = za0.f763a;
                            y01 y01Var = a11.f10a;
                            t9 t9Var = new t9(this.h, K, f, i2, o, w, d2, E, F, B, C, i12, i14, i16, M, N, L, J, q, i8, h, this.j, null);
                            this.g = 1;
                            Object L1 = q30.L1(y01Var, t9Var, this);
                            m00 m00Var3 = m00Var;
                            if (L1 == m00Var3) {
                            }
                        }
                    }
                    rawQuery.close();
                    i8 = i9;
                    str = activityFpsSession.N0;
                    if (str.length() == 0) {
                    }
                    activityFpsSession.O0 = ((Object) str) + "(" + o.packageVersion + ")";
                    j40 j40Var2 = za0.f763a;
                    y01 y01Var2 = a11.f10a;
                    t9 t9Var2 = new t9(this.h, K, f, i2, o, w, d2, E, F, B, C, i12, i14, i16, M, N, L, J, q, i8, h, this.j, null);
                    this.g = 1;
                    Object L12 = q30.L1(y01Var2, t9Var2, this);
                    m00 m00Var32 = m00Var;
                    if (L12 == m00Var32) {
                    }
                }
            } catch (Exception unused5) {
                m00Var = m00Var2;
            }
            d2 = d;
            float w2 = Q != null ? Q.n : h81Var2.w(l.longValue());
            if (Q != null) {
                float f2 = Q.k;
                i2 = f2 > 45.0f ? h81Var2.R(l.longValue(), "temperature", 45.0f) : 0;
                f = f2;
            } else {
                ArrayList S = h81Var2.S(l.longValue());
                Float H2 = ww.H2(S);
                float floatValue = H2 != null ? H2.floatValue() : -1.0f;
                if (S.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = S.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((Number) it.next()).floatValue() > 45.0f && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                f = floatValue;
                i2 = i;
            }
            long longValue32 = l.longValue();
            h81Var2.getClass();
            try {
                SQLiteDatabase g22 = h81Var2.g();
                StringBuilder sb32 = new StringBuilder();
                sb32.append(longValue32);
                int i112 = 0;
                rawQuery4 = g22.rawQuery("select avg(bat_current) from fps_record where session = ?", new String[]{sb32.toString()});
                xk1.z(rawQuery4, "database.rawQuery(\n     … sessionId)\n            )");
                i3 = 0;
                while (rawQuery4.moveToNext()) {
                    i3 = rawQuery4.getInt(i112);
                    i112 = 0;
                }
                rawQuery4.close();
            } catch (Exception unused6) {
                i3 = 0;
            }
            int i122 = i3;
            long longValue42 = l.longValue();
            h81Var2.getClass();
            try {
                SQLiteDatabase g32 = h81Var2.g();
                StringBuilder sb42 = new StringBuilder();
                sb42.append(longValue42);
                int i132 = 0;
                rawQuery3 = g32.rawQuery("select max(bat_current) from fps_record where session = ?", new String[]{sb42.toString()});
                xk1.z(rawQuery3, "database.rawQuery(\n     … sessionId)\n            )");
                i4 = 0;
                while (rawQuery3.moveToNext()) {
                    i4 = rawQuery3.getInt(i132);
                    i132 = 0;
                }
                rawQuery3.close();
            } catch (Exception unused7) {
                i4 = 0;
            }
            int i142 = i4;
            long longValue52 = l.longValue();
            h81Var2.getClass();
            try {
                SQLiteDatabase g42 = h81Var2.g();
                StringBuilder sb52 = new StringBuilder();
                sb52.append(longValue52);
                int i152 = 0;
                rawQuery2 = g42.rawQuery("select min(bat_current) from fps_record where session = ?", new String[]{sb52.toString()});
                xk1.z(rawQuery2, "database.rawQuery(\n     … sessionId)\n            )");
                i5 = 0;
                while (rawQuery2.moveToNext()) {
                    i5 = rawQuery2.getInt(i152);
                    i152 = 0;
                }
                rawQuery2.close();
            } catch (Exception unused8) {
                i5 = 0;
            }
            int i162 = i5;
            float E2 = Q != null ? Q.c : h81Var2.E(l.longValue());
            float F2 = Q != null ? Q.b : h81Var2.F(l.longValue());
            float B2 = Q != null ? Q.f41a : h81Var2.B(l.longValue());
            double C2 = Q != null ? Q.e : h81Var2.C(l.longValue());
            double M2 = Q != null ? Q.j : h81Var2.M(l.longValue());
            double N2 = Q != null ? Q.i : h81Var2.N(l.longValue());
            double L2 = Q != null ? Q.h : h81Var2.L(l.longValue());
            int J2 = Q != null ? Q.f : h81Var2.J(l.longValue());
            int q2 = Q != null ? Q.g : h81Var2.q(l.longValue());
            long longValue62 = l.longValue();
            h81Var2.getClass();
            try {
                SQLiteDatabase g52 = h81Var2.g();
                String[] strArr22 = new String[1];
                StringBuilder sb62 = new StringBuilder();
                sb62.append(longValue62);
                i6 = 0;
            } catch (Exception unused9) {
                i6 = 0;
            }
            try {
                strArr22[0] = sb62.toString();
                rawQuery = g52.rawQuery("select max(max_ftime) from fps_record where session = ?", strArr22);
                xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
                i9 = 0;
                while (rawQuery.moveToNext()) {
                    i9 = rawQuery.getInt(0);
                }
                rawQuery.close();
                i8 = i9;
            } catch (Exception unused10) {
                i7 = i6;
                i8 = i7;
                str = activityFpsSession.N0;
                if (str.length() == 0) {
                }
                activityFpsSession.O0 = ((Object) str) + "(" + o.packageVersion + ")";
                j40 j40Var22 = za0.f763a;
                y01 y01Var22 = a11.f10a;
                t9 t9Var22 = new t9(this.h, K, f, i2, o, w2, d2, E2, F2, B2, C2, i122, i142, i162, M2, N2, L2, J2, q2, i8, h, this.j, null);
                this.g = 1;
                Object L122 = q30.L1(y01Var22, t9Var22, this);
                m00 m00Var322 = m00Var;
                if (L122 == m00Var322) {
                }
            }
            str = activityFpsSession.N0;
            if (str.length() == 0) {
                str = o.appName;
            }
            activityFpsSession.O0 = ((Object) str) + "(" + o.packageVersion + ")";
            j40 j40Var222 = za0.f763a;
            y01 y01Var222 = a11.f10a;
            t9 t9Var222 = new t9(this.h, K, f, i2, o, w2, d2, E2, F2, B2, C2, i122, i142, i162, M2, N2, L2, J2, q2, i8, h, this.j, null);
            this.g = 1;
            Object L1222 = q30.L1(y01Var222, t9Var222, this);
            m00 m00Var3222 = m00Var;
            return L1222 == m00Var3222 ? m00Var3222 : ur1Var;
        }
        m00Var = m00Var2;
        ur1Var = ur1Var2;
        d2 = 0.0d;
        float w22 = Q != null ? Q.n : h81Var2.w(l.longValue());
        if (Q != null) {
        }
        long longValue322 = l.longValue();
        h81Var2.getClass();
        SQLiteDatabase g222 = h81Var2.g();
        StringBuilder sb322 = new StringBuilder();
        sb322.append(longValue322);
        int i1122 = 0;
        rawQuery4 = g222.rawQuery("select avg(bat_current) from fps_record where session = ?", new String[]{sb322.toString()});
        xk1.z(rawQuery4, "database.rawQuery(\n     … sessionId)\n            )");
        i3 = 0;
        while (rawQuery4.moveToNext()) {
        }
        rawQuery4.close();
        int i1222 = i3;
        long longValue422 = l.longValue();
        h81Var2.getClass();
        SQLiteDatabase g322 = h81Var2.g();
        StringBuilder sb422 = new StringBuilder();
        sb422.append(longValue422);
        int i1322 = 0;
        rawQuery3 = g322.rawQuery("select max(bat_current) from fps_record where session = ?", new String[]{sb422.toString()});
        xk1.z(rawQuery3, "database.rawQuery(\n     … sessionId)\n            )");
        i4 = 0;
        while (rawQuery3.moveToNext()) {
        }
        rawQuery3.close();
        int i1422 = i4;
        long longValue522 = l.longValue();
        h81Var2.getClass();
        SQLiteDatabase g422 = h81Var2.g();
        StringBuilder sb522 = new StringBuilder();
        sb522.append(longValue522);
        int i1522 = 0;
        rawQuery2 = g422.rawQuery("select min(bat_current) from fps_record where session = ?", new String[]{sb522.toString()});
        xk1.z(rawQuery2, "database.rawQuery(\n     … sessionId)\n            )");
        i5 = 0;
        while (rawQuery2.moveToNext()) {
        }
        rawQuery2.close();
        int i1622 = i5;
        float E22 = Q != null ? Q.c : h81Var2.E(l.longValue());
        float F22 = Q != null ? Q.b : h81Var2.F(l.longValue());
        float B22 = Q != null ? Q.f41a : h81Var2.B(l.longValue());
        double C22 = Q != null ? Q.e : h81Var2.C(l.longValue());
        double M22 = Q != null ? Q.j : h81Var2.M(l.longValue());
        double N22 = Q != null ? Q.i : h81Var2.N(l.longValue());
        double L22 = Q != null ? Q.h : h81Var2.L(l.longValue());
        int J22 = Q != null ? Q.f : h81Var2.J(l.longValue());
        int q22 = Q != null ? Q.g : h81Var2.q(l.longValue());
        long longValue622 = l.longValue();
        h81Var2.getClass();
        SQLiteDatabase g522 = h81Var2.g();
        String[] strArr222 = new String[1];
        StringBuilder sb622 = new StringBuilder();
        sb622.append(longValue622);
        i6 = 0;
        strArr222[0] = sb622.toString();
        rawQuery = g522.rawQuery("select max(max_ftime) from fps_record where session = ?", strArr222);
        xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
        i9 = 0;
        while (rawQuery.moveToNext()) {
        }
        rawQuery.close();
        i8 = i9;
        str = activityFpsSession.N0;
        if (str.length() == 0) {
        }
        activityFpsSession.O0 = ((Object) str) + "(" + o.packageVersion + ")";
        j40 j40Var2222 = za0.f763a;
        y01 y01Var2222 = a11.f10a;
        t9 t9Var2222 = new t9(this.h, K, f, i2, o, w22, d2, E22, F22, B22, C22, i1222, i1422, i1622, M22, N22, L22, J22, q22, i8, h, this.j, null);
        this.g = 1;
        Object L12222 = q30.L1(y01Var2222, t9Var2222, this);
        m00 m00Var32222 = m00Var;
        if (L12222 == m00Var32222) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((u9) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
