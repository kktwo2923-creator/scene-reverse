// sub_32f340 at 0x32f340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32f498:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_32f438:
    x1 = stack_68;
    x1 = *(void*)(x1 + 0x160);
    w3 = *(uint64_t*)0x6e6aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x0 + (x2 << 3)));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
    }
    *(void*)(x0 + (x2 << 3)) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_70 = x1;
    x0 = sub_357870(x0, xzr, x2, x3);
    if (((w0 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = stack_68;
        x27 = *(void*)(x2);
        x3 = x2 + 0x90;
        w3 = *(void*)(x3);
        if (w3 != 2) {
label_32f394:
            w0 = *(uint64_t*)0x6e65b0;
            if (((w0 >> 0) & 1) == 0) {
                x0 = 1;
                x1 += 0x488;
                while (true) {
                    __asm("ldaxr x3, [x1]");
                    x3 += x0;
                    __asm("stlxr w27, x3, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x0 = 1;
                x1 += 0x488;
                __asm("ldaddal x0, x3, [x1]");
                x3 += x0;
            }
            x0 = x3 - 1;
            x1 = *(uint64_t*)0x6ab498;
            if (x1 <= x0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                stack_20 = x0;
                x1 = &sub_32f4c0;
                stack_28 = x1;
                stack_30[0] = x2; stack_30[1] = x0;
                x0 = stack_80;
                stack_50 = x0;
                x0 = stack_70;
                x1 = stack_78;
                stack_40[0] = x0; stack_40[1] = x1;
                x0 = sp + 0x28;
                sub_3699f0(x0);
                x27 += 0x4a8;
                x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
                if (x0 == 0) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x2 = stack_20;
                    if (x1 <= x2 /* unsigned */) {
                        sub_36bea0();
label_32f484:
                        sub_365130("", 0x26);
                        goto label_32f498;
                    } else {
                        goto label_32f438;
                    }
                }
            }
        } else {
            x3 = *(void*)(x2 + 0x68);
            if (x3 == 0) {
                goto label_32f484;
            } else {
                goto label_32f394;
            }
        }
    }
}

