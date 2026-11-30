// sub_32e140 at 0x32e140, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32e140()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    while (true) {
label_32e15c:
        x1 += 0x60c;
        w2 = *(uint64_t*)0x6e660c;
        x3 = x2 | 1;
        w4 = *(uint64_t*)0x6e65b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w27, [x1]");
                if (w27 != w2) {
                    break;
                } else {
                    __asm("stlxr w27, w3, [x1]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            __asm("sxtw x27, w2");
            __asm("casal w27, w3, [x1]");
            __asm("cset x4, eq");
        }
    }
label_32e1ac:
    if (((w2 >> 0) & 1) == 0) {
        __asm("ubfx x1, x2, #0x1, #0x1f");
        x3 = 0xaaaaaaab;
        x1 *= x3;
        __asm("lsr x1, x1, #0x21");
        x1 += (x1 << 1);
        __asm("ubfx x2, x2, #0x1, #0x1f");
        x1 = x2 - x1;
        stack_1c = w1;
        x2 += 0xb70;
        x1 = x2 + (x1 << 3);
        x0 += 0x7c0;
        sub_30b8d0(x0, x1);
        sub_30b8d0(stack_20);
        sub_32e260(stack_1c);
        sub_30bda0(stack_20);
        x0 += 0x7c0;
        sub_30bda0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    if (((w4 >> 0) & 1) == 0) {
        goto label_32e15c;
    }
    goto label_32e1ac;
}

