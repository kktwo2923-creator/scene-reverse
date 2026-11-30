package a;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.PopupWindow;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppActivities;
import com.omarea.vtools.activities.ActivityAppActivity;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import com.omarea.vtools.activities.ActivityAppXposedDetails;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class nj1 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nj1(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        String str;
        qi qiVar;
        qi qiVar2;
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                qj1 qj1Var = (qj1) obj;
                xk1.A(qj1Var, "this$0");
                if (!qj1Var.c) {
                    if (i != qj1Var.i && i >= 0 && i < qj1Var.h.size()) {
                        qj1Var.i = i;
                        as0 as0Var = qj1Var.d;
                        if (as0Var != null) {
                            as0Var.g(qj1Var.h.get(i), Integer.valueOf(i));
                        }
                    }
                    PopupWindow popupWindow = qj1Var.k;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                        break;
                    }
                } else {
                    mj1 mj1Var = (mj1) ww.z2(qj1Var.h, i);
                    if (mj1Var != null && (str = mj1Var.c) != null) {
                        LinkedHashSet linkedHashSet = qj1Var.j;
                        if (!linkedHashSet.remove(str)) {
                            linkedHashSet.add(str);
                        }
                        pj1 pj1Var = qj1Var.l;
                        if (pj1Var != null) {
                            pj1Var.notifyDataSetChanged();
                        }
                        wr0 wr0Var = qj1Var.e;
                        if (wr0Var != null) {
                            List list = qj1Var.h;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                String str2 = ((mj1) obj2).c;
                                if (str2 != null && ww.v2(linkedHashSet, str2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            wr0Var.i(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                ActivityAppActivities activityAppActivities = (ActivityAppActivities) obj;
                ex0[] ex0VarArr = ActivityAppActivities.f;
                xk1.A(activityAppActivities, "this$0");
                Adapter adapter = adapterView.getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterActivities");
                ActivityInfo item = ((sh) adapter).getItem(i);
                Intent intent = new Intent(activityAppActivities.getContext(), (Class<?>) ActivityAppActivity.class);
                intent.putExtra("packageName", item.packageName);
                intent.putExtra("activity", item.name);
                activityAppActivities.startActivity(intent);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityAppConfig2 activityAppConfig2 = (ActivityAppConfig2) obj;
                ex0[] ex0VarArr2 = ActivityAppConfig2.s;
                xk1.A(activityAppConfig2, "this$0");
                try {
                    Object item2 = adapterView.getAdapter().getItem(i);
                    xk1.y(item2, "null cannot be cast to non-null type com.omarea.model.AppInfo");
                    Intent intent2 = new Intent(activityAppConfig2.getContext(), (Class<?>) ActivityAppDetails.class);
                    intent2.putExtra("app", ((AppInfo) item2).getPackageName());
                    activityAppConfig2.startActivityForResult(intent2, 0);
                    activityAppConfig2.q = view;
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 3:
                ActivityAppRetrieve activityAppRetrieve = (ActivityAppRetrieve) obj;
                if (i == 0) {
                    View findViewById = adapterView.findViewById(R.id.select_state_all);
                    xk1.z(findViewById, "parentView.findViewById(R.id.select_state_all)");
                    CheckBox checkBox = (CheckBox) findViewById;
                    checkBox.setChecked(!checkBox.isChecked());
                    WeakReference weakReference = activityAppRetrieve.h;
                    if (weakReference != null && (qiVar2 = (qi) weakReference.get()) != null) {
                        qiVar2.e(checkBox.isChecked());
                        qiVar2.notifyDataSetChanged();
                    }
                    ActivityAppRetrieve.p(activityAppRetrieve);
                    break;
                } else {
                    View findViewById2 = view.findViewById(R.id.select_state);
                    xk1.y(findViewById2, "null cannot be cast to non-null type android.widget.CheckBox");
                    ((CheckBox) findViewById2).setChecked(!r6.isChecked());
                    ex0[] ex0VarArr3 = ActivityAppRetrieve.k;
                    CheckBox checkBox2 = (CheckBox) activityAppRetrieve.r().findViewById(R.id.select_state_all);
                    WeakReference weakReference2 = activityAppRetrieve.h;
                    checkBox2.setChecked((weakReference2 == null || (qiVar = (qi) weakReference2.get()) == null || !qiVar.a()) ? false : true);
                    ActivityAppRetrieve.p(activityAppRetrieve);
                    break;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityAppXposedConfig activityAppXposedConfig = (ActivityAppXposedConfig) obj;
                ex0[] ex0VarArr4 = ActivityAppXposedConfig.o;
                xk1.A(activityAppXposedConfig, "this$0");
                try {
                    Object item3 = adapterView.getAdapter().getItem(i);
                    xk1.y(item3, "null cannot be cast to non-null type com.omarea.model.AppInfo");
                    Intent intent3 = new Intent(activityAppXposedConfig.getContext(), (Class<?>) ActivityAppXposedDetails.class);
                    intent3.putExtra("app", ((AppInfo) item3).getPackageName());
                    activityAppXposedConfig.startActivityForResult(intent3, 0);
                    activityAppXposedConfig.m = view;
                    break;
                } catch (Exception unused2) {
                    return;
                }
            default:
                do0 do0Var = (do0) obj;
                ex0[] ex0VarArr5 = do0.X0;
                xk1.A(do0Var, "this$0");
                do0Var.I0.getClass();
                HashMap l = rt.l(i);
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : l.entrySet()) {
                    sb.append("\n");
                    Object key = entry.getKey();
                    xk1.z(key, "param.key");
                    Object key2 = entry.getKey();
                    xk1.z(key2, "param.key");
                    String substring = ((String) key).substring(am1.n2((CharSequence) key2, "/", 6) + 1);
                    xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                    sb.append(substring);
                    sb.append("：");
                    sb.append((String) entry.getValue());
                    sb.append("\n");
                }
                int i3 = w80.f674a;
                xm0 L = do0Var.L();
                String m = do0Var.m(R.string.home_governor_params);
                xk1.z(m, "getString(R.string.home_governor_params)");
                String sb2 = sb.toString();
                xk1.z(sb2, "msg.toString()");
                nv1.G(L, m, sb2, null);
                break;
        }
    }
}
