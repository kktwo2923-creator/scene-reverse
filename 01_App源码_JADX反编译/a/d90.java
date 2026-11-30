package a;

import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.List;

/* loaded from: classes.dex */
public final class d90 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f101a;
    public final List b;
    public final List c;
    public final boolean d;
    public final int e;
    public View f;
    public View g;
    public View h;
    public u80 i;
    public String j;
    public String k;
    public b90 l;
    public final boolean m;

    public d90(Context context, List list, List list2, boolean z) {
        xk1.A(context, "context");
        this.f101a = context;
        this.b = list;
        this.c = list2;
        this.d = z;
        this.e = R.layout.dialog_item_chooser_small;
        this.j = "";
        this.k = "";
        this.m = true;
    }

    public final void a(kx kxVar) {
        this.l = kxVar;
    }

    public final void b(String str) {
        this.j = str;
        e();
    }

    public final void c() {
        u80 u80Var = this.i;
        int i = 1;
        if (u80Var == null || !u80Var.f609a.isShowing()) {
            View view = this.f;
            Context context = this.f101a;
            if (view == null) {
                view = LayoutInflater.from(context).inflate(this.e, (ViewGroup) null);
                this.f = view;
                this.g = view.findViewById(R.id.btn_cancel);
                this.h = view.findViewById(R.id.btn_confirm);
            }
            View findViewById = view.findViewById(R.id.item_list);
            xk1.z(findViewById, "absListView");
            Context context2 = findViewById.getContext();
            xk1.z(context2, "gridView.context");
            List list = this.b;
            ck ckVar = new ck(context2, list, this.c, this.d);
            ckVar.j = new ef1(this, 2, findViewById);
            xk1.q1(findViewById, ckVar);
            View view2 = this.g;
            int i2 = 8;
            if (view2 != null) {
                view2.setOnClickListener(new mw(8, this));
            }
            View view3 = this.h;
            if (view3 != null) {
                view3.setOnClickListener(new zj(this, 3, findViewById));
            }
            if (list.size() > 5) {
                View findViewById2 = view.findViewById(R.id.search_box_clear);
                EditText editText = (EditText) view.findViewById(R.id.search_box);
                editText.addTextChangedListener(new z80(findViewById2, findViewById, i));
                Editable text = editText.getText();
                if (text != null && text.length() != 0) {
                    i2 = 0;
                }
                findViewById2.setVisibility(i2);
                findViewById2.setOnClickListener(new l50(editText, 2));
            }
            View view4 = this.f;
            if (view4 != null) {
                view4.post(new lx(12, this));
            }
            e();
            d();
            int i3 = w80.f674a;
            View view5 = this.f;
            xk1.x(view5);
            this.i = nv1.m(context, view5, true);
        }
        xk1.x(this.i);
    }

    public final void d() {
        View view = this.f;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.dialog_desc);
            textView.setText(this.k);
            textView.setVisibility(this.k.length() > 0 ? 0 : 8);
        }
    }

    public final void e() {
        View view = this.f;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.dialog_title);
            textView.setText(this.j);
            textView.setVisibility(this.j.length() > 0 ? 0 : 8);
        }
    }
}
