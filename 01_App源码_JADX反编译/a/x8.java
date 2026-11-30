package a;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class x8 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFpsSession d;

    public /* synthetic */ x8(ActivityFpsSession activityFpsSession, int i) {
        this.c = i;
        this.d = activityFpsSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i = this.c;
        int i2 = 2;
        int i3 = 0;
        ActivityFpsSession activityFpsSession = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                activityFpsSession.x().setVisibility(8);
                activityFpsSession.y().setVisibility(0);
                return;
            case 1:
                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                activityFpsSession.x().setVisibility(8);
                activityFpsSession.y().setVisibility(0);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                activityFpsSession.x().setVisibility(0);
                activityFpsSession.y().setVisibility(8);
                return;
            case 3:
                ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                activityFpsSession.x().setVisibility(0);
                activityFpsSession.y().setVisibility(8);
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                lm0[] values = lm0.values();
                activityFpsSession.z().setRightDimension(values[(sq.f2(values, activityFpsSession.z().getRightDimension()) + 1) % values.length]);
                TextView textView = (TextView) activityFpsSession.C.a(ActivityFpsSession.R0[29]);
                int ordinal = activityFpsSession.z().getRightDimension().ordinal();
                if (ordinal == 0) {
                    str = "Temperature(℃)";
                } else if (ordinal != 1) {
                    str = ordinal != 2 ? "" : "Battery(%)";
                } else {
                    ym1 ym1Var = jv.f;
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ga1.i());
                    ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(Color.parseColor("#80fc6bc5"));
                    StyleSpan styleSpan = new StyleSpan(1);
                    SpannableString spannableString = new SpannableString("CPU/GPU Load(%)");
                    spannableString.setSpan(foregroundColorSpan2, 0, 3, 33);
                    spannableString.setSpan(styleSpan, 0, 3, 33);
                    spannableString.setSpan(foregroundColorSpan, 4, 8, 33);
                    spannableString.setSpan(styleSpan, 4, 8, 33);
                    str = spannableString;
                }
                textView.setText(str);
                return;
            case 5:
                ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                ArrayList<String[]> clusters = activityFpsSession.w().getClusters();
                ArrayList<Integer> excludedCores = activityFpsSession.w().getExcludedCores();
                ArrayList arrayList = new ArrayList();
                mj1 mj1Var = new mj1();
                mj1Var.f378a = "MultiCore Total";
                mj1Var.c = "-1";
                mj1Var.d = !excludedCores.contains(-1);
                arrayList.add(mj1Var);
                xk1.z(clusters, "clusters");
                int i4 = 0;
                for (Object obj : clusters) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    String[] strArr = (String[]) obj;
                    xk1.z(strArr, "it");
                    int length = strArr.length;
                    int i6 = i3;
                    while (i6 < length) {
                        String str2 = strArr[i6];
                        mj1 mj1Var2 = new mj1();
                        mj1Var2.f378a = dl1.h("CPU Core ", str2);
                        mj1Var2.c = str2;
                        xk1.z(str2, "it");
                        mj1Var2.d = !excludedCores.contains(Integer.valueOf(Integer.parseInt(str2)));
                        arrayList.add(mj1Var2);
                        i6++;
                        i3 = 0;
                    }
                    i4 = i5;
                }
                new a90(activityFpsSession.getThemeMode().f553a, arrayList, true, new a2(activityFpsSession, arrayList, excludedCores, i2), 999).W(activityFpsSession.getSupportFragmentManager(), "chart-cpu-options");
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr7 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                ArrayList<String[]> clusters2 = activityFpsSession.t().getClusters();
                ArrayList<Integer> excludedCores2 = activityFpsSession.t().getExcludedCores();
                xk1.z(clusters2, "clusters");
                ArrayList arrayList2 = new ArrayList(sq.Y1(clusters2, 10));
                for (String[] strArr2 : clusters2) {
                    arrayList2.add(new mj1(strArr2.length > 1 ? "CPU " + sq.d2(strArr2) + "~" + sq.h2(strArr2) : "CPU " + sq.d2(strArr2), ((String) sq.d2(strArr2)).toString()));
                }
                qj1 qj1Var = new qj1((ImageView) activityFpsSession.S.a(ActivityFpsSession.R0[51]));
                qj1Var.c = true;
                qj1Var.b(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i7 = i3 + 1;
                    if (i3 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    String[] strArr3 = clusters2.get(i3);
                    xk1.z(strArr3, "clusters[i]");
                    xk1.z(sq.d2(strArr3), "clusters[i].first()");
                    if (!excludedCores2.contains(Integer.valueOf(Integer.parseInt((String) r7)))) {
                        arrayList3.add(next);
                    }
                    i3 = i7;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    String str3 = ((mj1) it2.next()).c;
                    if (str3 != null) {
                        arrayList4.add(str3);
                    }
                }
                Set S2 = ww.S2(arrayList4);
                LinkedHashSet linkedHashSet = qj1Var.j;
                linkedHashSet.clear();
                List list = qj1Var.h;
                HashSet hashSet = new HashSet();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    String str4 = ((mj1) it3.next()).c;
                    if (str4 != null) {
                        hashSet.add(str4);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : S2) {
                    if (hashSet.contains((String) obj2)) {
                        arrayList5.add(obj2);
                    }
                }
                linkedHashSet.addAll(arrayList5);
                qj1Var.e = new nh1(clusters2, activityFpsSession, arrayList2, excludedCores2, 2);
                qj1Var.c();
                return;
            default:
                ex0[] ex0VarArr8 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                if (activityFpsSession.t().getVisibility() == 8) {
                    activityFpsSession.t().setVisibility(0);
                    activityFpsSession.u().setVisibility(8);
                    return;
                } else {
                    activityFpsSession.t().setVisibility(8);
                    activityFpsSession.u().setVisibility(0);
                    return;
                }
        }
    }
}
