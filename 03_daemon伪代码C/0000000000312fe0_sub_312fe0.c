// sub_312fe0 at 0x312fe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312fe0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_313178:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_313134:
    sub_34af40(x0, stack_40, "", 6);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x6 = x0;
    x7 = *(uint64_t*)0x6e5748;
    x7 -= 1;
    if ((x7 & x6) != 0) {
label_313164:
        sub_365130("Nrecursion on type %sload relocations: %wrelocation to %q: %wmap %s: missing typezero-length .kconfig/proc/self/fdinfo/%...", 0x13);
        goto label_313178;
    }
    if ((x7 & x1) != 0) {
        goto label_313164;
    }
    x6 += 0x370;
    w6 = *(uint64_t*)0x698370;
    x7 = *(uint64_t*)0x6e70d4;
    if (w7 != 0) {
        if (w6 != 0) {
            x6 = 4;
        }
    }
    stack_38 = x0;
    stack_40 = x1;
    if (w6 == 0) {
label_3130c8:
        sub_304080(x0, x1, 3, 0x32, -1, xzr);
        if (x1 == 0) {
            if (x0 != 0) {
                sub_34af40(x0, stack_40, "", 6);
            }
        }
        x0 = stack_38;
        x1 = stack_40;
    } else {
        if (w6 == 4) {
label_313090:
            stack_8[0] = x0; stack_8[1] = x1;
            x0 = 4;
            sub_36cbd0(w0);
            x0 = stack_20;
            if (w0 != 0) {
                x6 += 0x370;
                *(uint64_t*)0x698370 = wzr;
                x0 = stack_38;
                x1 = stack_40;
                goto label_3130c8;
            } else {
                x0 = stack_38;
                x1 = stack_40;
            }
        } else {
            if (w6 == 8) {
                stack_8[0] = x0; stack_8[1] = x1;
                x0 = 8;
                sub_36cbd0(w0);
                x0 = stack_20;
                if (w0 != 0) {
                    x0 = 4;
                    x1 += 0x370;
                    *(uint64_t*)0x698370 = w0;
                    x0 = stack_38;
                    x1 = stack_40;
                    goto label_313090;
                } else {
                    x0 = stack_38;
                    x1 = stack_40;
                }
            }
        }
    }
    x6 = *(uint64_t*)0x6e70f0;
    if (w6 > 0) {
        x0 = sub_304080(x0, x1, xzr, 0x32, -1, xzr);
        x6 = stack_38;
        if (x0 != x6) {
label_313154:
            sub_365130("", 0x34);
            goto label_313164;
        } else {
            if (x1 != 0) {
                goto label_313154;
            } else {
                goto label_313134;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

