// sub_323360 at 0x323360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32348c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_323424:
    x5 = x3 + 0x20;
    x5 += (x4 << 5);
    x4 += 1;
    *(void*)(x3 + 16) = x4;
    x3 = *(void*)(x0);
    x1 -= x3;
    *(void*)(x5) = w1;
    x1 = *(void*)(x2 + 4);
    *(void*)(x5 + 4) = w1;
    *(void*)(x5 + 8) = x2;
    x1 = *(void*)(x0 + 0x40);
    x1 += 1;
    *(void*)(x0 + 0x40) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    stack_48 = x2;
    x3 = *(void*)(x0 + 0x38);
    if (x3 == 0) {
        x0 = sub_325c40();
        *(void*)(x0 + 0x18) = xzr;
        x1 = stack_38;
        *(void*)(x1 + 0x30)[0] = x0; *(void*)(x1 + 0x30)[1] = x0;
        x1 = stack_40;
        x2 = stack_48;
        x3 = x0;
        x0 = stack_38;
    }
    x4 = *(void*)(x3 + 16);
    if (x4 > 0) {
        x5 = *(void*)(x0);
        x6 = x4 - 1;
        x5 = x1 - x5;
        if (x6 >= 0x3f /* unsigned */) {
label_323480:
            sub_36bea0(0x3f);
            goto label_32348c;
        } else {
            x7 = x3 + 0x20;
            x6 = x7 + (x6 << 5);
            w6 = *(void*)(x6)[0]; w7 = *(void*)(x6)[1];
            x6 += x7;
            if (w5 < w6 /* unsigned */) {
label_323470:
                sub_365130("", 0x29);
                goto label_323480;
            } else {
                if (x4 == 0x3f) {
                    x0 = sub_325c40(x0, x1, x2, x3);
                    *(void*)(x0 + 0x18) = xzr;
                    x1 = stack_20;
                    *(void*)(x1 + 0x18) = x0;
                    x1 = stack_38;
                    *(void*)(x1 + 0x38) = x0;
                    x2 = stack_48;
                    x3 = x0;
                    x0 = x1;
                    x1 = stack_40;
                }
            }
        }
    }
    x4 = *(void*)(x3 + 16);
    if (x4 >= 0x3f /* unsigned */) {
        sub_36bea0(0x3f);
        goto label_323470;
    }
    goto label_323424;
}

