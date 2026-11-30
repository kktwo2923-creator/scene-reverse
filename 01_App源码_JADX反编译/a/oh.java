package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class oh extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityThreadsStat h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Bundle j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh(ActivityThreadsStat activityThreadsStat, long j, Bundle bundle, kz kzVar) {
        super(2, kzVar);
        this.h = activityThreadsStat;
        this.i = j;
        this.j = bundle;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new oh(this.h, this.i, this.j, kzVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(1:(1:(3:5|6|7)(2:9|10))(1:11))(2:88|(1:90))|12|13|14|(2:17|15)|18|19|20|(3:23|(1:25)(3:26|27|28)|21)|29|30|(1:(1:82)(4:83|35|(2:37|(1:39))|(1:78)(1:80)))|34|35|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ec, code lost:
    
        if (r5 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
    
        r7 = r5.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fe, code lost:
    
        if (r3 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0100, code lost:
    
        r5 = r3.getString("sessionName");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
    
        if (r3 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010a, code lost:
    
        r3 = r3.getString("appName");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0110, code lost:
    
        if (r3 != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0118, code lost:
    
        if (r0 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011a, code lost:
    
        r7 = r0.packageVersion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011e, code lost:
    
        if (r5 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0124, code lost:
    
        if (r5.length() != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0127, code lost:
    
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0164, code lost:
    
        if (r0 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0166, code lost:
    
        r20 = r0.viewSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016d, code lost:
    
        r0 = a.za0.f763a;
        r0 = a.a11.f10a;
        r5 = new a.nh(r23.h, r23.i, r12, r13, r14, r15, r16, r3, r18, r20, r21, null);
        r23.g = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0185, code lost:
    
        if (a.q30.L1(r0, r5, r23) != r2) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0187, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x016b, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012a, code lost:
    
        if (r3 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0130, code lost:
    
        if (r3.length() != 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0133, code lost:
    
        if (r7 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0139, code lost:
    
        if (r7.length() != 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013c, code lost:
    
        r5 = r3 + "(" + r7 + ")";
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0156, code lost:
    
        if (r3 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015c, code lost:
    
        if (r3.length() != 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015f, code lost:
    
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0162, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011d, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0112, code lost:
    
        if (r0 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0114, code lost:
    
        r3 = r0.appName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0117, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0107, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00fb, code lost:
    
        if (r5 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0076, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x007c, code lost:
    
        r0.getMessage();
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fa  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        String str;
        String str2;
        Long l;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.g = 1;
            if (f30Var.J(1000, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        ActivityThreadsStat activityThreadsStat = this.h;
        h81 h81Var = activityThreadsStat.m;
        long j = this.i;
        ArrayList k = h81Var.k(j);
        h81 h81Var2 = activityThreadsStat.m;
        h81Var2.getClass();
        u31 u31Var = new u31();
        int i2 = 0;
        SQLiteDatabase g = h81Var2.g();
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        Cursor rawQuery = g.rawQuery("select min(id), max(id) from fps_record where session = ?", new String[]{sb.toString()});
        xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
        while (rawQuery.moveToNext()) {
            u31Var.f605a = rawQuery.getLong(0);
            u31Var.b = rawQuery.getLong(1);
        }
        rawQuery.close();
        FpsWatchSession o = h81Var2.o(j);
        ArrayList P = h81Var2.P(j);
        HashMap hashMap = new HashMap(P.size());
        Iterator it = P.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                xk1.A1();
                throw null;
            }
            hashMap.put(new Long(((Number) next).longValue()), new Integer(i2));
            i2 = i3;
        }
        Bundle bundle = this.j;
        if (bundle == null || (str2 = bundle.getString("packageName")) == null) {
            if (o != null) {
                str2 = o.packageName;
            } else {
                str = null;
                long j2 = 0;
                if (bundle != null) {
                    l = new Long(bundle.getLong("beginTime"));
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                }
                l = o == null ? o.beginTime : null;
            }
        }
        str = str2;
        long j22 = 0;
        if (bundle != null) {
        }
        if (o == null) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((oh) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
