package a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppActivities;
import com.omarea.vtools.activities.ActivityAppComponents;
import com.omarea.vtools.activities.ActivityAppContents;

/* loaded from: classes.dex */
public final /* synthetic */ class q3 implements AdapterView.OnItemLongClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f478a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q3(int i, Object obj) {
        this.f478a = i;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.f478a;
        Object obj = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityAppActivities activityAppActivities = (ActivityAppActivities) obj;
                ex0[] ex0VarArr = ActivityAppActivities.f;
                xk1.A(activityAppActivities, "this$0");
                Adapter adapter = adapterView.getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterActivities");
                ActivityInfo item = ((sh) adapter).getItem(i);
                String f = wk1.f(item.packageName, "/", item.name);
                Object systemService = activityAppActivities.getSystemService("clipboard");
                xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("text", f));
                Toast.makeText(activityAppActivities, activityAppActivities.getString(R.string.copy_success) + "\n" + f, 0).show();
                break;
            case 1:
                ActivityAppComponents activityAppComponents = (ActivityAppComponents) obj;
                ex0[] ex0VarArr2 = ActivityAppComponents.f;
                xk1.A(activityAppComponents, "this$0");
                Adapter adapter2 = adapterView.getAdapter();
                xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents");
                ComponentInfo item2 = ((nj) adapter2).getItem(i);
                String f2 = wk1.f(item2.packageName, "/", item2.name);
                Object systemService2 = activityAppComponents.getSystemService("clipboard");
                xk1.y(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("text", f2));
                Toast.makeText(activityAppComponents, activityAppComponents.getString(R.string.copy_success) + "\n" + f2, 0).show();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityAppContents activityAppContents = (ActivityAppContents) obj;
                ex0[] ex0VarArr3 = ActivityAppContents.q;
                xk1.A(activityAppContents, "this$0");
                ListAdapter adapter3 = activityAppContents.p().getAdapter();
                xk1.y(adapter3, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppBasic");
                new oa0(activityAppContents, ((uh) adapter3).getItem(i), activityAppContents.i).x();
                break;
            default:
                in0 in0Var = (in0) obj;
                fc0 fc0Var = in0.f0;
                xk1.A(in0Var, "this$0");
                ListAdapter adapter4 = in0Var.U().getAdapter();
                xk1.y(adapter4, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList");
                AppInfo item3 = ((qi) adapter4).getItem(i);
                f4 W = in0Var.W();
                if (W != null) {
                    new oa0(in0Var.L(), item3, W).x();
                    break;
                }
                break;
        }
        return true;
    }
}
