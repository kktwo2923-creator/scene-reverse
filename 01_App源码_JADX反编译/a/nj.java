package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.ActivityCacheInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class nj extends BaseAdapter {
    public final Context c;
    public final ArrayList d;
    public final String e;
    public String f;
    public final String g;
    public ArrayList h;
    public final PackageManager i;
    public kj j;

    public nj(Context context, ArrayList arrayList, String str, String str2) {
        xk1.A(context, "context");
        this.c = context;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.g = "";
        this.i = context.getPackageManager();
        new HashMap();
        this.h = a(this.f, arrayList);
    }

    public final ArrayList a(String str, ArrayList arrayList) {
        Object obj;
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int i = 3;
        if (l.length() != 0) {
            g3 g3Var = new g3(this.c, 0);
            ComponentInfo componentInfo = (ComponentInfo) ww.y2(arrayList);
            String str2 = componentInfo != null ? componentInfo.packageName : null;
            if (str2 == null) {
                str2 = "";
            }
            Cursor rawQuery = g3Var.getReadableDatabase().rawQuery(dl1.i("select name, package_name, exported, enabled from ", g3.a(this.e), " where package_name = ? and name like ?"), new String[]{str2, dl1.i("%", l, "%")});
            ArrayList arrayList2 = new ArrayList();
            while (rawQuery.moveToNext()) {
                try {
                    arrayList2.add(new f3(rawQuery, 3));
                } catch (Exception unused) {
                } catch (Throwable th) {
                    rawQuery.close();
                    throw th;
                }
            }
            rawQuery.close();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                ComponentInfo componentInfo2 = (ComponentInfo) obj2;
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (xk1.g(((ActivityCacheInfo) obj).name, componentInfo2.name)) {
                        break;
                    }
                }
                if (obj != null) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = arrayList3;
        }
        return new ArrayList(ww.L2(arrayList, new l91(i, this)));
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ComponentInfo getItem(int i) {
        ArrayList arrayList = this.h;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        return (ComponentInfo) obj;
    }

    public final SpannableString c(String str) {
        SpannableString spannableString = new SpannableString(str);
        if (this.f.length() == 0) {
            return spannableString;
        }
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        String lowerCase = this.f.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int j2 = am1.j2(l, lowerCase, 0, false, 6);
        if (j2 < 0) {
            return spannableString;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, this.f.length() + j2, 33);
        return spannableString;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList = this.h;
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
            this.j = new kj();
            view = View.inflate(context, R.layout.list_content_switch, null);
            kj kjVar = this.j;
            if (kjVar != null) {
                xk1.x(view);
                kjVar.c = (TextView) view.findViewById(R.id.ItemTitle);
                kjVar.e = (TextView) view.findViewById(R.id.ItemText);
                kjVar.d = (ImageView) view.findViewById(R.id.ItemIcon);
                kjVar.f = (CompoundButton) view.findViewById(R.id.ItemSwitch);
                kjVar.b = view;
            }
            view.setTag(this.j);
        } else {
            Object tag = view.getTag();
            xk1.y(tag, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents.ViewHolder");
            this.j = (kj) tag;
        }
        kj kjVar2 = this.j;
        if (kjVar2 != null) {
            ComponentInfo item = getItem(i);
            PackageManager packageManager = this.i;
            String obj = item.loadLabel(packageManager).toString();
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(item.packageName, item.name));
            boolean z = componentEnabledSetting == 0 || componentEnabledSetting == 1;
            View view2 = kjVar2.b;
            if (view2 == null) {
                xk1.C1("currentView");
                throw null;
            }
            view2.setAlpha((!(item.exported && z) && xk1.g(this.e, "activity")) ? 0.3f : 1.0f);
            TextView textView = kjVar2.c;
            if (textView != null) {
                textView.setText(c(obj));
            }
            TextView textView2 = kjVar2.e;
            if (textView2 != null) {
                String str = item.name;
                xk1.z(str, "item.name");
                textView2.setText(c(str));
            }
            CompoundButton compoundButton = kjVar2.f;
            if (compoundButton != null) {
                compoundButton.setChecked(z);
            }
            String str2 = item.name;
            kjVar2.f315a = str2;
            c00 c00Var = za0.b;
            mj mjVar = new mj(item, this, kjVar2, str2, null);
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
            f zx0Var = i3 == 2 ? new zx0(O, mjVar) : new sl1(O, true);
            zx0Var.S(i3, zx0Var, mjVar);
        }
        return view;
    }
}
