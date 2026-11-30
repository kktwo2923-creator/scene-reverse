package a;

import android.widget.TextView;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class nh extends om1 implements as0 {
    public final /* synthetic */ ActivityThreadsStat g;
    public final /* synthetic */ long h;
    public final /* synthetic */ List i;
    public final /* synthetic */ u31 j;
    public final /* synthetic */ List k;
    public final /* synthetic */ HashMap l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ long o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh(ActivityThreadsStat activityThreadsStat, long j, List list, u31 u31Var, List list2, HashMap hashMap, String str, String str2, long j2, String str3, String str4, kz kzVar) {
        super(2, kzVar);
        this.g = activityThreadsStat;
        this.h = j;
        this.i = list;
        this.j = u31Var;
        this.k = list2;
        this.l = hashMap;
        this.m = str;
        this.n = str2;
        this.o = j2;
        this.p = str3;
        this.q = str4;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nh(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        long j = this.h;
        ActivityThreadsStat activityThreadsStat = this.g;
        activityThreadsStat.n = j;
        activityThreadsStat.o = this.i;
        activityThreadsStat.p = this.j;
        activityThreadsStat.q = this.k;
        activityThreadsStat.r = this.l;
        activityThreadsStat.s = null;
        activityThreadsStat.s().setAdapter(null);
        String str = this.m;
        if (str != null && str.length() != 0) {
            ((TextView) activityThreadsStat.i.a(ActivityThreadsStat.v[6])).setText(str);
        }
        String str2 = this.n;
        if (str2 != null && str2.length() != 0) {
            activityThreadsStat.setTitle((CharSequence) ww.w2(am1.w2(str2, new String[]{":", "-", "：", "·"}, 0, 6)));
        }
        long j2 = this.o;
        if (j2 > 0) {
            TextView textView = (TextView) activityThreadsStat.j.a(ActivityThreadsStat.v[7]);
            String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j2));
            xk1.z(format, "SimpleDateFormat(\"yyyy-M…d HH:mm:ss\").format(time)");
            textView.setText(ww.B2(am1.w2(format, new String[]{" "}, 0, 6), "\n", null, null, null, 62));
        }
        TextView textView2 = (TextView) activityThreadsStat.l.a(ActivityThreadsStat.v[9]);
        String str3 = this.p;
        textView2.setText((str3 == null || str3.length() == 0) ? "crop: --" : "crop: ".concat(str3));
        String str4 = this.q;
        if (str4 != null && str4.length() != 0) {
            q30.K0(q30.b(za0.f763a), null, new mh(activityThreadsStat, str4, null), 3);
        }
        activityThreadsStat.q();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        nh nhVar = (nh) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        nhVar.e(ur1Var);
        return ur1Var;
    }
}
