package a;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Timer;

/* loaded from: classes.dex */
public final class gi0 {
    public static WindowManager A;
    public static Boolean B = Boolean.FALSE;
    public static volatile long C = -1;
    public static View D;
    public static Timer E;
    public static final uh0 z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f187a;
    public final h81 b;
    public long c;
    public long d;
    public int e;
    public int f;
    public String g;
    public Integer h;
    public String i;
    public double j;
    public ArrayList k;
    public final ym1 l;
    public final ym1 m;
    public final hh0 n;
    public View o;
    public TextView p;
    public FrameLayout q;
    public View r;
    public final mz s;
    public final ym1 t;
    public final ym1 u;
    public final rt v;
    public final l41 w;
    public String x;
    public final boolean y;

    static {
        int i = 0;
        z = new uh0(i, i);
    }

    public gi0(Context context) {
        xk1.A(context, "context");
        int i = hk0.t;
        Context a2 = uh0.a(context);
        this.f187a = a2;
        this.b = new h81(a2);
        this.k = new ArrayList();
        this.l = new ym1(new vh0(this, 2));
        this.m = new ym1(new vh0(this, 3));
        int i2 = 1;
        this.n = new hh0(i2, this);
        mz mzVar = new mz();
        mz.l = mz.v();
        this.s = mzVar;
        this.t = new ym1(new vh0(this, i2));
        this.u = new ym1(new vh0(this, 0));
        this.v = new rt();
        this.w = new l41();
        f30 f30Var = f30.f142a;
        this.y = xk1.g(f30.u(), "root");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(34:(2:3|(41:5|6|7|(1:(1:10)(2:113|114))(4:115|(9:117|(1:119)(1:230)|120|(1:122)|123|(2:(1:228)|229)|127|(1:226)(5:131|(1:135)|136|(1:138)|139)|(27:141|(1:143)|144|(1:146)|147|148|(21:151|(5:153|154|(6:156|157|158|159|160|161)|216|217)(3:218|219|220)|162|163|(1:165)|166|167|(6:194|195|(4:197|198|(2:200|201)(1:203)|202)|205|206|(12:210|170|171|(1:173)|174|(1:176)(1:193)|177|(1:179)(1:192)|(1:181)(1:191)|182|183|(2:185|(2:187|188)(1:189))(37:190|12|13|(3:106|107|108)(1:15)|16|17|18|19|20|(3:22|(2:25|23)|26)|27|(3:29|(2:32|30)|33)|34|35|36|37|38|39|40|(2:43|41)|44|45|46|47|48|49|50|51|52|53|(2:56|54)|57|58|59|(3:62|(1:64)(3:65|66|67)|60)|69|(1:71))))|169|170|171|(0)|174|(0)(0)|177|(0)(0)|(0)(0)|182|183|(0)(0)|149)|222|223|215|163|(0)|166|167|(0)|169|170|171|(0)|174|(0)(0)|177|(0)(0)|(0)(0)|182|183|(0)(0)))(7:231|(2:235|(1:239))|(1:241)(1:246)|(1:243)(1:245)|244|80|(1:84))|82|83)|11|12|13|(0)(0)|16|17|18|19|20|(0)|27|(0)|34|35|36|37|38|39|40|(1:41)|44|45|46|47|48|49|50|51|52|53|(1:54)|57|58|59|(1:60)|69|(0)))|16|17|18|19|20|(0)|27|(0)|34|35|36|37|38|39|40|(1:41)|44|45|46|47|48|49|50|51|52|53|(1:54)|57|58|59|(1:60)|69|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(45:0|1|(2:3|(41:5|6|7|(1:(1:10)(2:113|114))(4:115|(9:117|(1:119)(1:230)|120|(1:122)|123|(2:(1:228)|229)|127|(1:226)(5:131|(1:135)|136|(1:138)|139)|(27:141|(1:143)|144|(1:146)|147|148|(21:151|(5:153|154|(6:156|157|158|159|160|161)|216|217)(3:218|219|220)|162|163|(1:165)|166|167|(6:194|195|(4:197|198|(2:200|201)(1:203)|202)|205|206|(12:210|170|171|(1:173)|174|(1:176)(1:193)|177|(1:179)(1:192)|(1:181)(1:191)|182|183|(2:185|(2:187|188)(1:189))(37:190|12|13|(3:106|107|108)(1:15)|16|17|18|19|20|(3:22|(2:25|23)|26)|27|(3:29|(2:32|30)|33)|34|35|36|37|38|39|40|(2:43|41)|44|45|46|47|48|49|50|51|52|53|(2:56|54)|57|58|59|(3:62|(1:64)(3:65|66|67)|60)|69|(1:71))))|169|170|171|(0)|174|(0)(0)|177|(0)(0)|(0)(0)|182|183|(0)(0)|149)|222|223|215|163|(0)|166|167|(0)|169|170|171|(0)|174|(0)(0)|177|(0)(0)|(0)(0)|182|183|(0)(0)))(7:231|(2:235|(1:239))|(1:241)(1:246)|(1:243)(1:245)|244|80|(1:84))|82|83)|11|12|13|(0)(0)|16|17|18|19|20|(0)|27|(0)|34|35|36|37|38|39|40|(1:41)|44|45|46|47|48|49|50|51|52|53|(1:54)|57|58|59|(1:60)|69|(0)))|247|6|7|(0)(0)|11|12|13|(0)(0)|16|17|18|19|20|(0)|27|(0)|34|35|36|37|38|39|40|(1:41)|44|45|46|47|48|49|50|51|52|53|(1:54)|57|58|59|(1:60)|69|(0)|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0671, code lost:
    
        if (r32 != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0673, code lost:
    
        r15.g().endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x05dc, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x05da, code lost:
    
        r42 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x05af, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0596, code lost:
    
        r3 = "]";
        r14 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x05a7, code lost:
    
        r3 = "]";
        r14 = r7;
        r12 = "[";
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0534, code lost:
    
        r42 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0687, code lost:
    
        if (r32 == false) goto L179;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0451 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0298 A[LOOP:8: B:164:0x0296->B:165:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0514 A[Catch: Exception -> 0x0534, all -> 0x0538, TryCatch #6 {Exception -> 0x0534, blocks: (B:20:0x047b, B:22:0x0514, B:23:0x0518, B:25:0x051e, B:27:0x053a, B:29:0x0541, B:30:0x0545, B:32:0x054b, B:34:0x055d, B:37:0x0577, B:40:0x0581, B:41:0x0588, B:43:0x058e, B:47:0x059f, B:48:0x05b0, B:50:0x05b5), top: B:19:0x047b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0541 A[Catch: Exception -> 0x0534, all -> 0x0538, TryCatch #6 {Exception -> 0x0534, blocks: (B:20:0x047b, B:22:0x0514, B:23:0x0518, B:25:0x051e, B:27:0x053a, B:29:0x0541, B:30:0x0545, B:32:0x054b, B:34:0x055d, B:37:0x0577, B:40:0x0581, B:41:0x0588, B:43:0x058e, B:47:0x059f, B:48:0x05b0, B:50:0x05b5), top: B:19:0x047b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x058e A[Catch: Exception -> 0x0534, all -> 0x0538, iw0 -> 0x0596, LOOP:2: B:41:0x0588->B:43:0x058e, LOOP_END, TRY_LEAVE, TryCatch #6 {Exception -> 0x0534, blocks: (B:20:0x047b, B:22:0x0514, B:23:0x0518, B:25:0x051e, B:27:0x053a, B:29:0x0541, B:30:0x0545, B:32:0x054b, B:34:0x055d, B:37:0x0577, B:40:0x0581, B:41:0x0588, B:43:0x058e, B:47:0x059f, B:48:0x05b0, B:50:0x05b5), top: B:19:0x047b }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05ca A[Catch: all -> 0x0538, iw0 -> 0x05dc, Exception -> 0x0687, LOOP:3: B:54:0x05c4->B:56:0x05ca, LOOP_END, TryCatch #7 {iw0 -> 0x05dc, blocks: (B:53:0x05ba, B:54:0x05c4, B:56:0x05ca, B:58:0x05d2), top: B:52:0x05ba }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05f3 A[Catch: all -> 0x0538, Exception -> 0x0687, TryCatch #10 {all -> 0x0538, blocks: (B:17:0x0465, B:20:0x047b, B:22:0x0514, B:23:0x0518, B:25:0x051e, B:27:0x053a, B:29:0x0541, B:30:0x0545, B:32:0x054b, B:34:0x055d, B:37:0x0577, B:40:0x0581, B:41:0x0588, B:43:0x058e, B:47:0x059f, B:48:0x05b0, B:50:0x05b5, B:53:0x05ba, B:54:0x05c4, B:56:0x05ca, B:58:0x05d2, B:59:0x05dd, B:60:0x05ed, B:62:0x05f3, B:64:0x0640, B:66:0x0661, B:67:0x0667, B:71:0x066a), top: B:16:0x0465 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x066a A[Catch: all -> 0x0538, Exception -> 0x0687, TRY_LEAVE, TryCatch #10 {all -> 0x0538, blocks: (B:17:0x0465, B:20:0x047b, B:22:0x0514, B:23:0x0518, B:25:0x051e, B:27:0x053a, B:29:0x0541, B:30:0x0545, B:32:0x054b, B:34:0x055d, B:37:0x0577, B:40:0x0581, B:41:0x0588, B:43:0x058e, B:47:0x059f, B:48:0x05b0, B:50:0x05b5, B:53:0x05ba, B:54:0x05c4, B:56:0x05ca, B:58:0x05d2, B:59:0x05dd, B:60:0x05ed, B:62:0x05f3, B:64:0x0640, B:66:0x0661, B:67:0x0667, B:71:0x066a), top: B:16:0x0465 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(final gi0 gi0Var, kz kzVar) {
        fi0 fi0Var;
        int i;
        String str;
        ur1 ur1Var;
        final gi0 gi0Var2;
        final double d;
        Integer[] numArr;
        String concat;
        m00 m00Var;
        String str2;
        String str3;
        String str4;
        String str5;
        e41 e41Var;
        gi0 gi0Var3;
        Integer[] numArr2;
        String str6;
        String str7;
        String str8;
        Double[] dArr;
        double length;
        int intValue;
        String str9;
        double d2;
        String str10;
        long j;
        boolean z2;
        String str11;
        String str12;
        int i2;
        Integer[] numArr3;
        Integer[] numArr4;
        String str13;
        double d3;
        long j2;
        String str14;
        int i3;
        Integer[] numArr5;
        String str15;
        char c;
        String str16;
        double d4;
        int i4;
        double d5;
        gi0 gi0Var4;
        int i5;
        e41 e41Var2;
        e41 e41Var3;
        Integer[] numArr6;
        String str17;
        Integer[] numArr7;
        Iterator it;
        int i6;
        Integer[] numArr8;
        h81 h81Var;
        Integer[] numArr9;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Iterator it2;
        Iterator it3;
        gi0Var.getClass();
        try {
            if (kzVar instanceof fi0) {
                fi0Var = (fi0) kzVar;
                int i7 = fi0Var.x;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    fi0Var.x = i7 - Integer.MIN_VALUE;
                    fi0 fi0Var2 = fi0Var;
                    Object obj = fi0Var2.v;
                    m00 m00Var2 = m00.c;
                    i = fi0Var2.x;
                    ur1 ur1Var2 = ur1.f627a;
                    String str18 = "discard";
                    String str19 = "ddr_freq";
                    String str20 = "fps";
                    if (i != 0) {
                        xk1.B1(obj);
                        long j3 = gi0Var.c;
                        l41 l41Var = gi0Var.w;
                        if (j3 > 0) {
                            String str21 = gi0Var.g;
                            Integer num = gi0Var.h;
                            l41Var.getClass();
                            String str22 = str21 == null ? "" : str21;
                            ip1 ip1Var = l41Var.f340a;
                            ip1Var.getClass();
                            ur1Var = ur1Var2;
                            if (!xk1.g(ip1Var.b, str22)) {
                                ip1Var.c.clear();
                            }
                            ip1Var.b = str22;
                            ip1Var.f254a = 1;
                            f30 f30Var = f30.f142a;
                            if (num == null || (concat = num.toString()) == null) {
                                if (str21 == null) {
                                    str21 = "";
                                }
                                concat = "pkg:".concat(str21);
                            }
                            String M = f30.M("adb-monitor-fps", concat, null);
                            if (xk1.g(M, "error") || M.length() <= 0) {
                                m00Var = m00Var2;
                                str2 = "cpu_load";
                                str3 = "gpu_load";
                                str4 = "";
                                str5 = "threads";
                                e41Var = null;
                            } else {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                jw0 jw0Var = new jw0(M);
                                e41 e41Var4 = new e41();
                                e41Var4.j = "";
                                str2 = "cpu_load";
                                e41Var4.o = ud0.c;
                                e41Var4.f270a = xk1.i0(jw0Var);
                                e41Var4.g = xk1.k0(jw0Var, "cpu_cycles");
                                e41Var4.h = xk1.k0(jw0Var, "cpu_instructions");
                                e41Var4.b = xk1.k0(jw0Var, "cpu_freq");
                                e41Var4.c = jw0Var.d("gpu_freq") / 1000;
                                e41Var4.d = jw0Var.d("gpu_load");
                                e41Var4.f = jw0Var.d("ddr_freq");
                                str3 = "gpu_load";
                                str4 = "";
                                double d6 = 10;
                                m00Var = m00Var2;
                                e41Var4.i = ((int) (jw0Var.c("cpu_temp") * d6)) / 10.0d;
                                e41Var4.j = jw0Var.h("view");
                                e41Var4.e = ((int) (jw0Var.c("fps") * d6)) / 10.0d;
                                e41Var4.p = jw0Var.k("discard", 0);
                                if (jw0Var.f295a.containsKey("frame_sequence") && !xk1.g(jw0Var.a("frame_sequence"), jw0.c)) {
                                    e41Var4.n = xk1.k0(jw0Var, "frame_sequence");
                                }
                                e41Var4.k = jw0Var.d("jank");
                                e41Var4.l = jw0Var.d("big_jank");
                                e41Var4.m = jw0Var.d("frame_time");
                                jw0Var.d("battery_capacity");
                                jw0Var.c("battery_temp");
                                jw0Var.c("battery_voltage");
                                str5 = "threads";
                                Object a2 = jw0Var.a(str5);
                                if (!xk1.g(a2, jw0.c)) {
                                    e41Var4.o = ip1Var.b((String) a2, 65535);
                                }
                                l41.c = elapsedRealtime;
                                l41.d = e41Var4;
                                e41Var = e41Var4;
                            }
                            if (e41Var != null) {
                                Integer[] numArr10 = e41Var.n;
                                gi0Var3 = gi0Var;
                                if (numArr10 != null) {
                                    vw.r2(gi0Var3.k, numArr10);
                                }
                                ym1 ym1Var = gi0Var3.t;
                                int intValue2 = ((Number) ym1Var.a()).intValue();
                                numArr2 = new Integer[intValue2];
                                for (int i8 = 0; i8 < intValue2; i8++) {
                                    numArr2[i8] = new Integer(0);
                                }
                                try {
                                    ArrayList arrayList = (ArrayList) gi0Var3.u.a();
                                    xk1.z(arrayList, "clusters");
                                    it = arrayList.iterator();
                                    i6 = 0;
                                } catch (Exception unused) {
                                }
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    int i9 = i6 + 1;
                                    if (i6 < 0) {
                                        str6 = str19;
                                        str7 = str20;
                                        str8 = str18;
                                        xk1.A1();
                                        throw null;
                                    }
                                    String[] strArr = (String[]) next;
                                    Iterator it4 = it;
                                    int intValue3 = e41Var.b[i6].intValue();
                                    xk1.z(strArr, "item");
                                    int length2 = strArr.length;
                                    str6 = str19;
                                    int i10 = 0;
                                    while (i10 < length2) {
                                        str7 = str20;
                                        try {
                                            String str23 = strArr[i10];
                                            str8 = str18;
                                            try {
                                                xk1.z(str23, "it");
                                                numArr2[Integer.parseInt(str23)] = new Integer(intValue3);
                                                i10++;
                                                str20 = str7;
                                                str18 = str8;
                                            } catch (Exception unused2) {
                                            }
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    i6 = i9;
                                    it = it4;
                                    str19 = str6;
                                    dArr = e41Var.f270a;
                                    double d7 = 0.0d;
                                    for (Double d8 : dArr) {
                                        d7 += d8.doubleValue();
                                    }
                                    length = d7 / dArr.length;
                                    intValue = ((Number) ym1Var.a()).intValue() / 2;
                                    if (intValue >= 2) {
                                        try {
                                            int intValue4 = ((Number) ym1Var.a()).intValue();
                                            d2 = 0.0d;
                                            while (intValue < intValue4) {
                                                double doubleValue = dArr[intValue].doubleValue();
                                                if (doubleValue > d2) {
                                                    d2 = doubleValue;
                                                }
                                                intValue++;
                                            }
                                        } catch (Exception e) {
                                            str9 = str4;
                                            Log.e(str9, e.getMessage());
                                        }
                                        if (d2 > 70.0d && d2 > length) {
                                            str9 = str4;
                                            length = d2;
                                            if (length < 0.0d) {
                                                length = 0.0d;
                                            }
                                            ym1 ym1Var2 = jt0.c;
                                            double f = jt0.f();
                                            if (jt0.a()) {
                                                str10 = str9;
                                                j = 0;
                                            } else {
                                                jt0.i();
                                                str10 = str9;
                                                j = -jt0.h;
                                            }
                                            z2 = gi0Var3.y;
                                            if (z2) {
                                                str11 = "jank";
                                                str12 = "big_jank";
                                                numArr3 = e41Var.g;
                                                i2 = 0;
                                            } else {
                                                str11 = "jank";
                                                str12 = "big_jank";
                                                i2 = 0;
                                                numArr3 = new Integer[0];
                                            }
                                            numArr4 = z2 ? e41Var.h : new Integer[i2];
                                            double d9 = e41Var.e;
                                            str13 = str5;
                                            int i11 = e41Var.k;
                                            int i12 = e41Var.l;
                                            int i13 = e41Var.m;
                                            if (gi0Var3.x == null) {
                                                String str24 = e41Var.j;
                                                f30 f30Var2 = f30.f142a;
                                                fi0Var2.f = gi0Var3;
                                                j2 = j;
                                                numArr5 = numArr10;
                                                fi0Var2.g = numArr5;
                                                fi0Var2.h = e41Var;
                                                fi0Var2.i = numArr2;
                                                fi0Var2.j = dArr;
                                                fi0Var2.k = numArr3;
                                                fi0Var2.l = numArr4;
                                                fi0Var2.m = str24;
                                                fi0Var2.n = gi0Var3;
                                                fi0Var2.o = d9;
                                                fi0Var2.p = length;
                                                fi0Var2.q = f;
                                                fi0Var2.r = j2;
                                                i3 = i11;
                                                fi0Var2.s = i3;
                                                fi0Var2.t = i12;
                                                i4 = i13;
                                                fi0Var2.u = i4;
                                                e41Var3 = e41Var;
                                                fi0Var2.x = 1;
                                                d3 = f;
                                                str15 = str6;
                                                d5 = length;
                                                c = 2;
                                                str = str7;
                                                str16 = str8;
                                                d4 = d9;
                                                str14 = str11;
                                                Object L = f30.L(f30Var2, "surface-view-size", str24, null, fi0Var2, 12);
                                                m00 m00Var3 = m00Var;
                                                if (L == m00Var3) {
                                                    return m00Var3;
                                                }
                                                gi0Var4 = gi0Var3;
                                                numArr6 = numArr3;
                                                str17 = str24;
                                                i5 = i12;
                                                numArr7 = numArr4;
                                                obj = L;
                                            } else {
                                                d3 = f;
                                                j2 = j;
                                                str14 = str11;
                                                i3 = i11;
                                                numArr5 = numArr10;
                                                str15 = str6;
                                                str = str7;
                                                c = 2;
                                                e41 e41Var5 = e41Var;
                                                str16 = str8;
                                                d4 = d9;
                                                i4 = i13;
                                                d5 = length;
                                                gi0Var4 = gi0Var3;
                                                i5 = i12;
                                                e41Var2 = e41Var5;
                                                double d10 = d5;
                                                long j4 = gi0Var4.c;
                                                int i14 = e41Var2.p;
                                                int i15 = i4;
                                                double d11 = e41Var2.i;
                                                double d12 = e41Var2.d;
                                                int i16 = e41Var2.c;
                                                Integer[] numArr11 = numArr5;
                                                int i17 = e41Var2.f;
                                                int i18 = jt0.f;
                                                double d13 = jt0.f292a;
                                                List<ep1> list = e41Var2.o;
                                                numArr8 = numArr3;
                                                h81Var = gi0Var4.b;
                                                h81Var.getClass();
                                                gi0 gi0Var5 = gi0Var4;
                                                kw0 kw0Var = kw0.d;
                                                kw0 kw0Var2 = kw0.c;
                                                numArr9 = numArr4;
                                                xk1.A(dArr, "cpuLoads");
                                                xk1.A(numArr2, "cpuFrequencies");
                                                xk1.A(list, str13);
                                                z3 = !h81Var.g().inTransaction();
                                                if (z3) {
                                                    try {
                                                        h81Var.g().beginTransaction();
                                                        z5 = z3;
                                                        z6 = true;
                                                    } catch (Exception unused4) {
                                                        gi0Var2 = gi0Var5;
                                                        int i19 = gi0Var2.e + 1;
                                                        gi0Var2.e = i19;
                                                        int i20 = gi0Var2.f;
                                                        if (i20 > 0 && i19 == i20) {
                                                            fq fqVar = Scene.e;
                                                            final int i21 = 0;
                                                            nv1.M(new Runnable(gi0Var2) { // from class: a.sh0
                                                                public final /* synthetic */ gi0 d;

                                                                {
                                                                    this.d = gi0Var2;
                                                                }

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    int i22 = i21;
                                                                    gi0 gi0Var6 = this.d;
                                                                    switch (i22) {
                                                                        case ShellHandlerBase.EVENT_START /* 0 */:
                                                                            xk1.A(gi0Var6, "this$0");
                                                                            gi0Var6.d();
                                                                            break;
                                                                        default:
                                                                            xk1.A(gi0Var6, "this$0");
                                                                            TextView textView = gi0Var6.p;
                                                                            if (textView != null) {
                                                                                textView.setText("--");
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            });
                                                            nv1.Y("(^_^)", 0);
                                                        }
                                                        numArr = numArr11;
                                                        d = d4;
                                                        gi0Var2.j = d;
                                                        fq fqVar2 = Scene.e;
                                                        nv1.M(new Runnable() { // from class: a.th0
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                String str25;
                                                                gi0 gi0Var6 = gi0.this;
                                                                xk1.A(gi0Var6, "this$0");
                                                                TextView textView = gi0Var6.p;
                                                                if (textView == null) {
                                                                    return;
                                                                }
                                                                double d14 = d;
                                                                if (d14 == 0.0d) {
                                                                    str25 = "0.0";
                                                                } else {
                                                                    String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d14)}, 1));
                                                                    xk1.z(format, "format(locale, format, *args)");
                                                                    if (am1.e2(format, ".0", false)) {
                                                                        String substring = format.substring(0, format.length() - 2);
                                                                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                                                        str25 = substring;
                                                                    } else {
                                                                        int i22 = am1.i2(format, '.', false, 6);
                                                                        if (i22 < 0 || d14 < 100.0d) {
                                                                            str25 = format;
                                                                        } else {
                                                                            SpannableString spannableString = new SpannableString(format);
                                                                            spannableString.setSpan(new RelativeSizeSpan(0.65f), i22, format.length(), 33);
                                                                            str25 = spannableString;
                                                                        }
                                                                    }
                                                                }
                                                                textView.setText(str25);
                                                            }
                                                        });
                                                        if (numArr != null) {
                                                        }
                                                        return ur1Var;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        z4 = false;
                                                        if (z4) {
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    z5 = z3;
                                                    z6 = false;
                                                }
                                                ContentValues contentValues = new ContentValues();
                                                contentValues.put("session", Long.valueOf(j4));
                                                String str25 = str;
                                                contentValues.put(str25, Double.valueOf(d4));
                                                contentValues.put(str14, Integer.valueOf(i3));
                                                contentValues.put(str12, Integer.valueOf(i5));
                                                contentValues.put(str16, Integer.valueOf(i14));
                                                contentValues.put("max_ftime", Integer.valueOf(i15));
                                                contentValues.put(str2, Double.valueOf(d10));
                                                contentValues.put("cpu_loads", h81.f(dArr));
                                                contentValues.put("cpu_frequencies", h81.e(numArr2));
                                                contentValues.put("cpu_temperature", Double.valueOf(d11));
                                                contentValues.put(str3, Double.valueOf(d12));
                                                contentValues.put("gpu_frequency", Integer.valueOf(i16));
                                                contentValues.put(str15, Integer.valueOf(i17));
                                                contentValues.put("capacity", Integer.valueOf(i18));
                                                contentValues.put("temperature", Double.valueOf(d13));
                                                contentValues.put("bat_current", Long.valueOf(j2));
                                                contentValues.put("voltage", Double.valueOf(d3));
                                                String str26 = str10;
                                                long insert = h81Var.g().insert("fps_record", str26, contentValues);
                                                ArrayList arrayList2 = new ArrayList();
                                                if (numArr8 != null) {
                                                    au1 C0 = xk1.C0(numArr8);
                                                    while (C0.hasNext()) {
                                                        arrayList2.add(Integer.valueOf(((Number) C0.next()).intValue()));
                                                    }
                                                }
                                                ArrayList arrayList3 = new ArrayList();
                                                if (numArr9 != null) {
                                                    au1 C02 = xk1.C0(numArr9);
                                                    while (C02.hasNext()) {
                                                        arrayList3.add(Integer.valueOf(((Number) C02.next()).intValue()));
                                                    }
                                                }
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("id", Long.valueOf(insert));
                                                contentValues2.put("session", Long.valueOf(j4));
                                                ql qlVar = new ql(6, 0);
                                                String str27 = "[";
                                                kw0 kw0Var3 = kw0Var2;
                                                qlVar.I(kw0Var3, str27);
                                                it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    qlVar.X(it3.next());
                                                }
                                                String str28 = "]";
                                                kw0 kw0Var4 = kw0Var;
                                                qlVar.d(kw0Var3, kw0Var4, str28);
                                                String str29 = qlVar.toString();
                                                contentValues2.put("cycles", str29);
                                                str = str25;
                                                ql qlVar2 = new ql(6, 0);
                                                qlVar2.I(kw0Var3, str27);
                                                it2 = arrayList3.iterator();
                                                while (it2.hasNext()) {
                                                    qlVar2.X(it2.next());
                                                }
                                                qlVar2.d(kw0Var3, kw0Var4, str28);
                                                String str30 = qlVar2.toString();
                                                contentValues2.put("instructions", str30);
                                                h81Var.g().insert("perf_event", str26, contentValues2);
                                                for (ep1 ep1Var : list) {
                                                    SQLiteDatabase g = h81Var.g();
                                                    Object[] objArr = new Object[11];
                                                    objArr[0] = Long.valueOf(insert);
                                                    objArr[1] = Long.valueOf(j4);
                                                    objArr[c] = Integer.valueOf(ep1Var.f135a);
                                                    objArr[3] = Long.valueOf(ep1Var.f);
                                                    objArr[4] = Long.valueOf(ep1Var.g);
                                                    objArr[5] = Long.valueOf(ep1Var.e);
                                                    objArr[6] = Double.valueOf(ep1Var.i);
                                                    String str31 = ep1Var.j;
                                                    if (str31 == null) {
                                                        xk1.C1("comm");
                                                        throw null;
                                                    }
                                                    objArr[7] = str31;
                                                    objArr[8] = ep1Var.c;
                                                    objArr[9] = Integer.valueOf(ep1Var.d);
                                                    objArr[10] = Long.valueOf(ep1Var.h);
                                                    g.execSQL("insert into threads(rid, session, tid, duration, wait, interval, load, comm, cpus, cpu, pcount) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", objArr);
                                                }
                                                if (z5) {
                                                    h81Var.g().setTransactionSuccessful();
                                                }
                                            }
                                        }
                                    }
                                    str9 = str4;
                                    if (length < 0.0d) {
                                    }
                                    ym1 ym1Var22 = jt0.c;
                                    double f2 = jt0.f();
                                    if (jt0.a()) {
                                    }
                                    z2 = gi0Var3.y;
                                    if (z2) {
                                    }
                                    if (z2) {
                                    }
                                    double d92 = e41Var.e;
                                    str13 = str5;
                                    int i112 = e41Var.k;
                                    int i122 = e41Var.l;
                                    int i132 = e41Var.m;
                                    if (gi0Var3.x == null) {
                                    }
                                }
                                str6 = str19;
                                str7 = str20;
                                str8 = str18;
                                dArr = e41Var.f270a;
                                double d72 = 0.0d;
                                while (r4 < r3) {
                                }
                                length = d72 / dArr.length;
                                intValue = ((Number) ym1Var.a()).intValue() / 2;
                                if (intValue >= 2) {
                                }
                                str9 = str4;
                                if (length < 0.0d) {
                                }
                                ym1 ym1Var222 = jt0.c;
                                double f22 = jt0.f();
                                if (jt0.a()) {
                                }
                                z2 = gi0Var3.y;
                                if (z2) {
                                }
                                if (z2) {
                                }
                                double d922 = e41Var.e;
                                str13 = str5;
                                int i1122 = e41Var.k;
                                int i1222 = e41Var.l;
                                int i1322 = e41Var.m;
                                if (gi0Var3.x == null) {
                                }
                            }
                        } else {
                            str = "fps";
                            ur1Var = ur1Var2;
                            f41 a3 = l41.a(l41Var);
                            if (a3 != null && !xk1.g(gi0Var.i, a3.b)) {
                                gi0Var.i = a3.b;
                                if (a3.f144a > 1.0d && gi0Var.j <= 1.0d) {
                                    fq fqVar3 = Scene.e;
                                    final int i22 = 1;
                                    nv1.M(new Runnable(gi0Var) { // from class: a.sh0
                                        public final /* synthetic */ gi0 d;

                                        {
                                            this.d = gi0Var;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i222 = i22;
                                            gi0 gi0Var6 = this.d;
                                            switch (i222) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    xk1.A(gi0Var6, "this$0");
                                                    gi0Var6.d();
                                                    break;
                                                default:
                                                    xk1.A(gi0Var6, "this$0");
                                                    TextView textView = gi0Var6.p;
                                                    if (textView != null) {
                                                        textView.setText("--");
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            double d14 = a3 != null ? a3.f144a : 0.0d;
                            Integer[] numArr12 = a3 != null ? a3.c : null;
                            gi0Var2 = gi0Var;
                            d = d14;
                            numArr = numArr12;
                            gi0Var2.j = d;
                            fq fqVar22 = Scene.e;
                            nv1.M(new Runnable() { // from class: a.th0
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str252;
                                    gi0 gi0Var6 = gi0.this;
                                    xk1.A(gi0Var6, "this$0");
                                    TextView textView = gi0Var6.p;
                                    if (textView == null) {
                                        return;
                                    }
                                    double d142 = d;
                                    if (d142 == 0.0d) {
                                        str252 = "0.0";
                                    } else {
                                        String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d142)}, 1));
                                        xk1.z(format, "format(locale, format, *args)");
                                        if (am1.e2(format, ".0", false)) {
                                            String substring = format.substring(0, format.length() - 2);
                                            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                            str252 = substring;
                                        } else {
                                            int i222 = am1.i2(format, '.', false, 6);
                                            if (i222 < 0 || d142 < 100.0d) {
                                                str252 = format;
                                            } else {
                                                SpannableString spannableString = new SpannableString(format);
                                                spannableString.setSpan(new RelativeSizeSpan(0.65f), i222, format.length(), 33);
                                                str252 = spannableString;
                                            }
                                        }
                                    }
                                    textView.setText(str252);
                                }
                            });
                            if (numArr != null) {
                                HashMap hashMap = new HashMap();
                                hashMap.put("data", numArr);
                                hashMap.put(str, new Double(d));
                                ArrayList arrayList4 = ge0.f180a;
                                ge0.a(ne0.w, hashMap);
                            }
                        }
                        return ur1Var;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i23 = fi0Var2.u;
                    int i24 = fi0Var2.t;
                    int i25 = fi0Var2.s;
                    long j5 = fi0Var2.r;
                    i5 = i24;
                    double d15 = fi0Var2.q;
                    double d16 = fi0Var2.p;
                    double d17 = fi0Var2.o;
                    gi0 gi0Var6 = fi0Var2.n;
                    String str32 = fi0Var2.m;
                    Integer[] numArr13 = fi0Var2.l;
                    numArr6 = fi0Var2.k;
                    Double[] dArr2 = fi0Var2.j;
                    Integer[] numArr14 = fi0Var2.i;
                    e41 e41Var6 = fi0Var2.h;
                    Integer[] numArr15 = fi0Var2.g;
                    gi0Var4 = fi0Var2.f;
                    xk1.B1(obj);
                    str15 = "ddr_freq";
                    str = "fps";
                    str3 = "gpu_load";
                    j2 = j5;
                    d3 = d15;
                    d5 = d16;
                    gi0Var3 = gi0Var6;
                    c = 2;
                    numArr5 = numArr15;
                    str17 = str32;
                    i3 = i25;
                    str16 = "discard";
                    str14 = "jank";
                    ur1Var = ur1Var2;
                    str12 = "big_jank";
                    numArr7 = numArr13;
                    i4 = i23;
                    str10 = "";
                    numArr2 = numArr14;
                    str2 = "cpu_load";
                    dArr = dArr2;
                    e41Var3 = e41Var6;
                    str13 = "threads";
                    d4 = d17;
                    gi0Var3.x = (String) obj;
                    gi0Var4.b.V(gi0Var4.c, str17, gi0Var4.x);
                    numArr4 = numArr7;
                    e41Var2 = e41Var3;
                    numArr3 = numArr6;
                    double d102 = d5;
                    long j42 = gi0Var4.c;
                    int i142 = e41Var2.p;
                    int i152 = i4;
                    double d112 = e41Var2.i;
                    double d122 = e41Var2.d;
                    int i162 = e41Var2.c;
                    Integer[] numArr112 = numArr5;
                    int i172 = e41Var2.f;
                    int i182 = jt0.f;
                    double d132 = jt0.f292a;
                    List<ep1> list2 = e41Var2.o;
                    numArr8 = numArr3;
                    h81Var = gi0Var4.b;
                    h81Var.getClass();
                    gi0 gi0Var52 = gi0Var4;
                    kw0 kw0Var5 = kw0.d;
                    kw0 kw0Var22 = kw0.c;
                    numArr9 = numArr4;
                    xk1.A(dArr, "cpuLoads");
                    xk1.A(numArr2, "cpuFrequencies");
                    xk1.A(list2, str13);
                    z3 = !h81Var.g().inTransaction();
                    if (z3) {
                    }
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("session", Long.valueOf(j42));
                    String str252 = str;
                    contentValues3.put(str252, Double.valueOf(d4));
                    contentValues3.put(str14, Integer.valueOf(i3));
                    contentValues3.put(str12, Integer.valueOf(i5));
                    contentValues3.put(str16, Integer.valueOf(i142));
                    contentValues3.put("max_ftime", Integer.valueOf(i152));
                    contentValues3.put(str2, Double.valueOf(d102));
                    contentValues3.put("cpu_loads", h81.f(dArr));
                    contentValues3.put("cpu_frequencies", h81.e(numArr2));
                    contentValues3.put("cpu_temperature", Double.valueOf(d112));
                    contentValues3.put(str3, Double.valueOf(d122));
                    contentValues3.put("gpu_frequency", Integer.valueOf(i162));
                    contentValues3.put(str15, Integer.valueOf(i172));
                    contentValues3.put("capacity", Integer.valueOf(i182));
                    contentValues3.put("temperature", Double.valueOf(d132));
                    contentValues3.put("bat_current", Long.valueOf(j2));
                    contentValues3.put("voltage", Double.valueOf(d3));
                    String str262 = str10;
                    long insert2 = h81Var.g().insert("fps_record", str262, contentValues3);
                    ArrayList arrayList22 = new ArrayList();
                    if (numArr8 != null) {
                    }
                    ArrayList arrayList32 = new ArrayList();
                    if (numArr9 != null) {
                    }
                    ContentValues contentValues22 = new ContentValues();
                    contentValues22.put("id", Long.valueOf(insert2));
                    contentValues22.put("session", Long.valueOf(j42));
                    ql qlVar3 = new ql(6, 0);
                    String str272 = "[";
                    kw0 kw0Var32 = kw0Var22;
                    qlVar3.I(kw0Var32, str272);
                    it3 = arrayList22.iterator();
                    while (it3.hasNext()) {
                    }
                    String str282 = "]";
                    kw0 kw0Var42 = kw0Var5;
                    qlVar3.d(kw0Var32, kw0Var42, str282);
                    String str292 = qlVar3.toString();
                    contentValues22.put("cycles", str292);
                    str = str252;
                    ql qlVar22 = new ql(6, 0);
                    qlVar22.I(kw0Var32, str272);
                    it2 = arrayList32.iterator();
                    while (it2.hasNext()) {
                    }
                    qlVar22.d(kw0Var32, kw0Var42, str282);
                    String str302 = qlVar22.toString();
                    contentValues22.put("instructions", str302);
                    h81Var.g().insert("perf_event", str262, contentValues22);
                    while (r2.hasNext()) {
                    }
                    if (z5) {
                    }
                }
            }
            ContentValues contentValues32 = new ContentValues();
            contentValues32.put("session", Long.valueOf(j42));
            String str2522 = str;
            contentValues32.put(str2522, Double.valueOf(d4));
            contentValues32.put(str14, Integer.valueOf(i3));
            contentValues32.put(str12, Integer.valueOf(i5));
            contentValues32.put(str16, Integer.valueOf(i142));
            contentValues32.put("max_ftime", Integer.valueOf(i152));
            contentValues32.put(str2, Double.valueOf(d102));
            contentValues32.put("cpu_loads", h81.f(dArr));
            contentValues32.put("cpu_frequencies", h81.e(numArr2));
            contentValues32.put("cpu_temperature", Double.valueOf(d112));
            contentValues32.put(str3, Double.valueOf(d122));
            contentValues32.put("gpu_frequency", Integer.valueOf(i162));
            contentValues32.put(str15, Integer.valueOf(i172));
            contentValues32.put("capacity", Integer.valueOf(i182));
            contentValues32.put("temperature", Double.valueOf(d132));
            contentValues32.put("bat_current", Long.valueOf(j2));
            contentValues32.put("voltage", Double.valueOf(d3));
            String str2622 = str10;
            long insert22 = h81Var.g().insert("fps_record", str2622, contentValues32);
            ArrayList arrayList222 = new ArrayList();
            if (numArr8 != null) {
            }
            ArrayList arrayList322 = new ArrayList();
            if (numArr9 != null) {
            }
            ContentValues contentValues222 = new ContentValues();
            contentValues222.put("id", Long.valueOf(insert22));
            contentValues222.put("session", Long.valueOf(j42));
            ql qlVar32 = new ql(6, 0);
            String str2722 = "[";
            kw0 kw0Var322 = kw0Var22;
            qlVar32.I(kw0Var322, str2722);
            it3 = arrayList222.iterator();
            while (it3.hasNext()) {
            }
            String str2822 = "]";
            kw0 kw0Var422 = kw0Var5;
            qlVar32.d(kw0Var322, kw0Var422, str2822);
            String str2922 = qlVar32.toString();
            contentValues222.put("cycles", str2922);
            str = str2522;
            ql qlVar222 = new ql(6, 0);
            qlVar222.I(kw0Var322, str2722);
            it2 = arrayList322.iterator();
            while (it2.hasNext()) {
            }
            qlVar222.d(kw0Var322, kw0Var422, str2822);
            String str3022 = qlVar222.toString();
            contentValues222.put("instructions", str3022);
            h81Var.g().insert("perf_event", str2622, contentValues222);
            while (r2.hasNext()) {
            }
            if (z5) {
            }
        } catch (Throwable th2) {
            th = th2;
            z4 = z6;
            if (z4) {
                h81Var.g().endTransaction();
            }
            throw th;
        }
        fi0Var = new fi0(gi0Var, kzVar);
        fi0 fi0Var22 = fi0Var;
        Object obj2 = fi0Var22.v;
        m00 m00Var22 = m00.c;
        i = fi0Var22.x;
        ur1 ur1Var22 = ur1.f627a;
        String str182 = "discard";
        String str192 = "ddr_freq";
        String str202 = "fps";
        if (i != 0) {
        }
        gi0Var3.x = (String) obj2;
        gi0Var4.b.V(gi0Var4.c, str17, gi0Var4.x);
        numArr4 = numArr7;
        e41Var2 = e41Var3;
        numArr3 = numArr6;
        double d1022 = d5;
        long j422 = gi0Var4.c;
        int i1422 = e41Var2.p;
        int i1522 = i4;
        double d1122 = e41Var2.i;
        double d1222 = e41Var2.d;
        int i1622 = e41Var2.c;
        Integer[] numArr1122 = numArr5;
        int i1722 = e41Var2.f;
        int i1822 = jt0.f;
        double d1322 = jt0.f292a;
        List<ep1> list22 = e41Var2.o;
        numArr8 = numArr3;
        h81Var = gi0Var4.b;
        h81Var.getClass();
        gi0 gi0Var522 = gi0Var4;
        kw0 kw0Var52 = kw0.d;
        kw0 kw0Var222 = kw0.c;
        numArr9 = numArr4;
        xk1.A(dArr, "cpuLoads");
        xk1.A(numArr2, "cpuFrequencies");
        xk1.A(list22, str13);
        z3 = !h81Var.g().inTransaction();
        if (z3) {
        }
    }

    public final void b(boolean z2) {
        Timer timer = E;
        if (timer != null) {
            timer.cancel();
            E = null;
        }
        Boolean bool = B;
        xk1.x(bool);
        if (bool.booleanValue() && D != null) {
            WindowManager windowManager = A;
            xk1.x(windowManager);
            windowManager.removeView(D);
            D = null;
            B = Boolean.FALSE;
        }
        this.c = -1L;
        C = -1L;
        ArrayList arrayList = ge0.f180a;
        ge0.d(this.n);
        if (z2) {
            fq fqVar = Scene.e;
            nv1.O("monitor_fps", false);
        }
        fq fqVar2 = Scene.e;
        nv1.d(new wh0(1, null));
        ih0 ih0Var = new ih0(this.f187a);
        if (ih0Var.e) {
            ih0Var.f.removeView(ih0Var.b);
            ih0Var.e = false;
            ge0.d(ih0Var.g);
        }
    }

    public final void c() {
        Boolean bool = B;
        xk1.x(bool);
        if (bool.booleanValue()) {
            return;
        }
        fq fqVar = Scene.e;
        int i = 1;
        nv1.O("monitor_fps", true);
        System.currentTimeMillis();
        int i2 = hk0.t;
        Context context = this.f187a;
        if (uh0.d(context)) {
            B = Boolean.TRUE;
            Object systemService = context.getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            A = (WindowManager) systemService;
            View inflate = LayoutInflater.from(context).inflate(R.layout.fw_fps_watch, (ViewGroup) null);
            this.o = inflate;
            xk1.x(inflate);
            this.p = (TextView) inflate.findViewById(R.id.fw_fps);
            View view = this.o;
            xk1.x(view);
            this.q = (FrameLayout) view.findViewById(R.id.fw_action);
            ed1 ed1Var = new ed1();
            View view2 = this.o;
            xk1.x(view2);
            View findViewById = view2.findViewById(R.id.fw_fps_duration);
            xk1.x(findViewById);
            wf1 wf1Var = new wf1(28, findViewById);
            findViewById.setOnClickListener(new b71(12));
            View findViewById2 = findViewById.findViewById(R.id.duration_5m);
            xk1.z(findViewById2, "findViewById(R.id.duration_5m)");
            View findViewById3 = findViewById.findViewById(R.id.duration_10m);
            xk1.z(findViewById3, "findViewById(R.id.duration_10m)");
            View findViewById4 = findViewById.findViewById(R.id.duration_15m);
            xk1.z(findViewById4, "findViewById(R.id.duration_15m)");
            View findViewById5 = findViewById.findViewById(R.id.duration_30m);
            xk1.z(findViewById5, "findViewById(R.id.duration_30m)");
            View[] viewArr = {findViewById2, findViewById3, findViewById4, findViewById5};
            ed1Var.c = new i9(this, 5, viewArr);
            int i3 = 0;
            for (int i4 = 4; i3 < i4; i4 = 4) {
                View view3 = viewArr[i3];
                view3.setOnClickListener(new d71(wf1Var, ed1Var, this, view3, 10));
                i3++;
            }
            this.r = findViewById;
            View view4 = this.o;
            if (view4 != null) {
                view4.setOnClickListener(new vh(this, context, ed1Var, 22));
            }
            View view5 = this.o;
            xk1.x(view5);
            D = view5;
            int i5 = hk0.t;
            WindowManager.LayoutParams j = uh0.j(context, 8388661);
            j.y = xk1.V(context, 65.0f);
            j.x = xk1.V(context, 10.0f);
            WindowManager windowManager = A;
            xk1.x(windowManager);
            windowManager.addView(D, j);
            View view6 = this.o;
            if (view6 != null) {
                view6.post(new zb(this, 21, j));
            }
            View view7 = D;
            xk1.x(view7);
            WindowManager windowManager2 = A;
            xk1.x(windowManager2);
            hk0 hk0Var = new hk0(view7, j, windowManager2, null, null, null, null, null, 504);
            hk0Var.a();
            View view8 = this.o;
            if (view8 != null) {
                view8.setOnTouchListener(new oh0(hk0Var, i));
            }
            Timer timer = E;
            if (timer != null) {
                timer.cancel();
                E = null;
            }
            Timer timer2 = new Timer("FloatMonitorFPS");
            E = timer2;
            timer2.schedule(new ms(7, this), 0L, 1000L);
            ArrayList arrayList = ge0.f180a;
            ge0.c(this.n);
            fq fqVar2 = Scene.e;
            if (nv1.t("frame_time_monitor", false)) {
                ih0 ih0Var = new ih0(context);
                if (ih0Var.e) {
                    return;
                }
                ih0Var.f.addView(ih0Var.b, ih0Var.d);
                ih0Var.e = true;
                ge0.c(ih0Var.g);
            }
        }
    }

    public final void d() {
        long j = this.c;
        if (j > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.d;
            if (currentTimeMillis < 5000) {
                this.b.b(j);
            } else {
                q30.K0(q30.b(za0.b), null, new di0(this, this.k, j, currentTimeMillis, null), 3);
            }
        }
        this.c = -1L;
        C = -1L;
        this.g = null;
        this.x = null;
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Object obj = gz.f201a;
            frameLayout.setBackground(ez.b(context, R.drawable.fw_fps_watch_bg));
            frameLayout.setAlpha(1.0f);
        }
        View view = this.r;
        if (view != null) {
            view.setVisibility(8);
        }
        q30.K0(q30.b(za0.b), null, new ei0(this, null), 3);
    }
}
