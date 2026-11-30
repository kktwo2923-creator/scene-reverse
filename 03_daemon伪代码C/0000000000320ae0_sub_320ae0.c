// sub_320ae0 at 0x320ae0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320ae0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_320c04:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_320b00:
    x27 = *(void*)(x0);
    x1 = x0 + 0xc8;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x3, [x1]");
            x3 += x2;
            __asm("stlxr w27, x3, [x1]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x2, x3, [x1]");
        x3 += x2;
    }
    x0 += 0xe8;
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = 1;
        while (true) {
            __asm("ldaxr x2, [x0]");
            x2 += x1;
            __asm("stlxr w27, x2, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x1 = 1;
        __asm("ldaddal x1, x2, [x0]");
        x2 += x1;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x1 != 1) {
        if (x1 != 2) {
            if (x1 != 3) {
                sub_365130("", 0x28);
                goto label_320c04;
            } else {
                x27 = *(void*)(x0);
                x1 = x0 + 0xd8;
                w3 = *(uint64_t*)0x6e55b0;
                if (((w3 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x3, [x1]");
                        x3 += x2;
                        __asm("stlxr w27, x3, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldaddal x2, x3, [x1]");
                    x3 += x2;
                }
                sub_3213c0();
            }
        } else {
            x27 = *(void*)(x0);
            x0 += 0xd0;
            w1 = *(uint64_t*)0x6e55b0;
            if (((w1 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x1, [x0]");
                    x1 += x2;
                    __asm("stlxr w27, x1, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x2, x1, [x0]");
                x1 += x2;
            }
        }
    } else {
        goto label_320b00;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

