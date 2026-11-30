package a;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.UUID;

/* loaded from: classes.dex */
public final class ho implements mo, DialogInterface.OnClickListener {
    public final /* synthetic */ int c = 0;
    public Object d;
    public Object e;
    public CharSequence f;
    public final /* synthetic */ Object g;

    public ho(no noVar) {
        this.g = noVar;
    }

    public ho(yv1 yv1Var, String str, String str2, String str3) {
        this.g = yv1Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    @Override // a.mo
    public final boolean b() {
        Object obj = this.d;
        if (((xl) obj) != null) {
            return ((xl) obj).isShowing();
        }
        return false;
    }

    @Override // a.mo
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // a.mo
    public final int d() {
        return 0;
    }

    @Override // a.mo
    public final void dismiss() {
        Object obj = this.d;
        if (((xl) obj) != null) {
            ((xl) obj).dismiss();
            this.d = null;
        }
    }

    @Override // a.mo
    public final void e(int i, int i2) {
        if (((ListAdapter) this.e) == null) {
            return;
        }
        no noVar = (no) this.g;
        wl wlVar = new wl(noVar.getPopupContext());
        CharSequence charSequence = this.f;
        if (charSequence != null) {
            ((sl) wlVar.e).d = charSequence;
        }
        ListAdapter listAdapter = (ListAdapter) this.e;
        int selectedItemPosition = noVar.getSelectedItemPosition();
        sl slVar = (sl) wlVar.e;
        slVar.g = listAdapter;
        slVar.h = this;
        slVar.j = selectedItemPosition;
        slVar.i = true;
        xl a2 = wlVar.a();
        this.d = a2;
        AlertController$RecycleListView alertController$RecycleListView = a2.g.e;
        fo.d(alertController$RecycleListView, i);
        fo.c(alertController$RecycleListView, i2);
        ((xl) this.d).show();
    }

    @Override // a.mo
    public final int g() {
        return 0;
    }

    @Override // a.mo
    public final Drawable i() {
        return null;
    }

    @Override // a.mo
    public final CharSequence j() {
        return this.f;
    }

    @Override // a.mo
    public final void l(CharSequence charSequence) {
        this.f = charSequence;
    }

    @Override // a.mo
    public final void m(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // a.mo
    public final void n(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // a.mo
    public final void o(ListAdapter listAdapter) {
        this.e = listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.c;
        Object obj = this.g;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                no noVar = (no) obj;
                noVar.setSelection(i);
                if (noVar.getOnItemClickListener() != null) {
                    noVar.performItemClick(null, i, ((ListAdapter) this.e).getItemId(i));
                }
                dismiss();
                break;
            default:
                new fb0((Context) ((yv1) obj).b.e).a((String) this.d, (String) this.e, (String) this.f, UUID.randomUUID().toString(), null);
                break;
        }
    }

    @Override // a.mo
    public final void p(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }
}
