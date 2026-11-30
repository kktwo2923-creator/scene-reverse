package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityImg;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.activities.ActivityPerfBench;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class q4 implements x80 {
    public final /* synthetic */ int c;
    public final /* synthetic */ p5 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q4(p5 p5Var, Object obj, int i) {
        this.c = i;
        this.d = p5Var;
        this.e = obj;
    }

    @Override // a.x80
    public final void a(ArrayList arrayList, boolean[] zArr) {
        Boolean bool;
        int i = this.c;
        int i2 = 0;
        p5 p5Var = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (arrayList.isEmpty()) {
                    fq fqVar = Scene.e;
                    nv1.Y("未选择任意档位，本次修改无效", 0);
                } else {
                    ActivityAppDetails activityAppDetails = (ActivityAppDetails) p5Var;
                    ze0 ze0Var = activityAppDetails.V;
                    String str = activityAppDetails.N;
                    ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = ((mj1) it.next()).c;
                        xk1.x(str2);
                        arrayList2.add(Integer.valueOf(Integer.parseInt(str2)));
                    }
                    ze0Var.getClass();
                    xk1.A(str, "app");
                    ze0Var.g.N(str, ww.B2(arrayList2, ",", null, null, null, 62));
                }
                ((TextView) obj).setText(arrayList.size() > 2 ? ww.B2(arrayList.subList(0, 2), ",", null, null, null, 62).concat("…") : ww.B2(arrayList, ",", null, null, null, 62));
                break;
            case 1:
                if (!arrayList.isEmpty()) {
                    mj1 mj1Var = (mj1) ww.w2(arrayList);
                    ActivityImg activityImg = (ActivityImg) p5Var;
                    String str3 = (String) obj;
                    ex0[] ex0VarArr = ActivityImg.l;
                    activityImg.getClass();
                    int i3 = w80.f674a;
                    String string = activityImg.getString(R.string.img_flash_confirm);
                    xk1.z(string, "getString(R.string.img_flash_confirm)");
                    String string2 = activityImg.getString(R.string.img_flash_warn);
                    xk1.z(string2, "getString(R.string.img_flash_warn)");
                    nv1.j(activityImg, string, dl1.m(new Object[]{str3, mj1Var.f378a}, 2, string2, "format(format, *args)"), new db(activityImg, str3, mj1Var), null);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityOtherSettings activityOtherSettings = (ActivityOtherSettings) p5Var;
                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                View view = (View) obj;
                ((vh1) activityOtherSettings.s.a()).d(Integer.parseInt(view.getTag().toString()), (mj1) ww.y2(arrayList));
                if (view instanceof ImageView) {
                    activityOtherSettings.p((ImageView) view);
                    break;
                }
                break;
            case 3:
                qv0 qv0Var = new qv0(0, zArr.length - 1, 1);
                ArrayList arrayList3 = new ArrayList();
                pv0 it2 = qv0Var.iterator();
                while (it2.e) {
                    Object next = it2.next();
                    if (zArr[((Number) next).intValue()]) {
                        arrayList3.add(next);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    ((ed1) obj).c = zArr;
                    break;
                } else {
                    Toast.makeText(((ActivityPerfBench) p5Var).getContext(), "请至少选择一个核心", 0).show();
                    break;
                }
            default:
                if (!(zArr.length == 0)) {
                    int length = zArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            bool = null;
                        } else {
                            boolean z = zArr[i4];
                            if (z) {
                                bool = Boolean.valueOf(z);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (bool != null) {
                        do0 do0Var = (do0) obj;
                        int length2 = zArr.length;
                        int i5 = 0;
                        while (i2 < length2) {
                            boolean z2 = zArr[i2];
                            do0Var.I0.getClass();
                            rt.t(i5, z2);
                            q30.K0(q30.b(za0.b), null, new wn0(do0Var, null), 3);
                            i2++;
                            i5++;
                        }
                        break;
                    }
                }
                Toast.makeText(p5Var, ((do0) obj).m(R.string.home_core_required), 0).show();
                break;
        }
    }
}
