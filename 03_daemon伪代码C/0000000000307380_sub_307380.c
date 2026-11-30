// sub_307380 at 0x307380, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_307380()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_88 = x4;
    stack_80 = x3;
    stack_78 = x2;
    while (true) {
label_3073c8:
        w5 = *(uint64_t*)0x6e65b0;
        if (((w5 >> 0) & 1) == 0) {
            x5 = 1;
            x6 += 0x850;
            while (true) {
                __asm("ldaxr w27, [x6]");
                if (w27 != wzr) {
                    break;
                } else {
                    __asm("stlxr w27, w5, [x6]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x7, eq");
        } else {
            x5 = 1;
            x6 += 0x850;
            w27 = wzr;
            __asm("casal w27, w5, [x6]");
            __asm("cset x7, eq");
        }
    }
label_30741c:
    x5 += 0x854;
    w5 = *(uint64_t*)0x6e6854;
    if (w5 != 0) {
        x27 = *(void*)(x0);
        x5 = *(void*)(x0 + 0x1f58);
        if (x5 > 0) {
label_30744c:
            sub_307610();
        } else {
            x5 = *(void*)(x0 + 0x1f60);
            if (x5 != 0) {
                goto label_30744c;
            } else {
                x5 = *(void*)(x0 + 0x1f68);
                if (x5 != 0) {
                    goto label_30744c;
                }
            }
        }
        x0 = 1;
        sub_36c7b0(x0);
        x4 = 1;
        x8 = stack_88;
        sub_346120(*(uint64_t*)0x6c0070, stack_70, stack_8, sp + 0x50, x4, x4, stack_78, stack_80);
    }
    x0 += 0x850;
    *(uint64_t*)0x6e6850 = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3073b0:
    sub_36ccf0();
    x0 = stack_68;
    x1 = stack_70;
    x2 = stack_78;
    x3 = stack_80;
    x4 = stack_88;
    goto label_3073c8;
    if (((w7 >> 0) & 1) == 0) {
        goto label_3073b0;
    }
    goto label_30741c;
}

