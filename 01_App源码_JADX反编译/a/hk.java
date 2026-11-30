package a;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class hk extends wb1 implements Filterable {
    public final Context f;
    public final ArrayList g;
    public final String h;
    public ArrayList i;
    public final k10 j;
    public fk k;

    public hk(Context context, ArrayList arrayList) {
        xk1.A(context, "context");
        this.f = context;
        this.g = arrayList;
        this.h = "";
        this.i = arrayList;
        this.j = new k10(this);
    }

    @Override // a.wb1
    public final int c() {
        return this.i.size();
    }

    @Override // a.wb1
    public final long d(int i) {
        return i;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.j;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, final int i) {
        String id;
        gk gkVar = (gk) vc1Var;
        final Button button = gkVar.z;
        if (button != null) {
            button.setOnClickListener(new aj(this, button, i));
            button.setOnLongClickListener(new View.OnLongClickListener(button, i) { // from class: a.ek
                public final /* synthetic */ Button b;

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    xk1.A(hk.this, "this$0");
                    xk1.A(this.b, "$this_run");
                    return true;
                }
            });
        }
        Object obj = this.i.get(i);
        xk1.z(obj, "result[position]");
        c41 c41Var = (c41) obj;
        String name = c41Var.getName();
        if (name == null || name.length() == 0) {
            id = c41Var.getId();
        } else {
            id = c41Var.getName();
            xk1.x(id);
        }
        View view = gkVar.u;
        if (view != null) {
            view.setVisibility((xk1.g(c41Var.getSource(), "official") || c41Var.getPraise() > 100) ? 0 : 8);
        }
        TextView textView = gkVar.v;
        if (textView != null) {
            textView.setText(p(id));
        }
        TextView textView2 = gkVar.w;
        if (textView2 != null) {
            String description = c41Var.getDescription();
            if (description == null) {
                description = "";
            }
            textView2.setText(p(description));
        }
        TextView textView3 = gkVar.x;
        if (textView3 != null) {
            textView3.setText(dl1.j("Version: ", c41Var.getVersionName(), " (", c41Var.getVersionCode(), ")"));
        }
        TextView textView4 = gkVar.y;
        if (textView4 != null) {
            String author = c41Var.getAuthor();
            textView4.setText("Author: " + ((Object) p(author != null ? author : "")));
        }
        Button button2 = gkVar.z;
        if (button2 != null) {
            button2.setText((xk1.g(c41Var.getSource(), "share") || (c41Var instanceof MagiskModuleUnofficial)) ? button2.getContext().getString(R.string.detail) : button2.getContext().getString(R.string.download));
        }
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_module, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        gk gkVar = new gk(inflate);
        gkVar.u = inflate.findViewById(R.id.ItemCredible);
        gkVar.v = (TextView) inflate.findViewById(R.id.ItemTitle);
        gkVar.w = (TextView) inflate.findViewById(R.id.ItemText);
        gkVar.x = (TextView) inflate.findViewById(R.id.ItemVersion);
        gkVar.y = (TextView) inflate.findViewById(R.id.ItemSource);
        gkVar.z = (Button) inflate.findViewById(R.id.download);
        return gkVar;
    }

    public final SpannableString p(String str) {
        SpannableString spannableString = new SpannableString(str);
        String str2 = this.h;
        if (str2.length() == 0) {
            return spannableString;
        }
        Locale locale = Locale.getDefault();
        xk1.z(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Locale locale2 = Locale.getDefault();
        xk1.z(locale2, "getDefault()");
        String lowerCase2 = str2.toLowerCase(locale2);
        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        int j2 = am1.j2(lowerCase, lowerCase2, 0, false, 6);
        if (j2 < 0) {
            return spannableString;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, str2.length() + j2, 33);
        return spannableString;
    }
}
