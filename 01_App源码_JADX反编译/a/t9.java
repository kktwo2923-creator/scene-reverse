package a;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class t9 extends om1 implements as0 {
    public final /* synthetic */ a81 A;
    public final /* synthetic */ FpsWatchSession B;
    public final /* synthetic */ ActivityFpsSession g;
    public final /* synthetic */ long h;
    public final /* synthetic */ float i;
    public final /* synthetic */ int j;
    public final /* synthetic */ FpsWatchSession k;
    public final /* synthetic */ float l;
    public final /* synthetic */ double m;
    public final /* synthetic */ float n;
    public final /* synthetic */ float o;
    public final /* synthetic */ float p;
    public final /* synthetic */ double q;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ double u;
    public final /* synthetic */ double v;
    public final /* synthetic */ double w;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(ActivityFpsSession activityFpsSession, long j, float f, int i, FpsWatchSession fpsWatchSession, float f2, double d, float f3, float f4, float f5, double d2, int i2, int i3, int i4, double d3, double d4, double d5, int i5, int i6, int i7, a81 a81Var, FpsWatchSession fpsWatchSession2, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSession;
        this.h = j;
        this.i = f;
        this.j = i;
        this.k = fpsWatchSession;
        this.l = f2;
        this.m = d;
        this.n = f3;
        this.o = f4;
        this.p = f5;
        this.q = d2;
        this.r = i2;
        this.s = i3;
        this.t = i4;
        this.u = d3;
        this.v = d4;
        this.w = d5;
        this.x = i5;
        this.y = i6;
        this.z = i7;
        this.A = a81Var;
        this.B = fpsWatchSession2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new t9(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x031c, code lost:
    
        if (r3 != null) goto L50;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        String upperCase;
        String o;
        xk1.B1(obj);
        StringBuilder sb = new StringBuilder();
        ex0[] ex0VarArr = ActivityFpsSession.R0;
        final ActivityFpsSession activityFpsSession = this.g;
        activityFpsSession.getClass();
        ex0[] ex0VarArr2 = ActivityFpsSession.R0;
        ImageView imageView = (ImageView) activityFpsSession.D.a(ex0VarArr2[30]);
        final long j = this.h;
        imageView.setVisibility(j > 0 ? 8 : 0);
        if (j > 0) {
            ex0 ex0Var = ex0VarArr2[105];
            gu1 gu1Var = activityFpsSession.L0;
            ((TextView) gu1Var.a(ex0Var)).setVisibility(0);
            TextView textView = (TextView) gu1Var.a(ex0VarArr2[105]);
            final FpsWatchSession fpsWatchSession = this.B;
            textView.setOnClickListener(new View.OnClickListener() { // from class: a.s9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActivityFpsSession activityFpsSession2 = ActivityFpsSession.this;
                    Intent intent = new Intent(activityFpsSession2, (Class<?>) ActivityFpsSession.class);
                    intent.putExtra("sessionId", j);
                    intent.putExtra("appName", activityFpsSession2.N0);
                    FpsWatchSession fpsWatchSession2 = fpsWatchSession;
                    intent.putExtra("packageName", fpsWatchSession2.packageName);
                    Long l = fpsWatchSession2.beginTime;
                    xk1.z(l, "item.beginTime");
                    intent.putExtra("beginTime", l.longValue());
                    activityFpsSession2.startActivity(intent);
                }
            });
        }
        float f = this.i;
        if (f > 45.0f) {
            sb.append(activityFpsSession.getString(R.string.fps_warn_bat_temp) + f + "℃");
            sb.append("    ≥45℃ " + this.j + activityFpsSession.getString(R.string.fps_warn_seconds));
            activityFpsSession.r(sb);
        }
        TextView textView2 = (TextView) activityFpsSession.t.a(ex0VarArr2[17]);
        FpsWatchSession fpsWatchSession2 = this.k;
        String str = fpsWatchSession2.viewSize;
        textView2.setText((str == null || str.length() == 0) ? "crop: --" : dl1.h("crop: ", fpsWatchSession2.viewSize));
        if (fpsWatchSession2.packageVersion != null) {
            ((TextView) activityFpsSession.s.a(ex0VarArr2[16])).setText(activityFpsSession.O0);
        }
        dl1.v(new Object[]{new Float(this.l)}, 1, "%.1f", "format(format, *args)", (TextView) activityFpsSession.z.a(ex0VarArr2[25]));
        double d = this.m;
        if (d > 0.0d) {
            dl1.v(new Object[]{new Double(d)}, 1, "%.1f", "format(format, *args)", (TextView) activityFpsSession.y.a(ex0VarArr2[24]));
        }
        dl1.v(new Object[]{new Float(f)}, 1, "%.1f", "format(format, *args)", (TextView) activityFpsSession.A.a(ex0VarArr2[26]));
        dl1.v(new Object[]{new Float(this.n)}, 1, "%.1f", "format(format, *args)", (TextView) activityFpsSession.u.a(ex0VarArr2[19]));
        dl1.v(new Object[]{new Float(this.o)}, 1, "%.1f", "format(format, *args)", (TextView) activityFpsSession.v.a(ex0VarArr2[20]));
        dl1.v(new Object[]{new Float(this.p)}, 1, "%.1f", "format(format, *args)", (TextView) activityFpsSession.w.a(ex0VarArr2[21]));
        dl1.v(new Object[]{new Double(this.q)}, 1, "%.1f%%", "format(format, *args)", (TextView) activityFpsSession.x.a(ex0VarArr2[22]));
        dl1.v(new Object[]{new Integer(this.r)}, 1, "%dmA", "format(format, *args)", (TextView) activityFpsSession.v0.a(ex0VarArr2[86]));
        dl1.v(new Object[]{new Integer(this.s)}, 1, "%dmA", "format(format, *args)", (TextView) activityFpsSession.t0.a(ex0VarArr2[84]));
        TextView textView3 = (TextView) activityFpsSession.u0.a(ex0VarArr2[85]);
        String format = String.format("%dmA", Arrays.copyOf(new Object[]{new Integer(this.t)}, 1));
        xk1.z(format, "format(format, *args)");
        textView3.setText(format);
        dl1.v(new Object[]{new Double(this.u)}, 1, "%.2fW", "format(format, *args)", (TextView) activityFpsSession.A0.a(ex0VarArr2[93]));
        dl1.v(new Object[]{new Double(this.v)}, 1, "%.2fW", "format(format, *args)", (TextView) activityFpsSession.B0.a(ex0VarArr2[94]));
        TextView textView4 = (TextView) activityFpsSession.C0.a(ex0VarArr2[95]);
        double d2 = this.w;
        dl1.v(new Object[]{new Double(d2)}, 1, "%.2fW", "format(format, *args)", textView4);
        dl1.v(new Object[]{new Double(d2)}, 1, "%.2f", "format(format, *args)", (TextView) activityFpsSession.B.a(ex0VarArr2[27]));
        dl1.v(new Object[]{new Integer(this.x)}, 1, "%d", "format(format, *args)", (TextView) activityFpsSession.I.a(ex0VarArr2[36]));
        dl1.v(new Object[]{new Integer(this.y)}, 1, "%d", "format(format, *args)", (TextView) activityFpsSession.J.a(ex0VarArr2[37]));
        ((TextView) activityFpsSession.M.a(ex0VarArr2[41])).setText(this.z + "ms");
        ((EditText) activityFpsSession.p.a(ex0VarArr2[13])).setText(fpsWatchSession2.sessionDesc);
        TextView textView5 = (TextView) activityFpsSession.l.a(ex0VarArr2[9]);
        a81 a81Var = this.A;
        String str2 = a81Var.b;
        if (str2 == null) {
            xk1.C1("platform");
            throw null;
        }
        String str3 = "###";
        if (str2.length() == 0) {
            upperCase = "###";
        } else {
            String str4 = a81Var.b;
            if (str4 == null) {
                xk1.C1("platform");
                throw null;
            }
            Locale locale = Locale.ENGLISH;
            xk1.z(locale, "ENGLISH");
            upperCase = str4.toUpperCase(locale);
            xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
        }
        textView5.setText(upperCase);
        TextView textView6 = (TextView) activityFpsSession.m.a(ex0VarArr2[10]);
        String str5 = a81Var.f;
        if (str5 != null) {
            if (!Boolean.valueOf(str5.length() > 0).booleanValue()) {
                str5 = null;
            }
        }
        str5 = a81Var.e;
        if (str5 == null) {
            xk1.C1("model");
            throw null;
        }
        if (str5.length() == 0) {
            str5 = "###";
        }
        textView6.setText(str5);
        ((TextView) activityFpsSession.n.a(ex0VarArr2[11])).setText(q30.s1(a81Var.f18a));
        TextView textView7 = (TextView) activityFpsSession.o.a(ex0VarArr2[12]);
        if (a81Var.a().length() != 0 && !am1.e2(a81Var.a(), "#", false)) {
            if (am1.d2(a81Var.a(), "#")) {
                int j2 = am1.j2(a81Var.a(), "#", 0, false, 6);
                String substring = a81Var.a().substring(0, j2);
                xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                ql qlVar = a41.c;
                String substring2 = a81Var.a().substring(j2 + 1);
                xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                o = ga1.o(substring2);
                int hashCode = substring.hashCode();
                if (hashCode != -273856726) {
                    if (hashCode != 83970) {
                        if (hashCode == 2066636008 && substring.equals("FAS_RS")) {
                            o = "🐷".concat(o);
                        }
                    } else if (substring.equals("UGT")) {
                        o = "❤️".concat(o);
                    }
                } else if (substring.equals("SOURCE_SCENE_ONLINE")) {
                    o = "*".concat(o);
                }
            } else {
                ql qlVar2 = a41.c;
                o = ga1.o(a81Var.a());
            }
            str3 = o;
        }
        textView7.setText(str3);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        t9 t9Var = (t9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        t9Var.e(ur1Var);
        return ur1Var;
    }
}
