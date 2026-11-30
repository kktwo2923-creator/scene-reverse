package a;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityProcess;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class dn0 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dn0(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                in0 in0Var = (in0) obj2;
                WeakReference weakReference = (WeakReference) obj;
                fc0 fc0Var = in0.f0;
                xk1.A(in0Var, "this$0");
                xk1.A(weakReference, "$adapterAppList");
                f30 f30Var = f30.f142a;
                if (!xk1.g(f30.u(), "basic")) {
                    ((CheckBox) view.findViewById(R.id.select_state)).setChecked(!r3.isChecked());
                    if (weakReference.get() != null) {
                        CheckBox X = in0Var.X();
                        Object obj3 = weakReference.get();
                        xk1.x(obj3);
                        X.setChecked(((qi) obj3).a());
                    }
                    View V = in0Var.V();
                    qi qiVar = (qi) weakReference.get();
                    V.setVisibility((qiVar == null || !qiVar.d()) ? 8 : 0);
                    break;
                } else {
                    ListAdapter adapter = in0Var.U().getAdapter();
                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList");
                    AppInfo item = ((qi) adapter).getItem(i);
                    f4 W = in0Var.W();
                    if (W != null) {
                        new oa0(in0Var.L(), item, W).x();
                        break;
                    }
                }
                break;
            default:
                ListView listView = (ListView) obj2;
                do0 do0Var = (do0) obj;
                ex0[] ex0VarArr = do0.X0;
                xk1.A(listView, "$this_run");
                xk1.A(do0Var, "this$0");
                ProcessInfo processInfo = (ProcessInfo) adapterView.getItemAtPosition(i);
                Intent intent = new Intent(listView.getContext(), (Class<?>) ActivityProcess.class);
                intent.addFlags(268435456);
                intent.putExtra("name", processInfo != null ? processInfo.name : null);
                do0Var.S(intent);
                break;
        }
    }
}
