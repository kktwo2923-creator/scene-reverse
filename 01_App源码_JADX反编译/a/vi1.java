package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SearchInput;
import com.omarea.ui.SearchInputEditText;

/* loaded from: classes.dex */
public final class vi1 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ SearchInput e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi1(SearchInput searchInput, int i) {
        super(0);
        this.d = i;
        this.e = searchInput;
    }

    public final void a() {
        int i = this.d;
        SearchInput searchInput = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                SearchInputEditText searchInputEditText = searchInput.l;
                if (searchInputEditText == null) {
                    xk1.C1("editText");
                    throw null;
                }
                searchInputEditText.setVisibility(8);
                searchInput.setBackground(null);
                return;
            default:
                SearchInputEditText searchInputEditText2 = searchInput.l;
                if (searchInputEditText2 == null) {
                    xk1.C1("editText");
                    throw null;
                }
                searchInputEditText2.requestFocus();
                SearchInputEditText searchInputEditText3 = searchInput.l;
                if (searchInputEditText3 == null) {
                    xk1.C1("editText");
                    throw null;
                }
                searchInputEditText3.setSelection(searchInputEditText3.getText().length());
                searchInput.d();
                return;
        }
    }

    @Override // a.lr0
    public final Object b() {
        boolean z;
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                return ur1Var;
            case 1:
                a();
                return ur1Var;
            default:
                SearchInput searchInput = this.e;
                if (searchInput.i) {
                    searchInput.b();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
