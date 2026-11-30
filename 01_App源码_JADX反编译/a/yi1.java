package a;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.common.ui.InputView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurViewRecyclerView;
import com.omarea.ui.SearchInput;
import com.omarea.vtools.activities.ActivityFreezeApps;

/* loaded from: classes.dex */
public final class yi1 implements TextWatcher {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yi1(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String obj;
        String obj2;
        String obj3;
        int i = this.c;
        String str = "";
        Object obj4 = this.d;
        switch (i) {
            case 1:
                TextInputLayout textInputLayout = (TextInputLayout) obj4;
                textInputLayout.t(!textInputLayout.z0, false);
                if (textInputLayout.m) {
                    textInputLayout.n(editable);
                }
                if (textInputLayout.u) {
                    textInputLayout.u(editable);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                wr0 onTextChanged = ((InputView) obj4).getOnTextChanged();
                if (onTextChanged != null) {
                    if (editable != null && (obj = editable.toString()) != null) {
                        str = obj;
                    }
                    onTextChanged.i(str);
                    break;
                }
                break;
            case 3:
                wr0 wr0Var = (wr0) obj4;
                if (editable != null && (obj2 = editable.toString()) != null) {
                    str = obj2;
                }
                wr0Var.i(str);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                wr0 onKeywordChanged = ((SearchInput) obj4).getOnKeywordChanged();
                if (onKeywordChanged != null) {
                    if (editable != null && (obj3 = editable.toString()) != null) {
                        str = obj3;
                    }
                    onKeywordChanged.i(str);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        BlurViewRecyclerView freeze_apps;
        Filter filter;
        String str;
        int i4 = this.c;
        Object obj = this.d;
        switch (i4) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.r.getText();
                searchView.a0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.x(!isEmpty);
                int i5 = 8;
                if (searchView.W && !searchView.P && isEmpty) {
                    searchView.w.setVisibility(8);
                    i5 = 0;
                }
                searchView.y.setVisibility(i5);
                searchView.t();
                searchView.w();
                charSequence.toString();
                searchView.getClass();
                break;
            case 1:
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            case 3:
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                break;
            default:
                freeze_apps = ((ActivityFreezeApps) obj).getFreeze_apps();
                Filterable filterable = (Filterable) freeze_apps.getAdapter();
                if (filterable != null && (filter = filterable.getFilter()) != null) {
                    if (charSequence == null || (str = charSequence.toString()) == null) {
                        str = "";
                    }
                    filter.filter(str);
                    break;
                }
                break;
        }
    }
}
