package a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.omarea.model.CpuCoreInfo;
import com.omarea.ui.CpuChartBarView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class oj extends BaseAdapter {
    public final Context c;
    public final ArrayList d;
    public final int e;

    public oj(Context context, ArrayList arrayList) {
        this.c = context;
        this.d = arrayList;
        f30 f30Var = f30.f142a;
        this.e = xk1.g(f30.u(), "basic") ? R.layout.list_item_cpu_freq : R.layout.list_item_cpu_core;
    }

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 3) {
            return str.length() == 0 ? "0" : str;
        }
        String substring = str.substring(0, str.length() - 3);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        ArrayList arrayList = this.d;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        return (CpuCoreInfo) obj;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        xk1.A(viewGroup, "parent");
        if (view == null) {
            view = View.inflate(this.c, this.e, null);
            xk1.z(view, "inflate(context, layoutId, null)");
        }
        ArrayList arrayList = this.d;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        CpuCoreInfo cpuCoreInfo = (CpuCoreInfo) obj;
        TextView textView = (TextView) view.findViewById(R.id.cpu_core_index);
        if (textView != null) {
            textView.setText("CPU" + (i + 1));
        }
        CpuChartBarView cpuChartBarView = (CpuChartBarView) view.findViewById(R.id.core_cpu_loading_chart);
        if (cpuChartBarView != null) {
            cpuChartBarView.a(100.0f, (100 - ((float) cpuCoreInfo.loadRatio)) + 0.5f);
            cpuChartBarView.invalidate();
        }
        TextView textView2 = (TextView) view.findViewById(R.id.cpu_core_load);
        if (textView2 != null) {
            textView2.setText(((int) cpuCoreInfo.loadRatio) + "%");
        }
        TextView textView3 = (TextView) view.findViewById(R.id.cpu_core_current_freq);
        if (textView3 != null) {
            String a2 = a(cpuCoreInfo.currentFreq);
            if (xk1.g(a2, "0")) {
                textView3.setText("离线");
            } else {
                textView3.setText(a2.concat("MHz"));
            }
        }
        ((TextView) view.findViewById(R.id.cpu_core_freq_ranage)).setText(a(cpuCoreInfo.minFreq) + "~" + a(cpuCoreInfo.maxFreq) + "MHz");
        return view;
    }
}
