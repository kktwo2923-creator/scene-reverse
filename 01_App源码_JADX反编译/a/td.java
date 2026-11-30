package a;

import android.content.Intent;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPerfOptions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class td extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityPerfOptions h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(ActivityPerfOptions activityPerfOptions, kz kzVar) {
        super(2, kzVar);
        this.h = activityPerfOptions;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new td(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ed1 ed1Var = new ed1();
            ActivityPerfOptions activityPerfOptions = this.h;
            Intent intent = activityPerfOptions.getIntent();
            if (intent == null || !intent.hasExtra("dir")) {
                Intent intent2 = activityPerfOptions.getIntent();
                if (intent2 == null || !intent2.hasExtra("configJson")) {
                    Intent intent3 = activityPerfOptions.getIntent();
                    if (intent3 != null && intent3.hasExtra("config")) {
                        ed1Var.c = activityPerfOptions.p(xk1.s0(activityPerfOptions, activityPerfOptions.getIntent().getIntExtra("config", R.raw.perf_controller)));
                    }
                } else {
                    String stringExtra = activityPerfOptions.getIntent().getStringExtra("configJson");
                    xk1.x(stringExtra);
                    ed1Var.c = activityPerfOptions.p(stringExtra);
                }
            } else {
                String stringExtra2 = activityPerfOptions.getIntent().getStringExtra("dir");
                xk1.x(stringExtra2);
                ArrayList arrayList = new ArrayList();
                vm1 vm1Var = new vm1();
                ArrayList K = mz.K(stringExtra2, false);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : K) {
                    ff1 ff1Var = (ff1) obj2;
                    if (!ff1Var.f154a && !xk1.g(ff1Var.b, "uevent")) {
                        arrayList2.add(obj2);
                    }
                }
                vm1Var.f652a = stringExtra2;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ff1 ff1Var2 = (ff1) it.next();
                    ArrayList arrayList3 = vm1Var.c;
                    wm1 wm1Var = new wm1();
                    wm1Var.f682a = ff1Var2.b;
                    String str = ff1Var2.c;
                    xk1.A(str, "<set-?>");
                    wm1Var.c = str;
                    arrayList3.add(wm1Var);
                }
                arrayList.add(vm1Var);
                ed1Var.c = arrayList;
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            sd sdVar = new sd(activityPerfOptions, ed1Var, null);
            this.g = 1;
            if (q30.L1(y01Var, sdVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((td) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
