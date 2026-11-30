// sub_332740 at 0x332740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332740()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_332854:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    __asm("lsr x0, x2, #0x1");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_40 = x1;
    stack_38 = x0;
    x2 = xzr;
    while (true) {
label_332784:
        if (x1 <= x2 /* unsigned */) {
            goto label_33284c;
        }
    }
    __asm("lsr x0, x2, #0x1");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_332768:
    sub_35f6f0(x3, x4);
    x2 = stack_20;
    x2 += 2;
    x0 = stack_38;
    x1 = stack_40;
    goto label_332784;
    x3 = *(void*)(x0 + (x2 << 3));
    if (x3 != 0) {
        x4 = x2 + 1;
        if (x1 <= x4 /* unsigned */) {
            sub_36bea0();
label_33284c:
            sub_36bea0();
            goto label_332854;
        } else {
            x4 = *(void*)(x0 + (x4 << 3));
            if (x3 != 6) {
                if (x3 != 0x17) {
                    if (x3 == 0x19) {
                        x5 = x4;
                        x27 = *(void*)(x4);
                        x6 = 16;
                        x27 += 0x638;
                        *(void*)(x27)[0] = x6; *(void*)(x27)[1] = x6;
                        w7 = *(uint64_t*)0x6e5aa0;
                        if (w7 != 0) {
                            sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(uint64_t*)0x6b9630);
                            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x7;
                        }
                        *(uint64_t*)0x6b9630 = x4;
                        x4 = x5;
                    }
                } else {
                    __asm("cset x5, eq");
                    *(uint64_t*)0x6e55b6 = w5;
                }
            } else {
                *(uint64_t*)0x6e5748 = x4;
            }
            stack_20 = x2;
            if (x3 == 16) {
                *(uint64_t*)0x6e5988 = x4;
            }
            goto label_332768;
        }
        goto label_332784;
    }
    __asm("lsr x0, x2, #0x1");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

