package a;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.ActivityCacheInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class sh extends BaseAdapter {
    public final Context c;
    public final ArrayList d;
    public String e;
    public String f;
    public ArrayList g;
    public final PackageManager h;
    public ph i;

    public sh(Context context, ArrayList arrayList, String str, String str2) {
        xk1.A(context, "context");
        this.c = context;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = context.getPackageManager();
        new HashMap();
        this.g = a(this.e, arrayList);
    }

    public final ArrayList a(String str, ArrayList arrayList) {
        Object obj;
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        if (l.length() != 0) {
            g3 g3Var = new g3(this.c, 0);
            ActivityInfo activityInfo = (ActivityInfo) ww.y2(arrayList);
            String str2 = activityInfo != null ? activityInfo.packageName : null;
            if (str2 == null) {
                str2 = "";
            }
            Cursor rawQuery = g3Var.getReadableDatabase().rawQuery("select name, package_name, exported, enabled, label from activities where package_name = ? and (name like ? or label like ?)", new String[]{str2, dl1.i("%", l, "%"), dl1.i("%", l, "%")});
            ArrayList arrayList2 = new ArrayList();
            while (rawQuery.moveToNext()) {
                try {
                    arrayList2.add(new f3(rawQuery, 1));
                } catch (Throwable th) {
                    rawQuery.close();
                    throw th;
                }
            }
            rawQuery.close();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                ActivityInfo activityInfo2 = (ActivityInfo) obj2;
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (xk1.g(((ActivityCacheInfo) obj).name, activityInfo2.name)) {
                        break;
                    }
                }
                if (obj != null) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = arrayList3;
        }
        return new ArrayList(ww.L2(arrayList, new l91(2, this)));
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ActivityInfo getItem(int i) {
        ArrayList arrayList = this.g;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        return (ActivityInfo) obj;
    }

    public final SpannableString c(String str) {
        SpannableString spannableString = new SpannableString(str);
        if (this.e.length() == 0) {
            return spannableString;
        }
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        String lowerCase = this.e.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int j2 = am1.j2(l, lowerCase, 0, false, 6);
        if (j2 < 0) {
            return spannableString;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, this.e.length() + j2, 33);
        return spannableString;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList = this.g;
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
            this.i = new ph();
            view = View.inflate(context, R.layout.list_app_pure, null);
            ph phVar = this.i;
            if (phVar != null) {
                xk1.x(view);
                phVar.c = (TextView) view.findViewById(R.id.ItemTitle);
                phVar.e = (TextView) view.findViewById(R.id.ItemText);
                phVar.d = (ImageView) view.findViewById(R.id.ItemIcon);
                phVar.b = view;
            }
            view.setTag(this.i);
        } else {
            Object tag = view.getTag();
            xk1.y(tag, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterActivities.ViewHolder");
            this.i = (ph) tag;
        }
        ph phVar2 = this.i;
        if (phVar2 != null) {
            ActivityInfo item = getItem(i);
            String obj = item.loadLabel(this.h).toString();
            View view2 = phVar2.b;
            if (view2 == null) {
                xk1.C1("currentView");
                throw null;
            }
            view2.setAlpha((item.exported && item.enabled) ? 1.0f : 0.3f);
            TextView textView = phVar2.c;
            if (textView != null) {
                textView.setText(c(obj));
            }
            TextView textView2 = phVar2.e;
            if (textView2 != null) {
                String str = item.name;
                xk1.z(str, "item.name");
                textView2.setText(c(str));
            }
            String str2 = item.name;
            phVar2.f464a = str2;
            c00 c00Var = za0.b;
            rh rhVar = new rh(item, this, phVar2, str2, null);
            int i2 = 2 & 1;
            c00 c00Var2 = sd0.c;
            if (i2 != 0) {
                c00Var = c00Var2;
            }
            int i3 = (2 & 2) != 0 ? 1 : 0;
            c00 O = q30.O(c00Var2, c00Var, true);
            j40 j40Var = za0.f763a;
            if (O != j40Var && O.g(mz.c) == null) {
                O = O.c(j40Var);
            }
            f zx0Var = i3 == 2 ? new zx0(O, rhVar) : new sl1(O, true);
            zx0Var.S(i3, zx0Var, rhVar);
        }
        return view;
    }
}
