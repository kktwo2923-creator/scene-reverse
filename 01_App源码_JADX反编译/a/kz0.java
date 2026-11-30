package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public abstract class kz0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f336a;
    public final NodeInfoBase b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public kz0(Context context, int i, NodeInfoBase nodeInfoBase) {
        xk1.A(context, "context");
        this.f336a = context;
        this.b = nodeInfoBase;
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        this.c = inflate;
        this.d = (TextView) inflate.findViewById(R.id.kr_desc);
        this.e = (TextView) inflate.findViewById(R.id.kr_summary);
        this.f = (TextView) inflate.findViewById(R.id.kr_title);
        c(nodeInfoBase.getTitle());
        a(nodeInfoBase.getDesc());
        b(nodeInfoBase.getSummary());
    }

    public final void a(String str) {
        xk1.A(str, "value");
        int length = str.length();
        TextView textView = this.d;
        if (length == 0) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(str);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
        }
    }

    public final void b(String str) {
        xk1.A(str, "value");
        int length = str.length();
        TextView textView = this.e;
        if (length == 0) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(str);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
        }
    }

    public final void c(String str) {
        xk1.A(str, "value");
        int length = str.length();
        TextView textView = this.f;
        if (length == 0) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(str);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
        }
    }

    public void d() {
        NodeInfoBase nodeInfoBase = this.b;
        int length = nodeInfoBase.getDescSh().length();
        Context context = this.f336a;
        if (length > 0) {
            String N = q30.N(context, nodeInfoBase.getDescSh(), nodeInfoBase);
            xk1.z(N, "executeResultRoot(context, config.descSh, config)");
            nodeInfoBase.setDesc(N);
            a(nodeInfoBase.getDesc());
        }
        if (nodeInfoBase.getSummarySh().length() > 0) {
            String N2 = q30.N(context, nodeInfoBase.getSummarySh(), nodeInfoBase);
            xk1.z(N2, "executeResultRoot(contex…config.summarySh, config)");
            nodeInfoBase.setSummary(N2);
            b(nodeInfoBase.getSummary());
        }
    }
}
