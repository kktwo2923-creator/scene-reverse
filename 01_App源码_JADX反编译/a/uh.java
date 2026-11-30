package a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class uh extends BaseAdapter {
    public static final /* synthetic */ int h = 0;
    public final String c;
    public final ArrayList d;
    public final pp e;
    public final HashMap f;
    public th g;

    public uh(Context context, ArrayList arrayList, String str) {
        xk1.A(context, "context");
        xk1.A(str, "keywords");
        this.c = str;
        this.e = new pp(context, 256, 4, 0);
        this.f = new HashMap();
        uw.q2(arrayList, new bl0(1));
        this.d = arrayList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.f.put(Integer.valueOf(i), Boolean.valueOf(((AppInfo) this.d.get(i)).stateTags != null && ((AppInfo) this.d.get(i)).getSelected()));
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AppInfo getItem(int i) {
        ArrayList arrayList = this.d;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        return (AppInfo) obj;
    }

    public final SpannableString b(String str) {
        SpannableString spannableString = new SpannableString(str);
        String str2 = this.c;
        if (str2.length() == 0) {
            return spannableString;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String lowerCase2 = str2.toLowerCase(locale);
        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int j2 = am1.j2(lowerCase, lowerCase2, 0, false, 6);
        if (j2 < 0) {
            return spannableString;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, str2.length() + j2, 33);
        return spannableString;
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
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        xk1.A(viewGroup, "parent");
        Context context = viewGroup.getContext();
        if (view == null) {
            this.g = new th();
            view = View.inflate(context, R.layout.list_app_pure, null);
            th thVar = this.g;
            if (thVar != null) {
                xk1.x(view);
                thVar.f586a = (TextView) view.findViewById(R.id.ItemTitle);
                thVar.c = (TextView) view.findViewById(R.id.ItemText);
                thVar.b = (ImageView) view.findViewById(R.id.ItemIcon);
            }
            view.setTag(this.g);
        } else {
            Object tag = view.getTag();
            xk1.y(tag, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppBasic.ViewHolder");
            this.g = (th) tag;
        }
        th thVar2 = this.g;
        if (thVar2 != null) {
            AppInfo item = getItem(i);
            TextView textView = thVar2.f586a;
            if (textView != null) {
                textView.setText(b(item.getAppName()));
            }
            TextView textView2 = thVar2.c;
            if (textView2 != null) {
                textView2.setText(b(item.getPackageName()));
            }
            Drawable a2 = this.e.a2(item);
            ImageView imageView = thVar2.b;
            xk1.x(imageView);
            if (a2 != null) {
                imageView.setImageDrawable(a2);
            }
        }
        return view;
    }
}
