// sub_346720 at 0x346720, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_346720()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    while (true) {
label_346738:
        x27 = *(void*)(x0);
        x1 = x0 + 8;
        x2 = *(void*)(x1);
        x3 = x2 | 0x200000000;
        x3 &= -0x100000001;
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x27, [x1]");
                if (x27 != x2) {
                    break;
                } else {
                    __asm("stlxr w27, x3, [x1]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            x27 = x2;
            __asm("casal x27, x3, [x1]");
            __asm("cset x4, eq");
        }
    }
label_346788:
    if (((x2 >> 32) & 1) != 0) {
        x0 += 0x80;
        sub_30b390();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    if (((w4 >> 0) & 1) == 0) {
        goto label_346738;
    }
    goto label_346788;
}

