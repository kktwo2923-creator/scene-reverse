package a;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.TypefaceSpan;
import android.widget.TextView;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.io.File;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class p9 extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSession g;
    public final /* synthetic */ Long h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(ActivityFpsSession activityFpsSession, Long l, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSession;
        this.h = l;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new p9(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        TypefaceSpan typefaceSpan;
        xk1.B1(obj);
        Long l = this.h;
        xk1.z(l, "sessionId");
        long longValue = l.longValue();
        ex0[] ex0VarArr = ActivityFpsSession.R0;
        ActivityFpsSession activityFpsSession = this.g;
        activityFpsSession.getClass();
        StringBuilder sb = new StringBuilder();
        String str = sg0.f545a;
        File[] listFiles = new File(sg0.d(activityFpsSession.getContext(), "/perf_monitor/" + longValue)).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                xk1.z(file, "it");
                Charset defaultCharset = Charset.defaultCharset();
                xk1.z(defaultCharset, "defaultCharset()");
                sb.append(xk1.e1(file, defaultCharset));
                sb.append("\n");
            }
        }
        TextView textView = (TextView) activityFpsSession.J0.a(ActivityFpsSession.R0[103]);
        String sb2 = sb.toString();
        xk1.z(sb2, "logs.toString()");
        String obj2 = am1.E2(sb2).toString();
        xk1.A(obj2, "text");
        SpannableString spannableString = new SpannableString(obj2);
        if (Build.VERSION.SDK_INT >= 28) {
            File file2 = new File("/system/fonts/DroidSansMono.ttf");
            typefaceSpan = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
        } else {
            typefaceSpan = new TypefaceSpan("monospace");
        }
        spannableString.setSpan(typefaceSpan, 0, obj2.length(), 18);
        textView.setText(spannableString);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        p9 p9Var = (p9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        p9Var.e(ur1Var);
        return ur1Var;
    }
}
